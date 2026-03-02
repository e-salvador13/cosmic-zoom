// Stellarium Web - Copyright (c) 2018 - Noctua Software Ltd
//
// This program is licensed under the terms of the GNU AGPL v3, or
// alternatively under a commercial licence.
//
// The terms of the AGPL v3 license can be found in the main directory of this
// repository.

<template>
  <div class="bottom-controls">
    <!-- Left: Location -->
    <div class="control-group">
      <v-btn flat dark small @click.stop.native="locationClicked()" class="location-btn">
        <v-icon small>location_on</v-icon>
        <span class="hidden-xs-only ml-1">{{ $store.state.currentLocation.shortName }}</span>
      </v-btn>
    </div>

    <!-- Center: View toggles -->
    <div class="control-group center-controls">
      <v-btn flat dark icon :class="{ active: $store.state.stel.constellations.lines.visible }" 
             @click="$stel.core.constellations.lines.visible = !$stel.core.constellations.lines.visible"
             title="Constellations">
        <v-icon>blur_on</v-icon>
      </v-btn>
      <v-btn flat dark icon :class="{ active: $store.state.stel.atmosphere.visible }"
             @click="$stel.core.atmosphere.visible = !$stel.core.atmosphere.visible"
             title="Atmosphere">
        <v-icon>wb_sunny</v-icon>
      </v-btn>
      <v-btn flat dark icon :class="{ active: $store.state.stel.landscape.visible }"
             @click="$stel.core.landscape.visible = !$stel.core.landscape.visible"
             title="Landscape">
        <v-icon>terrain</v-icon>
      </v-btn>
      <v-btn flat dark icon :class="{ active: $store.state.stel.dsos.visible }"
             @click="$stel.core.dsos.visible = !$stel.core.dsos.visible"
             title="Deep Sky Objects">
        <v-icon>flare</v-icon>
      </v-btn>
      <v-btn flat dark icon class="hidden-xs-only"
             @click="setFullscreen(!$store.state.fullscreen)"
             title="Fullscreen">
        <v-icon>{{ $store.state.fullscreen ? 'fullscreen_exit' : 'fullscreen' }}</v-icon>
      </v-btn>
    </div>

    <!-- Right: Time -->
    <div class="control-group">
      <v-menu :close-on-content-click="true" transition="v-slide-y-transition" offset-y top>
        <v-btn flat dark small slot="activator" class="time-btn">
          <span>{{ date }} {{ time.substring(0,5) }}</span>
        </v-btn>
        <v-date-picker v-model="date" scrollable dark></v-date-picker>
      </v-menu>
    </div>
  </div>
</template>

<script>

import BottomButton from '@/components/bottom-button.vue'
import Moment from 'moment'

export default {
  components: { BottomButton },
  data: function () {
    return {
    }
  },
  computed: {
    // The MomentJS time in local time
    utc: function () {
      var d = new Date()
      d.setMJD(this.$store.state.stel.observer.utc)
      return Moment(d)
    },
    time: {
      get: function () {
        let utc = this.utc.clone()
        utc.local()
        return utc.format('HH:mm:ss')
      },
      set: function (newValue) {
        let utc = this.utc.clone()
        utc.local()
        let m = Moment('2000-01-01 ' + newValue + ':00')
        utc.hours(m.hours())
        utc.minutes(m.minutes())
        this.$stel.core.observer.utc = utc.toDate().getMJD()
      }
    },
    date: {
      get: function () {
        let utc = this.utc.clone()
        utc.local()
        return utc.format('YYYY-MM-DD')
      },
      set: function (newValue) {
        let utc = this.utc.clone()
        utc.local()
        let m = Moment(newValue)
        utc.year(m.year()).month(m.month()).date(m.date())
        this.$stel.core.observer.utc = utc.toDate().getMJD()
      }
    },
    fullscreenBtnImage: function () {
      return this.$store.state.fullscreen ? '/static/images/svg/ui/fullscreen_exit.svg' : '/static/images/svg/ui/fullscreen.svg'
    }
  },
  methods: {
    locationClicked: function () {
      this.$store.commit('toggleBool', 'showLocationDialog')
    },
    setFullscreen: function (b) {
      this.$fullscreen.toggle(document.body, {
        wrap: false,
        callback: this.onFullscreenChange
      })
    },
    onFullscreenChange: function (b) {
      if (this.$store.state.fullscreen === b) return
      this.$store.commit('toggleBool', 'fullscreen')
    }
  }
}
</script>

<style>
.bottom-controls {
  position: absolute;
  bottom: 0;
  left: 0;
  right: 0;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 12px 16px;
  background: linear-gradient(0deg, rgba(0,0,0,0.7) 0%, rgba(0,0,0,0) 100%);
}

.control-group {
  display: flex;
  align-items: center;
  gap: 4px;
}

.center-controls {
  background: rgba(255,255,255,0.08);
  border-radius: 24px;
  padding: 4px 8px;
}

.center-controls .v-btn {
  opacity: 0.5;
  transition: opacity 0.2s;
}

.center-controls .v-btn:hover,
.center-controls .v-btn.active {
  opacity: 1;
}

.location-btn, .time-btn {
  text-transform: none !important;
  letter-spacing: 0 !important;
  font-weight: 300;
  opacity: 0.8;
}

.location-btn:hover, .time-btn:hover {
  opacity: 1;
}

@media all and (max-width: 600px) {
  .bottom-controls {
    padding: 8px;
  }
  .center-controls {
    padding: 2px 4px;
  }
}
</style>

// Stellarium Web - Copyright (c) 2018 - Noctua Software Ltd
//
// This program is licensed under the terms of the GNU AGPL v3, or
// alternatively under a commercial licence.
//
// The terms of the AGPL v3 license can be found in the main directory of this
// repository.

<template>
<v-dialog lazy max-width="600" v-model="$store.state.showAboutDialog">
  <v-card v-if="$store.state.showAboutDialog" class="secondary white--text">
    <v-card-title><div class="headline">About</div></v-card-title>
    <v-card-text>
      <p>Cosmic Zoom — explore the universe from your browser.</p>
      <p>Pan across the night sky. Tap any star to learn more. Built with love and real astronomical data.</p>
    </v-card-text>
    <v-card-actions>
      <v-spacer></v-spacer><v-btn class="blue--text darken-1" flat @click.native="$store.state.showAboutDialog = false">Close</v-btn>
    </v-card-actions>
  </v-card>
</v-dialog>
</template>

<script>
  export default {
    data: function () {
      return {
        email: ''
      }
    },
    methods: {
      addEmail: function () {
        if (process.browser) {
          this.$store.dispatch('addEmailToMailingList', this.email).then(() => { alert('Your email was added') })
        }
      }
    }
  }
</script>

<style>
a {
  color: #82b1ff;
}
</style>

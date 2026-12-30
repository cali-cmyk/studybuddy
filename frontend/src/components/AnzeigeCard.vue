<script setup>
import { computed } from 'vue'

const props = defineProps({ anzeige: Object, profil: Object })

const FORMATE = { ONLINE: 'Online', VOR_ORT: 'Vor Ort', BEIDES: 'Online oder Vor Ort' }
const istNachhilfe = computed(() => props.anzeige.preis !== null)
const datum = computed(() => props.anzeige.datum.split('-').reverse().join('.'))
</script>

<template>
  <li class="anzeige" :class="{ nachhilfe: istNachhilfe }">
    <!-- Story #16: Auf jeder Karte steht als Text, ob das Angebot kostenlos ist oder was es kostet -->
    <span class="art">{{ istNachhilfe ? `${anzeige.preis} €/h · Nachhilfe` : 'Kostenlos · Lernbuddy' }}</span>
    <h2 v-if="istNachhilfe">{{ anzeige.titel }}</h2>
    <dl>
      <dt>Profilname</dt><dd><span class="profilname">{{ profil.name }}</span></dd>
      <dt>Studium</dt><dd>{{ profil.studiengang }}, {{ profil.semester }}.&nbsp;Semester</dd>
      <dt>Fach</dt><dd>{{ anzeige.fach }}</dd>
      <dt>Lernformat</dt><dd>{{ FORMATE[anzeige.format] }}</dd>
      <dt>Lerndatum</dt><dd>{{ datum }}</dd>
      <dt>Uhrzeit</dt><dd>{{ anzeige.uhrzeit }}</dd>
      <dt>{{ istNachhilfe ? 'Bietet' : 'Sucht' }}</dt><dd>{{ anzeige.text }}</dd>
    </dl>
    <!-- Funktion folgt mit Story #32 -->
    <button type="button" disabled>Antworten</button>
  </li>
</template>

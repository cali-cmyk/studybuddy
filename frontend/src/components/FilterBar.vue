<script setup>
import { useSucheStore } from '../stores/suche'

const suche = useSucheStore()
</script>

<template>
  <!-- Story #8: Suche nach Fach und Thema · Story #3: kombinierbare Filter -->
  <form class="card suche" role="search" @submit.prevent>
    <label for="suchbegriff">Suche</label>
    <input id="suchbegriff" v-model="suche.suchbegriff" type="search" placeholder="Fach oder Thema, z. B. Statistik">
    <div class="filter">
      <div>
        <label for="fach">Fach/Modul</label>
        <select id="fach" v-model="suche.filter.fach">
          <option value="">Alle</option>
          <option v-for="f in suche.auswahl.faecher" :key="f" :value="f">{{ f }}</option>
        </select>
      </div>
      <div>
        <label for="format">Lernformat</label>
        <select id="format" v-model="suche.filter.format">
          <option value="">Alle</option>
          <option value="ONLINE">Online</option>
          <option value="VOR_ORT">Vor Ort</option>
        </select>
      </div>
      <div>
        <label for="studiengang">Studiengang</label>
        <select id="studiengang" v-model="suche.filter.studiengang">
          <option value="">Alle</option>
          <option v-for="s in suche.auswahl.studiengaenge" :key="s" :value="s">{{ s }}</option>
        </select>
      </div>
      <div>
        <label for="semester">Semester</label>
        <select id="semester" v-model="suche.filter.semester">
          <option value="">Alle</option>
          <option v-for="n in suche.auswahl.semester" :key="n" :value="n">{{ n }}. Semester</option>
        </select>
      </div>
    </div>
    <div class="aktionen">
      <button type="button" :disabled="!suche.filterAktiv" @click="suche.zuruecksetzen()">Zurücksetzen</button>
    </div>
  </form>
</template>

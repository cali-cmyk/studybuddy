<script setup>
import { computed, watch } from 'vue'
import AnzeigeCard from '../components/AnzeigeCard.vue'
import FilterBar from '../components/FilterBar.vue'
import { useSucheStore } from '../stores/suche'

const suche = useSucheStore()
suche.ladeAuswahl()
watch(() => [suche.suchbegriff, suche.filter], () => suche.suche(), { deep: true, immediate: true })

const trefferText = computed(() => {
  const n = suche.treffer.length
  if (n) return n === 1 ? '1 Treffer' : `${n} Treffer`
  const begriff = suche.suchbegriff.trim()
  return 'Keine Treffer' + (begriff ? ` für „${begriff}“` : '')
    + (suche.filterAktiv ? ' mit diesen Filtern. Setze die Filter zurück oder ändere sie.'
                         : '. Versuche es mit einem anderen Fach oder Thema.')
})
</script>

<template>
  <main class="breit">
    <h1>Lernbuddys und Nachhilfe</h1>
    <FilterBar />
    <p v-if="suche.fehler" class="fehler" role="alert">{{ suche.fehler }}</p>
    <template v-else-if="suche.treffer">
      <p role="status" :class="{ 'keine-treffer': !suche.treffer.length }">{{ trefferText }}</p>
      <ul class="anzeigen">
        <AnzeigeCard v-for="t in suche.treffer" :key="t.anzeige.id" :anzeige="t.anzeige" :profil="t.profil" />
      </ul>
    </template>
  </main>
</template>

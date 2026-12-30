<script setup>
import { ref } from 'vue'

defineProps({ id: String, placeholder: String })
const werte = defineModel({ type: Array, required: true })
const neu = ref('')

function hinzufuegen() {
  const wert = neu.value.trim()
  if (wert && !werte.value.includes(wert)) werte.value = [...werte.value, wert]
  neu.value = ''
}
</script>

<template>
  <div>
    <span v-for="w in werte" :key="w" class="chip">{{ w }}
      <button type="button" :aria-label="w + ' entfernen'" @click="werte = werte.filter(x => x !== w)">×</button>
    </span>
    <div class="row">
      <input :id="id" v-model="neu" type="text" :placeholder="placeholder"
             @keydown.enter.prevent="hinzufuegen" @blur="hinzufuegen">
      <button type="button" aria-label="Hinzufügen" @click="hinzufuegen">+</button>
    </div>
  </div>
</template>

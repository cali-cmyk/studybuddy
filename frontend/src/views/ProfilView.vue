<script setup>
import { computed, ref } from 'vue'
import TagInput from '../components/TagInput.vue'
import { useProfilStore } from '../stores/profil'

const store = useProfilStore()
const leer = () => ({
  foto: '', name: '', hochschule: '', studiengang: '', semester: '',
  study: true, teach: false, lernfaecher: [], nachhilfe: [], interessen: [], ziele: ''
})

const modus = ref('edit')
const form = ref(leer())
const fehler = ref([])
const meldung = ref('')

const nummer = computed(() => store.profil ? 'SB-' + String(store.profil.id).padStart(6, '0') : 'noch nicht vergeben')
const gruppen = computed(() => {
  const p = store.profil
  return [
    { titel: 'Lernfächer', werte: p.study ? p.lernfaecher : [] },
    { titel: 'Bietet Nachhilfe in', werte: p.teach ? p.nachhilfe : [] },
    { titel: 'Interessen', werte: p.interessen }
  ].filter(g => g.werte.length)
})

// Verwirft Eingaben und zeigt wieder den gespeicherten Stand
function zuruecksetzen() {
  form.value = store.profil ? { ...store.profil } : leer()
  modus.value = store.profil ? 'view' : 'edit'
  fehler.value = []
  meldung.value = ''
}

async function speichern() {
  try {
    await store.speichere(form.value)
    zuruecksetzen()
    meldung.value = 'Profil gespeichert.'
  } catch (e) {
    fehler.value = e.fehler
  }
}

function fotoWaehlen(e) {
  const datei = e.target.files[0]
  if (!datei) return
  const leser = new FileReader()
  leser.onload = () => { form.value.foto = leser.result }
  leser.readAsDataURL(datei)
}

zuruecksetzen()
if (!store.profil) store.lade().then(() => { if (store.profil) zuruecksetzen() }, e => { fehler.value = e.fehler })
</script>

<template>
  <main>
    <p>StudyBuddy Nr.: <u>{{ nummer }}</u></p>
    <div class="tabs">
      <button :class="{ aktiv: modus === 'edit' }" @click="modus = 'edit'">Bearbeiten</button>
      <button :class="{ aktiv: modus === 'view' }" :disabled="!store.profil" @click="modus = 'view'">Ansicht</button>
    </div>

    <h2>Hallo {{ form.name || 'du' }} :)</h2>
    <p v-if="meldung" class="erfolg" role="status">{{ meldung }}</p>

    <!-- Profil erstellen / bearbeiten (Stories #1 und #2) -->
    <form v-if="modus === 'edit'" class="card" @submit.prevent="speichern">
      <div class="center">
        <div class="foto">
          <img v-if="form.foto" :src="form.foto" alt="Profilfoto">
          <span v-else>Foto</span>
        </div>
        <label class="upload" style="display:inline-block">
          Foto wählen
          <input type="file" accept="image/*" hidden @change="fotoWaehlen">
        </label>
      </div>

      <label for="name">Vorname *</label>
      <input id="name" v-model.trim="form.name" type="text">

      <label for="hs">Hochschule *</label>
      <input id="hs" v-model.trim="form.hochschule" type="text">

      <label for="sg">Studiengang *</label>
      <input id="sg" v-model.trim="form.studiengang" type="text">

      <label for="sem">Semester *</label>
      <select id="sem" v-model="form.semester">
        <option value="">Bitte wählen</option>
        <option v-for="n in 12" :key="n" :value="n">{{ n }}. Semester</option>
      </select>

      <fieldset>
        <legend>Study/Teach *</legend>
        <label class="check"><input v-model="form.study" type="checkbox"> Study (gemeinsam lernen)</label>
        <label class="check"><input v-model="form.teach" type="checkbox"> Teach (Nachhilfe geben)</label>
      </fieldset>

      <template v-if="form.study">
        <label for="lernfaecher">Lernfächer *</label>
        <TagInput id="lernfaecher" v-model="form.lernfaecher" placeholder="z. B. Mathematik" />
      </template>

      <template v-if="form.teach">
        <label for="nachhilfe">Nachhilfe: Fächer und Themen *</label>
        <TagInput id="nachhilfe" v-model="form.nachhilfe" placeholder="z. B. Statistik: Regression" />
      </template>

      <label for="interessen">Interessen</label>
      <TagInput id="interessen" v-model="form.interessen" placeholder="z. B. Programmieren" />

      <label for="ziele">Lernziele</label>
      <textarea id="ziele" v-model.trim="form.ziele" rows="3"></textarea>

      <ul v-if="fehler.length" class="fehler" role="alert">
        <li v-for="f in fehler" :key="f">{{ f }}</li>
      </ul>

      <div class="aktionen">
        <button type="submit" class="aktiv">Speichern</button>
        <button type="button" @click="zuruecksetzen">Abbrechen</button>
      </div>
    </form>

    <!-- So sehen andere das Profil -->
    <section v-else class="card">
      <div class="foto">
        <img v-if="store.profil.foto" :src="store.profil.foto" alt="Profilfoto">
        <span v-else>Foto</span>
      </div>
      <h3 class="center">{{ store.profil.name }}</h3>
      <p class="center">{{ store.profil.studiengang }} · {{ store.profil.semester }}. Semester<br>{{ store.profil.hochschule }}</p>
      <div v-for="g in gruppen" :key="g.titel">
        <h4>{{ g.titel }}</h4>
        <span v-for="w in g.werte" :key="w" class="chip">{{ w }}</span>
      </div>
      <template v-if="store.profil.ziele">
        <h4>Lernziele</h4>
        <p>{{ store.profil.ziele }}</p>
      </template>
    </section>
  </main>
</template>

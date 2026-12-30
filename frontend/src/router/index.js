import { createRouter, createWebHistory } from 'vue-router'
import SucheView from '../views/SucheView.vue'
import ProfilView from '../views/ProfilView.vue'
import ImpressumView from '../views/ImpressumView.vue'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', component: SucheView, meta: { titel: 'Buddysuche' } },
    { path: '/profil', component: ProfilView, meta: { titel: 'Profil' } },
    { path: '/impressum', component: ImpressumView, meta: { titel: 'Impressum' } },
    { path: '/:rest(.*)*', redirect: '/' }
  ]
})

router.afterEach(ziel => { document.title = `StudyBuddy – ${ziel.meta.titel}` })

export default router

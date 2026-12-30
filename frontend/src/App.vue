<template>
  <header>
    StudyBuddy
    <nav aria-label="Hauptnavigation">
      <RouterLink to="/">LearnSpace</RouterLink>
      <RouterLink to="/profil">Profil</RouterLink>
    </nav>
  </header>
  <RouterView />
  <footer><RouterLink to="/impressum">Impressum</RouterLink></footer>
</template>

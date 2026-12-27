<script setup lang="ts">
import DefaultTheme from 'vitepress/theme'
import HomeHeroShowcase from './components/HomeHeroShowcase.vue'

const { Layout } = DefaultTheme
</script>

<template>
  <Layout>
    <template #home-hero-info-before>
      <div class="bpx-hero-kicker">
        <span class="bpx-kicker-dot" aria-hidden="true" />
        <span>Beta 公开测试</span>
        <span class="bpx-kicker-sep">·</span>
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
<<<<<<< HEAD
        <span>.bpx v1 扩展生态</span>
=======
        <span>BPX v2 扩展生态</span>
>>>>>>> e44cced2a4b72383e323601cb536ef4ac0b46927
=======
        <span>BPX v2 扩展生态</span>
>>>>>>> 02dd47ca506596917c981ea1e6c32e66607f4120
=======
        <span>BPX v2 扩展生态</span>
>>>>>>> db33bc904932676056ad98e0e1e1b28be17a5d35
=======
        <span>BPX v2 扩展生态</span>
>>>>>>> 55c583e2806c815fc9c4e72f2dceb0dbca7de20b
=======
        <span>BPX v2 扩展生态</span>
>>>>>>> 0343aa5041362953f77d499b42593b95996095f8
      </div>
    </template>

    <template #home-hero-image>
      <HomeHeroShowcase />
    </template>
  </Layout>
</template>

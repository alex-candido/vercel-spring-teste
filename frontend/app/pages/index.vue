<script setup lang="ts">
const origin = useRequestURL().origin
const nome = ref('Vercel')

const { data: ssr, error: ssrError } = await useFetch('/api/hello', {
  baseURL: origin,
  query: { nome: 'SSR' },
})

const cliente = ref<string>()
async function chamar() {
  const resposta = await $fetch<{ mensagem: string }>('/api/hello', { query: { nome: nome.value } })
  cliente.value = resposta.mensagem
}
</script>

<template>
  <main style="font-family: system-ui; max-width: 40rem; margin: 3rem auto">
    <h1>Nuxt + Spring Boot na Vercel</h1>
    <p>Resposta da API no servidor (SSR): <strong>{{ ssr?.mensagem ?? ssrError?.message }}</strong></p>
    <p>
      <input v-model="nome">
      <button @click="chamar">Chamar a API no navegador</button>
    </p>
    <p v-if="cliente">Resposta no navegador: <strong>{{ cliente }}</strong></p>
  </main>
</template>

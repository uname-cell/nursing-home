import { createApp } from 'vue'
import { createPinia } from 'pinia'
import piniaPluginPersistedstate from 'pinia-plugin-persistedstate'
import { Icon } from '@iconify/vue'
import 'element-plus/dist/index.css'
import './styles/global.css'

import App from './App.vue'
import router from './router'

const app = createApp(App)

// 全局注册Iconify图标组件
app.component('Icon', Icon)

const pinia = createPinia()
pinia.use(piniaPluginPersistedstate)

app.use(pinia)
app.use(router)

app.mount('#app')

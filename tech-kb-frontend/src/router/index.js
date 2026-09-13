import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: () => import('../views/Home.vue'),
    meta: {
      title: '首页 - 鱼皮AI超级智能体应用平台',
      description: '鱼皮AI超级智能体应用平台提供AI技术助手和AI超级智能体服务，满足您的各种AI对话需求'
    }
  },
  {
    path: '/knowledge',
    name: 'KnowledgeAssistant',
    component: () => import('../views/KnowledgeAssistant.vue'),
    meta: {
      title: 'AI技术助手 - 鱼皮AI超级智能体应用平台',
      description: 'AI技术助手是基于 Spring AI 的后端技术知识库助手，帮你解答 MySQL、Redis、Java 并发等技术问题'
    }
  },
  {
    path: '/super-agent',
    name: 'SuperAgent',
    component: () => import('../views/SuperAgent.vue'),
    meta: {
      title: 'AI超级智能体 - 鱼皮AI超级智能体应用平台',
      description: 'AI超级智能体是鱼皮AI超级智能体应用平台的全能助手，能解答各类专业问题，提供精准建议和解决方案'
    }
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

// 全局导航守卫，设置文档标题
router.beforeEach((to, from, next) => {
  // 设置页面标题
  if (to.meta.title) {
    document.title = to.meta.title
  }
  next()
})

export default router 
import { createRouter, createWebHistory } from 'vue-router'
import Home from '../pages/Home.vue'
import Login from '../pages/Login.vue'
import Signup from '../pages/Signup.vue'
import Booking from '../pages/Booking.vue'
import Schedule from '../pages/Schedule.vue'
import Feedback from '../pages/Feedback.vue'
import Shuttles from '../pages/Shuttles.vue'
import MyBookings from "../pages/MyBookings.vue";
import Notifications from "../pages/Notifications.vue";
import Profile from "../pages/Profile.vue";
import AdminDashboard from "../pages/AdminDashboard.vue";

const routes = [
    {
        path: '/',
        name: 'login',
        component: Login
    },
  {
    path: '/home',
    name: 'home',
    component: Home,
    meta: {requiresAuth : true}
  },
    {
        path: '/admin-dashboard',
        name: 'admin-dashboard',
        component: AdminDashboard,
        meta: {requiresAuth : true}
    },

  { 
    path: '/signup', 
    component: Signup 
  },

  { 
    path: '/booking', 
    component: Booking,
    meta: {requiresAuth : true}
  },

    {
        path: '/my-bookings',
        name: 'mybookings',
        component: MyBookings,
        meta: { requiresAuth: true }
    },

  { 
    path: '/schedule', 
    component: Schedule,
    meta: {requiresAuth : true}
  },

  { 
    path: '/feedback', 
    name: 'feedback',
    component: Feedback,
    meta: {requiresAuth : true}
  },

  { 
    path: '/shuttles', 
    name: 'shuttles',
    component: Shuttles,
    meta: {requiresAuth : true}
  },
    {
        path: '/notifications',
        name: 'notifications',
        component: Notifications,
        meta: {requiresAuth : true}
    },
    {
        path: '/profile',
        name: 'profile',
        component: Profile,
        meta: {requiresAuth : true}
    }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

router.beforeEach((to, from, next) => {
  const isAuthenticated = !!localStorage.getItem('user')

  if (to.meta.requiresAuth && !isAuthenticated) {
    next('/login')
  }
  else if (to.path === '/login' && isAuthenticated) {
    next('/')
  }
  else {
    next()
  }
})

export default router
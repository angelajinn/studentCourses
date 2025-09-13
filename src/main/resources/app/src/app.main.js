import {createApp, defineAsyncComponent} from "vue";
//const App = defineAsyncComponent(() => import("./Students.vue"));
import App from "./App.vue";
import router from "./router/app-router";
import store from "./store/store";

const Vue = createApp(App);
Vue.config.devtools = process.env.NODE_ENV === "development";
Vue.config.performance = process.env.NODE_ENV === "development";

Vue.use(router);
Vue.use(store);

Vue.mount('.app');
import Vue from 'vue'
import vueI18n from 'vue-i18n'

import enLocale from './en'
import zhLocale from './zh'
import store from "@/store";

Vue.use(vueI18n)

const messages={
    en:{
        ...enLocale
    },
    zh:{
        ...zhLocale
    }
}
const i18n= new vueI18n({
    locale:store.getters.getLang, //这里回来估计要改成全局的
    messages
})

export default i18n

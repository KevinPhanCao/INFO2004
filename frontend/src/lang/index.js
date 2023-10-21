import Vue from 'vue'
import vueI18n from 'vue-i18n'

import enLocale from './en'
import zhLocale from './zh'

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
    locale:'en', //这里回来估计要改成全局的
    messages
})

export default i18n

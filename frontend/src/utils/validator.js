/*验证邮箱格式是否正确*/
export function checkLength(limit, str) {
    return str.length >= limit;
}
export function isEmail(emailAddress) {
    const reg = /^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\.[a-zA-Z]{2,}$/
    return reg.test(emailAddress)
}

export function checkPass1(password) {

    /*检查是否包含数字 */
    const reg_number = /^(?=.*\d)[\s\S]{1,}$/
    /*检查是否包含大写字母*/
    const reg_uppercase = /^(?=.*[A-Z])[\s\S]{1,}$/
    /*检查是否包含小写字母*/
    const reg_lowercase = /^(?=.*[a-z])[\s\S]{1,}$/
    /*检查是否包含符号*/
    const reg_symbol = /^(?=.*[$@$!%*?&_-])[\s\S]{1,}/

    if (!reg_number.test(password)) {
        return 'miss_number'
    }
    if (!reg_uppercase.test(password)&&!reg_lowercase.test(password)) {
        return 'miss_alphabet'
    }
    if (!reg_uppercase.test(password)) {
        return 'miss_uppercase'
    }
    if (!reg_lowercase.test(password)) {
        return 'miss_lowercase'
    }
    if (!reg_symbol.test(password)) {
        return 'miss_symbol'
    }
    return 'pass'
}
export function checkPass2(password1, password2) {
    return password1 == password2
}

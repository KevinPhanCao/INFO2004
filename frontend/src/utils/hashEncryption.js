import bcrypt from "bcryptjs"

export function encrypt(password) {
    let salt = bcrypt.genSaltSync(10)
    password = bcrypt.hashSync(password, salt)

    return password
}
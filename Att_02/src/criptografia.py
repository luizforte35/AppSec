from cryptography.fernet import Fernet

chave = Fernet.generate_key()

cipher = Fernet(chave)

senha = "Teste@123"

senha_criptografada = cipher.encrypt(senha.encode("UTF-8"))

print(type(senha))
senha_bytes = senha.encode("UTF-8")
print(type(senha_bytes))

print(senha_bytes)
🏦 Sistema Bancário em Java

Simulação de movimentação de conta bancária via terminal, desenvolvida para praticar lógica de programação, precisão financeira e os pilares da Programação Orientada a Objetos (POO) em Java.

🚀 Funcionalidades

• Autenticação por senha: Bloqueio de acesso inicial validando a senha do usuário.
• Consulta de saldo: Verificação do valor disponível em conta.
• Depósito: Adição de valores ao saldo com validação contra valores negativos ou zerados.
• Saque: Retirada de valores com verificação de saldo disponível.
• Menu interativo: Navegação contínua via terminal até o encerramento da sessão.

🛠️ Tecnologias e Conceitos Utilizados

• Linguagem: Java
• Manipulação Financeira: BigDecimal (garantindo precisão exata em operações monetárias)
• Paradigma: Programação Orientada a Objetos (Classes, Objetos e Encapsulamento)
• Controle de Versão: Git e GitHub

📂 Estrutura do Projeto

• Main.java — Ponto de entrada do sistema, controle do menu e interação com o usuário via terminal (Scanner).
• Usuario.java — Gerenciamento e validação segura da senha de acesso.
• CaixaEletronica.java — Regras de negócio para operações de saque, depósito e consulta de saldo utilizando BigDecimal.
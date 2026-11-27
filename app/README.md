# Proffy Mobile

Aplicativo Android do **Proffy**, plataforma que conecta alunos a professores. Projeto desenvolvido na disciplina de Programação para Dispositivos Móveis (Sistemas de Informação, UEMG).

## Funcionalidades

- **Splash e Login:** tela de abertura e tela de login com acesso ao cadastro
- **Cadastro em duas etapas:** dados do usuário e conclusão do cadastro
- **Home:** tela inicial com cabeçalho do usuário, ilustração e cards de ação
- **Listagem de professores:** lista de professores e aba de favoritos, com navegação inferior customizada

## Tela Home

A Home é a tela inicial do app e tem três áreas:

- **Cabeçalho:** foto de perfil circular, nome do usuário, botão de logout e ilustração
- **Corpo:** saudação e dois cards de ação lado a lado
    - **Estudar:** abre a tela de listagem de professores
    - **Dar aulas:** ainda sem navegação, mostra apenas um Toast
- **Rodapé:** total de conexões já realizadas

Ao tocar em **Estudar**, a `HomeActivity` abre a `TeacherListActivity` com uma Intent explícita. O botão voltar do sistema retorna para a Home.

## Capturas de tela

[Adicione aqui o GIF ou as capturas: Home → Estudar → listagem]

## Tecnologias

- Kotlin
- Android Studio
- ViewBinding
- ConstraintLayout e LinearLayout
- Material Components (`MaterialCardView`)
- [CircleImageView](https://github.com/hdodenhof/CircleImageView)
- Fonte Poppins e Archivo

## Requisitos

- Android Studio atualizado
- minSdk 24 (Android 7.0)
- Emulador com API 30 ou superior, ou aparelho físico

## Como rodar

```bash
git clone https://github.com/[seu-usuario]/proffy-mobile-2026.git
```

1. Abra o projeto no Android Studio (File > Open)
2. Aguarde o Gradle Sync terminar sem erros
3. Selecione um emulador ou aparelho
4. Clique em **Run**

## Estrutura do projeto

```
app/src/main/
├── java/com/rafael/proffy/ui/
│   ├── home/                 # HomeActivity
│   ├── login/                # LoginActivity
│   ├── register/             # Cadastro (etapas 1 e 2)
│   ├── finallyComponent/     # Tela de conclusão
│   ├── teacherList/          # Listagem e favoritos
│   └── navigationBottomCustom/
└── res/
    ├── layout/               # Telas em XML
    ├── drawable/             # Imagens, ícones e shapes
    ├── font/                 # Poppins e Archivo
    └── values/               # colors, strings, styles e temas
```

## Paleta de cores

| Uso | Cor |
|---|---|
| Roxo principal (cabeçalho e card Estudar) | `#8257E5` |
| Verde (card Dar aulas) | `#04D361` |
| Fundo | `#FFFFFF` |

## Autoria

Projeto base: [Santosfael/proffy-mobile-2026](https://github.com/Santosfael/proffy-mobile-2026)

Tela Home e navegação: **[Ludmyla Dutra de Queiroz]**
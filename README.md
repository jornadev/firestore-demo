# kotlin-user-auth-app

Este é um projeto de exemplo de um aplicativo Android desenvolvido em Kotlin que demonstra um fluxo completo de cadastro de usuários. O aplicativo integra o Firebase para autenticação e persistência de dados na nuvem, e o Room para armazenamento local, seguindo uma abordagem local-first.

Funcionalidades
Cadastro de Usuário: Permite que novos usuários se cadastrem usando e-mail e senha.
Autenticação com Firebase: Utiliza o Firebase Authentication para gerenciar as contas de usuário de forma segura.
Banco de Dados na Nuvem: Salva as informações do perfil do usuário no Cloud Firestore, garantindo que os dados estejam disponíveis em múltiplos dispositivos.
Persistência Local: Usa o Room Persistence Library como um banco de dados local (cache), permitindo que o aplicativo funcione offline.
Visualização de Usuários: Exibe a lista de usuários cadastrados localmente em uma RecyclerView.

Arquitetura Limpa: A lógica de dados é gerenciada por uma camada de Repositório (UserRepository), que orquestra as operações entre as fontes de dados remota (Firebase) e local (Room).
Coroutines: Todas as operações de banco de dados e de rede são assíncronas, utilizando Coroutines do Kotlin para não travar a UI.

Tecnologias Utilizadas
Linguagem: Kotlin
Arquitetura: MVVM (Model-View-ViewModel) orientada por uma camada de Repositório.
Banco de Dados Local: Room
Serviços de Backend (BaaS): Firebase
Firebase Authentication: Para gerenciamento de contas de usuário.
Cloud Firestore: Como banco de dados NoSQL na nuvem.
Assincronia: Kotlin Coroutines
UI: RecyclerView para exibição de listas.


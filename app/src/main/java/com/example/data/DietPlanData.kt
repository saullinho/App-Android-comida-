package com.example.data

data class FoodOption(
    val name: String,
    val portion: String,
    val isMain: Boolean = false
)

data class MealSection(
    val id: String,
    val title: String,
    val time: String,
    val mainOptions: List<FoodOption>,
    val replacements: Map<String, List<FoodOption>>, // Map of main option name to its list of replacements
    val notes: String = "",
    val recipes: List<Recipe> = emptyList()
)

data class Recipe(
    val title: String,
    val ingredients: List<String>,
    val instructions: String
)

data class EatingOutGuideline(
    val place: String,
    val preferences: List<String>,
    val avoid: List<String>
)

object DietPlanData {

    val orientations = listOf(
        "Respeite os horários sugeridos para as suas refeições.",
        "Auto-observação: Esteja presente na hora das refeições, prestando total atenção no que está fazendo.",
        "Sente-se à mesa para realizar as suas refeições em um local calmo e tranquilo.",
        "Faça TODAS as refeições em um prato e evite repetir as porções.",
        "Descanse o talher no prato entre cada garfada, mastigando devagar.",
        "Faça pelo menos 150 minutos de atividade física semanal sob orientação profissional.",
        "Evite beliscos fora de hora para manter o metabolismo regulado.",
        "Teste novas receitas saudáveis para diversificar o paladar.",
        "Mantenha a hidratação constante entre as refeições (água é prioridade!).",
        "Máximo de 3 xícaras de café (sem açúcar) durante o dia e consuma apenas até as 15 horas.",
        "Evite ir à cozinha sem necessidade para prevenir impulsos alimentares.",
        "Não coma enquanto estiver vendo televisão, mexendo no celular ou concentrado em outra atividade.",
        "Comece a refeição sempre pela salada crua para aumentar a saciedade. Tempere com limão, ervas e pouco azeite/sal.",
        "Varie verduras, legumes e frutas (de preferência crus). Ao cozinhar, use pouca água e pedaços grandes para preservar vitaminas.",
        "Evite frituras. Dê preferência para assar, grelhar ou cozinhar. Use óleo vegetal em pouquíssima quantidade.",
        "Prefira carnes mais magras: retire a gordura visível e a pele das aves antes do preparo.",
        "Atenção extrema: evite manteiga, maionese, embutidos, molhos gordurosos, frituras e doces.",
        "Não exagere no sal de cozinha. Use temperos naturais: alecrim, manjericão, hortelã, gengibre, alho, cebola e salsa."
    )

    val teaTimeOptions = listOf(
        Recipe("Chá de Manjericão com Limão", listOf("200 ml de água quente", "1 colher de sobremesa de manjericão", "Casca de ½ limão"), "Fazer infusão das folhas e da casca do limão em água quente por 5 a 10 minutos. Coar e servir."),
        Recipe("Chá de Hibisco com Cravo", listOf("200 ml de água quente", "1 colher de sobremesa de hibisco", "2 cravos-da-índia"), "Fazer infusão das flores de hibisco e dos cravos por 5 minutos. Coar e tomar quente ou gelado."),
        Recipe("Chá de Camomila com Própolis", listOf("200 ml de água quente", "1 colher de sobremesa de flores de camomila", "20 gotas de própolis"), "Fazer a infusão da camomila por 10 minutos, coar e pingar as 20 gotas de própolis antes de beber."),
        Recipe("Chá de Hortelã ou Camomila Cítrico", listOf("200 ml de água quente", "1 colher de sobremesa de hortelã ou camomila", "Casca de ½ laranja", "1 pau de canela"), "Ferver a canela e a casca de laranja por 3 minutos. Adicionar a hortelã/camomila, desligar o fogo e abafar por 5 minutos.")
    )

    val additionalFruits = listOf(
        "Abacate - ¼ unidade", "Avocado - ½ unidade", "Abacaxi - 1 fatia", "Abiu - ½ unidade", "Açaí - 10 unidades",
        "Acerola - 9 unidades", "Ameixa preta fresca - 1 unidade pequena", "Ameixa seca - 2 unidades médias",
        "Ameixa vermelha fresca - 4 unidades", "Amora - 10 unidades", "Araçá - 1 unidade", "Araticum - ½ unidade",
        "Atemóia - ½ unidade média", "Bacuri - ½ unidade", "Banana - 1 unidade média", "Buriti - ½ unidade",
        "Cacau - ½ unidade pequena", "Cagaita - 1 unidade", "Cajá - 3 unidades", "Caju - 1 unidade média",
        "Camu Camu - 7 unidades", "Caqui - 1 unidade pequena", "Carambola - ½ unidade", "Cereja - 8 unidades",
        "Coco - 1 colher de sobremesa", "Cupuaçu - 1 unidade", "Figo - 1 unidade média", "Framboesa - 8 unidades",
        "Fruta do conde - ½ unidade média", "Fruta Pão - 1 fatia", "Goiaba - 1 unidade pequena", "Grapefruit - 1 unidade",
        "Graviola - ½ unidade", "Guabiroba - 6 unidades", "Guapeva - ½ unidade", "Ingá - 1 unidade",
        "Jabuticaba - 10 unidades", "Jaca - 4 unidades", "Jambo - 1 unidade", "Jambolão - 5 unidades",
        "Jaracatiá - 5 unidades", "Jatobá - ½ unidade", "Jenipapo - ½ unidade", "Kiwi - 1 unidade",
        "Laranja - 1 unidade pequena", "Lichia - 9 unidades médias", "Lobeira - ¼ unidade", "Maçã - 1 unidade pequena",
        "Mamão Formosa - 1 fatia fina", "Mamão papaia - ½ unidade", "Manga espada - 1 unidade pequena",
        "Manga Haden - 1 fatia média", "Mangaba - 5 unidades", "Maracujá - 1 unidade média", "Melancia - 1 fatia pequena",
        "Melão - 1 fatia grande", "Mirtilo - 30 unidades", "Morango - 8 unidades", "Murici - 6 unidades",
        "Nectarina - 1 unidade", "Pequi - ½ unidade", "Pêra - 1 unidade pequena", "Pêssego - 1 unidade grande",
        "Pitanga - 6 unidades", "Pitaya - ½ unidade", "Pitomba - 7 unidades", "Sapoti - ½ unidade",
        "Siriguela - 7 unidades", "Tamarindo - 6 unidades", "Tangerina - 1 unidade pequena", "Tucumã - ½ unidade",
        "Umbú - 3 unidades", "Uva - 6 unidades", "Uva passa - 1 colher de sopa", "Água de coco - 1 copo (300ml)",
        "Suco de frutas natural sem açúcar", "Polpa de fruta congelada - 50g", "Limonada sem açúcar - LIBERADA"
    )

    val additionalVegetables = listOf(
        "Abóbora", "Abobrinha", "Acelga", "Agrião", "Aipo", "Alcachofra", "Alecrim", "Alface", "Alfavaca",
        "Alho-Poró", "Almeirão", "Aspargos", "Beterraba", "Edamame", "Brócolis", "Brotos", "Cebola", "Cenoura",
        "Chicória", "Chuchu", "Coentro", "Cogumelos", "Couve de bruxelas", "Erva doce", "Berinjela", "Bertalha",
        "Couve Manteiga", "Couve-Flor", "Endivia", "Ervilha torta", "Escarola", "Espinafre", "Gengibre",
        "Hortelã", "Jiló cozido", "Manjericão", "Mostarda (folhas)", "Nabo", "Palmito", "Pepino", "Pimentão",
        "Quiabo", "Rabanete", "Radicho", "Repolho", "Rúcula", "Salsa", "Taioba", "Tomate", "Vagem"
    )

    val eatingOutGuidelines = listOf(
        EatingOutGuideline(
            place = "Hotéis e Cafés",
            preferences = listOf("Leite e iogurtes desnatados", "Sucos naturais", "Chás e café sem açúcar", "Pães integrais", "Frios magros", "Ovos mexidos/cozidos", "Frutas frescas"),
            avoid = listOf("Bacon", "Tortas recheadas", "Bolos doces", "Croissants e folhados")
        ),
        EatingOutGuideline(
            place = "Restaurantes Self-Service",
            preferences = listOf("Grelhados e assados magros", "Legumes cozidos no vapor", "Saladas cruas variadas", "Purês simples", "Fruta de sobremesa"),
            avoid = listOf("Couvert gorduroso", "Molhos pesados/cremosos", "Pratos na manteiga ou gratinados", "Sorvetes e mousses de sobremesa")
        ),
        EatingOutGuideline(
            place = "Churrascarias",
            preferences = listOf("Saladas cruas (começar por elas)", "Carnes magras (baby beef, lagarto, lombo)", "Frango e peixe assados sem pele"),
            avoid = listOf("Petiscos fritos", "Coração de galinha", "Linguiça e embutidos", "Cupim e picanha com gordura", "Bisteca gordurosa")
        ),
        EatingOutGuideline(
            place = "Happy Hour / Bares",
            preferences = listOf("Filé aperitivo acebolado", "Canapés simples", "Bruschettas com tomate fresco", "Queijos brancos magros"),
            avoid = listOf("Batata ou mandioca frita", "Pastéis e coxinhas", "Bolinhas de queijo", "Provolone à milanesa", "Iscas de peixe frito")
        ),
        EatingOutGuideline(
            place = "Pizzarias",
            preferences = listOf("Muçarela de búfala", "Margherita", "Rúcula com tomate seco", "Abobrinha grelhada", "Pizza de atum e palmito"),
            avoid = listOf("Pepperoni", "Calabresa", "Presunto parma", "Pizzas de quatro queijos", "Pizzas excessivamente recheadas")
        ),
        EatingOutGuideline(
            place = "Trabalho / Coffee Break",
            preferences = listOf("Lanches naturais com pão integral", "Frutas inteiras", "Barras de cereais sem açúcar", "Biscoitos integrais", "Sucos naturais"),
            avoid = listOf("Sanduíches com maionese/molhos", "Salgadinhos fritos ou assados folhados", "Batata frita", "Refrigerantes comuns ou zero")
        )
    )

    val meals = listOf(
        MealSection(
            id = "breakfast",
            title = "Café da Manhã",
            time = "07:00 - 08:30",
            mainOptions = listOf(
                FoodOption("Ovo de galinha frito/mexido", "2 Unidades médias (100g)", true),
                FoodOption("Pão de forma integral", "2 Fatias (50g)", true),
                FoodOption("Morango", "10 Unidades (200g)", true)
            ),
            replacements = mapOf(
                "Ovo de galinha frito/mexido" to listOf(
                    FoodOption("Ovo de galinha cozido", "2 Unidades grandes (110g)"),
                    FoodOption("Peito de frango desfiado", "2 Colheres de sopa cheias (50g)"),
                    FoodOption("Atum sólido", "4 Colheres de sopa cheias (60g)")
                ),
                "Pão de forma integral" to listOf(
                    FoodOption("Pão francês", "1 Unidade (50g)"),
                    FoodOption("Pão de forma tradicional", "2 Fatias (50g)"),
                    FoodOption("Pão tipo folha/rap", "2 Unidades médias (80g)")
                ),
                "Morango" to listOf(
                    FoodOption("Uva Rubi ou Itália", "15 Unidades (120g)"),
                    FoodOption("Maçã Fuji", "1 Unidade pequena (90g)"),
                    FoodOption("Banana", "1 Unidade média (65g)")
                )
            )
        ),
        MealSection(
            id = "morning_snack",
            title = "Lanche da Manhã",
            time = "10:00 - 10:30",
            mainOptions = listOf(
                FoodOption("Morango", "10 Unidades (200g)", true)
            ),
            replacements = mapOf(
                "Morango" to listOf(
                    FoodOption("Uva Rubi ou Itália", "15 Unidades (120g)"),
                    FoodOption("Maçã Fuji", "1 Unidade pequena (90g)"),
                    FoodOption("Banana", "1 Unidade média (65g)")
                )
            )
        ),
        MealSection(
            id = "lunch",
            title = "Almoço",
            time = "12:00 - 13:30",
            mainOptions = listOf(
                FoodOption("Alface, crespa/lisa/americana", "4 Folhas médias (40g)", true),
                FoodOption("Couve-flor cozida", "4 Ramos médios (240g)", true),
                FoodOption("Filé de frango grelhado", "4 Bifes pequenos (100g)", true),
                FoodOption("Arroz branco cozido", "3 Colheres de sopa cheias (100g)", true),
                FoodOption("Feijão preto", "2 Conchas pequenas cheias (130g)", true)
            ),
            replacements = mapOf(
                "Alface, crespa/lisa/americana" to listOf(
                    FoodOption("Acelga", "2 Folhas grandes (40g)"),
                    FoodOption("Espinafre", "2 Colheres de sopa cheias (50g)"),
                    FoodOption("Chicória", "5 Folhas médias (60g)")
                ),
                "Couve-flor cozida" to listOf(
                    FoodOption("Cenoura cozida", "6 Colheres de sopa cheias (150g)"),
                    FoodOption("Tomate salada", "6 Fatias grandes (180g)"),
                    FoodOption("Brócolis cozido", "4 Ramos médios (240g)")
                ),
                "Filé de frango grelhado" to listOf(
                    FoodOption("Alcatra, sem gordura, grelhada", "1 Bife médio (100g)"),
                    FoodOption("Patinho, sem gordura, moído", "3 Colheres de sopa cheias (100g)"),
                    FoodOption("Sobrecoxa de frango sem pele assada", "2 Unidades pequenas (100g)")
                ),
                "Arroz branco cozido" to listOf(
                    FoodOption("Batata inglesa cozida", "6 Colheres de sopa cheias (160g)"),
                    FoodOption("Batata doce, cozida", "4 Fatias pequenas (160g)"),
                    FoodOption("Macarrão cozido", "3 Colheres de arroz rasas (75g)")
                ),
                "Feijão preto" to listOf(
                    FoodOption("Feijão carioca cozido", "3 Conchas pequenas cheias (130g)"),
                    FoodOption("Grão de Bico, cozido", "3 Colheres de arroz cheias (70g)"),
                    FoodOption("Ervilha enlatada", "3 Colheres de arroz cheias (60g)")
                )
            ),
            notes = "Não ingerir líquidos durante a refeição e até 30 minutos após."
        ),
        MealSection(
            id = "afternoon_snack",
            title = "Lanche da Tarde",
            time = "15:30 - 16:30",
            mainOptions = listOf(
                FoodOption("Morango", "10 Unidades (200g)", true),
                FoodOption("Aveia em flocos", "3 Colheres de sopa rasas (21g)", true),
                FoodOption("Iogurte grego desnatado", "1 Unidade (100g)", true)
            ),
            replacements = mapOf(
                "Morango" to listOf(
                    FoodOption("Banana", "1 Unidade média (65g)"),
                    FoodOption("Mamão", "1 Fatia média (170g)"),
                    FoodOption("Uva Rubi ou Itália", "15 Unidades (120g)")
                ),
                "Aveia em flocos" to listOf(
                    FoodOption("Farinha de linhaça", "2 Colheres de sopa cheias (30g)"),
                    FoodOption("Farelo de aveia", "3 Colheres de sopa rasas (30g)")
                ),
                "Iogurte grego desnatado" to listOf(
                    FoodOption("Iogurte natural desnatado", "1 Unidade (170ml)"),
                    FoodOption("Leite de vaca desnatado em pó", "2 Colheres de sopa cheias (20g)"),
                    FoodOption("Leite de vaca desnatado UHT", "1 Copo americano duplo (240ml)")
                )
            ),
            recipes = listOf(
                Recipe("Panqueca De Banana", listOf("1 ovo", "1 banana amassada", "1 colher de sopa de aveia em flocos", "Canela em pó a gosto"), "Misture todos os ingredientes até obter uma massa homogênea. Leve a uma frigideira antiaderente levemente untada. Doure bem de ambos os lados."),
                Recipe("Crepioca Funcional", listOf("1 ovo", "1 colher de sopa de goma de tapioca", "1 colher de sopa de queijo parmesão ralado", "Cúrcuma", "Pimenta-do-reino e sal a gosto"), "Bata o ovo e a tapioca vigorosamente com um garfo. Adicione o queijo e os temperos. Despeje em frigideira quente untada e doure dos dois lados."),
                Recipe("Pãozinho de Frigideira", listOf("1 ovo", "2 colheres de sopa de farinha de aveia", "1 colher de chá de azeite", "1 colher de chá de fermento em pó", "Sal e cúrcuma a gosto"), "Misture tudo até homogenizar. Cozinhe na frigideira untada sob fogo baixo (tampar ajuda a crescer). Se desejar, finalize na torradeira."),
                Recipe("Panqueca Fit de Baunilha", listOf("1 ovo", "1 e ½ colher de sopa de farelo de aveia", "1 colher de sopa de iogurte natural desnatado", "Essência de baunilha a gosto"), "Bata todos os ingredientes no mixer ou garfo. Despeje a massa na frigideira untada, doure ambos os lados e sirva quente."),
                Recipe("Aveioca", listOf("1 ovo", "1 colher de sopa de aveia em flocos", "1 colher de sopa de água morna", "Sal, pimenta-do-reino e ervas secas a gosto"), "Hidrate a aveia na água morna por 1 minuto. Bata o ovo com os temperos, adicione a aveia e doure na frigideira untada."),
                Recipe("Vitamina Proteica", listOf("200 ml de leite desnatado (ou vegetal)", "1 porção de fruta (ex: banana ou morango)", "1 colher de sobremesa de cacau em pó", "Canela em pó", "1 colher de aveia (ou chia/linhaça/amaranto)"), "Bata todos os ingredientes no liquidificador até ficar homogêneo. Beba imediatamente."),
                Recipe("Bolinho de Caneca de Banana", listOf("1 ovo", "1 banana média", "1 colher de sopa rasa de farinha de aveia", "1 colher de sopa rasa de farinha de amêndoas", "½ colher de café de fermento em pó", "4 colheres de sopa de leite desnatado", "Canela a gosto"), "Amasse a banana, misture o ovo, as farinhas, o leite e a canela. Adicione o fermento por último. Leve ao micro-ondas por 2,5 minutos."),
                Recipe("Bolo de Chocolate de Microondas", listOf("1 ovo", "2 colheres de sopa de farelo de aveia", "1 colher de sobremesa de cacau em pó", "1 colher de sopa de açúcar de coco ou xilitol", "2 colheres de sopa de leite", "1 colher de chá de óleo de coco", "1 colher de café de fermento em pó", "20g de chocolate meio amargo picado"), "Misture bem os ingredientes líquidos e secos em uma caneca, exceto o fermento e o chocolate. Adicione o fermento, misture e por último salpique o chocolate picado. Micro-ondas por 1 minuto e meio.")
            )
        ),
        MealSection(
            id = "dinner",
            title = "Jantar",
            time = "19:00 - 20:30",
            mainOptions = listOf(
                FoodOption("Igual ao Almoço (Opção Tradicional)", "Com arroz ajustado para 4 Colheres de sopa cheias (100g) e batatas para 170g", true)
            ),
            replacements = mapOf(
                "Igual ao Almoço (Opção Tradicional)" to listOf(
                    FoodOption("Atum sólido + Pão integral + Creme ricota (Opção Sanduíche)", "Substitutos completos abaixo")
                )
            ),
            recipes = listOf(
                Recipe("Opção 2 - Sanduíche Prático de Atum", listOf(
                    "Atum sólido - 1 Unidade média (90g)",
                    "Pão de forma integral - 2 Fatias (50g)",
                    "Creme de ricota light - 1.5 Colheres de sopa (30g)"
                ), "Substitutos de Proteína: Acém moído (110g) ou Patinho moído (100g) ou Frango desfiado (100g).\nSubstitutos de Pão: Rap 10 (2 un), Tapioca (2 colheres), Cuscuz cozido (90g).\nSubstitutos de Queijo: Muçarela (15g), Requeijão light (30g), Queijo prato (15g)."),
                Recipe("Pizza Caseira Integral", listOf("1 pão árabe integral (ou Rap10)", "Molho de tomate orgânico", "2 fatias de queijo muçarela", "Orégano e manjericão fresco a gosto"), "Monte a pizza espalhando o molho de tomate, o queijo e os temperos sobre o pão árabe. Leve ao forno médio pré-aquecido até o queijo derreter completamente."),
                Recipe("Pãozinho Recheado", listOf("2 ovos", "2 colheres de sopa de farinha de aveia", "Sal e 1 colher de chá de fermento em pó", "Recheio: 2 colheres de sopa de queijo cottage ou pasta de ricota"), "Faça o pãozinho de aveia na frigideira. Abra-o ao meio e recheie com queijo cottage, ricota temperada, requeijão ou muçarela light. Aqueça novamente para derreter.")
            )
        )
    )
}

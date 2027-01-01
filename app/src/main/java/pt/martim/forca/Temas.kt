package pt.martim.forca

/** Um tema e as suas palavras. Cada palavra tem entre 3 e 10 letras, sem espaços nem hífenes. */
class Tema(val nome: String, lista: String) {
    val palavras: List<String> = lista.trim().split(Regex("\\s+"))
}

val TEMAS = listOf(
    Tema("Animais", """cão gato cavalo ovelha galinha coelho raposa lobo urso leão tigre elefante girafa
        macaco golfinho baleia tartaruga sapo cobra águia coruja pato burro cabra"""),
    Tema("Frutas", """maçã pera laranja banana morango cereja ameixa pêssego figo uva melão melancia
        limão tangerina ananás manga kiwi romã framboesa amora alperce dióspiro nêspera"""),
    Tema("Cores", """azul verde amarelo vermelho preto branco cinzento castanho laranja roxo lilás
        dourado prateado bege violeta turquesa salmão creme"""),
    Tema("Profissões", """médico enfermeiro professor padeiro pescador pastor bombeiro polícia cozinheiro
        pintor músico jardineiro advogado piloto mecânico pedreiro dentista agricultor barbeiro carteiro"""),
    Tema("Países", """Portugal Espanha França Itália Alemanha Noruega Suécia Grécia Brasil Angola
        Moçambique Japão China Índia Canadá México Marrocos Egito Polónia Irlanda Islândia"""),
    Tema("Cidades de Portugal", """Lisboa Porto Faro Olhão Tavira Loulé Portimão Lagos Silves Beja Évora
        Setúbal Santarém Leiria Coimbra Aveiro Viseu Guarda Braga Bragança Guimarães"""),
    Tema("Instrumentos", """saxofone trompete clarinete flauta tuba trombone bombo caixa pratos piano
        violino viola guitarra harpa órgão acordeão oboé fagote tambor"""),
    Tema("Na cozinha", """tacho panela frigideira colher garfo faca prato copo tigela forno fogão
        ralador avental chaleira travessa concha caneca"""),
    Tema("Mar e praia", """areia onda barco vela farol concha peixe sardinha polvo lula camarão
        maré gaivota rede âncora toalha duna ilha búzio amêijoa percebes ostra"""),
    Tema("Corpo humano", """cabeça braço perna joelho ombro cotovelo dedo mão orelha nariz boca olho
        pescoço barriga costas tornozelo pulso testa queixo língua"""),
    Tema("Desporto", """futebol ténis natação ciclismo andebol basquete voleibol surf remo vela judo
        atletismo ginástica golfe esgrima râguebi hóquei canoagem""")
)

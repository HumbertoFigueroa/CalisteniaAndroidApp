package com.example.calistenia

// Modelo de datos
data class Ejercicio(
    val id: Int,
    val nombre: String,
    val bloque: String,
    val dificultad: Int,        // 1 = muy fácil, 5 = muy difícil
    val musculos: String,
    val descripcion: String,
    val progresionDe: String,   // ejercicios previos más fáciles
    val progresionPara: String  // ejercicios siguientes más difíciles
)

// Todos los ejercicios del libro
object BibliotecaEjercicios {

    val todos: List<Ejercicio> = listOf(

        // ─────────────────────────────────────────
        // FLEXIONES
        // ─────────────────────────────────────────
        Ejercicio(1, "Flexiones inclinadas", "Flexiones", 1,
            "Pectoral y tríceps",
            "Pies en el suelo, manos en una barra o superficie elevada. Cuanta mayor elevación, más fáciles. Ideal para principiantes.",
            "Ajustar la altura",
            "Flexiones"),

        Ejercicio(2, "Flexiones con rodillas apoyadas", "Flexiones", 1,
            "Pectoral y tríceps",
            "Manos en el suelo y rodillas apoyadas. Mantén la espalda recta y haz rango completo de movimiento.",
            "Flexiones inclinadas",
            "Flexiones"),

        Ejercicio(3, "Estático de flexiones", "Flexiones", 2,
            "Pectoral, tríceps y abdominales",
            "Posición de flexiones con brazos estirados, aguantar el máximo tiempo posible sin doblar la espalda.",
            "Flexiones inclinadas, flexiones con rodillas apoyadas",
            "Flexiones"),

        Ejercicio(4, "Flexiones", "Flexiones", 2,
            "Pectoral y tríceps",
            "Manos en el suelo, puntas de los pies en el suelo, tronco y piernas rectos. Ejercicio básico de calistenia.",
            "Flexiones inclinadas, flexiones con rodillas apoyadas",
            "Flexiones con palmada, flexiones Superman"),

        Ejercicio(5, "Flexiones diamante", "Flexiones", 2,
            "Pectoral y tríceps",
            "Como una flexión normal pero con las manos unidas formando un diamante. Aumenta el trabajo de tríceps.",
            "Flexiones",
            "Flexiones a codos, flexiones esfinge"),

        Ejercicio(6, "Flexiones espartanas", "Flexiones", 2,
            "Pectoral y tríceps",
            "Los brazos están colocados de manera asimétrica. Variar el brazo que va delante en cada serie.",
            "Flexiones",
            "Flexiones espartanas explosivas"),

        Ejercicio(7, "Flexiones esfinge", "Flexiones", 2,
            "Tríceps",
            "Las manos se colocan en posición adelantada con los codos apoyados en el suelo. Aislamiento de tríceps.",
            "Flexiones, flexiones diamante",
            "Flexiones a codos, extensiones de tríceps en barra baja"),

        Ejercicio(8, "Flexiones agarre amplio", "Flexiones", 3,
            "Pectoral y tríceps",
            "Las manos se colocan al doble del ancho de los hombros como mínimo.",
            "Flexiones",
            "Flexiones arquero"),

        Ejercicio(9, "Flexiones a puños", "Flexiones", 3,
            "Pectoral y tríceps",
            "Flexiones normales apoyando los puños. Aumenta el rango de movimiento y reduce carga en muñecas.",
            "Flexiones",
            "Freestyle de flexiones"),

        Ejercicio(10, "Flexiones T", "Flexiones", 3,
            "Pectoral, tríceps y hombros",
            "Flexión normal pero al llegar arriba se levanta un brazo lateralmente. Introducción al trabajo de hombros.",
            "Flexiones, flexiones espartanas",
            "Flexiones declinadas, pike push ups"),

        Ejercicio(11, "Flexiones declinadas", "Flexiones", 3,
            "Pectoral, tríceps y hombros",
            "Manos en el suelo, pies elevados. A mayor elevación de pies, mayor trabajo de hombros.",
            "Flexiones, flexiones T",
            "Pike push ups, hindu push ups"),

        Ejercicio(12, "Pike push ups", "Flexiones", 3,
            "Pectoral, tríceps y hombros",
            "Se acercan manos y pies levantando la cadera. Ejercicio preparatorio para el trabajo en pino.",
            "Flexiones, flexiones declinadas",
            "Hindu push ups, flexiones a pino asistidas"),

        Ejercicio(13, "Hindu push ups", "Flexiones", 3,
            "Pectoral, tríceps y hombros",
            "En posición de pike push ups, descender la cadera introduciendo la cabeza entre los brazos. Técnica compleja.",
            "Flexiones declinadas, pike push ups",
            "Pseudo push ups, flexiones a pino asistidas"),

        Ejercicio(14, "Pseudo push ups", "Flexiones", 3,
            "Pectoral, tríceps y hombros",
            "Las manos se colocan a la altura del ombligo. Ejercicio introductorio al trabajo de planchas.",
            "Flexiones declinadas, hindu push ups",
            "Planche lean, rana, tucked planche"),

        Ejercicio(15, "Flexiones esfinge en X", "Flexiones", 3,
            "Pectoral y tríceps",
            "La misma mecánica que las flexiones esfinge pero con las manos cruzadas. Trabajo centrado en tríceps.",
            "Flexiones esfinge",
            "Extensiones de tríceps en barra baja"),

        Ejercicio(16, "Flexiones Spiderman", "Flexiones", 3,
            "Pectoral, tríceps y abdominales",
            "Cada vez que flexionas los brazos, también flexionas una pierna. Añade trabajo de abdominales.",
            "Flexiones espartanas",
            "Flexiones arquero"),

        Ejercicio(17, "Flexiones a codos", "Flexiones", 4,
            "Pectoral y tríceps",
            "Cada repetición bajas los codos para que toquen el suelo y vuelves a subir. Primer ejercicio dinámico.",
            "Flexiones, flexiones esfinge",
            "Freestyle de flexiones"),

        Ejercicio(18, "Flexiones arqueras", "Flexiones", 4,
            "Pectoral y tríceps",
            "Flexionas un brazo y el otro queda completamente estirado. Debes girar las manos acorde al movimiento.",
            "Flexiones agarre amplio",
            "Flexiones con un brazo"),

        Ejercicio(19, "Flexiones explosivas", "Flexiones", 4,
            "Pectoral y tríceps",
            "Al estirar los brazos, las manos se despegan del suelo. Aumenta la velocidad de ejecución.",
            "Flexiones",
            "Flexiones con palmada"),

        Ejercicio(20, "Flexiones con palmada", "Flexiones", 4,
            "Pectoral y tríceps",
            "Dar una palmada en cada repetición. Primero domina las flexiones explosivas.",
            "Flexiones, flexiones explosivas",
            "Flexiones con palmada en el muslo"),

        Ejercicio(21, "Flexiones espartanas explosivas con cambio", "Flexiones", 4,
            "Pectoral y tríceps",
            "En cada repetición levantas las manos y cambias el brazo que está delante.",
            "Flexiones espartanas, flexiones explosivas",
            "Flexiones con palmada en el muslo"),

        Ejercicio(22, "Flexiones con palmada entre las piernas", "Flexiones", 4,
            "Pectoral, tríceps y piernas",
            "En cada repetición adelantas una pierna y das una palmada por debajo de dicha pierna.",
            "Flexiones con palmada, mountain climbers",
            "Flexiones con palmada delante-atrás-delante"),

        Ejercicio(23, "Flexiones con un brazo", "Flexiones", 4,
            "Pectoral y tríceps",
            "Abre las piernas para equilibrar el peso. El brazo libre va en la parte trasera del muslo.",
            "Flexiones, flexiones arquero",
            "Flexiones a un brazo con palmada en el pecho"),

        Ejercicio(24, "Flexiones con palmada en el muslo", "Flexiones", 5,
            "Pectoral y tríceps",
            "En cada repetición tocas tus cuádriceps con las palmas. Uno de los más potentes para pectoral.",
            "Flexiones explosivas, flexiones con palmada",
            "Flexiones con palmada atrás, flexiones Superman con palmada atrás"),

        Ejercicio(25, "Flexiones Superman", "Flexiones", 5,
            "Pectoral y tríceps",
            "En cada repetición levantas manos y pies del suelo. Ayúdate del balanceo de la cadera.",
            "Flexiones con palmada, flexiones con palmada en el muslo",
            "Flexiones Superman con palmada atrás"),

        Ejercicio(26, "Flexiones 360º", "Flexiones", 5,
            "Pectoral y tríceps",
            "Al subir cruzas una pierna por detrás y la apoyas en el suelo, girando 360º y cayendo en posición de flexión.",
            "Flexiones T, flexiones con palmada",
            "Freestyle de flexiones"),

        Ejercicio(27, "Flexiones con palmada delante-atrás-delante", "Flexiones", 5,
            "Pectoral y tríceps",
            "Al subir das una palmada delante, otra atrás y otra delante mientras estás en el aire.",
            "Flexiones con palmada, flexiones con palmada entre las piernas",
            "Freestyle de flexiones"),

        Ejercicio(28, "Flexiones con palmada atrás", "Flexiones", 5,
            "Pectoral y tríceps",
            "Al subir das una palmada a tu espalda. Haz estiramientos de pectoral antes.",
            "Flexiones con palmada, flexiones con palmada en el muslo",
            "Flexiones Superman con palmada atrás"),

        Ejercicio(29, "Flexiones Superman con palmada atrás", "Flexiones", 5,
            "Pectoral y tríceps",
            "Igual que flexiones Superman pero dando palmada por detrás. Ayúdate del balanceo de la cadera.",
            "Flexiones Superman, flexiones con palmada a la espalda",
            "Freestyle de flexiones"),

        Ejercicio(30, "Flexiones aztecas", "Flexiones", 5,
            "Pectoral y tríceps",
            "Como una flexión Superman pero tocando los pies con las manos en el aire. Requiere explosividad y flexibilidad.",
            "Flexiones Superman",
            "Freestyle de flexiones"),

        Ejercicio(31, "Flexiones a un brazo con palmada en el pecho", "Flexiones", 5,
            "Pectoral y tríceps",
            "Subes de forma explosiva y tocas el pectoral con la mano. La rotación del tronco facilita el movimiento.",
            "Flexiones a un brazo, flexiones con palmada en el muslo",
            "Freestyle de flexiones"),

        Ejercicio(32, "Freestyle de flexiones", "Flexiones", 5,
            "Variable",
            "Combina diferentes ejercicios de flexiones para hacer una coreografía. Busca la mayor fluidez posible.",
            "Todos los ejercicios de flexiones dinámicos",
            "Exhibiciones, demostraciones"),

        // ─────────────────────────────────────────
        // FONDOS
        // ─────────────────────────────────────────
        Ejercicio(33, "Fondos en banco", "Fondos", 1,
            "Pectoral y tríceps",
            "En un banco o barra baja, de espaldas con las manos en el borde. Para quienes no pueden hacer fondos normales.",
            "Posiciones estáticas, repeticiones cortas",
            "Estático en fondos, fondos cortos, fondos, korean dips"),

        Ejercicio(34, "Estático en fondos", "Fondos", 1,
            "Pectoral y tríceps",
            "Colocarte con los brazos estirados en paralelas y aguantar. Para ganar fuerza base.",
            "Fondos en banco",
            "Fondos cortos, fondos, knee raises en fondos"),

        Ejercicio(35, "Fondos cortos", "Fondos", 1,
            "Pectoral y tríceps",
            "Fondos con rango de movimiento corto. Para personas que aún no tienen fuerza para fondos normales.",
            "Fondos en banco, estático en fondos",
            "Fondos"),

        Ejercicio(36, "Fondos negativos con salto", "Fondos", 1,
            "Pectoral y tríceps",
            "Saltar a posición de fondos y bajar lentamente hasta que los pies toquen el suelo.",
            "Fondos en banco, estático en fondos, fondos cortos",
            "Fondos"),

        Ejercicio(37, "Fondos", "Fondos", 2,
            "Pectoral y tríceps",
            "En barras paralelas sostenerse con brazos y bajar hasta que el codo alcance 90º. Ejercicio básico.",
            "Fondos en banco, estáticos, fondos cortos, fondos negativos",
            "Fondos explosivos, fondos con palmada, fondos a codos, korean dips"),

        Ejercicio(38, "Fondos en banco con un brazo", "Fondos", 2,
            "Pectoral y tríceps",
            "Igual que fondos en banco pero usando solo un brazo. Abre las piernas para equilibrar.",
            "Fondos en banco, fondos",
            "Estático de fondos a un brazo, fondos a un brazo, korean dips"),

        Ejercicio(39, "Fondos espartanos", "Fondos", 2,
            "Pectoral y tríceps",
            "Fondos normales pero con un brazo más adelantado que el otro. Variar el brazo en cada serie.",
            "Fondos en banco, fondos",
            "Fondos espartanos explosivos con cambio"),

        Ejercicio(40, "Encogimientos de trapecio", "Fondos", 2,
            "Trapecio",
            "En posición estática de fondos, contraer y relajar el trapecio. Brazos siempre estirados.",
            "Estático en fondos",
            "Encogimientos de trapecio en pino asistido"),

        Ejercicio(41, "Fondos en barra", "Fondos", 3,
            "Pectoral y tríceps",
            "Realizar fondos colocando las dos manos en la misma barra. Bajar hasta que el pecho roce la barra.",
            "Fondos",
            "Muscle up, fondos a un brazo"),

        Ejercicio(42, "Fondos explosivos", "Fondos", 3,
            "Pectoral y tríceps",
            "Fondos donde al subir las manos se despegan de las barras. Reduce el movimiento de rodillas.",
            "Fondos",
            "Fondos con palmada, fondos 180, fondos 270"),

        Ejercicio(43, "Fondos a codos", "Fondos", 3,
            "Pectoral, tríceps y hombros",
            "Realizar un fondo y al bajar, dejarse caer hacia atrás con los codos apoyados en las barras.",
            "Fondos, flexiones a codos",
            "Tiger bend, freestyle"),

        Ejercicio(44, "Fondos inclinados", "Fondos", 3,
            "Pectoral, tríceps y hombros",
            "Fondos con la cabeza adelantada, el cuerpo queda inclinado. Añade bastante trabajo de hombros.",
            "Fondos",
            "Fondos con balanceo, balanceos a straddle"),

        Ejercicio(45, "Estático de fondos a un brazo", "Fondos", 3,
            "Pectoral y tríceps",
            "En posición de fondos en barra, soltar un brazo y aguantar. Levantar la otra mano para equilibrar.",
            "Fondos en banco a un brazo, fondos, fondos en barra",
            "Fondos a un brazo"),

        Ejercicio(46, "Korean dips", "Fondos", 3,
            "Pectoral, hombros y tríceps",
            "De espaldas a la barra con agarre prono, hacer fondos. Aprovecha el balanceo para subir.",
            "Fondos, fondos en barra",
            "Back lever, hefesto"),

        Ejercicio(47, "Fondos con balanceo", "Fondos", 4,
            "Pectoral, tríceps y hombros",
            "Balancearse hasta quedar casi paralelo al suelo, al volver hacer un fondo y balancearse hacia atrás.",
            "Fondos, fondos inclinados",
            "Balanceos a straddle"),

        Ejercicio(48, "Fondos espartanos explosivos con cambio", "Fondos", 4,
            "Pectoral y tríceps",
            "Igual que fondos espartanos pero añadiendo explosividad y cambiando el brazo adelantado en cada rep.",
            "Fondos espartanos, fondos explosivos",
            "Fondos con palmada, fondos 180, fondos 270"),

        Ejercicio(49, "Fondos con salto en soportes", "Fondos", 4,
            "Pectoral y tríceps",
            "Desde los soportes, al hacer una rep caes a las barras paralelas y vuelves a subir a los soportes.",
            "Fondos explosivos",
            "Fondos con palmada, freestyle en fondos"),

        Ejercicio(50, "Fondos a tucked planche", "Fondos", 4,
            "Pectoral, tríceps y hombros",
            "Al subir el fondo levanta la cadera y lleva las rodillas al pecho hasta que los pies lleguen a la altura de las barras.",
            "Fondos, rana, planche lean, tucked planche",
            "Pino en fondos, plancha straddle"),

        Ejercicio(51, "Balanceos a straddle", "Fondos", 5,
            "Pectoral, tríceps y hombros",
            "Como fondos con balanceo pero al llegar paralelo al suelo abres las piernas y bloqueas los codos.",
            "Fondos con balanceo, fondos a tucked planche",
            "Plancha straddle"),

        Ejercicio(52, "Fondos a un brazo", "Fondos", 5,
            "Pectoral y tríceps",
            "En posición de fondos en barra, hacer fondos con solo un brazo. El rango mejora con el tiempo.",
            "Estático de fondos a un brazo, fondos en barra",
            "Muscle up a un brazo"),

        Ejercicio(53, "Fondos con palmada", "Fondos", 5,
            "Pectoral y tríceps",
            "Fondos explosivos dando una palmada en el aire. Ayúdate levantando las rodillas al saltar.",
            "Fondos explosivos, fondos espartanos explosivos, fondos con salto en soportes",
            "Fondos 180, fondos 270, freestyle en fondos"),

        Ejercicio(54, "Fondos 180º", "Fondos", 5,
            "Pectoral y tríceps",
            "Realizar un fondo y girar en el aire hasta quedar mirando al lado contrario.",
            "Fondos explosivos, con palmada, con salto en soportes",
            "Fondos 270, freestyle en fondos"),

        Ejercicio(55, "Fondos 270º", "Fondos", 5,
            "Pectoral y tríceps",
            "Realizar un fondo y girar en el aire un poco más de media vuelta, cayendo colgado en una barra.",
            "Fondos con palmada, fondos con salto en soportes, fondos 180",
            "Freestyle en fondos"),

        Ejercicio(56, "Freestyle en fondos", "Fondos", 5,
            "Variable",
            "Combinación de diferentes trucos y ejercicios en fondos buscando fluidez y dificultad. También conocido como P Bar Flow.",
            "Todos los ejercicios de fondos dinámicos",
            "Vídeos y exhibiciones"),

        // ─────────────────────────────────────────
        // DOMINADAS
        // ─────────────────────────────────────────
        Ejercicio(57, "Australian chin ups", "Dominadas", 1,
            "Espalda y bíceps",
            "En barra baja, hacer remo con agarre supino. Primero con rodillas flexionadas, luego piernas rectas.",
            "Empezar con barra alta e ir bajando",
            "Dominadas supinas"),

        Ejercicio(58, "Australian pull ups", "Dominadas", 1,
            "Espalda y bíceps",
            "En barra baja, hacer remo con agarre prono. Adapta la dificultad variando la altura de la barra.",
            "Empezar con barra alta e ir bajando",
            "Dominadas pronas"),

        Ejercicio(59, "Dead hang", "Dominadas", 1,
            "Antebrazos (agarre)",
            "Colgarse de la barra en agarre prono y aguantar esa posición. Ir aumentando el tiempo.",
            "Australian pull ups",
            "Dominadas pronas, retracciones escapulares"),

        Ejercicio(60, "Dominada supina estática", "Dominadas", 2,
            "Espalda y bíceps",
            "Salta a posición de dominada supina y aguanta con la barbilla por encima de la barra.",
            "Australian chin ups",
            "Dominadas supinas"),

        Ejercicio(61, "Dominadas supinas negativas", "Dominadas", 2,
            "Espalda y bíceps",
            "Salta a posición de dominada supina y baja lo más lentamente posible.",
            "Australian chin ups, dominada supina estática",
            "Dominadas supinas"),

        Ejercicio(62, "Dominadas supinas cortas", "Dominadas", 2,
            "Espalda y bíceps",
            "Salta a posición de dominada supina y haz repeticiones cortas. Ir aumentando el rango.",
            "Dominadas supinas negativas",
            "Dominadas supinas"),

        Ejercicio(63, "Dominada prona estática", "Dominadas", 2,
            "Espalda y bíceps",
            "Salta a posición de dominada prona y aguanta con la barbilla por encima de la barra.",
            "Australian pull ups",
            "Dominadas pronas"),

        Ejercicio(64, "Dominada prona negativa", "Dominadas", 2,
            "Espalda y bíceps",
            "Salta a posición de dominada prona y baja hasta estirar los brazos lo más lentamente posible.",
            "Australian pull ups, dominada prona estática",
            "Dominada prona"),

        Ejercicio(65, "Dominadas pronas cortas", "Dominadas", 2,
            "Espalda y bíceps",
            "Salta a posición de dominada prona y haz repeticiones cortas. Ir aumentando el rango.",
            "Dominadas pronas negativas",
            "Dominada prona"),

        Ejercicio(66, "Dominadas supinas", "Dominadas", 3,
            "Espalda y bíceps",
            "Agarrado con las palmas hacia ti, flexiona brazos hasta pasar la barbilla por encima de la barra.",
            "Australian chin ups, dominadas supinas negativas y cortas",
            "Dominadas supinas en L, headbangers, muscle up supino"),

        Ejercicio(67, "Dominadas pronas", "Dominadas", 3,
            "Espalda y bíceps",
            "Agarrado con las palmas hacia delante, flexiona brazos hasta pasar la barbilla por encima de la barra.",
            "Australian pull ups, dominadas pronas negativas y cortas",
            "Dominadas explosivas, muscle up, remo en barra"),

        Ejercicio(68, "Dominadas en agarre neutro", "Dominadas", 3,
            "Espalda y bíceps",
            "Dominadas en barras tipo monkey bars. Agarre óptimo para personas con problemas en muñecas.",
            "Australian chin ups y pull ups, dominadas cortas",
            "Dominada a una mano"),

        Ejercicio(69, "Dominadas en agarre mixto", "Dominadas", 3,
            "Espalda y bíceps",
            "Una mano en posición supina y la otra en posición prona.",
            "Australian chin ups y pull ups, dominadas cortas",
            "Muscle up agarre mixto, bandera"),

        Ejercicio(70, "Retracciones escapulares", "Dominadas", 3,
            "Espalda superior y antebrazos",
            "En dead hang, retraer las escápulas sin flexionar los brazos. Muy útil para eliminar el kipping.",
            "Dead hang",
            "Dominada estricta, front lever"),

        Ejercicio(71, "Dominadas en agarre amplio", "Dominadas", 3,
            "Espalda y bíceps",
            "Dominadas con agarre normalmente al doble del ancho de los hombros.",
            "Dominadas",
            "Typewriter, dominadas arquero, muscle up agarre amplio"),

        Ejercicio(72, "Dominadas en agarre estrecho", "Dominadas", 3,
            "Espalda y bíceps",
            "Dominadas con las manos prácticamente juntas. No es necesario que se toquen.",
            "Dominadas",
            "Dominada a una mano, muscle up en agarre estrecho"),

        Ejercicio(73, "Dominadas con pasos", "Dominadas", 3,
            "Espalda, bíceps y abdominales",
            "Dominadas normales pero moviendo los pies simulando que hay una escalera.",
            "Dominadas",
            "Freestyle en barra"),

        Ejercicio(74, "Dominadas asimétricas", "Dominadas", 4,
            "Espalda y bíceps",
            "En cada repetición la barbilla va a tocar una de las manos.",
            "Dominadas, dominadas en agarre amplio",
            "Dominada a una mano, archer pull ups, typewriter"),

        Ejercicio(75, "Dominadas Artem Morozov", "Dominadas", 4,
            "Espalda y bíceps",
            "Al pasar la barbilla por la barra, hacer una pausa y un segundo esfuerzo contrayendo dorsales.",
            "Dominadas",
            "Dominada a una mano, front lever"),

        Ejercicio(76, "Dominadas arqueras", "Dominadas", 4,
            "Espalda y bíceps",
            "Al subir hacia un brazo, estiras completamente el otro con antebrazo y mano por encima de la barra.",
            "Dominadas agarre amplio, dominadas asimétricas",
            "Typewriter, freestyle en barra"),

        Ejercicio(77, "Dominadas typewriter", "Dominadas", 4,
            "Espalda y bíceps",
            "Dominadas arqueras sin que la barbilla baje del nivel de la barra, movimiento horizontal de lado a lado.",
            "Dominadas en agarre amplio, dominadas arqueras",
            "Dominada a una mano, freestyle en barra"),

        Ejercicio(78, "Headbangers", "Dominadas", 4,
            "Espalda y bíceps",
            "En posición de dominada supina con brazos flexionados, hacer dominadas cortas casi horizontales.",
            "Dominadas supinas",
            "Dominadas supinas en L, muscle up supino"),

        Ejercicio(79, "Remo en barra", "Dominadas", 4,
            "Espalda y bíceps",
            "Realizar dominadas con el cuerpo en escuadra y los pies hacia arriba.",
            "Dominadas, leg raises",
            "Pullover, paso a korean, front lever"),

        Ejercicio(80, "Dominadas supinas en L", "Dominadas", 4,
            "Espalda y bíceps",
            "Realizar dominadas supinas con las piernas paralelas al suelo.",
            "Dominadas supinas, L sit raises, estático L sit",
            "Dominadas supinas Artem Morozov"),

        Ejercicio(81, "Dominadas explosivas", "Dominadas", 4,
            "Espalda y bíceps",
            "Dominadas más enérgicas donde al subir el pecho va hacia la barra y las manos se despegan.",
            "Dominadas",
            "Dominadas con palmada, muscle up"),

        Ejercicio(82, "Estático dominada a un brazo", "Dominadas", 4,
            "Espalda y bíceps",
            "Hacer una dominada supina y cuando estés arriba soltar un brazo y aguantar. Clavar el codo en la cintura.",
            "Dominadas supinas, headbangers",
            "Dominada a un brazo"),

        Ejercicio(83, "Retracción escapular a un brazo", "Dominadas", 5,
            "Espalda superior",
            "Colgando de la barra con un brazo, retraer la escápula subiendo ligeramente sin flexionar el codo.",
            "Retracción escapular",
            "Dominada a un brazo, muscle up a un brazo"),

        Ejercicio(84, "Dominadas con palmada", "Dominadas", 5,
            "Espalda y bíceps",
            "Dominadas explosivas dando una palmada por encima de la barra.",
            "Dominadas explosivas",
            "Muscle up, dominadas con palmada entre las piernas"),

        Ejercicio(85, "Dominadas con palmada entre las piernas", "Dominadas", 5,
            "Espalda y bíceps",
            "Dominadas explosivas dando una palmada entre las piernas mientras estás en el aire.",
            "Dominadas con palmada",
            "Dominadas con palmada atrás, freestyle en barra"),

        Ejercicio(86, "Dominadas con palmada atrás", "Dominadas", 5,
            "Espalda y bíceps",
            "Dominadas explosivas dando una palmada por detrás de la espalda mientras estás en el aire.",
            "Dominadas con palmada entre las piernas",
            "Dominadas tocando pies, freestyle en barra"),

        Ejercicio(87, "Dominadas tocando pies", "Dominadas", 5,
            "Espalda y bíceps",
            "Dominadas explosivas estirando los pies en horizontal y tocándolos con las manos. Requiere flexibilidad.",
            "Dominadas con palmada entre las piernas",
            "Freestyle en barra"),

        Ejercicio(88, "Dominadas supinas Artem Morozov", "Dominadas", 5,
            "Espalda y bíceps",
            "Dominadas supinas tan explosivas que la barra llegue a la altura del ombligo.",
            "Dominadas supinas, dominadas supinas en L",
            "Front lever"),

        Ejercicio(89, "Dominadas a 1 brazo", "Dominadas", 5,
            "Espalda y bíceps",
            "Realizar dominadas usando un solo brazo. Al principio puedes ayudarte de un pequeño impulso.",
            "Retracciones escapulares a un brazo, dominadas asimétricas, estática de dominadas a un brazo",
            "Muscle up a un brazo"),

        Ejercicio(90, "Freestyle en barra", "Dominadas", 5,
            "Variable",
            "Combinar diferentes ejercicios de dominadas para hacer una coreografía buscando dificultad y fluidez.",
            "Todos los ejercicios de dominadas",
            "Vídeos, exhibiciones, demostraciones"),

        // ─────────────────────────────────────────
        // PIERNA
        // ─────────────────────────────────────────
        Ejercicio(91, "Sentadillas asistidas", "Pierna", 1,
            "Cuádriceps",
            "Con una barra baja como apoyo, hacer sentadilla bajando hasta 90º. Reducir la ayuda de brazos con el tiempo.",
            "Ayudarse con los brazos",
            "Sentadilla"),

        Ejercicio(92, "Estático sentadilla contra la pared", "Pierna", 1,
            "Cuádriceps",
            "Espalda contra la pared, rodillas flexionadas a 90º, aguantar en esa posición.",
            "Sentadilla asistida",
            "Sentadilla"),

        Ejercicio(93, "Sentadilla corta", "Pierna", 1,
            "Cuádriceps",
            "Piernas con apertura mayor que hombros, bajar hasta 45º y subir. Mantener espalda recta.",
            "Sentadilla asistida, estático sentadilla contra la pared",
            "Sentadilla"),

        Ejercicio(94, "Sentadilla", "Pierna", 2,
            "Cuádriceps y glúteos",
            "Piernas con apertura mayor que hombros, puntas ligeramente hacia fuera. Bajar hasta 90º.",
            "Sentadilla asistida, sentadilla corta",
            "Sentadilla explosiva"),

        Ejercicio(95, "Estático sentadilla", "Pierna", 2,
            "Cuádriceps y glúteos",
            "Posición de sentadilla con rodillas a 90º y aguantar.",
            "Sentadilla asistida, sentadilla corta, sentadilla",
            "Estático sentadilla contra la pared a 1 pierna"),

        Ejercicio(96, "Levantamientos de gemelos", "Pierna", 2,
            "Gemelos",
            "En el borde de un escalón a la pata coja, contraer el gemelo para ponerse de puntillas y bajar.",
            "Movimiento corto e ir aumentando el rango",
            "Shotgun pistol squat asistida"),

        Ejercicio(97, "Zancadas", "Pierna", 2,
            "Cuádriceps y glúteos",
            "Adelantar una pierna, flexionar rodilla hasta 90º, volver y cambiar de pierna.",
            "Sentadilla corta, sentadilla",
            "Bulgarian squat, zancadas explosivas con cambio"),

        Ejercicio(98, "Curl femoral con peso corporal", "Pierna", 2,
            "Femoral y glúteos",
            "Tumbado boca arriba, flexionar rodillas y levantar la cadera hasta que la espalda quede alineada con los muslos.",
            "Hacer repeticiones cortas e ir aumentando el rango",
            "Curl femoral a una pierna"),

        Ejercicio(99, "Sentadilla sumo", "Pierna", 3,
            "Cuádriceps y glúteos",
            "Sentadillas con apertura de piernas superior a la normal y puntas mirando hacia fuera. Intensifica glúteos.",
            "Sentadilla",
            "Zancada lateral"),

        Ejercicio(100, "Bulgarian squat", "Pierna", 3,
            "Cuádriceps y glúteos",
            "Con el empeine de un pie en un banco, posición de zancada y realizar repeticiones.",
            "Zancadas, sentadilla",
            "Zancadas explosivas con cambio, sentadillas cortas a 1 pierna"),

        Ejercicio(101, "Zancadas laterales", "Pierna", 3,
            "Cuádriceps, femoral, glúteos",
            "Paso largo hacia un lado, flexionar la rodilla mientras se mantiene la otra estirada.",
            "Zancadas",
            "Zancadas explosivas con cambio, sentadillas cortas a 1 pierna, sentadilla profunda"),

        Ejercicio(102, "Sentadilla corta a una pierna", "Pierna", 3,
            "Cuádriceps y glúteos",
            "En equilibrio a la pata coja, hacer repeticiones cortas bajando hasta 45º.",
            "Sentadilla, bulgarian squat, zancadas laterales",
            "Pistol squat asistida, airborne squat"),

        Ejercicio(103, "Sentadilla profunda", "Pierna", 4,
            "Cuádriceps, femoral, glúteos",
            "Sentadillas bajando lo máximo posible, superando los 90º. Añade trabajo de femoral y glúteos.",
            "Sentadilla, bulgarian squat, zancadas",
            "Sentadilla con salto, pistol squat"),

        Ejercicio(104, "Curl femoral a 1 pierna", "Pierna", 4,
            "Femoral, glúteos",
            "Tumbado boca arriba, una rodilla flexionada, la otra pierna estirada en el aire. Levantar la cadera.",
            "Curl femoral con peso corporal",
            "Pistol squat"),

        Ejercicio(105, "Zancadas explosivas con cambio", "Pierna", 4,
            "Cuádriceps y glúteos",
            "Zancada normal pero al subir saltas y cambias de pierna, sin llegar a estar de pie en ningún momento.",
            "Zancadas, bulgarian squat",
            "Sentadillas explosivas, saltos a plataforma"),

        Ejercicio(106, "Hawaiian squat", "Pierna", 4,
            "Cuádriceps y glúteos",
            "A la pata coja, colocar un pie encima de la rodilla contraria y hacer sentadilla hasta 90º.",
            "Sentadillas, sentadillas cortas a la pata coja",
            "Pistol squat"),

        Ejercicio(107, "Maldini squat", "Pierna", 4,
            "Cuádriceps, glúteos",
            "Igual que Hawaiian squat pero el pie va por detrás de la rodilla y lo agarras con la mano contraria.",
            "Sentadillas, sentadillas cortas a la pata coja",
            "Pistol squat"),

        Ejercicio(108, "Pistol squat asistida", "Pierna", 4,
            "Cuádriceps, femoral, glúteos",
            "Frente a un poste, agárralo con una mano. Estira una pierna y haz sentadilla profunda con la otra.",
            "Sentadilla, sentadilla profunda",
            "Pistol squat"),

        Ejercicio(109, "Shotgun pistol squat asistida", "Pierna", 4,
            "Cuádriceps, femoral, glúteos, gemelos",
            "Como pistol squat asistida pero abajo te pones de puntillas un segundo para contraer el gemelo.",
            "Sentadilla, sentadilla profunda, pistol squat asistido",
            "Shotgun pistol squat"),

        Ejercicio(110, "Sentadilla explosiva", "Pierna", 4,
            "Cuádriceps, glúteos, gemelos",
            "Sentadilla normal pero al subir añades explosividad dando un salto. Para más dificultad, lleva rodillas al pecho.",
            "Sentadilla, sentadilla profunda",
            "Saltos a plataforma"),

        Ejercicio(111, "Saltos a plataforma", "Pierna", 4,
            "Cuádriceps, glúteos, gemelos",
            "Frente a un banco, hacer sentadilla explosiva y subir con los dos pies a la vez. Bajar de un salto hacia atrás.",
            "Sentadilla, sentadilla explosiva",
            "Pistol squat explosiva"),

        Ejercicio(112, "Estático contra la pared a 1 pierna", "Pierna", 4,
            "Cuádriceps",
            "Sentado contra la pared con una pierna en el suelo y la otra estirada hacia el frente.",
            "Estático sentadilla contra la pared",
            "Airborne squat, pistol squat"),

        Ejercicio(113, "Airborne squat", "Pierna", 5,
            "Cuádriceps y glúteos",
            "De pie con una pierna flexionada hacia atrás, bajar hasta que la rodilla toque el suelo y subir.",
            "Sentadilla corta a 1 pierna, estático contra la pared a 1 pierna",
            "Pistol squat"),

        Ejercicio(114, "Pistol squat", "Pierna", 5,
            "Cuádriceps, femoral, glúteos",
            "A la pata coja, bajar con una pierna estirada. Los glúteos deben rozar el suelo, no se levanta el talón.",
            "Sentadilla profunda, pistol squat asistido",
            "Shotgun pistol squat, pistol squat explosiva"),

        Ejercicio(115, "Shotgun pistol squat", "Pierna", 5,
            "Cuádriceps, femoral, glúteos, gemelos",
            "Como pistol squat pero cuando estás abajo realizas un levantamiento de gemelo.",
            "Sentadilla profunda, pistol squat asistido, pistol squat",
            "Pistol squat explosiva"),

        Ejercicio(116, "Pistol squat explosiva", "Pierna", 5,
            "Cuádriceps, femoral, glúteos, gemelos",
            "Realizar una pistol squat de manera explosiva, saltando al estirar la pierna.",
            "Sentadilla profunda, pistol squat asistido, pistol squat",
            "Cualquier variación de ejercicio de pierna avanzada"),

        // ─────────────────────────────────────────
        // CORE
        // ─────────────────────────────────────────
        Ejercicio(117, "Crunches cortos en suelo", "Core", 1,
            "Abdominales",
            "Acostado boca arriba, rodillas en el aire. Contracciones abdominales cortas levantando la parte superior de la espalda.",
            "Movimientos cortos e ir ampliando el rango",
            "Crunches completos"),

        Ejercicio(118, "Crunches completos en suelo", "Core", 2,
            "Abdominales",
            "Acostado boca arriba, pies en el suelo. Contracción abdominal completa hasta que la cabeza vaya a la rodilla.",
            "Crunches cortos en suelo",
            "Knee raises en fondos"),

        Ejercicio(119, "Plancha abdominal", "Core", 2,
            "Abdominales y psoas",
            "Apoyando puntas de los pies y todo el antebrazo. Mantener la posición el máximo tiempo posible.",
            "Crunches cortos en suelo, crunches completos en suelo",
            "Plancha lateral, plancha de abdominales avanzada"),

        Ejercicio(120, "Tijeras en suelo", "Core", 2,
            "Abdominales y psoas",
            "Acostado boca arriba, levanta las piernas que los talones no toquen el suelo y crúzalas una y otra vez.",
            "Plancha abdominal, crunches completos en suelo",
            "Leg raises en suelo, windshield wipers en suelo"),

        Ejercicio(121, "Leg raises en suelo", "Core", 2,
            "Abdominales, psoas",
            "Acostado boca arriba, levantar ambas piernas rectas hasta 90º con el suelo.",
            "Tijeras en suelo, crunches completos en suelo",
            "Knee raises en fondos"),

        Ejercicio(122, "Plancha lateral", "Core", 2,
            "Abdominales y oblicuos",
            "De lado apoyando un antebrazo y el lateral de los pies. No dejar caer la cadera.",
            "Plancha abdominal",
            "Windshield wipers en suelo, bandera"),

        Ejercicio(123, "Windshield wipers en suelo", "Core", 2,
            "Abdominales y oblicuos",
            "Acostado boca arriba, piernas rectas a 90º. Llevarlas a un lado hasta rozar el suelo y cambiar.",
            "Leg raises en suelo",
            "Windshield wipers"),

        Ejercicio(124, "Crunches cortos lumbares", "Core", 2,
            "Lumbares",
            "Acostado boca abajo, manos en la cabeza. Contracción lumbar corta despegando el pecho del suelo.",
            "Plancha abdominal",
            "Crunches lumbares"),

        Ejercicio(125, "Estático crunche lumbar", "Core", 2,
            "Lumbares",
            "Acostado boca abajo, despegar el pecho del suelo con contracción lumbar y mantener.",
            "Crunches cortos lumbares",
            "Crunches lumbares")
    )

    // Filtros útiles
    fun porBloque(bloque: String) = todos.filter { it.bloque == bloque }
    fun porDificultad(nivel: Int) = todos.filter { it.dificultad == nivel }
    fun porBloqueYDificultad(bloque: String, nivel: Int) = todos.filter { it.bloque == bloque && it.dificultad == nivel }

    val bloques = listOf("Flexiones", "Fondos", "Dominadas", "Pierna", "Core")
    val niveles = mapOf(1 to "Principiante", 2 to "Básico", 3 to "Intermedio", 4 to "Avanzado", 5 to "Élite")
}
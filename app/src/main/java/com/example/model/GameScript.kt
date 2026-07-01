package com.example.model

data class ChoiceOption(
    val id: String,
    val text: String,
    val nextStepId: Int, // The index of the step to transition to
    val journalText: String // Description of what choice was made
)

data class DialogueNode(
    val stepId: Int,
    val speaker: String?, // Null for narration
    val text: String,
    val imageType: String, // "room", "vault", "lady", "glove", "street", "menu"
    val emotion: String? = null, // Leonid's fierce gaze descriptions
    val soundEffect: String? = null, // "gunshot", "bomb_tick", "door_slam", "final_chord"
    val choices: List<ChoiceOption>? = null,
    val isTimerRequired: Boolean = false,
    val timerSeconds: Int = 15,
    val isEnding: Boolean = false,
    val nextStepOverride: Int? = null // For jumping past branch resolutions
)

data class GameChapter(
    val id: Int,
    val title: String,
    val steps: List<DialogueNode>
)

object ScriptProvider {
    val chapters = listOf(
        // ================= CHAPTER 1 =================
        GameChapter(
            id = 1,
            title = "Глава 1: Комната Леонида",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Тёмная, запущенная комната. Горит всего одна тусклая настольная лампа. На столе лежит вороненый пистолет, стакан воды и обгоревшая по краям фотография Сербской леди...",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Леонид",
                    text = "Их лица... Тела, разорванные взрывом... Это должно было быть моим спасением, а стало кошмаром.",
                    imageType = "room",
                    emotion = "Его руки под чёрными перчатками дико трясутся. Глаза за прорезями тёмной маски полны ярости и скорби."
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = null,
                    text = "В памяти Леонида вспыхивают кадры взрыва рюкзака в банкетном зале. Крики, огонь, кровь на холодном полу. Это была ловушка.",
                    imageType = "room",
                    soundEffect = "door_slam" // explosion simulator
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = "Леонид",
                    text = "Соберись. Ещё не всё потеряно. Я найду эти часы. И я верну её.",
                    imageType = "room",
                    emotion = "Леонид делает глубокий вдох. Его взгляд становится ледяным и сосредоточенным. Дрожь в руках прекращается."
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = null,
                    text = "Он убирает пистолет во внутренний карман тёмной куртки. Его лицо скрыто за плотной чёрной маской с прорезями для глаз — и маска эта больше никогда не снимется. Он готов.",
                    imageType = "room",
                    nextStepOverride = 999 // End of Chapter
                )
            )
        ),
        // ================= CHAPTER 2 =================
        GameChapter(
            id = 2,
            title = "Глава 2: Кабинет Босса",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Дорогой мафиозный кабинет, пахнущий дорогим деревом, кожей и сигарами. В кожаном кресле вальяжно восседает Босс.",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Леонид",
                    text = "Я выполнил твою грязную работу, Босс. Где Часы Хаоса? Отдай их мне.",
                    imageType = "room",
                    emotion = "Леонид неподвижно стоит посреди кабинета в своей чёрной маске. От него исходит зловещая аура."
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = "Босс",
                    text = "Тише, Леонид, тише. Часы Хаоса лежат в моём главном хранилище. Но ты их просто так не получишь. Мне нужна гарантия твоей лояльности.",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = "Босс",
                    text = "В подвале сидит пленный. Он знает, где спрятана чёрная сумка с секретной электроникой нашей банды. Спустись туда, допроси его и верни мне сумку. Тогда ты получишь свои часы.",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = "Леонид",
                    text = "Сумка будет у тебя. Но если ты обманешь меня, Босс... эти часы отсчитают последние секунды твоей жизни.",
                    imageType = "room",
                    emotion = "Глаза за прорезями маски прищуриваются с беспощадным обещанием смерти.",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 3 =================
        GameChapter(
            id = 3,
            title = "Глава 3: Подвал (Допрос)",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Сырой бетонный подвал. С потолка качается тусклая лампочка, бросая длинные резкие тени. К металлическому стулу намертво привязан Пленный, тяжело дышащий и избитый.",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Леонид",
                    text = "У тебя есть ровно один шанс выжить. Где чёрная сумка с электроникой?",
                    imageType = "room",
                    emotion = "Чёрный силуэт Леонида нависает над пленным, словно сама смерть."
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = null,
                    text = "Как Леонид поступит с пленным для ускорения процесса?",
                    imageType = "room",
                    choices = listOf(
                        ChoiceOption("c3_verbal", "Надавить словесно", 3, "Вы решили надавить на пленного словесно."),
                        ChoiceOption("c3_gun", "Сразу навести пистолет в лоб", 5, "Вы мгновенно навели ствол в лоб пленному.")
                    )
                ),
                // Branch 1: Verbal
                DialogueNode(
                    stepId = 3,
                    speaker = "Пленный",
                    text = "Да пошёл ты, ублюдок в маске! Я ничего тебе не скажу! Босс тебя всё равно спишет!",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = "Леонид",
                    text = "Неправильный ответ.",
                    imageType = "room",
                    emotion = "Леонид медленно достаёт пистолет и взводит курок со стальным щелчком, наводя ствол в лицо.",
                    nextStepOverride = 7 // jump to confession
                ),
                // Branch 2: Gun
                DialogueNode(
                    stepId = 5,
                    speaker = null,
                    text = "Раздаётся сухой лязг затвора. Леонид мгновенно упирает дуло холодного пистолета прямо между бровей пленного.",
                    imageType = "room",
                    emotion = "Взгляд Леонида сквозь маску не выражает абсолютно ничего — полная пустота и готовность спустить курок."
                ),
                DialogueNode(
                    stepId = 6,
                    speaker = "Пленный",
                    text = "А-а-а! Нет! Убери ствол! Пожалуйста! Я скажу, всё скажу!",
                    imageType = "room",
                    nextStepOverride = 7
                ),
                // Common confession
                DialogueNode(
                    stepId = 7,
                    speaker = "Пленный",
                    text = "База... база на заброшенном складе! 3-й сектор! Вся секретная электроника там, лежит в чёрной спортивной сумке под щитком! Клянусь, это правда!",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 8,
                    speaker = "Леонид",
                    text = "Верю.",
                    imageType = "room",
                    emotion = "Взгляд Леонида остаётся безжалостным. Он не убирает пистолет."
                ),
                DialogueNode(
                    stepId = 9,
                    speaker = null,
                    text = "Вспышка! Раздаётся громоподобный хлопок. Пленный обмякает на стуле. Леонид разворачивается и уходит.",
                    imageType = "room",
                    soundEffect = "gunshot",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 4 =================
        GameChapter(
            id = 4,
            title = "Глава 4: Коридор подвала",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Тяжёлая железная дверь со стоном захлопывается за его спиной. Леонид оказывается в пустом, холодном коридоре подвала.",
                    imageType = "room",
                    soundEffect = "door_slam"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = null,
                    text = "И вдруг его каменная маска ломается. Леонид резко сползает спиной по холодной бетонной стене на пол.",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = "Леонид",
                    text = "Я... я убил его. Без капли сомнения. Во что я превращаюсь?",
                    imageType = "room",
                    emotion = "Его руки под маской снова трясутся в диком стрессе. Из груди вырывается прерывистый вздох."
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = "Леонид",
                    text = "Нет. Нет времени сомневаться. Любая цена оправдана. Либо она вернётся, либо я сгорю в этом аду.",
                    imageType = "room",
                    emotion = "С усилием воли он зажимает кулаки до хруста в суставах. Тряска уходит. Он тяжело поднимается и идёт вперёд."
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = null,
                    text = "Леонид снова надевает ментальную броню хладнокровия. Каменная маска восстанавливается. Путь на склад открыт.",
                    imageType = "room",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 5 =================
        GameChapter(
            id = 5,
            title = "Глава 5: В Жигулях на обочине",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Ночной салон старых Жигулей. Приборная панель светится тусклым зелёным светом. Стёкла запотели от дождя. Рядом сидит хакер Даня в сером худи и натянутой на лоб кепке, быстро стуча пальцами по экрану планшета.",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Даня",
                    text = "Лёня... Эй, друг, ты сам не свой. У тебя руки ходуном ходят. Зачем мы в это ввязались? Этот Босс — психопат.",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = "Леонид",
                    text = "Мне нужна чёрная сумка, Даня. И мне нужны Часы Хаоса. Любой ценой.",
                    imageType = "street",
                    emotion = "Леонид сидит прямо, уставившись мёртвым взглядом через маску на дорогу перед машиной."
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = "Даня",
                    text = "Ты с ума сошёл?! Эти Часы Хаоса — не просто побрякушка! Они встроены в тяжёлую тактическую перчатку-напульсник. Босс выкупил её на чёрном рынке у военных. Это билет в один конец, Лёня! Если ты активируешь её, время расколется, вселенная сойдёт с ума! Начнётся абсолютный хаос!",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = "Леонид",
                    text = "Мне плевать на хаос. Я совершил ошибку, из-за которой погибли невинные. Я вернусь назад и перепишу этот финал.",
                    imageType = "street",
                    emotion = "Его голос звучит глухо и тяжело сквозь ткань балаклавы."
                ),
                DialogueNode(
                    stepId = 5,
                    speaker = "Леонид",
                    text = "Сиди в машине. Следи за камерами и веди меня по наушнику. Всё остальное — моя забота.",
                    imageType = "street",
                    emotion = "Леонид открывает пассажирскую дверь Жигулей и растворяется в ночной темноте.",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 6 =================
        GameChapter(
            id = 6,
            title = "Глава 6: Заброшенный склад (Стелс)",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Огромный заброшенный склад. В воздухе висит пыль и сырость, сквозь разбитые окна льётся бледный лунный свет, освещая ржавые трубы и штабеля ящиков.",
                    imageType = "vault"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Даня",
                    text = "Лёня, слышишь меня? Впереди патруль! Двое охранников идут прямо в твою сторону. Быстро прячься!",
                    imageType = "vault",
                    soundEffect = "bomb_tick"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = null,
                    text = "Как Леонид решит укрыться от патруля?",
                    imageType = "vault",
                    choices = listOf(
                        ChoiceOption("c6_box", "Упасть на живот за деревянный ящик", 3, "Вы решили залечь за ящиком."),
                        ChoiceOption("c6_pillar", "Прижаться к бетонной колонне", 5, "Вы решили укрыться за бетонной колонной.")
                    )
                ),
                // Branch 1: Box
                DialogueNode(
                    stepId = 3,
                    speaker = null,
                    text = "Леонид бесшумно падает на живот за пыльный деревянный ящик. Спустя секунду мимо проходят двое громил — Толян и Колян.",
                    imageType = "vault"
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = "Толян",
                    text = "Я тебе говорю, Михалыч зря в отпуск уехал. Теперь нам тут до утра куковать... Пошли чаю попьём, холодно тут.",
                    imageType = "vault",
                    nextStepOverride = 7 // common success
                ),
                // Branch 2: Pillar
                DialogueNode(
                    stepId = 5,
                    speaker = null,
                    text = "Леонид резко вжимается в массивную бетонную колонну, сливаясь с её тенью. Охранник проходит буквально в полуметре от него.",
                    imageType = "vault",
                    emotion = "Луч мощного фонаря скользит по самой кромке его бандитской маски. Леонид задерживает дыхание, его взгляд смертоносен."
                ),
                DialogueNode(
                    stepId = 6,
                    speaker = null,
                    text = "Охранник зевает, поправляет автомат и проходит дальше, ничего не заметив. Пронесло.",
                    imageType = "vault",
                    nextStepOverride = 7
                ),
                // Common success
                DialogueNode(
                    stepId = 7,
                    speaker = "Даня",
                    text = "Отлично, чисто! Сумка должна быть в третьем секторе, прямо за центральными воротами. Двигайся.",
                    imageType = "vault",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 7 =================
        GameChapter(
            id = 7,
            title = "Глава 7: Эпическая перестрелка",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Коридор склада. Продвигаясь к воротам, Леонид случайно задевает ржавую железную трубу. Металлический грохот эхом разносится под высокими сводами здания!",
                    imageType = "vault",
                    soundEffect = "door_slam"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Бандиты",
                    text = "Эй! Кто там?! Тревога! Вали его!",
                    imageType = "vault"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = null,
                    text = "Раздаётся оглушительный шквал выстрелов. Бетонные колонны трещат под градом пуль, осколки крошатся и летят Леониду в лицо. Он ныряет за ближайшую перегородку.",
                    imageType = "vault",
                    soundEffect = "gunshot"
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = null,
                    text = "Леонид действует мгновенно и хладнокровно. Он резко выскакивает из-за укрытия, делая точные выстрелы: Па-па! Первый бандит падает навзничь на бетонный пол.",
                    imageType = "vault",
                    soundEffect = "gunshot",
                    emotion = "Его яростный взгляд сквозь прорези балаклавы сфокусирован на целях."
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = null,
                    text = "Раздаётся сухой щелчок перезарядки. Леонид делает кувырок к следующей колонне, пока пули выбивают пыль позади него. Со второго фланга обходит штурмовик с дробовиком!",
                    imageType = "vault"
                ),
                DialogueNode(
                    stepId = 5,
                    speaker = null,
                    text = "Леонид делает точный выстрел штурмовику в ноги, роняя его на колени, и мгновенно добивает вторым выстрелом. Минус два.",
                    imageType = "vault",
                    soundEffect = "gunshot"
                ),
                DialogueNode(
                    stepId = 6,
                    speaker = null,
                    text = "Последний враг укрылся за центральным железным ящиком и поливает огнём вслепую. Леонид замечает висящий над ящиком ржавый кабель под напряжением...",
                    imageType = "vault"
                ),
                DialogueNode(
                    stepId = 7,
                    speaker = null,
                    text = "Выстрел Леонида перебивает кабель! Тот падает на металлический ящик. Снопы искр, бандита бьёт током, и Леонид завершает бой финальным точным выстрелом в упор.",
                    imageType = "vault",
                    soundEffect = "gunshot"
                ),
                DialogueNode(
                    stepId = 8,
                    speaker = "Леонид",
                    text = "Путь чист. Даня, я вхожу в хранилище.",
                    imageType = "vault",
                    emotion = "Его дыхание ровное, взгляд стальной. Руки тверды как скала.",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 8 =================
        GameChapter(
            id = 8,
            title = "Глава 8: Хранилище и эффект Матрицы",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Хранилище ценностей. Леонид подходит к сейфу и забирает тяжёлую чёрную спортивную сумку, набитую платами и секретной электроникой.",
                    imageType = "glove"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Даня",
                    text = "Лёня! Чёрт, система безопасности перезагрузилась! Внешние двери заблокированы! К тебе кто-то идёт!",
                    imageType = "glove",
                    soundEffect = "bomb_tick"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = null,
                    text = "Внезапно включаются мощные прожекторы, ослепляя Леонида. Железные двери распахиваются. В хранилище входит Главный Враг в длинном кожаном плаще с автоматом наперевес, в сопровождении двух огромных амбалов.",
                    imageType = "glove"
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = "Главный Враг",
                    text = "Ну надо же, какая крыса попалась. Клади сумку на землю, парень в маске, и, возможно, мы пристрелим тебя быстро.",
                    imageType = "glove"
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = "Леонид",
                    text = "Сумка остаётся у меня.",
                    imageType = "glove",
                    emotion = "Леонид медленно закидывает ремень сумки на плечо. В его глазах горит смертоносный огонёк."
                ),
                DialogueNode(
                    stepId = 5,
                    speaker = "Главный Враг",
                    text = "Кончайте его!",
                    imageType = "glove"
                ),
                DialogueNode(
                    stepId = 6,
                    speaker = null,
                    text = "Три ствола начинают палить в упор! И в этот момент время словно замирает... Мир приобретает синеватый оттенок.",
                    imageType = "glove"
                ),
                DialogueNode(
                    stepId = 7,
                    speaker = null,
                    text = "В КИНОШНОМ ЭФФЕКТЕ МАТРИЦЫ Леонид, не сходя с места, плавно и неестественно прогибается назад до самого пола. Свинцовые пули с объёмными 3D-воздушными шлейфами пролетают в миллиметрах от его тела!",
                    imageType = "glove"
                ),
                DialogueNode(
                    stepId = 8,
                    speaker = null,
                    text = "Время резко возвращается в норму. У врагов со щелчком заканчиваются патроны в магазинах. Леонид плавно выпрямляется.",
                    imageType = "glove",
                    emotion = "Его взгляд устремлён прямо в расширившиеся от ужаса глаза Главного Врага."
                ),
                DialogueNode(
                    stepId = 9,
                    speaker = "Леонид",
                    text = "Моя очередь.",
                    imageType = "glove",
                    emotion = "Леонид вскидывает руку с пистолетом."
                ),
                DialogueNode(
                    stepId = 10,
                    speaker = null,
                    text = "Па-па-па! Вспышки выстрелов окрашивают комнату в красный. Главный Враг и его амбалы безвольно падают на пол. Путь свободен.",
                    imageType = "glove",
                    soundEffect = "gunshot",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 9 =================
        GameChapter(
            id = 9,
            title = "Глава 9: В Жигулях на обочине (После миссии)",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Снова салон Жигулей, мчащихся по тёмной загородной трассе. Дворники бешено смахивают капли дождя с лобового стекла. Даня испуганно косится на чёрную сумку на заднем сиденье.",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Даня",
                    text = "Лёня, умоляю, выброси эту сумку! Не вези её Боссу! Это безумие! Ты споришь с самой судьбой ради девчонки, которая мертва! Если ты наденешь Часы Хаоса и разорвёшь время... ты сотрешь себя из реальности!",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = "Леонид",
                    text = "Она погибла из-за меня, Даня. Я был тем, кто принёс этот рюкзак в зал. Это моя вина.",
                    imageType = "street",
                    emotion = "Леонид со всей силы бьёт кулаком по рулевому колесу. Жигули слегка виляют на трассе."
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = "Леонид",
                    text = "Если перчатка вернёт её... я разорву время на куски. Мне наплевать, исчезну я или нет. Она будет жить.",
                    imageType = "street",
                    emotion = "В его глазах через прорези маски читается абсолютная, безумная решимость."
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = "Даня",
                    text = "Ты безумен... Но я не смогу тебя остановить, верно? Чёрт с тобой. Мы приехали к логову Босса.",
                    imageType = "street",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 10 =================
        GameChapter(
            id = 10,
            title = "Глава 10: Кабинет Босса (Получение Часов)",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Кабинет Босса. Леонид заходит и с глухим стуком швыряет тяжёлую чёрную сумку на лакированный деревянный стол.",
                    imageType = "room",
                    soundEffect = "door_slam"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = "Босс",
                    text = "Ха-ха-ха! Моя прелесть! Отличная работа, Леонид! Ты доказал, что являешься моим лучшим псом.",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = "Леонид",
                    text = "Мои часы, Босс. Сейчас же.",
                    imageType = "room",
                    emotion = "Леонид стоит неподвижно, его кулаки сжаты. Глаза буравят Босса насквозь."
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = null,
                    text = "Босс подходит к картине на стене, отодвигает её и открывает потайную бронированную нишу. Он достает массивную тактическую перчатку с закреплёнными на ней Часами Хаоса.",
                    imageType = "room"
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = null,
                    text = "Леонид забирает перчатку. Из кармана он достаёт похищенный ИИ-модуль из сумки и аккуратно вставляет его в пазы корпуса часов.",
                    imageType = "glove"
                ),
                DialogueNode(
                    stepId = 5,
                    speaker = null,
                    text = "В тот же миг циферблат и контуры перчатки загораются ярким, вибрирующим сине-зелёным неоновым светом. Воздух вокруг начинает гудеть от колоссального напряжения.",
                    imageType = "glove",
                    soundEffect = "bomb_tick"
                ),
                DialogueNode(
                    stepId = 6,
                    speaker = "Леонид",
                    text = "Время пришло.",
                    imageType = "glove",
                    emotion = "Леонид надевает перчатку на правую руку. Он замахивается и нажимает на центральную кнопку."
                ),
                DialogueNode(
                    stepId = 7,
                    speaker = null,
                    text = "ВСПЫШКА! Ослепительный свет заливает всё вокруг. Пространство искажается, образуя неоновую временную воронку, которая с чудовищной силой затягивает Леонида внутрь!",
                    imageType = "glove",
                    soundEffect = "door_slam", // wormhole transition
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 11 =================
        GameChapter(
            id = 11,
            title = "Глава 11: Зал дома (Прошлое)",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Гостиная загородного дома из прошлого. Тихо тикают настенные часы. Посреди комнаты на стуле сидит связанная Сербская леди, её рот плотно заклеен серым скотчем. А на полу рядом лежит рюкзак с тикающей бомбой!",
                    imageType = "serbian_lady",
                    soundEffect = "bomb_tick"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = null,
                    text = "Леонид материализуется прямо перед ней. До взрыва остаются считанные секунды! Провода бомбы оголены. Нужно резать немедленно!",
                    imageType = "serbian_lady",
                    soundEffect = "bomb_tick"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = null,
                    text = "БЫСТРЕЕ! Какой провод перерезать?! (ОСТАЛОСЬ 15 СЕКУНД)",
                    imageType = "serbian_lady",
                    isTimerRequired = true,
                    timerSeconds = 15,
                    choices = listOf(
                        ChoiceOption("c11_red", "Перерезать КРАСНЫЙ провод", 3, "Вы перерезали красный провод."),
                        ChoiceOption("c11_blue", "Перерезать СИНИЙ провод", 5, "Вы перерезали синий провод.")
                    )
                ),
                // Branch 1: Red (Explosion / Lose)
                DialogueNode(
                    stepId = 3,
                    speaker = null,
                    text = "Раздаётся дикий, учащающийся писк таймера... ВСПЫШКА! Оглушительный взрыв разрывает комнату в клочья. Вы погибли вместе с ней.",
                    imageType = "serbian_lady",
                    soundEffect = "door_slam",
                    isEnding = true
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = null,
                    text = "Гейм Овер. Попробуйте ещё раз, восстановив главу.",
                    imageType = "serbian_lady",
                    isEnding = true
                ),
                // Branch 2: Blue (Success)
                DialogueNode(
                    stepId = 5,
                    speaker = null,
                    text = "Щёлк! Леонид перерезает синий провод. Бешеное тиканье мгновенно прекращается. Циферблат бомбы замирает на отметке [00:02]. Спасительные две секунды.",
                    imageType = "serbian_lady"
                ),
                DialogueNode(
                    stepId = 6,
                    speaker = null,
                    text = "Леонид подбегает к Сербской леди. Он бережно, но быстро срывает скотч с её губ и развязывает верёвки на её запястьях.",
                    imageType = "serbian_lady"
                ),
                DialogueNode(
                    stepId = 7,
                    speaker = "Сербская леди",
                    text = "Ты... ты же только что вышел на улицу сказать по телефону... Откуда ты взялся здесь? И почему на тебе эта жуткая маска?",
                    imageType = "serbian_lady"
                ),
                DialogueNode(
                    stepId = 8,
                    speaker = "Леонид",
                    text = "Ты жива. Это единственное, что имеет значение.",
                    imageType = "serbian_lady",
                    emotion = "Сквозь прорези чёрной маски видно, как в его глазах блестят слёзы облегчения. Он тепло улыбается — это читается по мелким морщинкам у глаз."
                ),
                DialogueNode(
                    stepId = 9,
                    speaker = null,
                    text = "Она прижимается к его груди, дрожа от пережитого страха. Леонид крепко обнимает её, чувствуя тепло её тела. Но кошмар ещё не закончен...",
                    imageType = "serbian_lady",
                    nextStepOverride = 999
                )
            )
        ),
        // ================= CHAPTER 12 =================
        GameChapter(
            id = 12,
            title = "Глава 12: Финальный твист и клиффхэнгер",
            steps = listOf(
                DialogueNode(
                    stepId = 0,
                    speaker = null,
                    text = "Леонид медленно отстраняется и подходит к балконному окну квартиры. Он смотрит вниз, на тёмную дождливую улицу.",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 1,
                    speaker = null,
                    text = "Под тусклым жёлтым уличным фонарём стоят знакомые Жигули. А рядом с машиной стоит человек в точно такой же тёмной куртке и бандитской маске... Его двойник из прошлого.",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 2,
                    speaker = "Двойник (внизу)",
                    text = "Да, Босс... Рюкзак я оставил в зале. Скоро буду... Пока.",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 3,
                    speaker = null,
                    text = "Двойник убирает телефон в карман, разворачивается и направляется прямиком к подъезду этого самого дома.",
                    imageType = "street"
                ),
                DialogueNode(
                    stepId = 4,
                    speaker = null,
                    text = "Леонид в полном оцепенении опускает взгляд на свою руку. На запястье бешено тикают неоновые Часы Хаоса, их стрелки крутятся в обратном направлении.",
                    imageType = "glove",
                    soundEffect = "bomb_tick"
                ),
                DialogueNode(
                    stepId = 5,
                    speaker = "Леонид",
                    text = "О нет... Петля замкнулась. Сейчас он зайдёт сюда... Мы заперты в бесконечном хаосе.",
                    imageType = "glove",
                    emotion = "Его глаза расширяются от ужаса осознания. Вся его борьба лишь создала этот бесконечный кошмар."
                ),
                DialogueNode(
                    stepId = 6,
                    speaker = null,
                    text = "Экран мгновенно покрывается цифровыми помехами и резко гаснет во тьму...",
                    imageType = "menu",
                    soundEffect = "final_chord"
                ),
                DialogueNode(
                    stepId = 7,
                    speaker = null,
                    text = "ИСТОРИЯ СЕРБСКОЙ ЛЕДИ 2: ЧАСЫ ХАОСА\n\nВ ролях:\nЛеонид — В маске бандита\nСербская леди — Спасённая заложница\nДаня — Верный хакер\nБосс — Владелец Часов\n\nРежиссёр: AI Studio\n\nКОНЕЦ ФИЛЬМА... ИЛИ НАЧАЛО?",
                    imageType = "menu",
                    isEnding = true
                )
            )
        )
    )
}

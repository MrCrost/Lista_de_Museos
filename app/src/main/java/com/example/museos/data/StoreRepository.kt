package com.example.museos.data

import com.example.museos.model.Store
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.withContext

class StoreRepository {

    private var listStore = listOf<Store>()

    suspend fun getStoreList(): Flow<List<Store>> {

        val response = withContext(Dispatchers.IO) {
            for (i in 0 .. 9){
                delay(100L)
            }

            listOf(
                Store(
                    id = 1,
                    name = " Musée du Louvre",
                    address = "75001 Paris, Francia",
                    officeHours = "Miercoles a Lunes desde las 9:00 a las 18:00, Viernes desde las 9:00 a las 21:00 y los Martes esta cerrado y",
                    photo = "https://www.101viajes.com/sites/default/files/museo-louvre.jpg",
                    history = "El Museo del Louvre inaugurado en el año 1793, es el museo nacional de Francia consagrado tanto a las bellas artes como a la arqueología y las artes decorativas anteriores al impresionismo."
                ),
                Store(
                    id = 2,
                    name = "Musei Vaticani",
                    address = "Città metropolitana di Roma Capitale VA, Viale Vaticano, 00120 Roma, Ciudad del Vaticano",
                    officeHours = "Lunes a Sabado desde las 8:00 a las 20:00, Domingo cerrado",
                    photo = "https://cdn-imgix-open.headout.com/vatican/Vatican-museums-for-free.jpg",
                    history = "Los Museos Vaticanos se abrieron al público en 1771, creados por el papa Julio II en el siglo XVI, albergan obras maestras que abarcan varios milenios, como esculturas clásicas, arte renacentista y objetos egipcios. La Capilla Sixtina, con los intrincados frescos de Miguel Ángel, es un punto destacado. Maravíllate con las galerías temáticas, como las estancias de Rafael y las obras de Rafael, Caravaggio y Leonardo da Vinci."
                ),
                Store(
                    id = 3,
                    name = "British Museum",
                    address = "Great Russell St, London WC1B 3DG, Reino Unido",
                    officeHours = "Sabado a Jueves desde las 10:00 a las 17:00, Viernes desde 10:00 a las 20:30",
                    photo = "https://etniasdelmundo.com/wp-content/uploads/2020/07/MUSEO-BRITANICO-3.jpeg",
                    history = "El Museo Británico fue establecido en 1753, basado en la colección privada de Sir Hans Sloane, un médico y naturalista que legó su colección al gobierno británico con la condición de que se abriera al público. Esta colección incluía más de 80,000 artículos, entre ellos libros, manuscritos y antigüedades de diversas culturas, como Egipto, Grecia y Roma. El gobierno británico adquirió esta colección por un precio simbólico de 20,000 libras, financiado a través de una lotería pública organizada por el Parlamento."
                ),
                Store(
                    id = 4,
                    name = "New York Museum of Modern Art",
                    address = "11 W 53rd St, New York, NY 10019, Estados Unidos",
                    officeHours = "Sabado a Jueves desde las 10:30 a las 17:30, Viernes desde las 10:30 a las 20:30",
                    photo = "https://www.nuevayork.com/wp-content/uploads/2020/05/Los-mejores-museos-de-Nueva-York-Guggenheim.jpg",
                    history = "El Museo de arte moderno de Nueva York fue fundado el 7 de noviembre de 1929 por las filántropas Lillie P. Bliss, Mary Quinn Sullivan y Abby Aldrich Rockefeller. Su misión era \"ayudar a la gente a entender, utilizar y disfrutar de las artes visuales de nuestro tiempo\". Inicialmente, el museo abrió en un piso de oficinas en Manhattan, pero debido a la gran respuesta del público, se mudó varias veces a espacios más grandes hasta establecerse en su ubicación actual en la calle 53 en 1939."
                ),
                Store(
                    id = 5,
                    name = "Museo Nacional del Prado",
                    address = "P.º del Prado, 11, Retiro, 28014 Madrid, España",
                    officeHours = "Lunes a Sabado desde las 10:00 a las 20:00, Domingo desde las 10:00 a las 19:00",
                    photo = "https://imgcdn.bokun.tools/307c67f3-fcd9-4d32-86a0-546a2a43f975.jpeg?1623188688",
                    history = "El Museo del Prado fue inaugurado el 19 de noviembre de 1819 por iniciativa del rey Fernando VII, quien, junto a su esposa, la reina María Isabel de Braganza, decidió transformar el edificio en un espacio para exhibir las colecciones reales. Diseñado originalmente por el arquitecto Juan de Villanueva como un Gabinete de Ciencias Naturales, el edificio finalmente se destinó a albergar las obras de arte más valiosas de la monarquía española."
                ),
                Store(
                    id = 6,
                    name = "Galleria dell’Accademia",
                    address = "Via Ricasoli, 58/60, 50129 Firenze FI, Italia",
                    officeHours = "Martes a Domingos desde las 8:15 a las 18:20",
                    photo = "https://images.prismic.io/mystique/fdb7afa2-28cf-4723-9816-f6deff523f5c_accademia+7.jpg?auto=compress,format",
                    history = "La Academia de Artes del Diseño fue fundada en 1563 por Cosme I de Médici. El Gran Duque de Toscana, Leopoldo de Habsburgo-Lorena, reformuló en 1784 la institución en la Academia de Bellas Artes, cuya sede se trasladó en 1873 al lugar donde se emplazó la estatua de David, inicialmente expuesta en la Plaza de la Señoría, una vez que estuvo terminada la Tribuna diseñada por el arquitecto Emilio De Fabris"
                ),
                Store(
                    id = 7,
                    name = "Μουσείο Ακρόπολης",
                    address = "Dionysiou Areopagitou 15, Athina 117 42, Grecia",
                    officeHours = "Lunes a Jueves desde las 9:00 a las 17:00, Viernes desde las 9:00 a las 22:00 y Sabado y Domingo desde las 21:00 a las 20:00",
                    photo = "https://etniasdelmundo.com/wp-content/uploads/2020/07/MUSEO-DE-LA-ACROPOLIS-10.jpg",
                    history = "Museo de la Acrópolis Después de la retirada de los turcos de la acrópolis en 1833, los primeros descubrimientos arqueológicos se almacenaron en una cisterna, sita al oeste del Partenón. En 1834 se publicó una Ley de Antigüedades y Documentos que fue el primer soporte teórico para la creación del Museo de la Acrópolis al proponer la creación de un museo en la acrópolis que no perjudicara visualmente el sitio arqueológico. Posteriormente, entre los años 1865 y 1874, el arquitecto Panages Kalkos construyó el museo. El museo fue ampliado en 1888 para albergar las obras descubiertas en las excavaciones de 1866-1889. Tras la Segunda Guerra Mundial fue derribado parte del edificio inicial y luego, durante los años 1950, el edificio fue modernizado por el arquitecto Patroklos Karantinos."
                ),
                Store(
                    id = 8,
                    name = "秦始皇帝陵博物院",
                    address = "97MJ+Q5X Emperor Qinshihuang's Mausoleum Site Museum, Wangjian Rd, Lintong District, Xi'An, Shaanxi, China, 710611",
                    officeHours = "Lunes a Domingo desde las 8:30 a las 17:00",
                    photo = "https://historia.nationalgeographic.com.es/medio/2023/08/03/guerreros-para-el-mas-alla_5c484ea0_230803111733_1280x850.jpg",
                    history = "Los Guerreros de Terracota en Xi'an, conocidos como la octava maravilla del mundo, ahora es un museo para mostrar los guerreros y caballos de terracota que se hicieron en la dinastía Qin. Los guerreros de terracota han vigilado el mausoleo de Qin Shi Huang durante más de 2000 años. En 1987, el Mausoleo de Qin Shi Huang y guerreros de terracota fueron aprobados por la UNESCO en la Lista del Patrimonio Mundial."
                ),
                Store(
                    id = 9,
                    name = "المتحف المصري الكبير",
                    address = "The Grand Egyptian Museum, Kafr Nassar, Al Haram, Giza Governorate 3513204, Egipto",
                    officeHours = "Domingo a Martes y Jueves y Viernes desde las 9:00 a las 18:00, Sabado y Miercoles desde las 9:00 a las 21:00",
                    photo = "https://khabars7.com/wp-content/uploads/2025/11/%D8%A3%D8%B3%D8%B9%D8%A7%D8%B1-%D8%AA%D8%B0%D8%A7%D9%83%D8%B1-%D8%A7%D9%84%D9%85%D8%AA%D8%AD%D9%81-%D8%A7%D9%84%D9%85%D8%B5%D8%B1%D9%8A-%D8%A7%D9%84%D9%83%D8%A8%D9%8A%D8%B1.webp",
                    history = "La idea de construir el Gran Museo de Egipto fue anunciada en 1992, aunque la construcción comenzó en 2005 y se concluyó en 2023 con un coste de mil millones de dólares. Su inauguración oficial, tras varios retrasos, se realizó el 1 de noviembre de 2025. El museo alberga una colección de artefactos egipcios desde el período predinástico hasta el Egipto copto, con un volumen de 100.000 piezas del Antiguo Egipto, incluyendo 20.000 que nunca han sido expuestas al público, como la colección al completo, de 5.398 piezas, del faraón Tutankamón en un mismo lugar. La colección de Tutankamón se exhibe en una zona de 7.500 metros cuadrados. Asimismo, algunas piezas nunca exhibidas son la segunda barca solar de Keops, cuya restauración costó 5 millones de dólares, la colección de la reina Hetepheres (madre de Jufu) y la colección de Yuya y Tuyu."
                ),
                Store(
                    id = 10,
                    name = "Kunsthistorisches Museum Wien",
                    address = "Maria-Theresien-Platz, 1010 Wien, Austria",
                    officeHours = "Viernes a Miercoles desde las 10:00 a las 18:00",
                    photo = "https://www.viajaraviena.com/wp-content/uploads/museo-historia-arte-viena.jpg",
                    history = "El Museo de Historia del Arte se inauguró en 1891 al mismo tiempo que el Museo de Historia Natural (Naturhistorisches Museum) por el emperador Francisco José I de Austria-Hungría. Los dos museos tienen exteriores idénticos y están uno frente a otro flanqueando la Plaza de María Teresa. Ambos edificios fueron erigidos entre 1872 y 1891 de acuerdo a los planos diseñados por Gottfried Semper y Karl Freiherr von Hasenauer."
                ),
            )
        }
        listStore = response

        return flowOf(response)
    }

    suspend fun getStoreById(id: Int) : StateFlow<Store?> {
        val data: MutableStateFlow<Store?> = MutableStateFlow(null)
        getStoreList().collect() {
            list -> val store = list.find {
                it.id == id
            }
            data.value = store
        }
        return data
    }
}
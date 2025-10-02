package torres.victor.popcornfactory

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private val peliculas = ArrayList<Pelicula>()
    private val series = ArrayList<Serie>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val recyclerPeliculas = findViewById<RecyclerView>(R.id.recyclerPeliculas)
        val recyclerSeries = findViewById<RecyclerView>(R.id.recyclerSeries)

        cargarPeliculas()
        cargarSeries()

        recyclerPeliculas.layoutManager = GridLayoutManager(this, 3)
        recyclerSeries.layoutManager = GridLayoutManager(this, 3)

        recyclerPeliculas.adapter = PeliculaAdapter(this, peliculas)
        recyclerSeries.adapter = SerieAdapter(this, series)
    }

    fun cargarPeliculas() {
        peliculas.add(
            Pelicula(
                "Bones",
                R.drawable.bones,
                R.drawable.bonesheader,
                "Dr. Temperance Brennan is a brilliant, but lonely, anthropologist..."
            )
        )
        peliculas.add(
            Pelicula(
                "Dr. House",
                R.drawable.drhouse,
                R.drawable.drhouse,
                "The series follows the life of anti-social, witty, and arrogant doctor House..."
            )
        )
        peliculas.add(
            Pelicula(
                "Big Hero 6",
                R.drawable.bighero6,
                R.drawable.headerbighero6,
                "When a devastating event befalls the city of San Fransokyo..."
            )
        )
        peliculas.add(
            Pelicula(
                "Dr. Who",
                R.drawable.drwho,
                R.drawable.drwhoheader,
                "Traveling across time and space, the immortal time-lord known as 'The Doctor'..."
            )
        )
        peliculas.add(
            Pelicula(
                "Friends",
                R.drawable.friends,
                R.drawable.friendsheader,
                "Six friends living in New York experience romance, fights, laughs, tears..."
            )
        )
        peliculas.add(
            Pelicula(
                "Inception",
                R.drawable.inception,
                R.drawable.inceptionheader,
                "Dom Cobb is a skilled thief, the best at stealing secrets from the subconscious..."
            )
        )
        peliculas.add(
            Pelicula(
                "Leap Year",
                R.drawable.leapyear,
                R.drawable.leapyearheader,
                "A woman plans to propose to her boyfriend on Leap Day, but things go wrong..."
            )
        )
        peliculas.add(
            Pelicula(
                "Toy Story",
                R.drawable.toystory,
                R.drawable.toystoryheader,
                "When Buzz Lightyear replaces Woody as Andy’s favorite toy..."
            )
        )
        peliculas.add(
            Pelicula(
                "Smallville",
                R.drawable.smallville,
                R.drawable.smallvilleheader,
                "Clark Kent’s miraculous rescues spark suspicions in Smallville..."
            )
        )
    }

    fun cargarSeries() {
        series.add(
            Serie(
                "Bones",
                R.drawable.bones,
                R.drawable.bonesheader,
                "Dr. Temperance Brennan is a brilliant, but lonely, anthropologist..."
            )
        )
        series.add(
            Serie(
                "Dr. House",
                R.drawable.drhouse,
                R.drawable.drhouse,
                "The series follows the life of anti-social, witty, and arrogant doctor House..."
            )
        )
        series.add(
            Serie(
                "Big Hero 6",
                R.drawable.bighero6,
                R.drawable.headerbighero6,
                "When a devastating event befalls the city of San Fransokyo..."
            )
        )
        series.add(
            Serie(
                "Dr. Who",
                R.drawable.drwho,
                R.drawable.drwhoheader,
                "Traveling across time and space, the immortal time-lord known as 'The Doctor'..."
            )
        )
        series.add(
            Serie(
                "Friends",
                R.drawable.friends,
                R.drawable.friendsheader,
                "Six friends living in New York experience romance, fights, laughs, tears..."
            )
        )
        series.add(
            Serie(
                "Inception",
                R.drawable.inception,
                R.drawable.inceptionheader,
                "Dom Cobb is a skilled thief, the best at stealing secrets from the subconscious..."
            )
        )
        series.add(
            Serie(
                "Leap Year",
                R.drawable.leapyear,
                R.drawable.leapyearheader,
                "A woman plans to propose to her boyfriend on Leap Day, but things go wrong..."
            )
        )
        series.add(
            Serie(
                "Toy Story",
                R.drawable.toystory,
                R.drawable.toystoryheader,
                "When Buzz Lightyear replaces Woody as Andy’s favorite toy..."
            )
        )
        series.add(
            Serie(
                "Smallville",
                R.drawable.smallville,
                R.drawable.smallvilleheader,
                "Clark Kent’s miraculous rescues spark suspicions in Smallville..."
            )
        )
    }

    class PeliculaAdapter(
        private val context: Context,
        private val peliculas: ArrayList<Pelicula>
    ) : RecyclerView.Adapter<PeliculaAdapter.PeliculaViewHolder>() {

        inner class PeliculaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val imagen: ImageView = itemView.findViewById(R.id.iv_pelicula)
            val titulo: TextView = itemView.findViewById(R.id.tv_nombre_pelicula)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PeliculaViewHolder {
            val view = LayoutInflater.from(context).inflate(R.layout.pelicula, parent, false)
            return PeliculaViewHolder(view)
        }

        override fun onBindViewHolder(holder: PeliculaViewHolder, position: Int) {
            val pelicula = peliculas[position]
            holder.imagen.setImageResource(pelicula.image)
            holder.titulo.text = pelicula.titulo

            holder.imagen.setOnClickListener {
                val intent = Intent(context, DetallePelicula::class.java).apply {
                    putExtra("titulo", pelicula.titulo)
                    putExtra("image", pelicula.image)
                    putExtra("header", pelicula.header)
                    putExtra("sinopsis", pelicula.sinopsis)
                }
                context.startActivity(intent)
            }
        }

        override fun getItemCount(): Int = peliculas.size
    }

    class SerieAdapter(
        private val context: Context,
        private val series: ArrayList<Serie>
    ) : RecyclerView.Adapter<SerieAdapter.SerieViewHolder>() {

        inner class SerieViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            val imagen: ImageView = itemView.findViewById(R.id.iv_pelicula)
            val titulo: TextView = itemView.findViewById(R.id.tv_nombre_pelicula)
        }

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): SerieViewHolder {
            val view = LayoutInflater.from(context).inflate(R.layout.pelicula, parent, false)
            return SerieViewHolder(view)
        }

        override fun onBindViewHolder(holder: SerieViewHolder, position: Int) {
            val serie = series[position]
            holder.imagen.setImageResource(serie.image)
            holder.titulo.text = serie.titulo

            holder.imagen.setOnClickListener {
                val intent = Intent(context, DetallePelicula::class.java).apply {
                    putExtra("titulo", serie.titulo)
                    putExtra("image", serie.image)
                    putExtra("header", serie.header)
                    putExtra("sinopsis", serie.sinopsis)
                }
                context.startActivity(intent)
            }
        }

        override fun getItemCount(): Int = series.size
    }
}

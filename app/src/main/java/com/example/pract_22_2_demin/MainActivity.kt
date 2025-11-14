package com.example.pract_22_2_demin

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import com.google.gson.JsonArray
import okhttp3.OkHttp
import okhttp3.Request
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.GlobalScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import org.json.JSONArray
import org.json.JSONObject
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class MainActivity : AppCompatActivity() {
    lateinit var textView: TextView
    lateinit var button: Button
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        textView=findViewById(R.id.Text)
        button=findViewById(R.id.Button)
        button.setOnClickListener{
            click()
        }
    }

    private  suspend fun connect():String{
        return withContext(Dispatchers.IO) {
            try {
                val request = Request.Builder()
                    .url("https://api.poiskkino.dev/v1.4/movie/search?page=1&limit=10&query=%D0%B4%D0%BE%D0%BC%D0%BE%D0%B2%D0%BE%D0%B9")
                    .addHeader("X-API-KEY", "JVGWW5W-QMG4RD1-M15XJCS-9RM4R32")
                    .build()
                val client = OkHttpClient()
                client.newCall(request).execute().use { response ->
                    if (!response.isSuccessful) {
                        throw Exception("HTTP error ${response.code}")

                    }
                    response.body?.string() ?: throw Exception("Empety resonse")
                }
            }
            catch (e:Exception){
                Log.e("API_ERROR","Connection Failed",e)
                "Error: ${e.message}"
            }
        }
    }

    fun click(){
        GlobalScope.launch(Dispatchers.Main) {
            try {
                val result = connect()
                val obj = JSONObject(result)
                val main:JSONArray = obj.getJSONArray("docs")
                val name = main.getJSONObject(0).getInt("year")
                textView.text=name.toString();


            }
            catch (e:Exception){
                textView.text = "He Выполнено!"
            }
        }
    }
}
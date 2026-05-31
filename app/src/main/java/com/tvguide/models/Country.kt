package com.tvguide.models

import android.content.Context
import com.google.gson.Gson
import com.google.gson.annotations.SerializedName
import java.io.InputStreamReader

/**
 * Data class representing a country
 */
data class Country(
    @SerializedName("code")
    val code: String,
    
    @SerializedName("name")
    val name: String,
    
    @SerializedName("flag")
    val flag: String,
    
    @SerializedName("region")
    val region: String
) {
    override fun toString(): String = "$flag $name"
}

/**
 * Wrapper class for countries JSON structure
 */
data class CountriesWrapper(
    @SerializedName("countries")
    val countries: List<Country>
)

/**
 * Repository for managing countries data
 */
class CountryRepository(private val context: Context) {
    
    private var cachedCountries: List<Country>? = null
    
    /**
     * Load all countries from JSON resource file
     */
    fun getAllCountries(): List<Country> {
        if (cachedCountries != null) {
            return cachedCountries!!
        }
        
        return try {
            val inputStream = context.resources.openRawResource(
                context.resources.getIdentifier(
                    "countries",
                    "raw",
                    context.packageName
                )
            )
            
            val reader = InputStreamReader(inputStream)
            val gson = Gson()
            val wrapper = gson.fromJson(reader, CountriesWrapper::class.java)
            
            reader.close()
            inputStream.close()
            
            wrapper.countries.also { cachedCountries = it }
        } catch (e: Exception) {
            e.printStackTrace()
            emptyList()
        }
    }
    
    /**
     * Get a country by its ISO code
     */
    fun getCountryByCode(code: String): Country? {
        return getAllCountries().firstOrNull { it.code.equals(code, ignoreCase = true) }
    }
    
    /**
     * Get a country by its name
     */
    fun getCountryByName(name: String): Country? {
        return getAllCountries().firstOrNull { it.name.equals(name, ignoreCase = true) }
    }
    
    /**
     * Get all countries in a specific region
     */
    fun getCountriesByRegion(region: String): List<Country> {
        return getAllCountries().filter { it.region.equals(region, ignoreCase = true) }
    }
    
    /**
     * Get all unique regions
     */
    fun getAllRegions(): List<String> {
        return getAllCountries()
            .map { it.region }
            .distinct()
            .sorted()
    }
    
    /**
     * Search countries by name or code
     */
    fun searchCountries(query: String): List<Country> {
        val lowerQuery = query.lowercase()
        return getAllCountries().filter { country ->
            country.name.lowercase().contains(lowerQuery) ||
            country.code.lowercase().contains(lowerQuery)
        }
    }
}

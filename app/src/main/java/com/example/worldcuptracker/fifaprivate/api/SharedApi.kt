package com.example.worldcuptracker.fifaprivate.api

import kotlinx.serialization.Serializable
import kotlinx.serialization.SerialName
import kotlinx.serialization.json.JsonElement

@Serializable
data class LocalizedText(
    @SerialName("Locale") val locale: String? = null,
    @SerialName("Description") val description: String? = null
)

@Serializable
data class Stadium(
    @SerialName("IdStadium") val idStadium: String? = null,
    @SerialName("Name") val name: List<LocalizedText>? = null,
    @SerialName("Capacity") val capacity: Int? = null,
    @SerialName("WebAddress") val webAddress: String? = null,
    @SerialName("Built") val built: Int? = null,
    @SerialName("Roof") val roof: Boolean? = null,
    @SerialName("Turf") val turf: String? = null,
    @SerialName("IdCity") val idCity: String? = null,
    @SerialName("CityName") val cityName: List<LocalizedText>? = null,
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("PostalCode") val postalCode: String? = null,
    @SerialName("Street") val street: String? = null,
    @SerialName("Email") val email: String? = null,
    @SerialName("Fax") val fax: String? = null,
    @SerialName("Phone") val phone: String? = null,
    @SerialName("AffiliationCountry") val affiliationCountry: String? = null,
    @SerialName("AffiliationRegion") val affiliationRegion: String? = null,
    @SerialName("Latitude") val latitude: Double? = null,
    @SerialName("Longitude") val longitude: Double? = null,
    @SerialName("Length") val length: Int? = null,
    @SerialName("Width") val width: Int? = null,
    @SerialName("Properties") val properties: Map<String, JsonElement>? = null,
    @SerialName("IsUpdateable") val isUpdateable: Boolean? = null
)

@Serializable
data class MatchOfficial(
    @SerialName("IdCountry") val idCountry: String? = null,
    @SerialName("OfficialId") val officialId: String? = null,
    @SerialName("NameShort") val nameShort: List<LocalizedText>? = null,
    @SerialName("Name") val name: List<LocalizedText>? = null,
    @SerialName("OfficialType") val officialType: Int? = null,
    @SerialName("TypeLocalized") val typeLocalized: List<LocalizedText>? = null
)

@Serializable
data class WeatherInfo(
    @SerialName("Humidity") val humidity: Int? = null,
    @SerialName("Temperature") val temperature: Double? = null,
    @SerialName("WindSpeed") val windSpeed: Double? = null,
    @SerialName("Type") val type: Int? = null,
    @SerialName("TypeLocalized") val typeLocalized: List<LocalizedText>? = null
)
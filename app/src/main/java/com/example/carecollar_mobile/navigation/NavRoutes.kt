package com.example.carecollar_mobile.navigation

object NavRoutes {
    const val SPLASH = "splash"
    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"
    const val ADD_PET = "add_pet"
    const val PET_DETAIL = "pet/{petId}"
    const val EDIT_PET = "pet/{petId}/edit"
    const val COLLARS = "pet/{petId}/collars"
    const val THRESHOLDS = "pet/{petId}/thresholds"
    const val HEALTH = "health/{collarId}"
    const val MAP = "map/{collarId}"

    fun petDetail(petId: String) = "pet/$petId"
    fun editPet(petId: String) = "pet/$petId/edit"
    fun collars(petId: String) = "pet/$petId/collars"
    fun thresholds(petId: String) = "pet/$petId/thresholds"
    fun health(collarId: String) = "health/$collarId"
    fun map(collarId: String) = "map/$collarId"
}

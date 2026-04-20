package com.example.turkcellintro.di

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseClient
{
    val supabaseClient = createSupabaseClient(
        supabaseUrl = "https://dtwnevujdtohhklrpkcc.supabase.co", // TODO: local.properties'den gelmeli
        supabaseKey = "sb_publishable_07KFt0VYg9MxKT-ZWZxImg_qogs1Obb"
    ) {
        install(Postgrest)
    }
}
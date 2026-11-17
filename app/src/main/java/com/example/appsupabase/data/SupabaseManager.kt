package com.example.appsupabase.data

import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

object SupabaseManager {
    val client = createSupabaseClient(
        supabaseUrl = "https://srhxtcckcwvfunxrwjiu.supabase.co",
        supabaseKey = "sb_publishable_3YpjRVHUbB_WBvfJNXXMSg_-eDBuhLu"
    ) {
        install(Postgrest)
    }
}
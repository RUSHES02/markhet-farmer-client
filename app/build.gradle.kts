import org.gradle.kotlin.dsl.android
import java.util.Properties

plugins {
	alias(libs.plugins.android.application)
	alias(libs.plugins.kotlin.android)
	alias(libs.plugins.kotlin.compose)
	alias(libs.plugins.kotlin.serialization)
	alias(libs.plugins.google.gms.google.services)
	id("kotlin-kapt")
	alias(libs.plugins.google.firebase.crashlytics)
}

android {
	namespace = "enp.oneroot.farmerMarketplace"
	compileSdk = 36
//	androidResources {
//		generateLocaleConfig = true
//	}
	signingConfigs {
		create("release") {
			storeFile = file("C:\\Users\\Abhijaan\\Downloads\\markhet-farmer-v95rpn-keystore\\markhet-farmer-v95rpn-keystore\\markhet-farmer-v95rpn-keystore.jks") // Path to your keystore file
			storePassword = "6a54208dd3d21b2f5ef92d8246268a57" // Keystore password
			keyAlias = "markhet-farmer-v95rpn" // Key alias
			keyPassword = "6a54208dd3d21b2f5ef92d8246268a57" // Key password
		}
	}
	
	bundle{
		language {
			enableSplit = true
		}
	}
	
	defaultConfig {
		applicationId = "enp.oneroot.farmerMarketplace"
		minSdk = 27
		targetSdk = 36
		versionCode = 50
		
		versionName = "2.2.0"
		
		testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
		vectorDrawables {
			useSupportLibrary = true
		}
//		resourceConfigurations += arrayOf("en", "hi", "kn", "ta")
		
		android.buildFeatures.buildConfig = true
		val properties = Properties()
		properties.load(project.rootProject.file("local.properties").inputStream())
		buildConfigField("String", "MAPS_API_KEY", "\"${properties.getProperty("MAPS_API_KEY")}\"")
		buildConfigField("String", "PINCODE_URL", "\"${properties.getProperty("PINCODE_URL")}\"")
		buildConfigField("String", "CUS_SER", "\"${properties.getProperty("CUS_SER")}\"")
	}
	
	buildTypes {
		debug {
			val properties = Properties()
			properties.load(project.rootProject.file("local.properties").inputStream())
			buildConfigField("String", "BASE_URL", "\"${properties.getProperty("DEV_URL")}\"")
			buildConfigField("String", "MIXPANEL", "\"${properties.getProperty("MIXPANEL")}\"")
			buildConfigField("Boolean", "IS_DEBUG_BUILD", "true")

			manifestPlaceholders["clevertap_acc_id"] = properties.getProperty("DEBUG_CT_ACC_ID")
			manifestPlaceholders["clevertap_token"] = properties.getProperty("DEBUG_CT_TOKEN")
		}
		release {
			val properties = Properties()
			properties.load(project.rootProject.file("local.properties").inputStream())
			buildConfigField("String", "BASE_URL", "\"${properties.getProperty("PROD_URL")}\"")
			buildConfigField("String", "MIXPANEL", "\"${properties.getProperty("PROD_MIXPANEL")}\"")
			buildConfigField("Boolean", "IS_DEBUG_BUILD", "false")

			manifestPlaceholders["clevertap_acc_id"] = properties.getProperty("RELEASE_CT_ACC_ID")
			manifestPlaceholders["clevertap_token"] = properties.getProperty("RELEASE_CT_TOKEN")
			isMinifyEnabled = true
//			isShrinkResources = true
			proguardFiles(
				getDefaultProguardFile("proguard-android-optimize.txt"),
				"proguard-rules.pro"
			)
			signingConfig = signingConfigs.getByName("release")
		}
	}
	compileOptions {
		sourceCompatibility = JavaVersion.VERSION_11
		targetCompatibility = JavaVersion.VERSION_11
	}
	kotlinOptions {
		jvmTarget = "11"
	}
	buildFeatures {
		compose = true
	}
}

dependencies {
	
	implementation(libs.androidx.core.ktx)
	implementation(libs.androidx.lifecycle.runtime.ktx)
	implementation(libs.androidx.activity.compose)
	implementation(platform(libs.androidx.compose.bom))
	implementation(libs.androidx.ui)
	implementation(libs.androidx.ui.graphics)
	implementation(libs.androidx.ui.tooling.preview)
	implementation(libs.androidx.material3)
	implementation(libs.firebase.messaging)
	implementation(libs.androidx.runner)
	implementation(libs.firebase.crashlytics)
	implementation(libs.firebase.firestore)
	testImplementation(libs.junit)
	androidTestImplementation(libs.androidx.junit)
	androidTestImplementation(libs.androidx.espresso.core)
	androidTestImplementation(platform(libs.androidx.compose.bom))
	androidTestImplementation(libs.androidx.ui.test.junit4)
	debugImplementation(libs.androidx.ui.tooling)
	debugImplementation(libs.androidx.ui.test.manifest)
	//koin
	implementation(libs.bundles.koin)
	//ktor
	implementation(libs.bundles.ktor)
	//icons
	implementation(libs.compose.material.icons.extended)
	//coil
	implementation(libs.coil.compose)
	implementation(libs.coil.network.okhttp)
	//type safe navigation compose
	implementation(libs.androidx.navigation.compose)
	//kotlinx serialization
	implementation(libs.kotlinx.serialization.json)
	//lifecycle viewModel
	implementation(libs.androidx.lifecycle.viewmodel)
	//google play
	implementation(libs.play.services.auth)
	implementation(libs.play.services.location)
	//maps
	implementation(libs.play.services.maps)
	implementation(libs.maps.compose)
	//pagination
	implementation(libs.androidx.paging.runtime)
	implementation(libs.paging.compose)
	//acomponist
	implementation(libs.accompanist.permissions)
	//room
	implementation(libs.bundles.room)
	kapt(libs.androidx.room.compiler)
	//gson
	implementation(libs.gson)
	//material
	implementation(libs.androidx.material)
	//mixpanel
	implementation(libs.mixpanel.android)
	//in app updates
	implementation(libs.app.update)
	implementation(libs.app.update.ktx)
	//clervertap
//	implementation(libs.clevertap.hms.sdk)
	implementation(libs.clevertap.android.sdk)
}
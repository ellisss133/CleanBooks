package com.example.app.architecture

import com.lemonappdev.konsist.api.Konsist
import com.lemonappdev.konsist.api.ext.list.withNameEndingWith
import com.lemonappdev.konsist.api.ext.list.withPackage
import com.lemonappdev.konsist.api.verify.assertTrue
import com.lemonappdev.konsist.api.verify.assertFalse
import org.junit.Test

class ArchitectureTest {

    @Test
    fun `domain classes do not import android framework`() {
        Konsist
            .scopeFromModule("domain")
            .files
            .assertTrue {
                it.imports.none { imp ->
                    imp.name.startsWith("android.") ||
                    imp.name.startsWith("androidx.")
                }
            }
    }

    @Test
    fun `data classes do not import UI components`() {
        Konsist
            .scopeFromModule("data")
            .files
            .assertFalse {
                it.imports.any { imp ->
                    imp.name.startsWith("androidx.compose") ||
                    imp.name.startsWith("androidx.fragment") ||
                    imp.name.contains(".ui.")
                }
            }
    }

    @Test
    fun `use cases reside only in domain module`() {
        Konsist
            .scopeFromProduction()
            .classes()
            .withNameEndingWith("UseCase")
            .assertTrue {
                it.packagee?.name?.startsWith("com.example.domain") == true
            }
    }

    @Test
    fun `repository interfaces are declared in domain layer`() {
        Konsist
            .scopeFromModule("domain")
            .interfaces()
            .withNameEndingWith("Repository")
            .assertTrue {
                it.packagee?.name?.contains("domain.repository") == true
            }
    }

    @Test
    fun `repository implementations are in data layer`() {
        Konsist
            .scopeFromProduction()
            .classes()
            .withNameEndingWith("RepositoryImpl")
            .assertTrue {
                it.packagee?.name?.startsWith("com.example.data") == true
            }
    }

    @Test
    fun `view models reside in presentation layer`() {
        Konsist
            .scopeFromProduction()
            .classes()
            .withNameEndingWith("ViewModel")
            .assertTrue {
                it.packagee?.name?.startsWith("com.example.presentation") == true
            }
    }

    @Test
    fun `presentation does not depend on data layer directly`() {
        Konsist
            .scopeFromModule("presentation")
            .files
            .assertFalse {
                it.imports.any { imp ->
                    imp.name.startsWith("com.example.data")
                }
            }
    }

    @Test
    fun `use cases have single public invoke method`() {
        Konsist
            .scopeFromModule("domain")
            .classes()
            .withNameEndingWith("UseCase")
            .assertTrue { clazz ->
                val publicFunctions = clazz.functions()
                    .filter { it.hasPublicOrDefaultModifier }
                publicFunctions.size == 1 &&
                publicFunctions.first().name == "invoke"
            }
    }

    @Test
    fun `domain models are data classes or sealed classes`() {
        Konsist
            .scopeFromModule("domain")
            .classes()
            .withPackage("com.example.domain.model")
            .assertTrue {
                it.hasDataModifier || it.hasSealedModifier
            }
    }

    @Test
    fun `HiltViewModel annotation is only in presentation`() {
        Konsist
            .scopeFromProduction()
            .classes()
            .assertTrue { clazz ->
                val hasHiltViewModel = clazz.annotations
                    .any { it.name == "HiltViewModel" }
                if (hasHiltViewModel) {
                    clazz.packagee?.name?.startsWith("com.example.presentation") == true
                } else {
                    true
                }
            }
    }
}

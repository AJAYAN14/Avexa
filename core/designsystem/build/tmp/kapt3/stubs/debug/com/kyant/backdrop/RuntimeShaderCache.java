package com.kyant.backdrop;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\b\u0001\u0010\u0006\u001a\u00020\u0005H&\u0082\u0001\u0003\u0007\b\t\u00a8\u0006\n\u00c0\u0006\u0003"}, d2 = {"Lcom/kyant/backdrop/RuntimeShaderCache;", "", "obtainRuntimeShader", "Lcom/kyant/backdrop/RuntimeShader;", "key", "", "string", "Lcom/kyant/backdrop/BackdropEffectScope;", "Lcom/kyant/backdrop/BackdropEffectScopeImpl;", "Lcom/kyant/backdrop/RuntimeShaderCacheImpl;", "designsystem_debug"})
public abstract interface RuntimeShaderCache {
    
    @org.jetbrains.annotations.NotNull()
    public abstract com.kyant.backdrop.RuntimeShader obtainRuntimeShader(@org.jetbrains.annotations.NotNull()
    java.lang.String key, @org.intellij.lang.annotations.Language(value = "AGSL")
    @org.jetbrains.annotations.NotNull()
    java.lang.String string);
}
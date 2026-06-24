package com.kyant.backdrop;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b \u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010&\u001a\u00020\'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020)H\u0016J\u000e\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.J\u001f\u0010/\u001a\u0002002\u0017\u00101\u001a\u0013\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020002\u00a2\u0006\u0002\b3J\u0006\u00104\u001a\u000200R\u001a\u0010\u0005\u001a\u00020\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR\u001c\u0010\u000e\u001a\u00020\u000fX\u0096\u000e\u00a2\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0015\u001a\u00020\u0016X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001b\u001a\u00020\u0006X\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR\u001c\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0096\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00065"}, d2 = {"Lcom/kyant/backdrop/BackdropEffectScopeImpl;", "Lcom/kyant/backdrop/BackdropEffectScope;", "Lcom/kyant/backdrop/RuntimeShaderCache;", "<init>", "()V", "density", "", "getDensity", "()F", "setDensity", "(F)V", "fontScale", "getFontScale", "setFontScale", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "setSize-uvyYCjk", "(J)V", "J", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "padding", "getPadding", "setPadding", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "runtimeShaderCache", "Lcom/kyant/backdrop/RuntimeShaderCacheImpl;", "obtainRuntimeShader", "Lcom/kyant/backdrop/RuntimeShader;", "key", "", "string", "update", "", "scope", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "apply", "", "effects", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "reset", "designsystem_debug"})
public abstract class BackdropEffectScopeImpl implements com.kyant.backdrop.BackdropEffectScope, com.kyant.backdrop.RuntimeShaderCache {
    private float density = 1.0F;
    private float fontScale = 1.0F;
    private long size;
    @org.jetbrains.annotations.NotNull()
    private androidx.compose.ui.unit.LayoutDirection layoutDirection = androidx.compose.ui.unit.LayoutDirection.Ltr;
    private float padding = 0.0F;
    @org.jetbrains.annotations.Nullable()
    private androidx.compose.ui.graphics.RenderEffect renderEffect;
    @org.jetbrains.annotations.NotNull()
    private final com.kyant.backdrop.RuntimeShaderCacheImpl runtimeShaderCache = null;
    
    public BackdropEffectScopeImpl() {
        super();
    }
    
    @java.lang.Override()
    public float getDensity() {
        return 0.0F;
    }
    
    public void setDensity(float p0) {
    }
    
    @java.lang.Override()
    public float getFontScale() {
        return 0.0F;
    }
    
    public void setFontScale(float p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
        return null;
    }
    
    public void setLayoutDirection(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.unit.LayoutDirection p0) {
    }
    
    @java.lang.Override()
    public float getPadding() {
        return 0.0F;
    }
    
    @java.lang.Override()
    public void setPadding(float p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.Nullable()
    public androidx.compose.ui.graphics.RenderEffect getRenderEffect() {
        return null;
    }
    
    @java.lang.Override()
    public void setRenderEffect(@org.jetbrains.annotations.Nullable()
    androidx.compose.ui.graphics.RenderEffect p0) {
    }
    
    @java.lang.Override()
    @org.jetbrains.annotations.NotNull()
    public com.kyant.backdrop.RuntimeShader obtainRuntimeShader(@org.jetbrains.annotations.NotNull()
    java.lang.String key, @org.jetbrains.annotations.NotNull()
    java.lang.String string) {
        return null;
    }
    
    public final boolean update(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.drawscope.DrawScope scope) {
        return false;
    }
    
    public final void apply(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super com.kyant.backdrop.BackdropEffectScope, kotlin.Unit> effects) {
    }
    
    public final void reset() {
    }
    
    @java.lang.Override()
    @androidx.compose.runtime.Stable()
    @org.jetbrains.annotations.NotNull()
    public androidx.compose.ui.geometry.Rect toRect(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.unit.DpRect $this$toRect) {
        return null;
    }
}
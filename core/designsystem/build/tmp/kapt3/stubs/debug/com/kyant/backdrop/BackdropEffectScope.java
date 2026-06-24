package com.kyant.backdrop;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u00012\u00020\u0002R\u0012\u0010\u0003\u001a\u00020\u0004X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0012\u0010\u0007\u001a\u00020\bX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\fX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u000f\u001a\u00020\u0010X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u00a6\u000e\u00a2\u0006\f\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a\u0082\u0001\u0001\u001b\u00a8\u0006\u001c\u00c0\u0006\u0003"}, d2 = {"Lcom/kyant/backdrop/BackdropEffectScope;", "Landroidx/compose/ui/unit/Density;", "Lcom/kyant/backdrop/RuntimeShaderCache;", "size", "Landroidx/compose/ui/geometry/Size;", "getSize-NH-jbRc", "()J", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "()Landroidx/compose/ui/graphics/Shape;", "padding", "", "getPadding", "()F", "setPadding", "(F)V", "renderEffect", "Landroidx/compose/ui/graphics/RenderEffect;", "getRenderEffect", "()Landroidx/compose/ui/graphics/RenderEffect;", "setRenderEffect", "(Landroidx/compose/ui/graphics/RenderEffect;)V", "Lcom/kyant/backdrop/BackdropEffectScopeImpl;", "designsystem_debug"})
public abstract interface BackdropEffectScope extends androidx.compose.ui.unit.Density, com.kyant.backdrop.RuntimeShaderCache {
    
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.compose.ui.unit.LayoutDirection getLayoutDirection();
    
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.compose.ui.graphics.Shape getShape();
    
    public abstract float getPadding();
    
    public abstract void setPadding(float p0);
    
    @org.jetbrains.annotations.Nullable()
    public abstract androidx.compose.ui.graphics.RenderEffect getRenderEffect();
    
    public abstract void setRenderEffect(@org.jetbrains.annotations.Nullable()
    androidx.compose.ui.graphics.RenderEffect p0);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 3, xi = 48)
    public static final class DefaultImpls {
        
        @androidx.compose.runtime.Stable()
        @org.jetbrains.annotations.NotNull()
        @java.lang.Deprecated()
        public static androidx.compose.ui.geometry.Rect toRect(@org.jetbrains.annotations.NotNull()
        com.kyant.backdrop.BackdropEffectScope $this, @org.jetbrains.annotations.NotNull()
        androidx.compose.ui.unit.DpRect $receiver) {
            return null;
        }
    }
}
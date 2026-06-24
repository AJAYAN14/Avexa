package com.kyant.backdrop.backdrops;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\u0004\b\u0005\u0010\u0006J9\u0010\u000e\u001a\u00020\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u00142\u0019\u0010\u0015\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0016\u00a2\u0006\u0002\b\u0018H\u0016R\u0011\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0003\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0014\u0010\u000b\u001a\u00020\fX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\r\u00a8\u0006\u0019"}, d2 = {"Lcom/kyant/backdrop/backdrops/Combined3Backdrops;", "Lcom/kyant/backdrop/Backdrop;", "backdrop1", "backdrop2", "backdrop3", "<init>", "(Lcom/kyant/backdrop/Backdrop;Lcom/kyant/backdrop/Backdrop;Lcom/kyant/backdrop/Backdrop;)V", "getBackdrop1", "()Lcom/kyant/backdrop/Backdrop;", "getBackdrop2", "getBackdrop3", "isCoordinatesDependent", "", "()Z", "drawBackdrop", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "density", "Landroidx/compose/ui/unit/Density;", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "designsystem_debug"})
@androidx.compose.runtime.Immutable()
final class Combined3Backdrops implements com.kyant.backdrop.Backdrop {
    @org.jetbrains.annotations.NotNull()
    private final com.kyant.backdrop.Backdrop backdrop1 = null;
    @org.jetbrains.annotations.NotNull()
    private final com.kyant.backdrop.Backdrop backdrop2 = null;
    @org.jetbrains.annotations.NotNull()
    private final com.kyant.backdrop.Backdrop backdrop3 = null;
    private final boolean isCoordinatesDependent = false;
    
    public Combined3Backdrops(@org.jetbrains.annotations.NotNull()
    com.kyant.backdrop.Backdrop backdrop1, @org.jetbrains.annotations.NotNull()
    com.kyant.backdrop.Backdrop backdrop2, @org.jetbrains.annotations.NotNull()
    com.kyant.backdrop.Backdrop backdrop3) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kyant.backdrop.Backdrop getBackdrop1() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kyant.backdrop.Backdrop getBackdrop2() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kyant.backdrop.Backdrop getBackdrop3() {
        return null;
    }
    
    @java.lang.Override()
    public boolean isCoordinatesDependent() {
        return false;
    }
    
    @java.lang.Override()
    public void drawBackdrop(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.drawscope.DrawScope $this$drawBackdrop, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.unit.Density density, @org.jetbrains.annotations.Nullable()
    androidx.compose.ui.layout.LayoutCoordinates coordinates, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> layerBlock) {
    }
}
package com.kyant.backdrop.backdrops;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c3\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J9\u0010\u0007\u001a\u00020\b*\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\u0019\u0010\u000e\u001a\u0015\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b\u0018\u00010\u000f\u00a2\u0006\u0002\b\u0011H\u0016R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0006\u00a8\u0006\u0012"}, d2 = {"Lcom/kyant/backdrop/backdrops/EmptyBackdrop;", "Lcom/kyant/backdrop/Backdrop;", "<init>", "()V", "isCoordinatesDependent", "", "()Z", "drawBackdrop", "", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "density", "Landroidx/compose/ui/unit/Density;", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layerBlock", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "Lkotlin/ExtensionFunctionType;", "designsystem_debug"})
@androidx.compose.runtime.Immutable()
final class EmptyBackdrop implements com.kyant.backdrop.Backdrop {
    private static final boolean isCoordinatesDependent = false;
    @org.jetbrains.annotations.NotNull()
    public static final com.kyant.backdrop.backdrops.EmptyBackdrop INSTANCE = null;
    
    private EmptyBackdrop() {
        super();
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
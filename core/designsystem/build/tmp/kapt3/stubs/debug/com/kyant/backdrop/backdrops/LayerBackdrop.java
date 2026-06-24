package com.kyant.backdrop.backdrops;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B*\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0017\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0002\b\b\u00a2\u0006\u0004\b\t\u0010\nJ9\u0010\u001d\u001a\u00020\u0007*\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u00132\u0019\u0010\"\u001a\u0015\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0005\u00a2\u0006\u0002\b\bH\u0016J\b\u0010$\u001a\u00020\u001cH\u0002R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR%\u0010\u0004\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005\u00a2\u0006\u0002\b\bX\u0080\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u000f\u001a\u00020\u0010X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0011R/\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u00138@@@X\u0080\u008e\u0002\u00a2\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006%"}, d2 = {"Lcom/kyant/backdrop/backdrops/LayerBackdrop;", "Lcom/kyant/backdrop/Backdrop;", "graphicsLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "onDraw", "Lkotlin/Function1;", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "", "Lkotlin/ExtensionFunctionType;", "<init>", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/jvm/functions/Function1;)V", "getGraphicsLayer", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "getOnDraw$designsystem_debug", "()Lkotlin/jvm/functions/Function1;", "isCoordinatesDependent", "", "()Z", "<set-?>", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layerCoordinates", "getLayerCoordinates$designsystem_debug", "()Landroidx/compose/ui/layout/LayoutCoordinates;", "setLayerCoordinates$designsystem_debug", "(Landroidx/compose/ui/layout/LayoutCoordinates;)V", "layerCoordinates$delegate", "Landroidx/compose/runtime/MutableState;", "inverseLayerScope", "Lcom/kyant/backdrop/internal/InverseLayerScope;", "drawBackdrop", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "density", "Landroidx/compose/ui/unit/Density;", "coordinates", "layerBlock", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "obtainInverseLayerScope", "designsystem_debug"})
@androidx.compose.runtime.Stable()
public final class LayerBackdrop implements com.kyant.backdrop.Backdrop {
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.graphics.layer.GraphicsLayer graphicsLayer = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit> onDraw = null;
    private final boolean isCoordinatesDependent = true;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.runtime.MutableState layerCoordinates$delegate = null;
    @org.jetbrains.annotations.Nullable()
    private com.kyant.backdrop.internal.InverseLayerScope inverseLayerScope;
    
    public LayerBackdrop(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.layer.GraphicsLayer graphicsLayer, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit> onDraw) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.graphics.layer.GraphicsLayer getGraphicsLayer() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.jvm.functions.Function1<androidx.compose.ui.graphics.drawscope.ContentDrawScope, kotlin.Unit> getOnDraw$designsystem_debug() {
        return null;
    }
    
    @java.lang.Override()
    public boolean isCoordinatesDependent() {
        return false;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final androidx.compose.ui.layout.LayoutCoordinates getLayerCoordinates$designsystem_debug() {
        return null;
    }
    
    public final void setLayerCoordinates$designsystem_debug(@org.jetbrains.annotations.Nullable()
    androidx.compose.ui.layout.LayoutCoordinates p0) {
    }
    
    @java.lang.Override()
    public void drawBackdrop(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.drawscope.DrawScope $this$drawBackdrop, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.unit.Density density, @org.jetbrains.annotations.Nullable()
    androidx.compose.ui.layout.LayoutCoordinates coordinates, @org.jetbrains.annotations.Nullable()
    kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.GraphicsLayerScope, kotlin.Unit> layerBlock) {
    }
    
    private final com.kyant.backdrop.internal.InverseLayerScope obtainInverseLayerScope() {
        return null;
    }
}
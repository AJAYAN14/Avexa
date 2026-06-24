package com.kyant.backdrop.backdrops;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001BN\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012=\u0010\u0003\u001a9\u0012\u0004\u0012\u00020\u0005\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\b\b\u00a2\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\u0004\u00a2\u0006\u0002\b\b\u00a2\u0006\u0004\b\f\u0010\rJ9\u0010\u000b\u001a\u00020\u0007*\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\u0019\u0010\u0019\u001a\u0015\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u00a2\u0006\u0002\b\bH\u0016R\u0011\u0010\u0002\u001a\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fRH\u0010\u0003\u001a9\u0012\u0004\u0012\u00020\u0005\u0012$\u0012\"\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\b\b\u00a2\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\u0004\u00a2\u0006\u0002\b\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0014\u00a8\u0006\u001b"}, d2 = {"Lcom/kyant/backdrop/backdrops/Backdrop;", "Lcom/kyant/backdrop/Backdrop;", "backdrop", "onDraw", "Lkotlin/Function2;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "Lkotlin/ParameterName;", "name", "drawBackdrop", "<init>", "(Lcom/kyant/backdrop/Backdrop;Lkotlin/jvm/functions/Function2;)V", "getBackdrop", "()Lcom/kyant/backdrop/Backdrop;", "getOnDraw", "()Lkotlin/jvm/functions/Function2;", "isCoordinatesDependent", "", "()Z", "density", "Landroidx/compose/ui/unit/Density;", "coordinates", "Landroidx/compose/ui/layout/LayoutCoordinates;", "layerBlock", "Landroidx/compose/ui/graphics/GraphicsLayerScope;", "designsystem_debug"})
@androidx.compose.runtime.Immutable()
final class Backdrop implements com.kyant.backdrop.Backdrop {
    @org.jetbrains.annotations.NotNull()
    private final com.kyant.backdrop.Backdrop backdrop = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>, kotlin.Unit> onDraw = null;
    private final boolean isCoordinatesDependent = false;
    
    public Backdrop(@org.jetbrains.annotations.NotNull()
    com.kyant.backdrop.Backdrop backdrop, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super androidx.compose.ui.graphics.drawscope.DrawScope, ? super kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>, kotlin.Unit> onDraw) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kyant.backdrop.Backdrop getBackdrop() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.jvm.functions.Function2<androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.jvm.functions.Function1<? super androidx.compose.ui.graphics.drawscope.DrawScope, kotlin.Unit>, kotlin.Unit> getOnDraw() {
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
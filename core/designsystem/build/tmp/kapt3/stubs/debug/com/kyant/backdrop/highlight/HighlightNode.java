package com.kyant.backdrop.highlight;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006\u00a2\u0006\u0004\b\b\u0010\tJ\f\u0010 \u001a\u00020!*\u00020\"H\u0016J\b\u0010#\u001a\u00020!H\u0016J\b\u0010$\u001a\u00020!H\u0016J\u0014\u0010%\u001a\u00020!*\u00020&2\u0006\u0010\u0005\u001a\u00020\u0007H\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\"\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0006X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0096D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u001fX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\'"}, d2 = {"Lcom/kyant/backdrop/highlight/HighlightNode;", "Landroidx/compose/ui/node/DrawModifierNode;", "Landroidx/compose/ui/Modifier$Node;", "shapeProvider", "Lcom/kyant/backdrop/internal/ShapeProvider;", "highlight", "Lkotlin/Function0;", "Lcom/kyant/backdrop/highlight/Highlight;", "<init>", "(Lcom/kyant/backdrop/internal/ShapeProvider;Lkotlin/jvm/functions/Function0;)V", "getShapeProvider", "()Lcom/kyant/backdrop/internal/ShapeProvider;", "setShapeProvider", "(Lcom/kyant/backdrop/internal/ShapeProvider;)V", "getHighlight", "()Lkotlin/jvm/functions/Function0;", "setHighlight", "(Lkotlin/jvm/functions/Function0;)V", "shouldAutoInvalidate", "", "getShouldAutoInvalidate", "()Z", "highlightLayer", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "paint", "Landroidx/compose/ui/graphics/Paint;", "clipPath", "Landroidx/compose/ui/graphics/Path;", "runtimeShaderCache", "Lcom/kyant/backdrop/RuntimeShaderCacheImpl;", "prevStyle", "Lcom/kyant/backdrop/highlight/HighlightStyle;", "draw", "", "Landroidx/compose/ui/graphics/drawscope/ContentDrawScope;", "onAttach", "onDetach", "configurePaint", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "designsystem_debug"})
public final class HighlightNode extends androidx.compose.ui.Modifier.Node implements androidx.compose.ui.node.DrawModifierNode {
    @org.jetbrains.annotations.NotNull()
    private com.kyant.backdrop.internal.ShapeProvider shapeProvider;
    @org.jetbrains.annotations.NotNull()
    private kotlin.jvm.functions.Function0<com.kyant.backdrop.highlight.Highlight> highlight;
    private final boolean shouldAutoInvalidate = false;
    @org.jetbrains.annotations.Nullable()
    private androidx.compose.ui.graphics.layer.GraphicsLayer highlightLayer;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.graphics.Paint paint = null;
    @org.jetbrains.annotations.Nullable()
    private androidx.compose.ui.graphics.Path clipPath;
    @org.jetbrains.annotations.NotNull()
    private final com.kyant.backdrop.RuntimeShaderCacheImpl runtimeShaderCache = null;
    @org.jetbrains.annotations.Nullable()
    private com.kyant.backdrop.highlight.HighlightStyle prevStyle;
    
    public HighlightNode(@org.jetbrains.annotations.NotNull()
    com.kyant.backdrop.internal.ShapeProvider shapeProvider, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<com.kyant.backdrop.highlight.Highlight> highlight) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final com.kyant.backdrop.internal.ShapeProvider getShapeProvider() {
        return null;
    }
    
    public final void setShapeProvider(@org.jetbrains.annotations.NotNull()
    com.kyant.backdrop.internal.ShapeProvider p0) {
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.jvm.functions.Function0<com.kyant.backdrop.highlight.Highlight> getHighlight() {
        return null;
    }
    
    public final void setHighlight(@org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function0<com.kyant.backdrop.highlight.Highlight> p0) {
    }
    
    @java.lang.Override()
    public boolean getShouldAutoInvalidate() {
        return false;
    }
    
    @java.lang.Override()
    public void draw(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.drawscope.ContentDrawScope $this$draw) {
    }
    
    @java.lang.Override()
    public void onAttach() {
    }
    
    @java.lang.Override()
    public void onDetach() {
    }
    
    private final void configurePaint(androidx.compose.ui.graphics.drawscope.DrawScope $this$configurePaint, com.kyant.backdrop.highlight.Highlight highlight) {
    }
    
    @java.lang.Override()
    public void onMeasureResultChanged() {
    }
}
package com.kyant.backdrop.catalog.utils;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00128\b\u0002\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fRA\u0010\u0004\u001a2\u0012\u0013\u0012\u00110\u0006\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\n\u00a2\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00180\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u001a0\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\u001cR\u0011\u0010\u001d\u001a\u00020\u00148F\u00a2\u0006\u0006\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u000b\u001a\u00020\n8F\u00a2\u0006\u0006\u001a\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010$\u001a\u00020%\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\'R\u0011\u0010(\u001a\u00020%\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\'\u00a8\u0006*"}, d2 = {"Lcom/kyant/backdrop/catalog/utils/InteractiveHighlight;", "", "animationScope", "Lkotlinx/coroutines/CoroutineScope;", "position", "Lkotlin/Function2;", "Landroidx/compose/ui/geometry/Size;", "Lkotlin/ParameterName;", "name", "size", "Landroidx/compose/ui/geometry/Offset;", "offset", "<init>", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/jvm/functions/Function2;)V", "getAnimationScope", "()Lkotlinx/coroutines/CoroutineScope;", "getPosition", "()Lkotlin/jvm/functions/Function2;", "pressProgressAnimationSpec", "Landroidx/compose/animation/core/SpringSpec;", "", "positionAnimationSpec", "pressProgressAnimation", "Landroidx/compose/animation/core/Animatable;", "Landroidx/compose/animation/core/AnimationVector1D;", "positionAnimation", "Landroidx/compose/animation/core/AnimationVector2D;", "startPosition", "J", "pressProgress", "getPressProgress", "()F", "getOffset-F1C5BW0", "()J", "shader", "Lcom/kyant/backdrop/RuntimeShader;", "modifier", "Landroidx/compose/ui/Modifier;", "getModifier", "()Landroidx/compose/ui/Modifier;", "gestureModifier", "getGestureModifier", "designsystem_debug"})
public final class InteractiveHighlight {
    @org.jetbrains.annotations.NotNull()
    private final kotlinx.coroutines.CoroutineScope animationScope = null;
    @org.jetbrains.annotations.NotNull()
    private final kotlin.jvm.functions.Function2<androidx.compose.ui.geometry.Size, androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> position = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.animation.core.SpringSpec<java.lang.Float> pressProgressAnimationSpec = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.animation.core.SpringSpec<androidx.compose.ui.geometry.Offset> positionAnimationSpec = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.animation.core.Animatable<java.lang.Float, androidx.compose.animation.core.AnimationVector1D> pressProgressAnimation = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.animation.core.Animatable<androidx.compose.ui.geometry.Offset, androidx.compose.animation.core.AnimationVector2D> positionAnimation = null;
    private long startPosition;
    @org.jetbrains.annotations.Nullable()
    private final com.kyant.backdrop.RuntimeShader shader = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.Modifier modifier = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.compose.ui.Modifier gestureModifier = null;
    
    public InteractiveHighlight(@org.jetbrains.annotations.NotNull()
    kotlinx.coroutines.CoroutineScope animationScope, @org.jetbrains.annotations.NotNull()
    kotlin.jvm.functions.Function2<? super androidx.compose.ui.geometry.Size, ? super androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> position) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.CoroutineScope getAnimationScope() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlin.jvm.functions.Function2<androidx.compose.ui.geometry.Size, androidx.compose.ui.geometry.Offset, androidx.compose.ui.geometry.Offset> getPosition() {
        return null;
    }
    
    public final float getPressProgress() {
        return 0.0F;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.Modifier getModifier() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.compose.ui.Modifier getGestureModifier() {
        return null;
    }
}
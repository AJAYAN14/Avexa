package com.kyant.backdrop.highlight;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bg\u0018\u0000 \u00142\u00020\u0001:\u0004\u0011\u0012\u0013\u0014J\u001e\u0010\n\u001a\u0004\u0018\u00010\u000b*\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H&R\u0012\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0015\u00c0\u0006\u0003"}, d2 = {"Lcom/kyant/backdrop/highlight/HighlightStyle;", "", "color", "Landroidx/compose/ui/graphics/Color;", "getColor-0d7_KjU", "()J", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "getBlendMode-0nO6VwU", "()I", "createShader", "Lcom/kyant/backdrop/RuntimeShader;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shape", "Landroidx/compose/ui/graphics/Shape;", "runtimeShaderCache", "Lcom/kyant/backdrop/RuntimeShaderCache;", "Plain", "Default", "Ambient", "Companion", "designsystem_debug"})
@androidx.compose.runtime.Immutable()
public abstract interface HighlightStyle {
    @org.jetbrains.annotations.NotNull()
    public static final com.kyant.backdrop.highlight.HighlightStyle.Companion Companion = null;
    
    @org.jetbrains.annotations.Nullable()
    public abstract com.kyant.backdrop.RuntimeShader createShader(@org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.drawscope.DrawScope shape, @org.jetbrains.annotations.NotNull()
    androidx.compose.ui.graphics.Shape runtimeShaderCache, @org.jetbrains.annotations.NotNull()
    com.kyant.backdrop.RuntimeShaderCache p2);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001e\u0010\u0012\u001a\u0004\u0018\u00010\u0013*\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\u001a\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u00d6\u0003J\t\u0010\u001f\u001a\u00020 H\u00d6\u0001J\t\u0010!\u001a\u00020\"H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u00020\tX\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\r\u001a\u00020\u000eX\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006#"}, d2 = {"Lcom/kyant/backdrop/highlight/HighlightStyle$Ambient;", "Lcom/kyant/backdrop/highlight/HighlightStyle;", "intensity", "", "<init>", "(F)V", "getIntensity", "()F", "color", "Landroidx/compose/ui/graphics/Color;", "getColor-0d7_KjU", "()J", "J", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "getBlendMode-0nO6VwU", "()I", "I", "createShader", "Lcom/kyant/backdrop/RuntimeShader;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shape", "Landroidx/compose/ui/graphics/Shape;", "runtimeShaderCache", "Lcom/kyant/backdrop/RuntimeShaderCache;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "designsystem_debug"})
    @androidx.compose.runtime.Immutable()
    public static final class Ambient implements com.kyant.backdrop.highlight.HighlightStyle {
        private final float intensity = 0.0F;
        private final long color = 0L;
        private final int blendMode = 0;
        
        public Ambient(@androidx.annotation.FloatRange(from = 0.0, to = 1.0)
        float intensity) {
            super();
        }
        
        public final float getIntensity() {
            return 0.0F;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.Nullable()
        public com.kyant.backdrop.RuntimeShader createShader(@org.jetbrains.annotations.NotNull()
        androidx.compose.ui.graphics.drawscope.DrawScope $this$createShader, @org.jetbrains.annotations.NotNull()
        androidx.compose.ui.graphics.Shape shape, @org.jetbrains.annotations.NotNull()
        com.kyant.backdrop.RuntimeShaderCache runtimeShaderCache) {
            return null;
        }
        
        public Ambient() {
            super();
        }
        
        public final float component1() {
            return 0.0F;
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.kyant.backdrop.highlight.HighlightStyle.Ambient copy(@androidx.annotation.FloatRange(from = 0.0, to = 1.0)
        float intensity) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u00020\n8\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u000b\u0010\u0003\u001a\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u00020\u000f8\u0006X\u0087\u0004\u00a2\u0006\u000e\n\u0000\u0012\u0004\b\u0010\u0010\u0003\u001a\u0004\b\u0011\u0010\u0012\u00a8\u0006\u0013"}, d2 = {"Lcom/kyant/backdrop/highlight/HighlightStyle$Companion;", "", "<init>", "()V", "Default", "Lcom/kyant/backdrop/highlight/HighlightStyle$Default;", "getDefault$annotations", "getDefault", "()Lcom/kyant/backdrop/highlight/HighlightStyle$Default;", "Ambient", "Lcom/kyant/backdrop/highlight/HighlightStyle$Ambient;", "getAmbient$annotations", "getAmbient", "()Lcom/kyant/backdrop/highlight/HighlightStyle$Ambient;", "Plain", "Lcom/kyant/backdrop/highlight/HighlightStyle$Plain;", "getPlain$annotations", "getPlain", "()Lcom/kyant/backdrop/highlight/HighlightStyle$Plain;", "designsystem_debug"})
    public static final class Companion {
        @org.jetbrains.annotations.NotNull()
        private static final com.kyant.backdrop.highlight.HighlightStyle.Default Default = null;
        @org.jetbrains.annotations.NotNull()
        private static final com.kyant.backdrop.highlight.HighlightStyle.Ambient Ambient = null;
        @org.jetbrains.annotations.NotNull()
        private static final com.kyant.backdrop.highlight.HighlightStyle.Plain Plain = null;
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.kyant.backdrop.highlight.HighlightStyle.Default getDefault() {
            return null;
        }
        
        @androidx.compose.runtime.Stable()
        @java.lang.Deprecated()
        public static void getDefault$annotations() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.kyant.backdrop.highlight.HighlightStyle.Ambient getAmbient() {
            return null;
        }
        
        @androidx.compose.runtime.Stable()
        @java.lang.Deprecated()
        public static void getAmbient$annotations() {
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.kyant.backdrop.highlight.HighlightStyle.Plain getPlain() {
            return null;
        }
        
        @androidx.compose.runtime.Stable()
        @java.lang.Deprecated()
        public static void getPlain$annotations() {
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nJ\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u0015*\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\b\u001c\u0010\fJ\u0010\u0010\u001d\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\b\u001e\u0010\u000fJ\t\u0010\u001f\u001a\u00020\u0007H\u00c6\u0003J\t\u0010 \u001a\u00020\u0007H\u00c6\u0003J8\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0003\u0010\b\u001a\u00020\u0007H\u00c6\u0001\u00a2\u0006\u0004\b\"\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\'H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020+H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012\u00a8\u0006,"}, d2 = {"Lcom/kyant/backdrop/highlight/HighlightStyle$Default;", "Lcom/kyant/backdrop/highlight/HighlightStyle;", "color", "Landroidx/compose/ui/graphics/Color;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "angle", "", "falloff", "<init>", "(JIFFLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getColor-0d7_KjU", "()J", "J", "getBlendMode-0nO6VwU", "()I", "I", "getAngle", "()F", "getFalloff", "createShader", "Lcom/kyant/backdrop/RuntimeShader;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shape", "Landroidx/compose/ui/graphics/Shape;", "runtimeShaderCache", "Lcom/kyant/backdrop/RuntimeShaderCache;", "component1", "component1-0d7_KjU", "component2", "component2-0nO6VwU", "component3", "component4", "copy", "copy-UVf8vpc", "(JIFF)Lcom/kyant/backdrop/highlight/HighlightStyle$Default;", "equals", "", "other", "", "hashCode", "", "toString", "", "designsystem_debug"})
    @androidx.compose.runtime.Immutable()
    public static final class Default implements com.kyant.backdrop.highlight.HighlightStyle {
        private final long color = 0L;
        private final int blendMode = 0;
        private final float angle = 0.0F;
        private final float falloff = 0.0F;
        
        private Default(long color, int blendMode, float angle, float falloff) {
            super();
        }
        
        public final float getAngle() {
            return 0.0F;
        }
        
        public final float getFalloff() {
            return 0.0F;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.Nullable()
        public com.kyant.backdrop.RuntimeShader createShader(@org.jetbrains.annotations.NotNull()
        androidx.compose.ui.graphics.drawscope.DrawScope $this$createShader, @org.jetbrains.annotations.NotNull()
        androidx.compose.ui.graphics.Shape shape, @org.jetbrains.annotations.NotNull()
        com.kyant.backdrop.RuntimeShaderCache runtimeShaderCache) {
            return null;
        }
        
        public final float component3() {
            return 0.0F;
        }
        
        public final float component4() {
            return 0.0F;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u001e\u0010\u000e\u001a\u0004\u0018\u00010\u000f*\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003\u00a2\u0006\u0004\b\u0016\u0010\tJ\u0010\u0010\u0017\u001a\u00020\u0005H\u00c6\u0003\u00a2\u0006\u0004\b\u0018\u0010\fJ$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001\u00a2\u0006\u0004\b\u001a\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020#H\u00d6\u0001R\u0016\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f\u00a8\u0006$"}, d2 = {"Lcom/kyant/backdrop/highlight/HighlightStyle$Plain;", "Lcom/kyant/backdrop/highlight/HighlightStyle;", "color", "Landroidx/compose/ui/graphics/Color;", "blendMode", "Landroidx/compose/ui/graphics/BlendMode;", "<init>", "(JILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getColor-0d7_KjU", "()J", "J", "getBlendMode-0nO6VwU", "()I", "I", "createShader", "Lcom/kyant/backdrop/RuntimeShader;", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "shape", "Landroidx/compose/ui/graphics/Shape;", "runtimeShaderCache", "Lcom/kyant/backdrop/RuntimeShaderCache;", "component1", "component1-0d7_KjU", "component2", "component2-0nO6VwU", "copy", "copy-xETnrds", "(JI)Lcom/kyant/backdrop/highlight/HighlightStyle$Plain;", "equals", "", "other", "", "hashCode", "", "toString", "", "designsystem_debug"})
    @androidx.compose.runtime.Immutable()
    public static final class Plain implements com.kyant.backdrop.highlight.HighlightStyle {
        private final long color = 0L;
        private final int blendMode = 0;
        
        private Plain(long color, int blendMode) {
            super();
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.Nullable()
        public com.kyant.backdrop.RuntimeShader createShader(@org.jetbrains.annotations.NotNull()
        androidx.compose.ui.graphics.drawscope.DrawScope $this$createShader, @org.jetbrains.annotations.NotNull()
        androidx.compose.ui.graphics.Shape shape, @org.jetbrains.annotations.NotNull()
        com.kyant.backdrop.RuntimeShaderCache runtimeShaderCache) {
            return null;
        }
        
        @java.lang.Override()
        public boolean equals(@org.jetbrains.annotations.Nullable()
        java.lang.Object other) {
            return false;
        }
        
        @java.lang.Override()
        public int hashCode() {
            return 0;
        }
        
        @java.lang.Override()
        @org.jetbrains.annotations.NotNull()
        public java.lang.String toString() {
            return null;
        }
    }
}
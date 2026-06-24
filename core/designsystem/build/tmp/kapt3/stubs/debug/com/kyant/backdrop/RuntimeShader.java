package com.kyant.backdrop;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H&J(\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0007H&J0\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0007H&J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\rH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u000fH&J \u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000fH&J(\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000fH&J0\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\u000fH&J\u0018\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u0010H&J\u001f\u0010\u0011\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0013H&\u00a2\u0006\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0016\u00c0\u0006\u0003"}, d2 = {"Lcom/kyant/backdrop/RuntimeShader;", "", "setFloatUniform", "", "name", "", "value", "", "value1", "value2", "value3", "value4", "values", "", "setIntUniform", "", "", "setColorUniform", "color", "Landroidx/compose/ui/graphics/Color;", "setColorUniform-4WTKRHQ", "(Ljava/lang/String;J)V", "designsystem_debug"})
public abstract interface RuntimeShader {
    
    public abstract void setFloatUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, float value);
    
    public abstract void setFloatUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, float value1, float value2);
    
    public abstract void setFloatUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, float value1, float value2, float value3);
    
    public abstract void setFloatUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, float value1, float value2, float value3, float value4);
    
    public abstract void setFloatUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    float[] values);
    
    public abstract void setIntUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, int value);
    
    public abstract void setIntUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, int value1, int value2);
    
    public abstract void setIntUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, int value1, int value2, int value3);
    
    public abstract void setIntUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, int value1, int value2, int value3, int value4);
    
    public abstract void setIntUniform(@org.jetbrains.annotations.NotNull()
    java.lang.String name, @org.jetbrains.annotations.NotNull()
    int[] values);
}
package com.kyant.backdrop;

@kotlin.Metadata(mv = {2, 2, 0}, k = 2, xi = 48, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\b\u0010\u0000\u001a\u00020\u0001H\u0007\u001a\b\u0010\u0002\u001a\u00020\u0001H\u0007\u00a8\u0006\u0003"}, d2 = {"isRenderEffectSupported", "", "isRuntimeShaderSupported", "designsystem_debug"})
public final class PlatformAndroidKt {
    
    @androidx.annotation.ChecksSdkIntAtLeast(api = android.os.Build.VERSION_CODES.S)
    public static final boolean isRenderEffectSupported() {
        return false;
    }
    
    @androidx.annotation.ChecksSdkIntAtLeast(api = android.os.Build.VERSION_CODES.TIRAMISU)
    public static final boolean isRuntimeShaderSupported() {
        return false;
    }
}
package com.kyant.backdrop.catalog.utils;

@kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u00e6\u0080\u0001\u0018\u0000 \u00052\u00020\u0001:\u0001\u0005J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H&\u00a8\u0006\u0006\u00c0\u0006\u0003"}, d2 = {"Lcom/kyant/backdrop/catalog/utils/ProgressConverter;", "", "convert", "", "progress", "Companion", "designsystem_debug"})
public abstract interface ProgressConverter {
    @org.jetbrains.annotations.NotNull()
    public static final com.kyant.backdrop.catalog.utils.ProgressConverter.Companion Companion = null;
    
    public abstract float convert(float progress);
    
    @kotlin.Metadata(mv = {2, 2, 0}, k = 1, xi = 48, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\b"}, d2 = {"Lcom/kyant/backdrop/catalog/utils/ProgressConverter$Companion;", "", "<init>", "()V", "Default", "Lcom/kyant/backdrop/catalog/utils/ProgressConverter;", "getDefault", "()Lcom/kyant/backdrop/catalog/utils/ProgressConverter;", "designsystem_debug"})
    public static final class Companion {
        @org.jetbrains.annotations.NotNull()
        private static final com.kyant.backdrop.catalog.utils.ProgressConverter Default = null;
        
        private Companion() {
            super();
        }
        
        @org.jetbrains.annotations.NotNull()
        public final com.kyant.backdrop.catalog.utils.ProgressConverter getDefault() {
            return null;
        }
    }
}
// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class xq3 implements Executor {
    public static final xq3 a;
    public static final /* synthetic */ xq3[] b;

    static {
        xq3 xq3Var = new xq3("INSTANCE", 0);
        a = xq3Var;
        b = new xq3[]{xq3Var};
    }

    public static xq3 valueOf(String str) {
        return (xq3) Enum.valueOf(xq3.class, str);
    }

    public static xq3[] values() {
        return (xq3[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "DirectExecutor";
    }
}

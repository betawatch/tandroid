// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class vq3 implements Executor {
    public static final vq3 a;
    public static final /* synthetic */ vq3[] b;

    static {
        vq3 vq3Var = new vq3("INSTANCE", 0);
        a = vq3Var;
        b = new vq3[]{vq3Var};
    }

    public static vq3 valueOf(String str) {
        return (vq3) Enum.valueOf(vq3.class, str);
    }

    public static vq3[] values() {
        return (vq3[]) b.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "MoreExecutors.directExecutor()";
    }
}

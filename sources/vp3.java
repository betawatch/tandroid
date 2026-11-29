// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class vp3 implements Executor {
    public static final vp3 a;
    public static final /* synthetic */ vp3[] b;

    static {
        vp3 vp3Var = new vp3("INSTANCE", 0);
        a = vp3Var;
        b = new vp3[]{vp3Var};
    }

    public static vp3 valueOf(String str) {
        return (vp3) Enum.valueOf(vp3.class, str);
    }

    public static vp3[] values() {
        return (vp3[]) b.clone();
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

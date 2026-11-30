// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class zo3 implements Executor {
    public static final zo3 a;
    public static final /* synthetic */ zo3[] b;

    static {
        zo3 zo3Var = new zo3("INSTANCE", 0);
        a = zo3Var;
        b = new zo3[]{zo3Var};
    }

    public static zo3 valueOf(String str) {
        return (zo3) Enum.valueOf(zo3.class, str);
    }

    public static zo3[] values() {
        return (zo3[]) b.clone();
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

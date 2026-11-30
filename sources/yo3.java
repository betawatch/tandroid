// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class yo3 implements Executor {
    public static final yo3 a;
    public static final /* synthetic */ yo3[] b;

    static {
        yo3 yo3Var = new yo3("INSTANCE", 0);
        a = yo3Var;
        b = new yo3[]{yo3Var};
    }

    public static yo3 valueOf(String str) {
        return (yo3) Enum.valueOf(yo3.class, str);
    }

    public static yo3[] values() {
        return (yo3[]) b.clone();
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

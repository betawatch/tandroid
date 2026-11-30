// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class wo3 implements Executor {
    public static final wo3 a;
    public static final /* synthetic */ wo3[] b;

    static {
        wo3 wo3Var = new wo3("INSTANCE", 0);
        a = wo3Var;
        b = new wo3[]{wo3Var};
    }

    public static wo3 valueOf(String str) {
        return (wo3) Enum.valueOf(wo3.class, str);
    }

    public static wo3[] values() {
        return (wo3[]) b.clone();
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

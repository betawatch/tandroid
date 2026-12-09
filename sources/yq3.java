// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class yq3 implements Executor {
    public static final yq3 a;
    public static final /* synthetic */ yq3[] b;

    static {
        yq3 yq3Var = new yq3("INSTANCE", 0);
        a = yq3Var;
        b = new yq3[]{yq3Var};
    }

    public static yq3 valueOf(String str) {
        return (yq3) Enum.valueOf(yq3.class, str);
    }

    public static yq3[] values() {
        return (yq3[]) b.clone();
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

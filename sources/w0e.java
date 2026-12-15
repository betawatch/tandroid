// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class w0e implements Executor {
    public static final w0e a;
    public static final /* synthetic */ w0e[] b;

    static {
        w0e w0eVar = new w0e("INSTANCE", 0);
        a = w0eVar;
        b = new w0e[]{w0eVar};
    }

    public static w0e[] values() {
        return (w0e[]) b.clone();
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

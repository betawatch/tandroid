// default package

import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zxd implements Executor {
    public static final zxd a;
    public static final /* synthetic */ zxd[] b;

    static {
        zxd zxdVar = new zxd("INSTANCE", 0);
        a = zxdVar;
        b = new zxd[]{zxdVar};
    }

    public static zxd[] values() {
        return (zxd[]) b.clone();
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

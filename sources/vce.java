// default package

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class vce implements Executor {
    public static final vce a;
    public static final Handler b;
    public static final /* synthetic */ vce[] c;

    static {
        vce vceVar = new vce("INSTANCE", 0);
        a = vceVar;
        c = new vce[]{vceVar};
        b = new Handler(Looper.getMainLooper());
    }

    public static vce valueOf(String str) {
        return (vce) Enum.valueOf(vce.class, str);
    }

    public static vce[] values() {
        return (vce[]) c.clone();
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        b.post(runnable);
    }
}

// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class xtd {
    public static final xtd d = new xtd();
    public final Runnable a;
    public final Executor b;
    public xtd c;

    public xtd() {
        this.a = null;
        this.b = null;
    }

    public xtd(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}

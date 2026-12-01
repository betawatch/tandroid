// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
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

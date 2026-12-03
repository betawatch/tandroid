// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final class xmf {
    public static final xmf d = new xmf();
    public final Runnable a;
    public final Executor b;
    public xmf c;

    public xmf() {
        this.a = null;
        this.b = null;
    }

    public xmf(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}

// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

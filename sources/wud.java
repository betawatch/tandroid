// default package

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class wud {
    public static final wud d = new wud();
    public final Runnable a;
    public final Executor b;
    public wud c;

    public wud() {
        this.a = null;
        this.b = null;
    }

    public wud(Runnable runnable, Executor executor) {
        this.a = runnable;
        this.b = executor;
    }
}

// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class xb1 extends or2 {
    public static final /* synthetic */ long c = qx.a.objectFieldOffset(xb1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xb1(vb1 vb1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + vb1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}

// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class zb1 extends er2 {
    public static final /* synthetic */ long c = fy.a.objectFieldOffset(zb1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zb1(xb1 xb1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + xb1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}

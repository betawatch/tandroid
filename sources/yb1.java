// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final class yb1 extends pr2 {
    public static final /* synthetic */ long c = rx.a.objectFieldOffset(yb1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yb1(wb1 wb1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + wb1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}

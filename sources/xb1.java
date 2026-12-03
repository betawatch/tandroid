// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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

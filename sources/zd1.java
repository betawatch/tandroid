// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class zd1 extends pu2 {
    public static final /* synthetic */ long c = ez.a.objectFieldOffset(zd1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zd1(xd1 xd1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + xd1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}

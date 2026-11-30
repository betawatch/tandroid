// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class za1 extends hq2 {
    public static final /* synthetic */ long c = ex.a.objectFieldOffset(za1.class.getDeclaredField("_resumed$volatile"));
    private volatile /* synthetic */ int _resumed$volatile;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public za1(xa1 xa1Var, Throwable th, boolean z) {
        super(th, z);
        if (th == null) {
            th = new CancellationException("Continuation " + xa1Var + " was cancelled normally");
        }
        this._resumed$volatile = 0;
    }
}

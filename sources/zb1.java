// default package

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final class zb1 extends fq2 {
    public static final /* synthetic */ long c = jy.a.objectFieldOffset(zb1.class.getDeclaredField("_resumed$volatile"));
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

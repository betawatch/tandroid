// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y40 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ w30(y40 y40Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = y40Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        krd krdVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) y40Var.b;
                krdVar = y40Var.K0;
                break;
        }
        g19.v(frameLayout, krdVar, tL_error, false);
    }
}

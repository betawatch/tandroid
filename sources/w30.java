// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        bqd bqdVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        y40 y40Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) y40Var.b;
                bqdVar = y40Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) y40Var.b;
                bqdVar = y40Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) y40Var.b;
                bqdVar = y40Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) y40Var.b;
                bqdVar = y40Var.K0;
                break;
        }
        g09.v(frameLayout, bqdVar, tL_error, false);
    }
}

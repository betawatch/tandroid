// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y30 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a50 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ y30(a50 a50Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = a50Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        h8c h8cVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) a50Var.b;
                h8cVar = a50Var.K0;
                break;
        }
        j19.v(frameLayout, h8cVar, tL_error, false);
    }
}

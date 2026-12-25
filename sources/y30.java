// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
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
        z6c z6cVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        a50 a50Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) a50Var.b;
                z6cVar = a50Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) a50Var.b;
                z6cVar = a50Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) a50Var.b;
                z6cVar = a50Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) a50Var.b;
                z6cVar = a50Var.K0;
                break;
        }
        k09.v(frameLayout, z6cVar, tL_error, false);
    }
}

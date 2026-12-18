// default package

import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x20 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ z30 b;
    public final /* synthetic */ TLRPC.TL_error c;

    public /* synthetic */ x20(z30 z30Var, TLRPC.TL_error tL_error, byte b) {
        this.a = b;
        this.b = z30Var;
        this.c = tL_error;
    }

    @Override // java.lang.Runnable
    public final void run() {
        FrameLayout frameLayout;
        f6c f6cVar;
        byte b = this.a;
        TLRPC.TL_error tL_error = this.c;
        z30 z30Var = this.b;
        switch (b) {
            case 0:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
            case 1:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
            case 2:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
            default:
                frameLayout = (FrameLayout) z30Var.b;
                f6cVar = z30Var.K0;
                break;
        }
        wz8.v(frameLayout, f6cVar, tL_error, false);
    }
}

// default package

import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class zf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ if8 b;

    public /* synthetic */ zf6(if8 if8Var, byte b) {
        this.a = b;
        this.b = if8Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        if8 if8Var = this.b;
        switch (b) {
            case 0:
                if8Var.a();
                break;
            case 1:
                if (if8Var.S != null && !if8Var.b0) {
                    nm.r(if8Var.c0);
                    if8Var.b0 = true;
                    yae yaeVar = new yae();
                    yaeVar.call = if8Var.S;
                    ConnectionsManager.getInstance(if8Var.R).sendRequestTyped(yaeVar, new lc((byte) 0), new kg2(if8Var, yaeVar, (byte) 28));
                    break;
                }
                break;
            case 2:
                nm.r(if8Var.h0);
                o41 o41Var = if8Var.d0;
                if (o41Var != null) {
                    o41Var.b();
                    if8Var.d0 = null;
                }
                long j = if8Var.V;
                if (j <= 0) {
                    if8Var.i();
                    break;
                } else {
                    if8Var.V = 0L;
                    if8Var.W = true;
                    if8Var.n(new TLRPC.TL_textWithEntities(), j);
                    break;
                }
            default:
                if8Var.e.O(true);
                if8Var.n.O(true);
                break;
        }
    }
}

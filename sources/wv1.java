// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wv1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qh7 b;

    public /* synthetic */ wv1(epa epaVar, qh7 qh7Var) {
        this.a = (byte) 2;
        this.b = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TLRPC.Message message;
        byte b = this.a;
        qh7 qh7Var = this.b;
        switch (b) {
            case 0:
                qh7Var.q = false;
                break;
            case 1:
                jmc.f(qh7Var);
                break;
            case 2:
                if (qh7Var != null && (message = qh7Var.k) != null) {
                    message.reqId = 0;
                    break;
                }
                break;
            case 3:
                i70 i70Var = (i70) d7c.Y4.remove(qh7Var);
                if (i70Var != null) {
                    i70Var.i = null;
                    break;
                }
                break;
            default:
                v28.f(qh7Var.K1).k(v28.C1, qh7Var);
                break;
        }
    }

    public /* synthetic */ wv1(qh7 qh7Var, byte b) {
        this.a = b;
        this.b = qh7Var;
    }
}

// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ xw6(nx6 nx6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = nx6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        nx6 nx6Var = this.b;
        switch (b) {
            case 0:
                nx6Var.n0(tLObject, tL_error);
                break;
            default:
                nx6Var.getNotificationCenter().d(new xw6(nx6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}

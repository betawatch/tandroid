// default package

import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no6 b;
    public final /* synthetic */ TLRPC.TL_error c;
    public final /* synthetic */ TLObject d;

    public /* synthetic */ xn6(no6 no6Var, TLRPC.TL_error tL_error, TLObject tLObject, byte b) {
        this.a = b;
        this.b = no6Var;
        this.c = tL_error;
        this.d = tLObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        TLObject tLObject = this.d;
        TLRPC.TL_error tL_error = this.c;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                no6Var.g0(tLObject, tL_error);
                break;
            default:
                no6Var.getNotificationCenter().d(new xn6(no6Var, tL_error, tLObject, (byte) 0));
                break;
        }
    }
}

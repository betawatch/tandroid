// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xw5 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ax5 b;

    public /* synthetic */ xw5(ax5 ax5Var, byte b) {
        this.a = b;
        this.b = ax5Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        ax5 ax5Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new yw5(ax5Var, tL_error, tLObject, (byte) 0));
                break;
            default:
                pl.e3(new oh5(ax5Var, tL_error, (byte) 13));
                break;
        }
    }
}

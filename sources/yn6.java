// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yn6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ no6 b;

    public /* synthetic */ yn6(no6 no6Var, byte b) {
        this.a = b;
        this.b = no6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        no6 no6Var = this.b;
        switch (b) {
            case 0:
                pl.e3(new e86(no6Var, tL_error, (byte) 28));
                break;
            default:
                pl.e3(new xn6(no6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}

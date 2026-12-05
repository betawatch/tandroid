// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xk6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gl6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ xk6(gl6 gl6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = gl6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                gl6 gl6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        pl.e3(new e86(gl6Var, tL_error, (byte) 21));
                        break;
                    }
                } else {
                    pl.e3(new yw5(gl6Var, this.c, tLObject, (byte) 28));
                    break;
                }
                break;
            default:
                pl.e3(new ia5(this.b, tL_error, this.c, tLObject, (byte) 18));
                break;
        }
    }
}

// default package

import android.os.Bundle;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu6 b;
    public final /* synthetic */ Bundle c;

    public /* synthetic */ xt6(fu6 fu6Var, Bundle bundle, byte b) {
        this.a = b;
        this.b = fu6Var;
        this.c = bundle;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        switch (this.a) {
            case 0:
                byte b = 3;
                fu6 fu6Var = this.b;
                if (tLObject == null) {
                    if (tL_error != null && tL_error.text != null) {
                        cn.g3(new ht6(fu6Var, tL_error, b));
                        break;
                    }
                } else {
                    cn.g3(new vt6(fu6Var, this.c, tLObject, (byte) 3));
                    break;
                }
                break;
            default:
                cn.g3(new ti5((Object) this.b, (Object) tL_error, (Object) this.c, (Object) tLObject, (byte) 17));
                break;
        }
    }
}

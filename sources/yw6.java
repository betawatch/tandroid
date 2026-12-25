// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class yw6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx6 b;

    public /* synthetic */ yw6(nx6 nx6Var, byte b) {
        this.a = b;
        this.b = nx6Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        nx6 nx6Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new ht6((Object) nx6Var, (Object) tL_error, (byte) 10));
                break;
            default:
                cn.g3(new xw6(nx6Var, tL_error, tLObject, (byte) 1));
                break;
        }
    }
}

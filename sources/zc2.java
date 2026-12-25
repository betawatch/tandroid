// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zc2 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ id2 b;

    public /* synthetic */ zc2(id2 id2Var, byte b) {
        this.a = b;
        this.b = id2Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        id2 id2Var = this.b;
        switch (b) {
            case 0:
                cn.g3(new hr1(id2Var, tL_error, tLObject, (byte) 14));
                break;
            case 1:
                cn.g3(new bd2(id2Var, (byte) 2));
                break;
            default:
                id2Var.getClass();
                cn.g3(new bd2(id2Var, (byte) 3));
                break;
        }
    }
}

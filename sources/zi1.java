// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zi1 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj1 b;

    public /* synthetic */ zi1(gj1 gj1Var, byte b) {
        this.a = b;
        this.b = gj1Var;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        gj1 gj1Var = this.b;
        switch (b) {
            case 0:
                hm.c3(new z31(gj1Var, tLObject, (byte) 27));
                break;
            case 1:
                hm.c3(new z31(gj1Var, tL_error, (byte) 26));
                break;
            case 2:
                if (tLObject instanceof TLRPC.TL_boolTrue) {
                    hm.c3(new xi1(gj1Var, (byte) 3));
                    break;
                }
                break;
            default:
                hm.c3(new tv0(gj1Var, tL_error, tLObject, (byte) 20));
                break;
        }
    }
}

// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class zt6 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ rg0 d;

    public /* synthetic */ zt6(rg0 rg0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = rg0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        rg0 rg0Var = this.d;
        switch (b) {
            case 0:
                hm.c3(new j71(rg0Var, (Object) tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                hm.c3(new j71(rg0Var, (Object) tLObject, this.b, this.c, (byte) 5));
                break;
        }
    }
}

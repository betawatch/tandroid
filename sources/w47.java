// default package

import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class w47 implements RequestDelegate {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ long c;
    public final /* synthetic */ li0 d;

    public /* synthetic */ w47(li0 li0Var, boolean z, long j, byte b) {
        this.a = b;
        this.d = li0Var;
        this.b = z;
        this.c = j;
    }

    @Override // org.telegram.tgnet.RequestDelegate
    public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
        byte b = this.a;
        li0 li0Var = this.d;
        switch (b) {
            case 0:
                cn.g3(new k91((i57) li0Var, tLObject, this.b, this.c, (byte) 4));
                break;
            default:
                cn.g3(new k91((cq7) li0Var, tLObject, this.b, this.c, (byte) 6));
                break;
        }
    }
}

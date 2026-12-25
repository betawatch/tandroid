// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class y72 implements cl {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f82 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ y72(f82 f82Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = f82Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // cl
    public final void B(int i, int i2, boolean z) {
        byte b = this.a;
        f82 f82Var = this.b;
        switch (b) {
            case 0:
                f82Var.I0.b(this.c, f82Var.J0, z, i, 0L);
                f82Var.d.V(true);
                break;
            default:
                f82Var.I0.b(this.c, f82Var.J0, z, i, 0L);
                f82Var.d.V(true);
                break;
        }
    }
}

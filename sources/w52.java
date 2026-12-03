// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w52 implements pj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ w52(d62 d62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = d62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        d62 d62Var = this.b;
        switch (b) {
            case 0:
                d62Var.F0.b(this.c, d62Var.G0, z, i, 0L);
                d62Var.d.W(true);
                break;
            default:
                d62Var.F0.b(this.c, d62Var.G0, z, i, 0L);
                d62Var.d.W(true);
                break;
        }
    }
}

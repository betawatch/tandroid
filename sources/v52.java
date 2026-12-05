// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v52 implements pj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ v52(c62 c62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // pj
    public final void y(int i, int i2, boolean z) {
        byte b = this.a;
        c62 c62Var = this.b;
        switch (b) {
            case 0:
                c62Var.F0.b(this.c, c62Var.G0, z, i, 0L);
                c62Var.d.W(true);
                break;
            default:
                c62Var.F0.b(this.c, c62Var.G0, z, i, 0L);
                c62Var.d.W(true);
                break;
        }
    }
}

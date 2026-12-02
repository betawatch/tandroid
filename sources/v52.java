// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v52 implements oj {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c62 b;
    public final /* synthetic */ TLRPC.TL_messageMediaVenue c;

    public /* synthetic */ v52(c62 c62Var, TLRPC.TL_messageMediaVenue tL_messageMediaVenue, byte b) {
        this.a = b;
        this.b = c62Var;
        this.c = tL_messageMediaVenue;
    }

    @Override // oj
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

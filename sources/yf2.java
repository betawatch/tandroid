// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class yf2 implements iyb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b32 b;
    public final /* synthetic */ hi1 c;

    public /* synthetic */ yf2(b32 b32Var, hi1 hi1Var, byte b) {
        this.a = b;
        this.b = b32Var;
        this.c = hi1Var;
    }

    @Override // iyb
    public final void a(TLRPC.WallPaper wallPaper) {
        byte b = this.a;
        hi1 hi1Var = this.c;
        b32 b32Var = this.b;
        switch (b) {
            case 0:
                b32Var.d();
                hi1Var.a(wallPaper);
                break;
            default:
                b32Var.d();
                hi1Var.a(wallPaper);
                break;
        }
    }
}

// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class yg8 implements arc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dxc c;
    public final /* synthetic */ ix0 d;
    public final /* synthetic */ dh8 e;
    public final /* synthetic */ xwc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ ba4 r;

    public /* synthetic */ yg8(int i, dxc dxcVar, ix0 ix0Var, dh8 dh8Var, xwc xwcVar, boolean z, boolean z2, ba4 ba4Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = dxcVar;
        this.d = ix0Var;
        this.e = dh8Var;
        this.f = xwcVar;
        this.h = z;
        this.n = z2;
        this.r = ba4Var;
    }

    @Override // arc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                eh8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                eh8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}

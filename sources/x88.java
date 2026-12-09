// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class x88 implements rfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hlc c;
    public final /* synthetic */ wv0 d;
    public final /* synthetic */ c98 e;
    public final /* synthetic */ blc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ o54 r;

    public /* synthetic */ x88(int i, hlc hlcVar, wv0 wv0Var, c98 c98Var, blc blcVar, boolean z, boolean z2, o54 o54Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = hlcVar;
        this.d = wv0Var;
        this.e = c98Var;
        this.f = blcVar;
        this.h = z;
        this.n = z2;
        this.r = o54Var;
    }

    @Override // rfc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                d98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                d98.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}

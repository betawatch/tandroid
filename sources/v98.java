// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class v98 implements nhc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ dnc c;
    public final /* synthetic */ wv0 d;
    public final /* synthetic */ aa8 e;
    public final /* synthetic */ xmc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ d64 r;

    public /* synthetic */ v98(int i, dnc dncVar, wv0 wv0Var, aa8 aa8Var, xmc xmcVar, boolean z, boolean z2, d64 d64Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = dncVar;
        this.d = wv0Var;
        this.e = aa8Var;
        this.f = xmcVar;
        this.h = z;
        this.n = z2;
        this.r = d64Var;
    }

    @Override // nhc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                ba8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                ba8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}

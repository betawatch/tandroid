// default package

import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class yh8 implements jsc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ lyc c;
    public final /* synthetic */ jx0 d;
    public final /* synthetic */ di8 e;
    public final /* synthetic */ fyc f;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ boolean n;
    public final /* synthetic */ da4 r;

    public /* synthetic */ yh8(int i, lyc lycVar, jx0 jx0Var, di8 di8Var, fyc fycVar, boolean z, boolean z2, da4 da4Var, byte b) {
        this.a = b;
        this.b = i;
        this.c = lycVar;
        this.d = jx0Var;
        this.e = di8Var;
        this.f = fycVar;
        this.h = z;
        this.n = z2;
        this.r = da4Var;
    }

    @Override // jsc
    public final void h(TLRPC.TL_inputCheckPasswordSRP tL_inputCheckPasswordSRP) {
        switch (this.a) {
            case 0:
                ei8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
            default:
                ei8.a(this.b, this.c, this.d, tL_inputCheckPasswordSRP, this.e, this.f, this.h, this.n, this.r);
                break;
        }
    }
}

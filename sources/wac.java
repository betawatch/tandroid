// default package

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class wac {
    public final /* synthetic */ fbc a;
    public final /* synthetic */ ibc b;

    public wac(ibc ibcVar, fbc fbcVar) {
        this.b = ibcVar;
        this.a = fbcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        ibc ibcVar = this.b;
        yac yacVar = ibcVar.n;
        if (z) {
            cc9 adapter = yacVar.getAdapter();
            bab babVar = ibcVar.w;
            if (adapter == babVar) {
                return;
            } else {
                yacVar.setAdapter(babVar);
            }
        } else {
            cc9 adapter2 = yacVar.getAdapter();
            hbc hbcVar = ibcVar.s;
            if (adapter2 == hbcVar) {
                return;
            } else {
                yacVar.setAdapter(hbcVar);
            }
        }
        if (yacVar.getAdapter().b() > 0) {
            ibcVar.r.h1(0, gl.M(58.0f) + (-yacVar.getPaddingTop()) + ibcVar.F, false);
        }
    }
}

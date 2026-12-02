// default package

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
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

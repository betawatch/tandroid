// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yfc {
    public final /* synthetic */ hgc a;
    public final /* synthetic */ kgc b;

    public yfc(kgc kgcVar, hgc hgcVar) {
        this.b = kgcVar;
        this.a = hgcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        kgc kgcVar = this.b;
        agc agcVar = kgcVar.n;
        if (z) {
            ig9 adapter = agcVar.getAdapter();
            xeb xebVar = kgcVar.w;
            if (adapter == xebVar) {
                return;
            } else {
                agcVar.setAdapter(xebVar);
            }
        } else {
            ig9 adapter2 = agcVar.getAdapter();
            jgc jgcVar = kgcVar.s;
            if (adapter2 == jgcVar) {
                return;
            } else {
                agcVar.setAdapter(jgcVar);
            }
        }
        if (agcVar.getAdapter().b() > 0) {
            kgcVar.r.h1(0, bm.M(58.0f) + (-agcVar.getPaddingTop()) + kgcVar.F, false);
        }
    }
}

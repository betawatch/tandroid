// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class ydc {
    public final /* synthetic */ hec a;
    public final /* synthetic */ kec b;

    public ydc(kec kecVar, hec hecVar) {
        this.b = kecVar;
        this.a = hecVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        kec kecVar = this.b;
        aec aecVar = kecVar.n;
        if (z) {
            df9 adapter = aecVar.getAdapter();
            hdb hdbVar = kecVar.w;
            if (adapter == hdbVar) {
                return;
            } else {
                aecVar.setAdapter(hdbVar);
            }
        } else {
            df9 adapter2 = aecVar.getAdapter();
            jec jecVar = kecVar.s;
            if (adapter2 == jecVar) {
                return;
            } else {
                aecVar.setAdapter(jecVar);
            }
        }
        if (aecVar.getAdapter().b() > 0) {
            kecVar.r.h1(0, am.M(58.0f) + (-aecVar.getPaddingTop()) + kecVar.F, false);
        }
    }
}

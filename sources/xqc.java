// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class xqc {
    public final /* synthetic */ grc a;
    public final /* synthetic */ jrc b;

    public xqc(jrc jrcVar, grc grcVar) {
        this.b = jrcVar;
        this.a = grcVar;
    }

    public final int a() {
        return this.b.s.w;
    }

    public final void b(boolean z) {
        jrc jrcVar = this.b;
        zqc zqcVar = jrcVar.n;
        if (z) {
            zo9 adapter = zqcVar.getAdapter();
            pob pobVar = jrcVar.w;
            if (adapter == pobVar) {
                return;
            } else {
                zqcVar.setAdapter(pobVar);
            }
        } else {
            zo9 adapter2 = zqcVar.getAdapter();
            irc ircVar = jrcVar.s;
            if (adapter2 == ircVar) {
                return;
            } else {
                zqcVar.setAdapter(ircVar);
            }
        }
        if (zqcVar.getAdapter().b() > 0) {
            jrcVar.r.h1(0, cn.M(58.0f) + (-zqcVar.getPaddingTop()) + jrcVar.I, false);
        }
    }
}

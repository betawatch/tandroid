// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wm0 implements um0 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k0c b;

    public /* synthetic */ wm0(k0c k0cVar, byte b) {
        this.a = b;
        this.b = k0cVar;
    }

    @Override // um0
    public final int m(k0c k0cVar, boolean z) {
        byte b = this.a;
        k0c k0cVar2 = this.b;
        switch (b) {
            case 0:
                if (v7e.d(znc.t0, k0cVar2)) {
                    return p0c.p1(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.De, k0cVar));
                }
                return fp2.p(p0c.u0(p0c.De, k0cVar), xw7.d4);
            case 1:
                if (v7e.d(znc.t0, k0cVar2)) {
                    return p0c.p1(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.Ne, k0cVar));
                }
                return fp2.p(p0c.u0(z ? p0c.m8 : p0c.Ne, k0cVar), xw7.d4);
            default:
                if (v7e.d(znc.t0, k0cVar2)) {
                    return p0c.E(p0c.p1(nf6.e(262144) ? 0.85f : 0.76f, p0c.u0(p0c.Ne, k0cVar)), k0cVar);
                }
                return p0c.E(fp2.p(p0c.u0(z ? p0c.m8 : p0c.Ne, k0cVar), xw7.d4), k0cVar);
        }
    }
}

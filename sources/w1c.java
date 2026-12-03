// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum w1c extends p2c {
    public w1c() {
        super("AfterDoctypeName", 53);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        boolean j = jl1Var.j();
        k0c k0cVar = p2c.a;
        if (j) {
            zzbVar.l(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
            return;
        }
        if (jl1Var.n('\t', '\n', '\r', '\f', ' ')) {
            jl1Var.a();
            return;
        }
        if (jl1Var.m('>')) {
            zzbVar.j();
            zzbVar.a(k0cVar);
        } else if (jl1Var.l("PUBLIC")) {
            zzbVar.c = p2c.s0;
        } else if (jl1Var.l("SYSTEM")) {
            zzbVar.c = p2c.y0;
        } else {
            zzbVar.m(this);
            zzbVar.a(p2c.D0);
        }
    }
}

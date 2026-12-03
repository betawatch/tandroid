// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum x1c extends p2c {
    public x1c() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        if (d == '\t' || d == '\n' || d == '\f' || d == '\r' || d == ' ') {
            zzbVar.c = p2c.t0;
            return;
        }
        if (d == '\"') {
            zzbVar.m(this);
            zzbVar.c = p2c.u0;
            return;
        }
        if (d == '\'') {
            zzbVar.m(this);
            zzbVar.c = p2c.v0;
            return;
        }
        k0c k0cVar = p2c.a;
        if (d == '>') {
            zzbVar.m(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        } else if (d != 65535) {
            zzbVar.m(this);
            zzbVar.c = p2c.D0;
        } else {
            zzbVar.l(this);
            zzbVar.j();
            zzbVar.c = k0cVar;
        }
    }
}

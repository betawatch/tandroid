// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public enum x0c extends p2c {
    public x0c() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override // p2c
    public final void c(zzb zzbVar, jl1 jl1Var) {
        char d = jl1Var.d();
        u0c u0cVar = p2c.S;
        if (d == 0) {
            zzbVar.m(this);
            zzbVar.f((char) 65533);
            zzbVar.c = u0cVar;
            return;
        }
        if (d == '-') {
            zzbVar.f(d);
            return;
        }
        if (d == '<') {
            zzbVar.f(d);
            zzbVar.c = p2c.V;
        } else if (d == '>') {
            zzbVar.f(d);
            zzbVar.c = p2c.f;
        } else if (d != 65535) {
            zzbVar.f(d);
            zzbVar.c = u0cVar;
        } else {
            zzbVar.l(this);
            zzbVar.c = p2c.a;
        }
    }
}

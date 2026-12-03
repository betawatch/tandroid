// default package

import j$.util.Objects;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class zl7 {
    public final m7c a;
    public final v7c b;
    public final u7c c;
    public final dcc d;
    public final boolean e;
    public final boolean f;
    public int g;
    public cr4 h;

    public zl7(m7c m7cVar, v7c v7cVar, u7c u7cVar) {
        this.a = m7cVar;
        this.b = v7cVar;
        this.c = u7cVar;
        int i = m7cVar.b;
        cr4 cr4Var = m7cVar.g;
        this.e = i == 2;
        this.f = Objects.equals(cr4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(cr4Var.t) ? new dcc() : null;
    }
}

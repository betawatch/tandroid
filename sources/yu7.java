// default package

import j$.util.Objects;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class yu7 {
    public final e4e a;
    public final n4e b;
    public final m4e c;
    public final e9e d;
    public final boolean e;
    public final boolean f;
    public int g;
    public bx4 h;

    public yu7(e4e e4eVar, n4e n4eVar, m4e m4eVar) {
        this.a = e4eVar;
        this.b = n4eVar;
        this.c = m4eVar;
        int i = e4eVar.b;
        bx4 bx4Var = e4eVar.g;
        this.e = i == 2;
        this.f = Objects.equals(bx4Var.t, "application/x-itut-t35");
        this.d = "audio/true-hd".equals(bx4Var.t) ? new e9e() : null;
    }
}

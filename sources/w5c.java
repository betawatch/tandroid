// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum w5c extends a7c {
    public w5c() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        if (ul1Var.k("--")) {
            k4cVar.n.s();
            k4cVar.c = a7c.i0;
        } else if (ul1Var.l("DOCTYPE")) {
            k4cVar.c = a7c.o0;
        } else if (ul1Var.k("[CDATA[")) {
            k4cVar.e();
            k4cVar.c = a7c.E0;
        } else {
            k4cVar.m(this);
            k4cVar.a(a7c.g0);
        }
    }
}

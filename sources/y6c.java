// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum y6c extends a7c {
    public y6c() {
        super("TagOpen", 7);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        char i = ul1Var.i();
        if (i == '!') {
            k4cVar.a(a7c.h0);
            return;
        }
        if (i == '/') {
            k4cVar.a(a7c.n);
            return;
        }
        if (i == '?') {
            k4cVar.a(a7c.g0);
            return;
        }
        if (ul1Var.o()) {
            k4cVar.d(true);
            k4cVar.c = a7c.r;
        } else {
            k4cVar.m(this);
            k4cVar.f('<');
            k4cVar.c = a7c.a;
        }
    }
}

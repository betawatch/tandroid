// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public enum y5c extends a7c {
    public y5c() {
        super("CommentStartDash", 45);
    }

    @Override // a7c
    public final void c(k4c k4cVar, ul1 ul1Var) {
        z3c z3cVar = k4cVar.n;
        char d = ul1Var.d();
        z5c z5cVar = a7c.k0;
        if (d == 0) {
            k4cVar.m(this);
            z3cVar.e.append((char) 65533);
            k4cVar.c = z5cVar;
            return;
        }
        if (d == '-') {
            k4cVar.c = a7c.j0;
            return;
        }
        v4c v4cVar = a7c.a;
        if (d == '>') {
            k4cVar.m(this);
            k4cVar.i();
            k4cVar.c = v4cVar;
        } else if (d != 65535) {
            z3cVar.e.append(d);
            k4cVar.c = z5cVar;
        } else {
            k4cVar.l(this);
            k4cVar.i();
            k4cVar.c = v4cVar;
        }
    }
}

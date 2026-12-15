// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum w4c extends e7c {
    public w4c() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        if (d == '!') {
            o4cVar.h("<!");
            o4cVar.c = e7c.J;
        } else if (d == '/') {
            o4cVar.e();
            o4cVar.c = e7c.H;
        } else {
            o4cVar.h("<");
            ul1Var.q();
            o4cVar.c = e7c.f;
        }
    }
}

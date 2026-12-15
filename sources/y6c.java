// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public enum y6c extends e7c {
    public y6c() {
        super("BogusDoctype", 65);
    }

    @Override // e7c
    public final void c(o4c o4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        z4c z4cVar = e7c.a;
        if (d == '>') {
            o4cVar.j();
            o4cVar.c = z4cVar;
        } else {
            if (d != 65535) {
                return;
            }
            o4cVar.j();
            o4cVar.c = z4cVar;
        }
    }
}

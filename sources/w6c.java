// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum w6c extends c7c {
    public w6c() {
        super("BogusDoctype", 65);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        char d = ul1Var.d();
        x4c x4cVar = c7c.a;
        if (d == '>') {
            m4cVar.j();
            m4cVar.c = x4cVar;
        } else {
            if (d != 65535) {
                return;
            }
            m4cVar.j();
            m4cVar.c = x4cVar;
        }
    }
}

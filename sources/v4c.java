// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public enum v4c extends c7c {
    public v4c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // c7c
    public final void c(m4c m4cVar, ul1 ul1Var) {
        if (ul1Var.o()) {
            m4cVar.d(false);
            m4cVar.c = c7c.I;
        } else {
            m4cVar.h("</");
            m4cVar.c = c7c.f;
        }
    }
}

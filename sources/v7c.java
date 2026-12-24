// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public enum v7c extends t9c {
    public v7c() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override // t9c
    public final void c(d7c d7cVar, rl1 rl1Var) {
        if (!rl1Var.o()) {
            d7cVar.h("</");
            d7cVar.c = t9c.L;
            return;
        }
        d7cVar.d(false);
        y6c y6cVar = d7cVar.i;
        char i = rl1Var.i();
        y6cVar.getClass();
        y6cVar.y(String.valueOf(i));
        d7cVar.h.append(rl1Var.i());
        d7cVar.a(t9c.Q);
    }
}

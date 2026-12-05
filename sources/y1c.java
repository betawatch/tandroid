// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public enum y1c extends f4c {
    public y1c() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override // f4c
    public final void c(p1c p1cVar, jl1 jl1Var) {
        if (jl1Var.o()) {
            p1cVar.d(false);
            p1cVar.c = f4c.I;
        } else {
            p1cVar.h("</");
            p1cVar.c = f4c.f;
        }
    }
}

// default package

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final class za6 {
    public final wa6 a;
    public final bjc b = new bjc(0.0f);
    public final bjc c = new bjc(0.0f);
    public final bjc d = new bjc(0.0f);
    public final bjc e = new bjc(0.0f);
    public final bjc f = new bjc(0.0f);
    public final bjc g = new bjc(0.0f);

    public za6(ab6 ab6Var, wa6 wa6Var) {
        this.a = wa6Var;
    }

    public final void a(int i, boolean z) {
        bjc bjcVar = this.c;
        bjc bjcVar2 = this.b;
        if (z) {
            bjcVar2.c = i;
            bjcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            bjcVar2.d(i);
            bjcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}

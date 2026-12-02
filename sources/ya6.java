// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class ya6 {
    public final va6 a;
    public final bjc b = new bjc(0.0f);
    public final bjc c = new bjc(0.0f);
    public final bjc d = new bjc(0.0f);
    public final bjc e = new bjc(0.0f);
    public final bjc f = new bjc(0.0f);
    public final bjc g = new bjc(0.0f);

    public ya6(za6 za6Var, va6 va6Var) {
        this.a = va6Var;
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

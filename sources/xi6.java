// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xi6 {
    public final ui6 a;
    public final jwc b = new jwc(0.0f);
    public final jwc c = new jwc(0.0f);
    public final jwc d = new jwc(0.0f);
    public final jwc e = new jwc(0.0f);
    public final jwc f = new jwc(0.0f);
    public final jwc g = new jwc(0.0f);

    public xi6(yi6 yi6Var, ui6 ui6Var) {
        this.a = ui6Var;
    }

    public final void a(int i, boolean z) {
        jwc jwcVar = this.c;
        jwc jwcVar2 = this.b;
        if (z) {
            jwcVar2.c = i;
            jwcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            jwcVar2.d(i);
            jwcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}

// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final class xa6 {
    public final ua6 a;
    public final ajc b = new ajc(0.0f);
    public final ajc c = new ajc(0.0f);
    public final ajc d = new ajc(0.0f);
    public final ajc e = new ajc(0.0f);
    public final ajc f = new ajc(0.0f);
    public final ajc g = new ajc(0.0f);

    public xa6(ya6 ya6Var, ua6 ua6Var) {
        this.a = ua6Var;
    }

    public final void a(int i, boolean z) {
        ajc ajcVar = this.c;
        ajc ajcVar2 = this.b;
        if (z) {
            ajcVar2.c = i;
            ajcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            ajcVar2.d(i);
            ajcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}

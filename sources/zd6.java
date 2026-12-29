// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class zd6 {
    public final wd6 a;
    public final fcf b = new fcf(0.0f);
    public final fcf c = new fcf(0.0f);
    public final fcf d = new fcf(0.0f);
    public final fcf e = new fcf(0.0f);
    public final fcf f = new fcf(0.0f);
    public final fcf g = new fcf(0.0f);

    public zd6(ae6 ae6Var, wd6 wd6Var) {
        this.a = wd6Var;
    }

    public final void a(int i, boolean z) {
        fcf fcfVar = this.c;
        fcf fcfVar2 = this.b;
        if (z) {
            fcfVar2.c = i;
            fcfVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            fcfVar2.d(i);
            fcfVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}

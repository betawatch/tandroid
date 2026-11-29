// default package

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class y86 {
    public final v86 a;
    public final cgc b = new cgc(0.0f);
    public final cgc c = new cgc(0.0f);
    public final cgc d = new cgc(0.0f);
    public final cgc e = new cgc(0.0f);
    public final cgc f = new cgc(0.0f);
    public final cgc g = new cgc(0.0f);

    public y86(z86 z86Var, v86 v86Var) {
        this.a = v86Var;
    }

    public final void a(int i, boolean z) {
        cgc cgcVar = this.c;
        cgc cgcVar2 = this.b;
        if (z) {
            cgcVar2.c = i;
            cgcVar.c = i > 0 ? 1.0f : 0.0f;
        } else {
            cgcVar2.d(i);
            cgcVar.d(i > 0 ? 1.0f : 0.0f);
        }
    }
}

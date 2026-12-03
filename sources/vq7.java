// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class vq7 {
    public float a;
    public float b;
    public nva c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ xq7 f;

    public vq7(xq7 xq7Var, float f, float f2) {
        this.f = xq7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.b = f;
        if (this.c == null) {
            nva nvaVar = new nva(new qn4(this.a));
            this.c = nvaVar;
            nvaVar.m = dq1.k(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new g20(this, (byte) 7));
            this.c.a(new gx0(this, (byte) 6));
        }
        nva nvaVar2 = this.c;
        if (!nvaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            nvaVar2.b = f2;
            nvaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        nvaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        nva nvaVar = this.c;
        return nvaVar != null && nvaVar.f;
    }
}

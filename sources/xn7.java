// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xn7 {
    public float a;
    public float b;
    public hsa c;
    public boolean d;
    public boolean e;
    public final /* synthetic */ zn7 f;

    public xn7(zn7 zn7Var, float f, float f2) {
        this.f = zn7Var;
        this.a = f;
        this.b = f2;
    }

    public final void a(float f) {
        this.b = f;
        if (this.c == null) {
            hsa hsaVar = new hsa(new tl4(this.a));
            this.c = hsaVar;
            hsaVar.m = dp1.j(f, 460.0f, 1.0f);
            this.c.f(0.001f);
            this.c.b(new h10(this, (byte) 8));
            this.c.a(new iw0(this, (byte) 5));
        }
        hsa hsaVar2 = this.c;
        if (!hsaVar2.f) {
            float f2 = this.a;
            if (f2 == f) {
                return;
            }
            hsaVar2.b = f2;
            hsaVar2.c = true;
        }
        boolean z = f > this.a;
        this.d = z;
        hsaVar2.c(z ? f + 0.004f : f - 0.004f);
    }

    public final boolean b() {
        hsa hsaVar = this.c;
        return hsaVar != null && hsaVar.f;
    }
}

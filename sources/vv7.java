// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class vv7 implements ubf {
    public final /* synthetic */ boolean[] a;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ v87 d;
    public final /* synthetic */ boolean e;

    public /* synthetic */ vv7(boolean[] zArr, int[] iArr, boolean z, v87 v87Var, boolean z2) {
        this.a = zArr;
        this.b = iArr;
        this.c = z;
        this.d = v87Var;
        this.e = z2;
    }

    @Override // ubf
    public final void a(Object obj) {
        v87 v87Var;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        boolean[] zArr = this.a;
        if (!booleanValue) {
            zArr[0] = true;
        }
        int[] iArr = this.b;
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || zArr[0] || !this.c || (v87Var = this.d) == null) {
            return;
        }
        xu7 xu7Var = (xu7) v87Var.b;
        if (xu7Var.h) {
            return;
        }
        if (this.e) {
            xu7Var.y1(1, true);
        }
        nm.i3(new xt7(xu7Var, (byte) 4), 150L);
    }
}

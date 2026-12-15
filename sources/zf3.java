// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class zf3 extends fg3 implements Comparable {
    public final int e;
    public final int f;

    public zf3(int i, dcc dccVar, int i2, cg3 cg3Var, int i3) {
        super(i, dccVar, i2);
        int i4;
        this.e = g37.c(i3, cg3Var.B0) ? 1 : 0;
        is4 is4Var = this.d;
        int i5 = is4Var.A;
        int i6 = -1;
        if (i5 != -1 && (i4 = is4Var.B) != -1) {
            i6 = i5 * i4;
        }
        this.f = i6;
    }

    @Override // fg3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((zf3) obj).f);
    }
}

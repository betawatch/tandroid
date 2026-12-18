// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class xh3 extends di3 implements Comparable {
    public final int e;
    public final int f;

    public xh3(int i, nkc nkcVar, int i2, ai3 ai3Var, int i3) {
        super(i, nkcVar, i2);
        this.e = le9.d(i3, ai3Var.B0) ? 1 : 0;
        this.f = this.d.b();
    }

    @Override // di3
    public final int a() {
        return this.e;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Integer.compare(this.f, ((xh3) obj).f);
    }
}

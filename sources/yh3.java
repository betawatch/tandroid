// default package

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class yh3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public yh3(int i, ew4 ew4Var) {
        this.a = (ew4Var.e & 1) != 0;
        this.b = le9.d(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        yh3 yh3Var = (yh3) obj;
        return ft2.a.d(this.b, yh3Var.b).d(this.a, yh3Var.a).f();
    }
}

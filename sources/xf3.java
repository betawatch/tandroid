// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class xf3 implements Comparable {
    public final boolean a;
    public final boolean b;

    public xf3(is4 is4Var, int i) {
        this.a = (is4Var.e & 1) != 0;
        this.b = j47.c(i, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        xf3 xf3Var = (xf3) obj;
        return yr2.a.c(this.b, xf3Var.b).c(this.a, xf3Var.a).e();
    }
}

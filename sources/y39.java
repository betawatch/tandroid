// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class y39 {
    public final ct4 a;
    public final long b;

    public y39(a49 a49Var, ct4 ct4Var) {
        long length;
        this.a = ct4Var;
        long length2 = ((a49Var.b.length() + a49Var.a.length()) << 1) + 128;
        of6 of6Var = (of6) ct4Var.b;
        if (of6Var == null) {
            length = 1024;
        } else {
            length = (((int[]) of6Var.c) == null ? 0L : ((int[]) of6Var.c).length << 2) + (((int[]) of6Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}

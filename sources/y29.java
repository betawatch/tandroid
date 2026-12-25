// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class y29 {
    public final at4 a;
    public final long b;

    public y29(a39 a39Var, at4 at4Var) {
        long length;
        this.a = at4Var;
        long length2 = ((a39Var.b.length() + a39Var.a.length()) << 1) + 128;
        lf6 lf6Var = (lf6) at4Var.b;
        if (lf6Var == null) {
            length = 1024;
        } else {
            length = (((int[]) lf6Var.c) == null ? 0L : ((int[]) lf6Var.c).length << 2) + (((int[]) lf6Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}

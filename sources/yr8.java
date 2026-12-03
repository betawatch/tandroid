// default package

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class yr8 {
    public final sp4 a;
    public final long b;

    public yr8(as8 as8Var, sp4 sp4Var) {
        long length;
        this.a = sp4Var;
        long length2 = ((as8Var.b.length() + as8Var.a.length()) << 1) + 128;
        f66 f66Var = (f66) sp4Var.b;
        if (f66Var == null) {
            length = 1024;
        } else {
            length = (((int[]) f66Var.c) == null ? 0L : ((int[]) f66Var.c).length << 2) + (((int[]) f66Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}

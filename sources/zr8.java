// default package

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class zr8 {
    public final up4 a;
    public final long b;

    public zr8(bs8 bs8Var, up4 up4Var) {
        long length;
        this.a = up4Var;
        long length2 = ((bs8Var.b.length() + bs8Var.a.length()) << 1) + 128;
        h66 h66Var = (h66) up4Var.b;
        if (h66Var == null) {
            length = 1024;
        } else {
            length = (((int[]) h66Var.c) == null ? 0L : ((int[]) h66Var.c).length << 2) + (((int[]) h66Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}

// default package

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class zr8 {
    public final tp4 a;
    public final long b;

    public zr8(bs8 bs8Var, tp4 tp4Var) {
        long length;
        this.a = tp4Var;
        long length2 = ((bs8Var.b.length() + bs8Var.a.length()) << 1) + 128;
        g66 g66Var = (g66) tp4Var.b;
        if (g66Var == null) {
            length = 1024;
        } else {
            length = (((int[]) g66Var.c) == null ? 0L : ((int[]) g66Var.c).length << 2) + (((int[]) g66Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}

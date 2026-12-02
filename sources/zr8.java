// default package

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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

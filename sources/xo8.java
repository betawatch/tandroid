// default package

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class xo8 {
    public final rn4 a;
    public final long b;

    public xo8(zo8 zo8Var, rn4 rn4Var) {
        long length;
        this.a = rn4Var;
        long length2 = ((zo8Var.b.length() + zo8Var.a.length()) << 1) + 128;
        l36 l36Var = (l36) rn4Var.b;
        if (l36Var == null) {
            length = 1024;
        } else {
            length = (((int[]) l36Var.c) == null ? 0L : ((int[]) l36Var.c).length << 2) + (((int[]) l36Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}

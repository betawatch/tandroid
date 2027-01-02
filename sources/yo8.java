// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class yo8 {
    public final u38 a;
    public final long b;

    public yo8(ap8 ap8Var, u38 u38Var) {
        long length;
        this.a = u38Var;
        long length2 = ((ap8Var.b.length() + ap8Var.a.length()) << 1) + 128;
        s36 s36Var = (s36) u38Var.b;
        if (s36Var == null) {
            length = 1024;
        } else {
            length = (((int[]) s36Var.c) == null ? 0L : ((int[]) s36Var.c).length << 2) + (((int[]) s36Var.b).length << 2) + 64;
        }
        this.b = length2 + length;
    }
}

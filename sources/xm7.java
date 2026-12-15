// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class xm7 {
    public final char a;
    public final int b;
    public final xm7 c;
    public final int d;

    public xm7(char c, yv3 yv3Var, int i, xm7 xm7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = xm7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(yv3Var.a[i].charset()).length;
        length = (xm7Var == null ? 0 : xm7Var.b) != i ? length + 3 : length;
        this.d = xm7Var != null ? length + xm7Var.d : length;
    }
}

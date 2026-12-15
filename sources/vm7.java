// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class vm7 {
    public final char a;
    public final int b;
    public final vm7 c;
    public final int d;

    public vm7(char c, yv3 yv3Var, int i, vm7 vm7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = vm7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(yv3Var.a[i].charset()).length;
        length = (vm7Var == null ? 0 : vm7Var.b) != i ? length + 3 : length;
        this.d = vm7Var != null ? length + vm7Var.d : length;
    }
}

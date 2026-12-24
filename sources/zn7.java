// default package

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class zn7 {
    public final char a;
    public final int b;
    public final zn7 c;
    public final int d;

    public zn7(char c, zv3 zv3Var, int i, zn7 zn7Var) {
        char c2 = c == 65535 ? (char) 1000 : c;
        this.a = c2;
        this.b = i;
        this.c = zn7Var;
        int length = c2 == 1000 ? 1 : String.valueOf(c).getBytes(zv3Var.a[i].charset()).length;
        length = (zn7Var == null ? 0 : zn7Var.b) != i ? length + 3 : length;
        this.d = zn7Var != null ? length + zn7Var.d : length;
    }
}

// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class wm7 {
    public final fn7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ lp3 e;

    public wm7(lp3 lp3Var, fn7 fn7Var, int i, int i2, int i3) {
        this.e = lp3Var;
        this.a = fn7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        fn7 fn7Var = this.a;
        fn7 fn7Var2 = fn7.h;
        int i = this.d;
        if (fn7Var != fn7Var2) {
            return i;
        }
        vl4 vl4Var = (vl4) this.e.d;
        xv3 xv3Var = (xv3) vl4Var.c;
        String str = (String) vl4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(xv3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        fn7 fn7Var = this.a;
        sb.append(fn7Var);
        sb.append('(');
        vl4 vl4Var = (vl4) this.e.d;
        if (fn7Var == fn7.n) {
            xv3 xv3Var = (xv3) vl4Var.c;
            sb.append(xv3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) vl4Var.b;
            int i = this.d;
            int i2 = this.b;
            String substring = str.substring(i2, i + i2);
            StringBuilder sb2 = new StringBuilder();
            for (int i3 = 0; i3 < substring.length(); i3++) {
                if (substring.charAt(i3) < ' ' || substring.charAt(i3) > '~') {
                    sb2.append('.');
                } else {
                    sb2.append(substring.charAt(i3));
                }
            }
            sb.append(sb2.toString());
        }
        sb.append(')');
        return sb.toString();
    }
}

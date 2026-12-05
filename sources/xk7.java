// default package

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class xk7 {
    public final gl7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ oo3 e;

    public xk7(oo3 oo3Var, gl7 gl7Var, int i, int i2, int i3) {
        this.e = oo3Var;
        this.a = gl7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        gl7 gl7Var = this.a;
        gl7 gl7Var2 = gl7.h;
        int i = this.d;
        if (gl7Var != gl7Var2) {
            return i;
        }
        bl4 bl4Var = (bl4) this.e.c;
        bv3 bv3Var = (bv3) bl4Var.c;
        String str = (String) bl4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(bv3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        gl7 gl7Var = this.a;
        sb.append(gl7Var);
        sb.append('(');
        bl4 bl4Var = (bl4) this.e.c;
        if (gl7Var == gl7.n) {
            bv3 bv3Var = (bv3) bl4Var.c;
            sb.append(bv3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) bl4Var.b;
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

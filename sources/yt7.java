// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yt7 {
    public final hu7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ t63 e;

    public yt7(t63 t63Var, hu7 hu7Var, int i, int i2, int i3) {
        this.e = t63Var;
        this.a = hu7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        hu7 hu7Var = this.a;
        hu7 hu7Var2 = hu7.h;
        int i = this.d;
        if (hu7Var != hu7Var2) {
            return i;
        }
        mq4 mq4Var = (mq4) this.e.d;
        nz3 nz3Var = (nz3) mq4Var.c;
        String str = (String) mq4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(nz3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        hu7 hu7Var = this.a;
        sb.append(hu7Var);
        sb.append('(');
        mq4 mq4Var = (mq4) this.e.d;
        if (hu7Var == hu7.n) {
            nz3 nz3Var = (nz3) mq4Var.c;
            sb.append(nz3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) mq4Var.b;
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

// default package

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wl7 {
    public final fm7 a;
    public final int b;
    public final int c;
    public final int d;
    public final /* synthetic */ wo3 e;

    public wl7(wo3 wo3Var, fm7 fm7Var, int i, int i2, int i3) {
        this.e = wo3Var;
        this.a = fm7Var;
        this.b = i;
        this.c = i2;
        this.d = i3;
    }

    public final int a() {
        fm7 fm7Var = this.a;
        fm7 fm7Var2 = fm7.h;
        int i = this.d;
        if (fm7Var != fm7Var2) {
            return i;
        }
        hl4 hl4Var = (hl4) this.e.c;
        hv3 hv3Var = (hv3) hl4Var.c;
        String str = (String) hl4Var.b;
        int i2 = this.b;
        return str.substring(i2, i + i2).getBytes(hv3Var.a[this.c].charset()).length;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        fm7 fm7Var = this.a;
        sb.append(fm7Var);
        sb.append('(');
        hl4 hl4Var = (hl4) this.e.c;
        if (fm7Var == fm7.n) {
            hv3 hv3Var = (hv3) hl4Var.c;
            sb.append(hv3Var.a[this.c].charset().displayName());
        } else {
            String str = (String) hl4Var.b;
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

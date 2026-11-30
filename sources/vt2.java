// default package

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class vt2 {
    public String a;

    public static vt2 a(i18 i18Var) {
        String str;
        i18Var.O(2);
        int A = i18Var.A();
        int i = A >> 1;
        int A2 = ((A & 1) << 5) | ((i18Var.A() >> 3) & 31);
        if (i == 4 || i == 5 || i == 7 || i == 8) {
            str = "dvhe";
        } else if (i == 9) {
            str = "dvav";
        } else {
            if (i != 10) {
                return null;
            }
            str = "dav1";
        }
        StringBuilder sb = new StringBuilder(str);
        sb.append(i < 10 ? ".0" : ".");
        sb.append(i);
        sb.append(A2 < 10 ? ".0" : ".");
        sb.append(A2);
        String sb2 = sb.toString();
        vt2 vt2Var = new vt2();
        vt2Var.a = sb2;
        return vt2Var;
    }
}

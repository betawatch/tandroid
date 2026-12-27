// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class wvg {
    public static void a(wmd wmdVar, wmd wmdVar2, int i) {
        if (wmdVar == null || wmdVar2 == null || wmdVar == wmdVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(wmdVar.g);
        cw6 cw6Var = (cw6) wmdVar.f;
        cw6 cw6Var2 = (cw6) wmdVar2.f;
        while (cw6Var != cw6Var2) {
            sb.append(((wmd) cw6Var).g);
            cw6 cw6Var3 = (cw6) cw6Var.f;
            cw6Var.g();
            cw6Var = cw6Var3;
        }
        wmdVar.g = sb.toString();
    }

    public static void b(cw6 cw6Var, cw6 cw6Var2) {
        wmd wmdVar = null;
        wmd wmdVar2 = null;
        int i = 0;
        while (cw6Var != null) {
            if (cw6Var instanceof wmd) {
                wmdVar2 = (wmd) cw6Var;
                if (wmdVar == null) {
                    wmdVar = wmdVar2;
                }
                i = wmdVar2.g.length() + i;
            } else {
                a(wmdVar, wmdVar2, i);
                wmdVar = null;
                wmdVar2 = null;
                i = 0;
            }
            if (cw6Var == cw6Var2) {
                break;
            } else {
                cw6Var = (cw6) cw6Var.f;
            }
        }
        a(wmdVar, wmdVar2, i);
    }
}

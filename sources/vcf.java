// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class vcf {
    public static void a(u3c u3cVar, u3c u3cVar2, int i) {
        if (u3cVar == null || u3cVar2 == null || u3cVar == u3cVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(u3cVar.g);
        iw6 iw6Var = (iw6) u3cVar.f;
        iw6 iw6Var2 = (iw6) u3cVar2.f;
        while (iw6Var != iw6Var2) {
            sb.append(((u3c) iw6Var).g);
            iw6 iw6Var3 = (iw6) iw6Var.f;
            iw6Var.g();
            iw6Var = iw6Var3;
        }
        u3cVar.g = sb.toString();
    }

    public static void b(iw6 iw6Var, iw6 iw6Var2) {
        u3c u3cVar = null;
        u3c u3cVar2 = null;
        int i = 0;
        while (iw6Var != null) {
            if (iw6Var instanceof u3c) {
                u3cVar2 = (u3c) iw6Var;
                if (u3cVar == null) {
                    u3cVar = u3cVar2;
                }
                i = u3cVar2.g.length() + i;
            } else {
                a(u3cVar, u3cVar2, i);
                u3cVar = null;
                u3cVar2 = null;
                i = 0;
            }
            if (iw6Var == iw6Var2) {
                break;
            } else {
                iw6Var = (iw6) iw6Var.f;
            }
        }
        a(u3cVar, u3cVar2, i);
    }
}

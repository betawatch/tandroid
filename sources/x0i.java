// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class x0i {
    public static void a(pre preVar, pre preVar2, int i) {
        if (preVar == null || preVar2 == null || preVar == preVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(preVar.g);
        an6 an6Var = (an6) preVar.f;
        an6 an6Var2 = (an6) preVar2.f;
        while (an6Var != an6Var2) {
            sb.append(((pre) an6Var).g);
            an6 an6Var3 = (an6) an6Var.f;
            an6Var.g();
            an6Var = an6Var3;
        }
        preVar.g = sb.toString();
    }

    public static void b(an6 an6Var, an6 an6Var2) {
        pre preVar = null;
        pre preVar2 = null;
        int i = 0;
        while (an6Var != null) {
            if (an6Var instanceof pre) {
                preVar2 = (pre) an6Var;
                if (preVar == null) {
                    preVar = preVar2;
                }
                i = preVar2.g.length() + i;
            } else {
                a(preVar, preVar2, i);
                preVar = null;
                preVar2 = null;
                i = 0;
            }
            if (an6Var == an6Var2) {
                break;
            } else {
                an6Var = (an6) an6Var.f;
            }
        }
        a(preVar, preVar2, i);
    }
}

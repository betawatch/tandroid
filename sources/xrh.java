// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class xrh {
    public static void a(nie nieVar, nie nieVar2, int i) {
        if (nieVar == null || nieVar2 == null || nieVar == nieVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(nieVar.g);
        rq6 rq6Var = (rq6) nieVar.f;
        rq6 rq6Var2 = (rq6) nieVar2.f;
        while (rq6Var != rq6Var2) {
            sb.append(((nie) rq6Var).g);
            rq6 rq6Var3 = (rq6) rq6Var.f;
            rq6Var.g();
            rq6Var = rq6Var3;
        }
        nieVar.g = sb.toString();
    }

    public static void b(rq6 rq6Var, rq6 rq6Var2) {
        nie nieVar = null;
        nie nieVar2 = null;
        int i = 0;
        while (rq6Var != null) {
            if (rq6Var instanceof nie) {
                nieVar2 = (nie) rq6Var;
                if (nieVar == null) {
                    nieVar = nieVar2;
                }
                i = nieVar2.g.length() + i;
            } else {
                a(nieVar, nieVar2, i);
                nieVar = null;
                nieVar2 = null;
                i = 0;
            }
            if (rq6Var == rq6Var2) {
                break;
            } else {
                rq6Var = (rq6) rq6Var.f;
            }
        }
        a(nieVar, nieVar2, i);
    }
}

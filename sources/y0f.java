// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public abstract class y0f {
    public static void a(uub uubVar, uub uubVar2, int i) {
        if (uubVar == null || uubVar2 == null || uubVar == uubVar2) {
            return;
        }
        StringBuilder sb = new StringBuilder(i);
        sb.append(uubVar.g);
        rp6 rp6Var = (rp6) uubVar.f;
        rp6 rp6Var2 = (rp6) uubVar2.f;
        while (rp6Var != rp6Var2) {
            sb.append(((uub) rp6Var).g);
            rp6 rp6Var3 = (rp6) rp6Var.f;
            rp6Var.g();
            rp6Var = rp6Var3;
        }
        uubVar.g = sb.toString();
    }

    public static void b(rp6 rp6Var, rp6 rp6Var2) {
        uub uubVar = null;
        uub uubVar2 = null;
        int i = 0;
        while (rp6Var != null) {
            if (rp6Var instanceof uub) {
                uubVar2 = (uub) rp6Var;
                if (uubVar == null) {
                    uubVar = uubVar2;
                }
                i = uubVar2.g.length() + i;
            } else {
                a(uubVar, uubVar2, i);
                uubVar = null;
                uubVar2 = null;
                i = 0;
            }
            if (rp6Var == rp6Var2) {
                break;
            } else {
                rp6Var = (rp6) rp6Var.f;
            }
        }
        a(uubVar, uubVar2, i);
    }
}

// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class xzg {
    public static vv8 a(vv8 vv8Var, vv8 vv8Var2) {
        if (vv8Var != null) {
            zs4 zs4Var = vv8Var.a;
            if (vv8Var2 != null) {
                uv8 uv8Var = new uv8();
                for (int i = 0; i < zs4Var.a.size(); i++) {
                    if (vv8Var2.a(zs4Var.a(i))) {
                        uv8Var.a.b(zs4Var.a(i));
                    }
                }
                return uv8Var.b();
            }
        }
        return vv8.b;
    }

    public static void b(zv8 zv8Var, m97 m97Var) {
        int i = m97Var.b;
        long j = m97Var.c;
        r06 r06Var = m97Var.a;
        if (i == -1) {
            if (zv8Var.m0(20)) {
                zv8Var.N0(r06Var);
                return;
            } else {
                if (r06Var.isEmpty()) {
                    return;
                }
                zv8Var.D0((x57) r06Var.get(0));
                return;
            }
        }
        if (zv8Var.m0(20)) {
            zv8Var.T(r06Var, m97Var.b, j);
        } else {
            if (r06Var.isEmpty()) {
                return;
            }
            zv8Var.r((x57) r06Var.get(0), j);
        }
    }
}

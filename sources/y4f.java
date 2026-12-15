// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public abstract class y4f {
    public static uo8 a(uo8 uo8Var, uo8 uo8Var2) {
        if (uo8Var != null) {
            io4 io4Var = uo8Var.a;
            if (uo8Var2 != null) {
                to8 to8Var = new to8();
                for (int i = 0; i < io4Var.a.size(); i++) {
                    if (uo8Var2.a(io4Var.a(i))) {
                        to8Var.a.b(io4Var.a(i));
                    }
                }
                return to8Var.b();
            }
        }
        return uo8.b;
    }

    public static void b(yo8 yo8Var, c37 c37Var) {
        int i = c37Var.b;
        long j = c37Var.c;
        zu5 zu5Var = c37Var.a;
        if (i == -1) {
            if (yo8Var.m0(20)) {
                yo8Var.N0(zu5Var);
                return;
            } else {
                if (zu5Var.isEmpty()) {
                    return;
                }
                yo8Var.D0((lz6) zu5Var.get(0));
                return;
            }
        }
        if (yo8Var.m0(20)) {
            yo8Var.T(zu5Var, c37Var.b, j);
        } else {
            if (zu5Var.isEmpty()) {
                return;
            }
            yo8Var.r((lz6) zu5Var.get(0), j);
        }
    }
}

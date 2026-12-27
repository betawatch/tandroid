// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class y1g {
    public static void a(long j, td8 td8Var, m4e[] m4eVarArr) {
        int i;
        while (true) {
            if (td8Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (td8Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = td8Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (td8Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = td8Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = td8Var.b + i3;
            if (i3 == -1 || i3 > td8Var.a()) {
                flf.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = td8Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = td8Var.A();
                int H = td8Var.H();
                int m = H == 49 ? td8Var.m() : 0;
                int A4 = td8Var.A();
                if (H == 47) {
                    td8Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, td8Var, m4eVarArr);
                }
            }
            td8Var.N(i4);
        }
    }

    public static void b(long j, td8 td8Var, m4e[] m4eVarArr) {
        int A = td8Var.A();
        if ((A & 64) != 0) {
            td8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = td8Var.b;
            for (m4e m4eVar : m4eVarArr) {
                td8Var.N(i2);
                m4eVar.e(i, td8Var);
                v2h.q(j != -9223372036854775807L);
                m4eVar.a(j, 1, i, 0, null);
            }
        }
    }
}

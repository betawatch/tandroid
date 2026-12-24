// default package

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class w9e {
    public static void a(long j, m88 m88Var, wec[] wecVarArr) {
        int i;
        while (true) {
            if (m88Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (m88Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = m88Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (m88Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = m88Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = m88Var.b + i3;
            if (i3 == -1 || i3 > m88Var.a()) {
                rtd.f("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = m88Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = m88Var.A();
                int H = m88Var.H();
                int m = H == 49 ? m88Var.m() : 0;
                int A4 = m88Var.A();
                if (H == 47) {
                    m88Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, m88Var, wecVarArr);
                }
            }
            m88Var.N(i4);
        }
    }

    public static void b(long j, m88 m88Var, wec[] wecVarArr) {
        int A = m88Var.A();
        if ((A & 64) != 0) {
            m88Var.O(1);
            int i = (A & 31) * 3;
            int i2 = m88Var.b;
            for (wec wecVar : wecVarArr) {
                m88Var.N(i2);
                wecVar.e(i, m88Var);
                vaf.p(j != -9223372036854775807L);
                wecVar.a(j, 1, i, 0, null);
            }
        }
    }
}

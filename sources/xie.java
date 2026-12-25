// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class xie {
    public static void a(long j, yd8 yd8Var, llc[] llcVarArr) {
        int i;
        while (true) {
            if (yd8Var.a() <= 1) {
                return;
            }
            int i2 = 0;
            while (true) {
                if (yd8Var.a() == 0) {
                    i = -1;
                    break;
                }
                int A = yd8Var.A();
                i2 += A;
                if (A != 255) {
                    i = i2;
                    break;
                }
            }
            int i3 = 0;
            while (true) {
                if (yd8Var.a() == 0) {
                    i3 = -1;
                    break;
                }
                int A2 = yd8Var.A();
                i3 += A2;
                if (A2 != 255) {
                    break;
                }
            }
            int i4 = yd8Var.b + i3;
            if (i3 == -1 || i3 > yd8Var.a()) {
                b2e.g("CeaUtil", "Skipping remainder of malformed SEI NAL unit.");
                i4 = yd8Var.c;
            } else if (i == 4 && i3 >= 8) {
                int A3 = yd8Var.A();
                int H = yd8Var.H();
                int m = H == 49 ? yd8Var.m() : 0;
                int A4 = yd8Var.A();
                if (H == 47) {
                    yd8Var.O(1);
                }
                boolean z = A3 == 181 && (H == 49 || H == 47) && A4 == 3;
                if (H == 49) {
                    z &= m == 1195456820;
                }
                if (z) {
                    b(j, yd8Var, llcVarArr);
                }
            }
            yd8Var.N(i4);
        }
    }

    public static void b(long j, yd8 yd8Var, llc[] llcVarArr) {
        int A = yd8Var.A();
        if ((A & 64) != 0) {
            yd8Var.O(1);
            int i = (A & 31) * 3;
            int i2 = yd8Var.b;
            for (llc llcVar : llcVarArr) {
                yd8Var.N(i2);
                llcVar.e(i, yd8Var);
                tjf.q(j != -9223372036854775807L);
                llcVar.a(j, 1, i, 0, null);
            }
        }
    }
}

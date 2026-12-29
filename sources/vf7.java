// default package

import android.os.SystemClock;
import java.util.HashMap;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class vf7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ long e;
    public final /* synthetic */ long f;
    public final /* synthetic */ long h;
    public final /* synthetic */ Object n;

    public /* synthetic */ vf7(mk7 mk7Var, long j, long j2, long j3, boolean z, int i, int i2) {
        this.n = mk7Var;
        this.e = j;
        this.f = j2;
        this.h = j3;
        this.c = z;
        this.b = i;
        this.d = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ek7 ek7Var;
        byte b = this.a;
        long j = this.h;
        long j2 = this.f;
        boolean z = this.c;
        Object obj = this.n;
        switch (b) {
            case 0:
                mk7 mk7Var = (mk7) obj;
                sp6 sp6Var = mk7Var.O1;
                HashMap hashMap = mk7Var.Q1;
                long j3 = this.e;
                if (j3 != 0) {
                    ek7Var = (ek7) hashMap.get(j2 + "_" + j3);
                } else {
                    ek7Var = (ek7) sp6Var.f(j2);
                }
                if (ek7Var == null) {
                    ek7Var = new ek7();
                    ek7Var.a = j2;
                    ek7Var.b = j3;
                    ek7Var.c = j;
                    ek7Var.f = SystemClock.elapsedRealtime() + 5000;
                    if (!z) {
                        if (j3 != 0) {
                            hashMap.put(j2 + "_" + j3, ek7Var);
                            mk7Var.P1.add(ek7Var);
                        } else {
                            sp6Var.k(j2, ek7Var);
                            mk7Var.N1.add(ek7Var);
                        }
                    }
                }
                ek7Var.e = this.b;
                ek7Var.d = this.d;
                if (z) {
                    mk7Var.P(ek7Var);
                    break;
                }
                break;
            default:
                uhb uhbVar = (uhb) obj;
                if (!uhbVar.i) {
                    int i = uhbVar.h;
                    int i2 = this.b;
                    if (i2 == i) {
                        int i3 = this.d;
                        if (!z) {
                            long j4 = this.e;
                            uhbVar.j(i3, null, null, j4, new long[]{j2}, new long[]{j}, j4, null, i2);
                            break;
                        } else {
                            if (uhbVar.m == i3) {
                                uhbVar.m = -1;
                            }
                            uhbVar.A = false;
                            uhbVar.q();
                            break;
                        }
                    }
                }
                break;
        }
    }

    public /* synthetic */ vf7(uhb uhbVar, int i, boolean z, int i2, long j, long j2, long j3) {
        this.n = uhbVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.e = j;
        this.f = j2;
        this.h = j3;
    }
}

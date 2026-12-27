// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ a38 e;

    public /* synthetic */ yo1(rx1 rx1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = rx1Var;
        this.d = j;
        this.b = z;
        this.c = z2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = 2131751837;
        long j = this.d;
        boolean z = this.c;
        boolean z2 = this.b;
        a38 a38Var = this.e;
        switch (b) {
            case 0:
                ((rx1) a38Var).n9(j, z2, z);
                break;
            case 1:
                is2 is2Var = (is2) a38Var;
                String M0 = qo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                dl.s0(is2Var, M0, qo6.M0(i, null), qo6.M0(2131745885, null), true, new cs2(is2Var, j, (byte) 0));
                break;
            case 2:
                it2 it2Var = (it2) a38Var;
                Context context = it2Var.getContext();
                krd krdVar = it2Var.K0;
                String M02 = qo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                df M = dl.M(context, krdVar, M02, qo6.M0(i, null), qo6.M0(2131745885, null), new hv((Object) it2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    qsd.X(textView, ord.k7, null);
                    break;
                }
                break;
            default:
                kq7 kq7Var = (kq7) a38Var;
                ArrayList arrayList = z2 ? kq7Var.r0 : kq7Var.q0;
                if (!z) {
                    arrayList.remove(Long.valueOf(j));
                    break;
                } else if (!arrayList.contains(Long.valueOf(j))) {
                    arrayList.add(Long.valueOf(j));
                    break;
                }
                break;
        }
    }

    public /* synthetic */ yo1(a38 a38Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = a38Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}

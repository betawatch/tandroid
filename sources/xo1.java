// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ m28 e;

    public /* synthetic */ xo1(qx1 qx1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = qx1Var;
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
        m28 m28Var = this.e;
        switch (b) {
            case 0:
                ((qx1) m28Var).n9(j, z2, z);
                break;
            case 1:
                hs2 hs2Var = (hs2) m28Var;
                String M0 = oo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                dl.s0(hs2Var, M0, oo6.M0(i, null), oo6.M0(2131745885, null), true, new bs2(hs2Var, j, (byte) 0));
                break;
            case 2:
                ht2 ht2Var = (ht2) m28Var;
                Context context = ht2Var.getContext();
                bqd bqdVar = ht2Var.K0;
                String M02 = oo6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                df M = dl.M(context, bqdVar, M02, oo6.M0(i, null), oo6.M0(2131745885, null), new hv((Object) ht2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    hrd.X(textView, fqd.k7, null);
                    break;
                }
                break;
            default:
                wp7 wp7Var = (wp7) m28Var;
                ArrayList arrayList = z2 ? wp7Var.r0 : wp7Var.q0;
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

    public /* synthetic */ xo1(m28 m28Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = m28Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}

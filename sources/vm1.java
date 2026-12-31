// default package

import android.content.Context;
import android.widget.TextView;
import java.util.ArrayList;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vm1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ long d;
    public final /* synthetic */ ss7 e;

    public /* synthetic */ vm1(wu1 wu1Var, long j, boolean z, boolean z2) {
        this.a = (byte) 0;
        this.e = wu1Var;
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
        ss7 ss7Var = this.e;
        switch (b) {
            case 0:
                ((wu1) ss7Var).n9(j, z2, z);
                break;
            case 1:
                go2 go2Var = (go2) ss7Var;
                String M0 = rf6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                sk.s0(go2Var, M0, rf6.M0(i, null), rf6.M0(2131745852, null), true, new ao2(go2Var, j, (byte) 0));
                break;
            case 2:
                fp2 fp2Var = (fp2) ss7Var;
                Context context = fp2Var.getContext();
                wue wueVar = fp2Var.K0;
                String M02 = rf6.M0(2131751838, null);
                if (z2) {
                    i = 2131751840;
                } else if (z) {
                    i = 2131751839;
                }
                bf M = sk.M(context, wueVar, M02, rf6.M0(i, null), rf6.M0(2131745852, null), new uu((Object) fp2Var, j, (byte) 10));
                M.show();
                TextView textView = (TextView) M.d(-1);
                if (textView != null) {
                    bwe.X(textView, ave.k7, null);
                    break;
                }
                break;
            default:
                gg7 gg7Var = (gg7) ss7Var;
                ArrayList arrayList = z2 ? gg7Var.r0 : gg7Var.q0;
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

    public /* synthetic */ vm1(ss7 ss7Var, boolean z, boolean z2, long j, byte b) {
        this.a = b;
        this.e = ss7Var;
        this.b = z;
        this.c = z2;
        this.d = j;
    }
}

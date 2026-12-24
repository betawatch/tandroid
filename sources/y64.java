// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j94 b;

    public /* synthetic */ y64(j94 j94Var, byte b) {
        this.a = b;
        this.b = j94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j94 j94Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                c74 c74Var = j94Var.x.U.K0;
                if (!c74Var.J) {
                    c74Var.d(true);
                    Utilities.B(new y64(j94Var, (byte) 1), new i94(j94Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = j94Var.r;
                ArrayList arrayList2 = j94Var.h;
                k94 k94Var = j94Var.x;
                p94 p94Var = k94Var.U;
                if (k94Var.Q == j94Var.b) {
                    arrayList2.remove(arrayList);
                    k94Var.I = j94Var.c;
                    k94Var.J = j94Var.d;
                    k94Var.K = j94Var.e;
                    k94Var.L = j94Var.f;
                    k94Var.M = arrayList2;
                    k94Var.N = j94Var.n;
                    k94Var.O = new ArrayList(arrayList);
                    p94Var.K0.d(false);
                    zo9 adapter = p94Var.H0.getAdapter();
                    k94 k94Var2 = p94Var.D0;
                    if (adapter != k94Var2) {
                        p94Var.H0.setAdapter(k94Var2);
                    }
                    k94Var.f();
                    break;
                }
                break;
        }
    }
}

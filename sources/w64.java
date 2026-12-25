// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w64 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h94 b;

    public /* synthetic */ w64(h94 h94Var, byte b) {
        this.a = b;
        this.b = h94Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h94 h94Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                a74 a74Var = h94Var.x.U.K0;
                if (!a74Var.J) {
                    a74Var.d(true);
                    Utilities.B(new w64(h94Var, (byte) 1), new g94(h94Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = h94Var.r;
                ArrayList arrayList2 = h94Var.h;
                i94 i94Var = h94Var.x;
                n94 n94Var = i94Var.U;
                if (i94Var.Q == h94Var.b) {
                    arrayList2.remove(arrayList);
                    i94Var.I = h94Var.c;
                    i94Var.J = h94Var.d;
                    i94Var.K = h94Var.e;
                    i94Var.L = h94Var.f;
                    i94Var.M = arrayList2;
                    i94Var.N = h94Var.n;
                    i94Var.O = new ArrayList(arrayList);
                    n94Var.K0.d(false);
                    zn9 adapter = n94Var.H0.getAdapter();
                    i94 i94Var2 = n94Var.D0;
                    if (adapter != i94Var2) {
                        n94Var.H0.setAdapter(i94Var2);
                    }
                    i94Var.f();
                    break;
                }
                break;
        }
    }
}

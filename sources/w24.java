// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j54 b;

    public /* synthetic */ w24(j54 j54Var, byte b) {
        this.a = b;
        this.b = j54Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        j54 j54Var = this.b;
        byte b2 = 0;
        switch (b) {
            case 0:
                b34 b34Var = j54Var.x.R.H0;
                if (!b34Var.G) {
                    b34Var.d(true);
                    Utilities.B(new w24(j54Var, (byte) 1), new i54(j54Var, b2));
                    break;
                }
                break;
            default:
                ArrayList arrayList = j54Var.r;
                ArrayList arrayList2 = j54Var.h;
                k54 k54Var = j54Var.x;
                p54 p54Var = k54Var.R;
                if (k54Var.N == j54Var.b) {
                    arrayList2.remove(arrayList);
                    k54Var.F = j54Var.c;
                    k54Var.G = j54Var.d;
                    k54Var.H = j54Var.e;
                    k54Var.I = j54Var.f;
                    k54Var.J = arrayList2;
                    k54Var.K = j54Var.n;
                    k54Var.L = new ArrayList(arrayList);
                    p54Var.H0.d(false);
                    jg9 adapter = p54Var.E0.getAdapter();
                    k54 k54Var2 = p54Var.A0;
                    if (adapter != k54Var2) {
                        p54Var.E0.setAdapter(k54Var2);
                    }
                    k54Var.f();
                    break;
                }
                break;
        }
    }
}

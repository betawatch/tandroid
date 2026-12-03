// default package

import android.util.Pair;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class y37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ fx6 d;

    public /* synthetic */ y37(b47 b47Var, Pair pair, fx6 fx6Var, byte b) {
        this.a = b;
        this.b = b47Var;
        this.c = pair;
        this.d = fx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fx6 fx6Var = this.d;
        Pair pair = this.c;
        b47 b47Var = this.b;
        switch (b) {
            case 0:
                dc3 dc3Var = b47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                r37 r37Var = (r37) pair.second;
                r37Var.getClass();
                dc3Var.k(intValue, r37Var, fx6Var);
                break;
            default:
                b47Var.b.i.j(((Integer) pair.first).intValue(), (r37) pair.second, fx6Var);
                break;
        }
    }
}

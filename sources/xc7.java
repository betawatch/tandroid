// default package

import android.util.Pair;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class xc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ h67 d;

    public /* synthetic */ xc7(ad7 ad7Var, Pair pair, h67 h67Var, byte b) {
        this.a = b;
        this.b = ad7Var;
        this.c = pair;
        this.d = h67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h67 h67Var = this.d;
        Pair pair = this.c;
        ad7 ad7Var = this.b;
        switch (b) {
            case 0:
                lf3 lf3Var = ad7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                qc7 qc7Var = (qc7) pair.second;
                qc7Var.getClass();
                lf3Var.k(intValue, qc7Var, h67Var);
                break;
            default:
                ad7Var.b.i.i(((Integer) pair.first).intValue(), (qc7) pair.second, h67Var);
                break;
        }
    }
}

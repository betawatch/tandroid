// default package

import android.util.Pair;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class zc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad7 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ zc7(ad7 ad7Var, Pair pair, byte b) {
        this.a = b;
        this.b = ad7Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        ad7 ad7Var = this.b;
        switch (b) {
            case 0:
                ad7Var.b.i.J(((Integer) pair.first).intValue(), (qc7) pair.second);
                break;
            default:
                ad7Var.b.i.z(((Integer) pair.first).intValue(), (qc7) pair.second);
                break;
        }
    }
}

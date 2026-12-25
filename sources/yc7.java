// default package

import android.util.Pair;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class yc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ad7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ on6 d;
    public final /* synthetic */ h67 e;

    public /* synthetic */ yc7(ad7 ad7Var, Pair pair, on6 on6Var, h67 h67Var, byte b) {
        this.a = b;
        this.b = ad7Var;
        this.c = pair;
        this.d = on6Var;
        this.e = h67Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        h67 h67Var = this.e;
        on6 on6Var = this.d;
        Pair pair = this.c;
        ad7 ad7Var = this.b;
        switch (b) {
            case 0:
                ad7Var.b.i.t(((Integer) pair.first).intValue(), (qc7) pair.second, on6Var, h67Var);
                break;
            default:
                ad7Var.b.i.v(((Integer) pair.first).intValue(), (qc7) pair.second, on6Var, h67Var);
                break;
        }
    }
}

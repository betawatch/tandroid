// default package

import android.util.Pair;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class z37 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c47 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ gx6 d;

    public /* synthetic */ z37(c47 c47Var, Pair pair, gx6 gx6Var, byte b) {
        this.a = b;
        this.b = c47Var;
        this.c = pair;
        this.d = gx6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gx6 gx6Var = this.d;
        Pair pair = this.c;
        c47 c47Var = this.b;
        switch (b) {
            case 0:
                dc3 dc3Var = c47Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                s37 s37Var = (s37) pair.second;
                s37Var.getClass();
                dc3Var.k(intValue, s37Var, gx6Var);
                break;
            default:
                c47Var.b.i.j(((Integer) pair.first).intValue(), (s37) pair.second, gx6Var);
                break;
        }
    }
}

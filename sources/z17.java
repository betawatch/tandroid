// default package

import android.util.Pair;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class z17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ c27 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ hv6 d;

    public /* synthetic */ z17(c27 c27Var, Pair pair, hv6 hv6Var, byte b) {
        this.a = b;
        this.b = c27Var;
        this.c = pair;
        this.d = hv6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hv6 hv6Var = this.d;
        Pair pair = this.c;
        c27 c27Var = this.b;
        switch (b) {
            case 0:
                mb3 mb3Var = c27Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                s17 s17Var = (s17) pair.second;
                s17Var.getClass();
                mb3Var.k(intValue, s17Var, hv6Var);
                break;
            default:
                c27Var.b.i.j(((Integer) pair.first).intValue(), (s17) pair.second, hv6Var);
                break;
        }
    }
}

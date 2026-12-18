// default package

import android.util.Pair;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class zb7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cc7 b;
    public final /* synthetic */ Pair c;
    public final /* synthetic */ k57 d;

    public /* synthetic */ zb7(cc7 cc7Var, Pair pair, k57 k57Var, byte b) {
        this.a = b;
        this.b = cc7Var;
        this.c = pair;
        this.d = k57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k57 k57Var = this.d;
        Pair pair = this.c;
        cc7 cc7Var = this.b;
        switch (b) {
            case 0:
                je3 je3Var = cc7Var.b.i;
                int intValue = ((Integer) pair.first).intValue();
                sb7 sb7Var = (sb7) pair.second;
                sb7Var.getClass();
                je3Var.k(intValue, sb7Var, k57Var);
                break;
            default:
                cc7Var.b.i.i(((Integer) pair.first).intValue(), (sb7) pair.second, k57Var);
                break;
        }
    }
}

// default package

import android.util.Pair;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class w57 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x57 b;
    public final /* synthetic */ Pair c;

    public /* synthetic */ w57(x57 x57Var, Pair pair, byte b) {
        this.a = b;
        this.b = x57Var;
        this.c = pair;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        Pair pair = this.c;
        x57 x57Var = this.b;
        switch (b) {
            case 0:
                x57Var.b.i.I(((Integer) pair.first).intValue(), (n57) pair.second);
                break;
            default:
                x57Var.b.i.y(((Integer) pair.first).intValue(), (n57) pair.second);
                break;
        }
    }
}

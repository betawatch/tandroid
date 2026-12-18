// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class w77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ah3 b;
    public final /* synthetic */ d77 c;
    public final /* synthetic */ ArrayList d;
    public final /* synthetic */ y77 e;

    public /* synthetic */ w77(y77 y77Var, ah3 ah3Var, d77 d77Var, ArrayList arrayList, byte b) {
        this.a = b;
        this.e = y77Var;
        this.b = ah3Var;
        this.c = d77Var;
        this.d = arrayList;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ArrayList arrayList = this.d;
        d77 d77Var = this.c;
        y77 y77Var = this.e;
        ah3 ah3Var = this.b;
        switch (b) {
            case 0:
                ah3Var.H0(y77Var, d77Var, arrayList);
                break;
            default:
                ah3Var.H0(y77Var, d77Var, arrayList);
                break;
        }
    }
}

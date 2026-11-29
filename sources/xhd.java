// default package

import android.content.Context;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class xhd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tid b;

    public /* synthetic */ xhd(tid tidVar, byte b) {
        this.a = b;
        this.b = tidVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        tid tidVar = this.b;
        switch (b) {
            case 0:
                ufb ufbVar = tidVar.e;
                iy6 iy6Var = (iy6) ufbVar.c;
                if (iy6Var == null) {
                    iy6Var = iy6.d((Context) ufbVar.b);
                    ufbVar.c = iy6Var;
                }
                iy6Var.h(tidVar);
                break;
            default:
                tidVar.n();
                break;
        }
    }
}

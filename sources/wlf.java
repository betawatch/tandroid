// default package

import android.content.Context;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class wlf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ smf b;

    public /* synthetic */ wlf(smf smfVar, byte b) {
        this.a = b;
        this.b = smfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        smf smfVar = this.b;
        switch (b) {
            case 0:
                x5b x5bVar = smfVar.e;
                n97 n97Var = (n97) x5bVar.c;
                if (n97Var == null) {
                    n97Var = n97.d((Context) x5bVar.b);
                    x5bVar.c = n97Var;
                }
                n97Var.h(smfVar);
                break;
            default:
                smfVar.n();
                break;
        }
    }
}

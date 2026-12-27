// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w12 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ ns5 c;

    public /* synthetic */ w12(l lVar, ns5 ns5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = ns5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns5 ns5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(ns5Var);
                if (lVar.b == ns5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(ns5Var);
                if (lVar.b == ns5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(ns5Var);
                break;
        }
    }
}

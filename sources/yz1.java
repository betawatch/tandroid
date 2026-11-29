// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ c02 c;

    public /* synthetic */ yz1(l lVar, c02 c02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = c02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        c02 c02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(c02Var);
                break;
            case 1:
                lVar.removeView(c02Var);
                break;
            case 2:
                lVar.removeView(c02Var);
                if (lVar.a == c02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(c02Var);
                if (lVar.b == c02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}

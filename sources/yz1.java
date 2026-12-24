// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yz1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ d02 c;

    public /* synthetic */ yz1(l lVar, d02 d02Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = d02Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        d02 d02Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(d02Var);
                break;
            case 1:
                lVar.removeView(d02Var);
                break;
            case 2:
                lVar.removeView(d02Var);
                if (lVar.a == d02Var) {
                    lVar.a = null;
                    break;
                }
                break;
            default:
                lVar.removeView(d02Var);
                if (lVar.b == d02Var) {
                    lVar.b = null;
                    break;
                }
                break;
        }
    }
}

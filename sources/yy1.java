// default package

import org.telegram.ui.Components.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class yy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;
    public final /* synthetic */ wj5 c;

    public /* synthetic */ yy1(l lVar, wj5 wj5Var, byte b) {
        this.a = b;
        this.b = lVar;
        this.c = wj5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        wj5 wj5Var = this.c;
        l lVar = this.b;
        switch (b) {
            case 0:
                lVar.removeView(wj5Var);
                if (lVar.b == wj5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            case 1:
                lVar.removeView(wj5Var);
                if (lVar.b == wj5Var) {
                    lVar.b = null;
                    break;
                }
                break;
            default:
                lVar.removeView(wj5Var);
                break;
        }
    }
}

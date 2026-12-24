// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final class ve6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xe6 b;

    public /* synthetic */ ve6(xe6 xe6Var, byte b) {
        this.a = b;
        this.b = xe6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xe6 xe6Var = this.b;
        switch (b) {
            case 0:
                wu3 wu3Var = xe6Var.c;
                if (wu3Var != null) {
                    wu3Var.setListSelectionHidden(true);
                    wu3Var.requestLayout();
                    break;
                }
                break;
            default:
                wu3 wu3Var2 = xe6Var.c;
                if (wu3Var2 != null) {
                    WeakHashMap weakHashMap = cvc.a;
                    if (wu3Var2.isAttachedToWindow() && xe6Var.c.getCount() > xe6Var.c.getChildCount() && xe6Var.c.getChildCount() <= xe6Var.y) {
                        xe6Var.P.setInputMethodMode(2);
                        xe6Var.f();
                        break;
                    }
                }
                break;
        }
    }
}

// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final class w96 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y96 b;

    public /* synthetic */ w96(y96 y96Var, byte b) {
        this.a = b;
        this.b = y96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        y96 y96Var = this.b;
        switch (b) {
            case 0:
                is3 is3Var = y96Var.c;
                if (is3Var != null) {
                    is3Var.setListSelectionHidden(true);
                    is3Var.requestLayout();
                    break;
                }
                break;
            default:
                is3 is3Var2 = y96Var.c;
                if (is3Var2 != null) {
                    WeakHashMap weakHashMap = hlc.a;
                    if (is3Var2.isAttachedToWindow() && y96Var.c.getCount() > y96Var.c.getChildCount() && y96Var.c.getChildCount() <= y96Var.y) {
                        y96Var.P.setInputMethodMode(2);
                        y96Var.g();
                        break;
                    }
                }
                break;
        }
    }
}

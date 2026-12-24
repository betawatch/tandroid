// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class wk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yk6 b;

    public /* synthetic */ wk6(yk6 yk6Var, byte b) {
        this.a = b;
        this.b = yk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        yk6 yk6Var = this.b;
        switch (b) {
            case 0:
                ry3 ry3Var = yk6Var.c;
                if (ry3Var != null) {
                    ry3Var.setListSelectionHidden(true);
                    ry3Var.requestLayout();
                    break;
                }
                break;
            default:
                ry3 ry3Var2 = yk6Var.c;
                if (ry3Var2 != null) {
                    WeakHashMap weakHashMap = m4d.a;
                    if (ry3Var2.isAttachedToWindow() && yk6Var.c.getCount() > yk6Var.c.getChildCount() && yk6Var.c.getChildCount() <= yk6Var.y) {
                        yk6Var.S.setInputMethodMode(2);
                        yk6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}

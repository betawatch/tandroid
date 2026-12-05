// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class zb6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bc6 b;

    public /* synthetic */ zb6(bc6 bc6Var, byte b) {
        this.a = b;
        this.b = bc6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bc6 bc6Var = this.b;
        switch (b) {
            case 0:
                yt3 yt3Var = bc6Var.c;
                if (yt3Var != null) {
                    yt3Var.setListSelectionHidden(true);
                    yt3Var.requestLayout();
                    break;
                }
                break;
            default:
                yt3 yt3Var2 = bc6Var.c;
                if (yt3Var2 != null) {
                    WeakHashMap weakHashMap = zoc.a;
                    if (yt3Var2.isAttachedToWindow() && bc6Var.c.getCount() > bc6Var.c.getChildCount() && bc6Var.c.getChildCount() <= bc6Var.y) {
                        bc6Var.P.setInputMethodMode(2);
                        bc6Var.g();
                        break;
                    }
                }
                break;
        }
    }
}

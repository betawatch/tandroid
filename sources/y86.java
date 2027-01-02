// default package

import java.util.WeakHashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class y86 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a96 b;

    public /* synthetic */ y86(a96 a96Var, byte b) {
        this.a = b;
        this.b = a96Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a96 a96Var = this.b;
        switch (b) {
            case 0:
                ls3 ls3Var = a96Var.c;
                if (ls3Var != null) {
                    ls3Var.setListSelectionHidden(true);
                    ls3Var.requestLayout();
                    break;
                }
                break;
            default:
                ls3 ls3Var2 = a96Var.c;
                if (ls3Var2 != null) {
                    WeakHashMap weakHashMap = eqf.a;
                    if (ls3Var2.isAttachedToWindow() && a96Var.c.getCount() > a96Var.c.getChildCount() && a96Var.c.getChildCount() <= a96Var.y) {
                        a96Var.S.setInputMethodMode(2);
                        a96Var.e();
                        break;
                    }
                }
                break;
        }
    }
}

// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ an6 b;

    public /* synthetic */ zm6(an6 an6Var, byte b) {
        this.a = b;
        this.b = an6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        an6 an6Var = this.b;
        switch (b) {
            case 0:
                gb9 gb9Var = an6Var.h;
                gb9Var.getAnimatedDrawable().J(0, false, false);
                gb9Var.d();
                EditTextBoldCursor editTextBoldCursor = an6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            default:
                an6Var.b.requestFocus();
                break;
        }
    }
}

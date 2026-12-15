// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xm6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ym6 b;

    public /* synthetic */ xm6(ym6 ym6Var, byte b) {
        this.a = b;
        this.b = ym6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ym6 ym6Var = this.b;
        switch (b) {
            case 0:
                db9 db9Var = ym6Var.h;
                db9Var.getAnimatedDrawable().J(0, false, false);
                db9Var.d();
                EditTextBoldCursor editTextBoldCursor = ym6Var.b;
                editTextBoldCursor.requestFocus();
                bm.H3(editTextBoldCursor);
                break;
            default:
                ym6Var.b.requestFocus();
                break;
        }
    }
}

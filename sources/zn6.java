// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bo6 b;

    public /* synthetic */ zn6(bo6 bo6Var, byte b) {
        this.a = b;
        this.b = bo6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        bo6 bo6Var = this.b;
        switch (b) {
            case 0:
                lc9 lc9Var = bo6Var.h;
                lc9Var.getAnimatedDrawable().J(0, false, false);
                lc9Var.d();
                EditTextBoldCursor editTextBoldCursor = bo6Var.b;
                editTextBoldCursor.requestFocus();
                nm.J3(editTextBoldCursor);
                break;
            default:
                bo6Var.b.requestFocus();
                break;
        }
    }
}

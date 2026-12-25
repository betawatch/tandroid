// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class zr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nt6 b;

    public /* synthetic */ zr6(nt6 nt6Var, byte b) {
        this.a = b;
        this.b = nt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nt6 nt6Var = this.b;
        switch (b) {
            case 0:
                nt6Var.R.m();
                break;
            case 1:
                nt6Var.S = null;
                nt6Var.T = null;
                nt6Var.o(true);
                nt6Var.e.m(null, null, nt6Var.f, null);
                fl1 fl1Var = nt6Var.n;
                vi9 vi9Var = nt6Var.O;
                fl1Var.setAnimation(vi9Var);
                vi9Var.I(0);
                nt6Var.Q = true;
                break;
            case 2:
                nt6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = nt6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    cn.I3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}

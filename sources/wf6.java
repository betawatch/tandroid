// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wf6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hh6 b;

    public /* synthetic */ wf6(hh6 hh6Var, byte b) {
        this.a = b;
        this.b = hh6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh6 hh6Var = this.b;
        switch (b) {
            case 0:
                hh6Var.N.m();
                break;
            case 1:
                hh6Var.O = null;
                hh6Var.P = null;
                hh6Var.o(true);
                hh6Var.e.n(null, null, hh6Var.f, null);
                fi1 fi1Var = hh6Var.n;
                j49 j49Var = hh6Var.K;
                fi1Var.setAnimation(j49Var);
                j49Var.H(0);
                hh6Var.M = true;
                break;
            case 2:
                hh6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = hh6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    gl.F3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}

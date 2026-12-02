// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jj6 b;

    public /* synthetic */ yh6(jj6 jj6Var, byte b) {
        this.a = b;
        this.b = jj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jj6 jj6Var = this.b;
        switch (b) {
            case 0:
                jj6Var.N.m();
                break;
            case 1:
                jj6Var.O = null;
                jj6Var.P = null;
                jj6Var.o(true);
                jj6Var.e.n(null, null, jj6Var.f, null);
                ri1 ri1Var = jj6Var.n;
                t69 t69Var = jj6Var.K;
                ri1Var.setAnimation(t69Var);
                t69Var.H(0);
                jj6Var.M = true;
                break;
            case 2:
                jj6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = jj6Var.c;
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

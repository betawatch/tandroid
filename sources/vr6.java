// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vr6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jt6 b;

    public /* synthetic */ vr6(jt6 jt6Var, byte b) {
        this.a = b;
        this.b = jt6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jt6 jt6Var = this.b;
        switch (b) {
            case 0:
                jt6Var.R.m();
                break;
            case 1:
                jt6Var.S = null;
                jt6Var.T = null;
                jt6Var.o(true);
                jt6Var.e.m(null, null, jt6Var.f, null);
                bl1 bl1Var = jt6Var.n;
                qj9 qj9Var = jt6Var.O;
                bl1Var.setAnimation(qj9Var);
                qj9Var.I(0);
                jt6Var.Q = true;
                break;
            case 2:
                jt6Var.Q = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = jt6Var.c;
                if (editTextBoldCursor != null) {
                    editTextBoldCursor.requestFocus();
                    editTextBoldCursor.setSelection(editTextBoldCursor.length());
                    an.J3(editTextBoldCursor);
                    break;
                }
                break;
        }
    }
}

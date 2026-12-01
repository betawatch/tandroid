// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zh6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kj6 b;

    public /* synthetic */ zh6(kj6 kj6Var, byte b) {
        this.a = b;
        this.b = kj6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        kj6 kj6Var = this.b;
        switch (b) {
            case 0:
                kj6Var.N.m();
                break;
            case 1:
                kj6Var.O = null;
                kj6Var.P = null;
                kj6Var.o(true);
                kj6Var.e.n(null, null, kj6Var.f, null);
                ri1 ri1Var = kj6Var.n;
                r69 r69Var = kj6Var.K;
                ri1Var.setAnimation(r69Var);
                r69Var.H(0);
                kj6Var.M = true;
                break;
            case 2:
                kj6Var.M = true;
                break;
            default:
                EditTextBoldCursor editTextBoldCursor = kj6Var.c;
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

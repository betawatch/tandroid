// default package

import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class wk6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xk6 b;

    public /* synthetic */ wk6(xk6 xk6Var, byte b) {
        this.a = b;
        this.b = xk6Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        xk6 xk6Var = this.b;
        switch (b) {
            case 0:
                g99 g99Var = xk6Var.h;
                g99Var.getAnimatedDrawable().J(0, false, false);
                g99Var.d();
                EditTextBoldCursor editTextBoldCursor = xk6Var.b;
                editTextBoldCursor.requestFocus();
                ul.G3(editTextBoldCursor);
                break;
            default:
                xk6Var.b.requestFocus();
                break;
        }
    }
}

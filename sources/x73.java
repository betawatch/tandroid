// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x73 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a83 b;

    public /* synthetic */ x73(a83 a83Var, byte b) {
        this.a = b;
        this.b = a83Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        a83 a83Var = this.b;
        switch (b) {
            case 0:
                if (a83Var.b == null && (view = a83Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        a83Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = a83Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || a83Var.e) {
                        try {
                            a83Var.performHapticFeedback(3, 2);
                            a83Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        a83Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        a83Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (a83Var.f) {
                            a83Var.postDelayed(a83Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                a83Var.n = false;
                a83Var.f = true;
                a83Var.h.run();
                break;
        }
    }
}

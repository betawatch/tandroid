// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z93 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ca3 b;

    public /* synthetic */ z93(ca3 ca3Var, byte b) {
        this.a = b;
        this.b = ca3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        byte b = this.a;
        ca3 ca3Var = this.b;
        switch (b) {
            case 0:
                if (ca3Var.b == null && (view = ca3Var.d) != null) {
                    View findFocus = view.findFocus();
                    if (findFocus instanceof EditText) {
                        ca3Var.b = (EditText) findFocus;
                    }
                }
                EditText editText = ca3Var.b;
                if (editText != null) {
                    if (editText.length() != 0 || ca3Var.e) {
                        try {
                            ca3Var.performHapticFeedback(3, 2);
                            ca3Var.playSoundEffect(0);
                        } catch (Exception unused) {
                        }
                        ca3Var.b.dispatchKeyEvent(new KeyEvent(0, 67));
                        ca3Var.b.dispatchKeyEvent(new KeyEvent(1, 67));
                        if (ca3Var.f) {
                            ca3Var.postDelayed(ca3Var.h, 50L);
                            break;
                        }
                    }
                }
                break;
            default:
                ca3Var.n = false;
                ca3Var.f = true;
                ca3Var.h.run();
                break;
        }
    }
}

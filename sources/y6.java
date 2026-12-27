// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class y6 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ y6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        o8 o8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                t7 t7Var = (t7) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && (o8Var = t7Var.d) != null && o8Var.isShowing()) {
                    t7Var.d.d(true);
                    break;
                }
                break;
            case 1:
                rx1 rx1Var = (rx1) obj;
                rx1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    rx1Var.Ua();
                    break;
                }
                break;
            case 2:
                la2 la2Var = (la2) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = la2Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                a44 a44Var = (a44) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && a44Var.isShowing()) {
                    a44Var.dismiss();
                    break;
                }
                break;
            case 4:
                rh8 rh8Var = (rh8) obj;
                if (i == 67 && rh8Var.c0[2].length() == 0) {
                    rh8Var.c0[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = rh8Var.c0[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    rh8Var.c0[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                py8 py8Var = (py8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = py8Var.f;
                    if (imageView2 != null) {
                        imageView2.callOnClick();
                    }
                    break;
                }
                break;
        }
        return true;
    }
}

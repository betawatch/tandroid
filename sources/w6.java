// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w6 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ w6(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        m8 m8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                r7 r7Var = (r7) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && (m8Var = r7Var.d) != null && m8Var.isShowing()) {
                    r7Var.d.d(true);
                    break;
                }
                break;
            case 1:
                ov1 ov1Var = (ov1) obj;
                ov1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    ov1Var.Ja();
                    break;
                }
                break;
            case 2:
                z72 z72Var = (z72) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = z72Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                ky3 ky3Var = (ky3) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && ky3Var.isShowing()) {
                    ky3Var.dismiss();
                    break;
                }
                break;
            case 4:
                l58 l58Var = (l58) obj;
                if (i == 67 && l58Var.Z[2].length() == 0) {
                    l58Var.Z[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = l58Var.Z[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    l58Var.Z[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                jm8 jm8Var = (jm8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = jm8Var.f;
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

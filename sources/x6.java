// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x6 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ x6(Object obj, byte b) {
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
                yv1 yv1Var = (yv1) obj;
                yv1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    yv1Var.Ua();
                    break;
                }
                break;
            case 2:
                l82 l82Var = (l82) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = l82Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                x04 x04Var = (x04) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && x04Var.isShowing()) {
                    x04Var.dismiss();
                    break;
                }
                break;
            case 4:
                u98 u98Var = (u98) obj;
                if (i == 67 && u98Var.c0[2].length() == 0) {
                    u98Var.c0[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = u98Var.c0[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    u98Var.c0[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                fq8 fq8Var = (fq8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = fq8Var.f;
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

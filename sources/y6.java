// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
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
                kw1 kw1Var = (kw1) obj;
                kw1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    kw1Var.Ja();
                    break;
                }
                break;
            case 2:
                v82 v82Var = (v82) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = v82Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                oz3 oz3Var = (oz3) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && oz3Var.isShowing()) {
                    oz3Var.dismiss();
                    break;
                }
                break;
            case 4:
                w88 w88Var = (w88) obj;
                if (i == 67 && w88Var.Z[2].length() == 0) {
                    w88Var.Z[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = w88Var.Z[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    w88Var.Z[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                up8 up8Var = (up8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = up8Var.f;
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

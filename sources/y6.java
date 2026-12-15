// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                gw1 gw1Var = (gw1) obj;
                gw1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    gw1Var.Ga();
                    break;
                }
                break;
            case 2:
                s82 s82Var = (s82) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = s82Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                d04 d04Var = (d04) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && d04Var.isShowing()) {
                    d04Var.dismiss();
                    break;
                }
                break;
            case 4:
                u98 u98Var = (u98) obj;
                if (i == 67 && u98Var.Z[2].length() == 0) {
                    u98Var.Z[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = u98Var.Z[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    u98Var.Z[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                qq8 qq8Var = (qq8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = qq8Var.f;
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

// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        n8 n8Var;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                s7 s7Var = (s7) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && (n8Var = s7Var.d) != null && n8Var.isShowing()) {
                    s7Var.d.d(true);
                    break;
                }
                break;
            case 1:
                bw1 bw1Var = (bw1) obj;
                bw1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    bw1Var.Ja();
                    break;
                }
                break;
            case 2:
                m82 m82Var = (m82) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = m82Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                gz3 gz3Var = (gz3) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && gz3Var.isShowing()) {
                    gz3Var.dismiss();
                    break;
                }
                break;
            case 4:
                k78 k78Var = (k78) obj;
                if (i == 67 && k78Var.Z[2].length() == 0) {
                    k78Var.Z[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = k78Var.Z[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    k78Var.Z[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                go8 go8Var = (go8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = go8Var.f;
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

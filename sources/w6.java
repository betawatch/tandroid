// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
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
                cv1 cv1Var = (cv1) obj;
                cv1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    cv1Var.Ja();
                    break;
                }
                break;
            case 2:
                e72 e72Var = (e72) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = e72Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                kx3 kx3Var = (kx3) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && kx3Var.isShowing()) {
                    kx3Var.dismiss();
                    break;
                }
                break;
            case 4:
                z28 z28Var = (z28) obj;
                if (i == 67 && z28Var.Z[2].length() == 0) {
                    z28Var.Z[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = z28Var.Z[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    z28Var.Z[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                vj8 vj8Var = (vj8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = vj8Var.f;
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

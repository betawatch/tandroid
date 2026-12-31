// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z6 implements View.OnKeyListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ z6(Object obj, byte b) {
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
                wu1 wu1Var = (wu1) obj;
                wu1Var.getClass();
                EditTextBoldCursor editTextBoldCursor = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor.length() == 0) {
                    wu1Var.Ua();
                    break;
                }
                break;
            case 2:
                g72 g72Var = (g72) obj;
                EditTextBoldCursor editTextBoldCursor2 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor2.length() == 0) {
                    ImageView imageView = g72Var.f;
                    if (imageView != null) {
                        imageView.callOnClick();
                    }
                    break;
                }
                break;
            case 3:
                hz3 hz3Var = (hz3) obj;
                if (i == 82 && keyEvent.getRepeatCount() == 0 && keyEvent.getAction() == 1 && hz3Var.isShowing()) {
                    hz3Var.dismiss();
                    break;
                }
                break;
            case 4:
                x68 x68Var = (x68) obj;
                if (i == 67 && x68Var.c0[2].length() == 0) {
                    x68Var.c0[1].requestFocus();
                    EditTextBoldCursor editTextBoldCursor3 = x68Var.c0[1];
                    editTextBoldCursor3.setSelection(editTextBoldCursor3.length());
                    x68Var.c0[1].dispatchKeyEvent(keyEvent);
                    break;
                }
                break;
            default:
                dn8 dn8Var = (dn8) obj;
                EditTextBoldCursor editTextBoldCursor4 = (EditTextBoldCursor) view;
                if (i == 67 && keyEvent.getAction() == 0 && editTextBoldCursor4.length() == 0) {
                    ImageView imageView2 = dn8Var.f;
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

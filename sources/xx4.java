// default package

import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xx4 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ EditTextBoldCursor c;

    public /* synthetic */ xx4(Object obj, EditTextBoldCursor editTextBoldCursor, byte b) {
        this.a = b;
        this.b = obj;
        this.c = editTextBoldCursor;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        byte b = this.a;
        byte b2 = 1;
        EditTextBoldCursor editTextBoldCursor = this.c;
        Object obj = this.b;
        switch (b) {
            case 0:
                cy4 cy4Var = (cy4) obj;
                if (!z) {
                    cy4Var.i(editTextBoldCursor.getText().toString());
                }
                cy4Var.m();
                if (cy4Var.B != z) {
                    cy4Var.B = z;
                    cy4Var.m.setPadding(0, 0, z ? pm.M(28.0f) : 0, 0);
                    cy4Var.o.animate().cancel();
                    ImageView imageView = cy4Var.o;
                    if (z) {
                        imageView.setVisibility(0);
                        cy4Var.o.setAlpha(0.0f);
                        cy4Var.o.setScaleX(0.6f);
                        cy4Var.o.setScaleY(0.6f);
                        cy4Var.o.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(200L).setInterpolator(q33.h).withEndAction(null).start();
                    } else {
                        imageView.animate().alpha(0.0f).scaleX(0.6f).scaleY(0.6f).setDuration(160L).setInterpolator(q33.h).withEndAction(new tx4(cy4Var, b2)).start();
                    }
                }
                cy4Var.l();
                break;
            default:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                passcodeActivity.w.setEditText((zj2) editTextBoldCursor);
                passcodeActivity.w.setDispatchBackWhenEmpty(true);
                break;
        }
    }
}

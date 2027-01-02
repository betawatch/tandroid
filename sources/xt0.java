// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xt0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xt0(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        float f;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                au0 au0Var = ((du0) obj).Z;
                f = z ? 1.0f : 0.0f;
                au0Var.b(f, f, true);
                break;
            case 1:
                au0 au0Var2 = ((zj1) obj).N0;
                f = z ? 1.0f : 0.0f;
                au0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((dm2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((fm2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                l82 l82Var = (l82) obj;
                if (!z) {
                    l82Var.K();
                    break;
                } else {
                    l82Var.L(true);
                    Runnable runnable = l82Var.k2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                dk3 dk3Var = (dk3) obj;
                if (z) {
                    dk3Var.c0.b(true);
                    break;
                }
                break;
            case 6:
                pj6 pj6Var = ((zg6) obj).d0;
                if (z) {
                    pj6Var.c.setEditText((EditText) view);
                    pj6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                wx7 wx7Var = (wx7) obj;
                f = z ? 1.0f : 0.0f;
                wx7Var.b(f, f, true);
                break;
            case 8:
                wx7 wx7Var2 = ((ih6) obj).y;
                f = z ? 1.0f : 0.0f;
                wx7Var2.b(f, f, true);
                break;
            case 9:
                wx7 wx7Var3 = ((qh6) obj).b;
                f = z ? 1.0f : 0.0f;
                wx7Var3.b(f, f, true);
                break;
            case 10:
                pj6 pj6Var2 = ((th6) obj).H;
                if (z) {
                    pj6Var2.c.setEditText((EditText) view);
                    pj6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                wx7 wx7Var4 = ((gi6) obj).a;
                f = z ? 1.0f : 0.0f;
                wx7Var4.b(f, f, true);
                break;
            case 12:
                pj6 pj6Var3 = ((ui6) obj).y0;
                if (z) {
                    pj6Var3.c.setEditText((EditText) view);
                    pj6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                wx7 wx7Var5 = ((oj6) obj).e;
                f = z ? 1.0f : 0.0f;
                wx7Var5.b(f, f, true);
                break;
            case 14:
                ((r77) obj).n1.c(z, !TextUtils.isEmpty(r5.o1.getText()));
                break;
            case 15:
                eo7 eo7Var = (eo7) obj;
                if (z && eo7Var.H != null) {
                    eo7Var.Y1(true);
                    eo7Var.H.setCloseButtonVisible(true);
                    if (!eo7Var.H.r.isFocused()) {
                        eo7Var.H.r.requestFocus();
                    }
                    pm.J3(eo7Var.H.r);
                    break;
                }
                break;
            case 16:
                wx7 wx7Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                wx7Var6.b(f, f, true);
                break;
            case 17:
                ((wl9) obj).o(z);
                break;
            case 18:
                ((q3a) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 19:
                mse mseVar = ((yxe) obj).d;
                if (!z) {
                    mseVar.setText(pm.X2(md6.M0(2131743536, null)));
                    break;
                } else {
                    mseVar.setText(pm.X2(md6.M0(2131743535, null)));
                    break;
                }
            case 20:
                mef mefVar = (mef) obj;
                if (z) {
                    mefVar.e0.setEditText((EditText) view);
                    mefVar.e0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                a4g a4gVar = (a4g) obj;
                if (z) {
                    a4gVar.setError(false);
                    a4gVar.e();
                    String lowerCase = a4gVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        a4gVar.a();
                    } else {
                        a4gVar.f(lowerCase);
                    }
                } else {
                    a4gVar.a();
                    if (!a4gVar.w && !a4gVar.b()) {
                        a4gVar.setError(true);
                    }
                }
                a4gVar.d();
                break;
        }
    }
}

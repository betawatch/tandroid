// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yt0 implements View.OnFocusChangeListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ yt0(Object obj, byte b) {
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
                bu0 bu0Var = ((fu0) obj).W;
                f = z ? 1.0f : 0.0f;
                bu0Var.b(f, f, true);
                break;
            case 1:
                bu0 bu0Var2 = ((sk1) obj).K0;
                f = z ? 1.0f : 0.0f;
                bu0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((ap2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((cp2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                na2 na2Var = (na2) obj;
                if (!z) {
                    na2Var.K();
                    break;
                } else {
                    na2Var.L(true);
                    Runnable runnable = na2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                om3 om3Var = (om3) obj;
                if (z) {
                    om3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                cp6 cp6Var = ((nm6) obj).a0;
                if (z) {
                    cp6Var.c.setEditText((EditText) view);
                    cp6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                n48 n48Var = (n48) obj;
                f = z ? 1.0f : 0.0f;
                n48Var.b(f, f, true);
                break;
            case 8:
                n48 n48Var2 = ((vm6) obj).y;
                f = z ? 1.0f : 0.0f;
                n48Var2.b(f, f, true);
                break;
            case 9:
                n48 n48Var3 = ((cn6) obj).b;
                f = z ? 1.0f : 0.0f;
                n48Var3.b(f, f, true);
                break;
            case 10:
                cp6 cp6Var2 = ((gn6) obj).E;
                if (z) {
                    cp6Var2.c.setEditText((EditText) view);
                    cp6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                n48 n48Var4 = ((qn6) obj).a;
                f = z ? 1.0f : 0.0f;
                n48Var4.b(f, f, true);
                break;
            case 12:
                cp6 cp6Var3 = ((fo6) obj).v0;
                if (z) {
                    cp6Var3.c.setEditText((EditText) view);
                    cp6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                n48 n48Var5 = ((bp6) obj).e;
                f = z ? 1.0f : 0.0f;
                n48Var5.b(f, f, true);
                break;
            case 14:
                ((se7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                su7 su7Var = (su7) obj;
                if (z && su7Var.E != null) {
                    su7Var.R1(true);
                    su7Var.E.setCloseButtonVisible(true);
                    if (!su7Var.E.r.isFocused()) {
                        su7Var.E.r.requestFocus();
                    }
                    bm.I3(su7Var.E.r);
                    break;
                }
                break;
            case 16:
                n48 n48Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                n48Var6.b(f, f, true);
                break;
            case 17:
                ((dx9) obj).o(z);
                break;
            case 18:
                ((efa) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                wxb wxbVar = ((t3c) obj).d;
                if (!z) {
                    wxbVar.setText(bm.W2(wi6.M0(2131743662, null)));
                    break;
                } else {
                    wxbVar.setText(bm.W2(wi6.M0(2131743661, null)));
                    break;
                }
            case 20:
                lkc lkcVar = (lkc) obj;
                if (z) {
                    lkcVar.b0.setEditText((EditText) view);
                    lkcVar.b0.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            default:
                h9d h9dVar = (h9d) obj;
                if (z) {
                    h9dVar.setError(false);
                    h9dVar.e();
                    String lowerCase = h9dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        h9dVar.a();
                    } else {
                        h9dVar.f(lowerCase);
                    }
                } else {
                    h9dVar.a();
                    if (!h9dVar.w && !h9dVar.b()) {
                        h9dVar.setError(true);
                    }
                }
                h9dVar.d();
                break;
        }
    }
}

// default package

import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import org.telegram.ui.Components.EditTextBoldCursor;
import org.telegram.ui.PasscodeActivity;
import org.telegram.ui.TwoStepVerificationActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                au0 au0Var = ((eu0) obj).W;
                f = z ? 1.0f : 0.0f;
                au0Var.b(f, f, true);
                break;
            case 1:
                au0 au0Var2 = ((pk1) obj).K0;
                f = z ? 1.0f : 0.0f;
                au0Var2.b(f, f, true);
                break;
            case 2:
                EditTextBoldCursor editTextBoldCursor = ((lo2) obj).c;
                if (!z && TextUtils.isEmpty(editTextBoldCursor.getText())) {
                    editTextBoldCursor.setText("0");
                    break;
                }
                break;
            case 3:
                EditTextBoldCursor editTextBoldCursor2 = ((no2) obj).d;
                if (!z && TextUtils.isEmpty(editTextBoldCursor2.getText())) {
                    editTextBoldCursor2.setText("0");
                    break;
                }
                break;
            case 4:
                ja2 ja2Var = (ja2) obj;
                if (!z) {
                    ja2Var.K();
                    break;
                } else {
                    ja2Var.L(true);
                    Runnable runnable = ja2Var.h2;
                    if (runnable != null) {
                        runnable.run();
                        break;
                    }
                }
                break;
            case 5:
                xl3 xl3Var = (xl3) obj;
                if (z) {
                    xl3Var.Z.b(true);
                    break;
                }
                break;
            case 6:
                im6 im6Var = ((vj6) obj).a0;
                if (z) {
                    im6Var.c.setEditText((EditText) view);
                    im6Var.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 7:
                x08 x08Var = (x08) obj;
                f = z ? 1.0f : 0.0f;
                x08Var.b(f, f, true);
                break;
            case 8:
                x08 x08Var2 = ((dk6) obj).y;
                f = z ? 1.0f : 0.0f;
                x08Var2.b(f, f, true);
                break;
            case 9:
                x08 x08Var3 = ((kk6) obj).b;
                f = z ? 1.0f : 0.0f;
                x08Var3.b(f, f, true);
                break;
            case 10:
                im6 im6Var2 = ((nk6) obj).E;
                if (z) {
                    im6Var2.c.setEditText((EditText) view);
                    im6Var2.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 11:
                x08 x08Var4 = ((xk6) obj).a;
                f = z ? 1.0f : 0.0f;
                x08Var4.b(f, f, true);
                break;
            case 12:
                im6 im6Var3 = ((ll6) obj).v0;
                if (z) {
                    im6Var3.c.setEditText((EditText) view);
                    im6Var3.c.setDispatchBackWhenEmpty(true);
                    break;
                }
                break;
            case 13:
                x08 x08Var5 = ((hm6) obj).e;
                f = z ? 1.0f : 0.0f;
                x08Var5.b(f, f, true);
                break;
            case 14:
                ((vb7) obj).k1.c(z, !TextUtils.isEmpty(r5.l1.getText()));
                break;
            case 15:
                rr7 rr7Var = (rr7) obj;
                if (z && rr7Var.E != null) {
                    rr7Var.N1(true);
                    rr7Var.E.setCloseButtonVisible(true);
                    if (!rr7Var.E.r.isFocused()) {
                        rr7Var.E.r.requestFocus();
                    }
                    ul.G3(rr7Var.E.r);
                    break;
                }
                break;
            case 16:
                x08 x08Var6 = ((PasscodeActivity) obj).f;
                f = z ? 1.0f : 0.0f;
                x08Var6.b(f, f, true);
                break;
            case 17:
                ((kt9) obj).o(z);
                break;
            case 18:
                ((lba) obj).h1.c(z, !TextUtils.isEmpty(r5.i1.getText()));
                break;
            case 19:
                atb atbVar = ((syb) obj).d;
                if (!z) {
                    atbVar.setText(ul.U2(fg6.M0(2131743780, null)));
                    break;
                } else {
                    atbVar.setText(ul.U2(fg6.M0(2131743779, null)));
                    break;
                }
            case 20:
                x08 x08Var7 = ((TwoStepVerificationActivity) obj).w;
                f = z ? 1.0f : 0.0f;
                x08Var7.b(f, f, true);
                break;
            default:
                i3d i3dVar = (i3d) obj;
                if (z) {
                    i3dVar.setError(false);
                    i3dVar.e();
                    String lowerCase = i3dVar.a.getText().toString().trim().toLowerCase();
                    if (lowerCase.isEmpty()) {
                        i3dVar.a();
                    } else {
                        i3dVar.f(lowerCase);
                    }
                } else {
                    i3dVar.a();
                    if (!i3dVar.w && !i3dVar.b()) {
                        i3dVar.setError(true);
                    }
                }
                i3dVar.d();
                break;
        }
    }
}

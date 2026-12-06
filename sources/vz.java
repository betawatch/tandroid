// default package

import android.graphics.Color;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import j$.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vz implements TextWatcher {
    public final /* synthetic */ byte a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vz(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        byte b = this.a;
        Object obj = this.c;
        switch (b) {
            case 0:
                View[] viewArr = (View[]) this.b;
                try {
                    boolean z = ((long) Integer.parseInt(editable.toString())) >= ((yz) obj).c2.e();
                    viewArr[0].animate().alpha(z ? 1.0f : 0.6f).setDuration(180L).start();
                    viewArr[0].setEnabled(z);
                    viewArr[0].setClickable(z);
                    break;
                } catch (Throwable th) {
                    if4.g(th, true);
                    return;
                }
            case 1:
                t82 t82Var = (t82) ((v30) obj).e;
                q82 q82Var = (q82) this.b;
                if (q82Var.getTag() == null) {
                    ef9 L = t82Var.L.L(t82Var.B0);
                    if (L != null && t82Var.O != null) {
                        for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan);
                        }
                        yx3.l(editable, q82Var.getEditField().getPaint().getFontMetricsInt(), false);
                        t82Var.O.setDirection(1);
                        t82Var.O.setDelegate(q82Var);
                        t82Var.O.setTranslationY(L.a.getY());
                        t82Var.O.e();
                    }
                    t82Var.e0 = editable;
                    if (L != null) {
                        t82Var.w0(t82Var.B0, L.a);
                    }
                    t82Var.h0();
                    break;
                }
                break;
            case 2:
                t82 t82Var2 = (t82) ((v30) obj).e;
                iwb iwbVar = t82Var2.L;
                r82 r82Var = (r82) this.b;
                View G = iwbVar.G(r82Var);
                ef9 U = G != null ? iwbVar.U(G) : null;
                if (U != null) {
                    View view = U.a;
                    int b2 = U.b();
                    int i = b2 - t82Var2.F0;
                    if (i >= 0 && i < t82Var2.W.length) {
                        if (t82Var2.O != null) {
                            for (ImageSpan imageSpan2 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan2);
                            }
                            yx3.l(editable, r82Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y = (view.getY() - ul.M(166.0f)) + view.getMeasuredHeight();
                            if (y > 0.0f) {
                                t82Var2.O.setDirection(0);
                                t82Var2.O.setTranslationY(y);
                            } else {
                                t82Var2.O.setDirection(1);
                                t82Var2.O.setTranslationY(view.getY());
                            }
                            t82Var2.O.setDelegate(r82Var);
                            t82Var2.O.e();
                        }
                        t82Var2.W[i] = editable;
                        t82Var2.w0(b2, r82Var);
                        t82Var2.h0();
                        break;
                    }
                }
                break;
            case 3:
                ((String[]) this.b)[0] = editable.toString();
                ((qo0) obj).run();
                break;
            case 4:
                lo2 lo2Var = (lo2) obj;
                oo2 oo2Var = lo2Var.f;
                if (!lo2Var.e && ((String) this.b) != null && editable != null && !TextUtils.isEmpty(editable) && !Objects.equals(((String) this.b).toString(), editable.toString())) {
                    int b3 = t1f.b(Integer.parseInt(editable.toString()), 0, yt7.d4);
                    byte b4 = lo2Var.d;
                    int argb = b4 != 1 ? b4 != 2 ? Color.argb(Color.alpha(oo2Var.l1), b3, Color.green(oo2Var.l1), Color.blue(oo2Var.l1)) : Color.argb(Color.alpha(oo2Var.l1), Color.red(oo2Var.l1), Color.green(oo2Var.l1), b3) : Color.argb(Color.alpha(oo2Var.l1), Color.red(oo2Var.l1), b3, Color.blue(oo2Var.l1));
                    int i2 = oo2.p1;
                    oo2Var.z0(argb, 5);
                    break;
                }
                break;
            case 5:
                break;
            case 6:
                PasscodeActivity passcodeActivity = (PasscodeActivity) obj;
                if (passcodeActivity.y == 1 && !passcodeActivity.F) {
                    if (TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 8) {
                        if (((AtomicBoolean) this.b).get()) {
                            passcodeActivity.s.callOnClick();
                        }
                        ul.V3(passcodeActivity.s, false, 0.1f, true, true);
                        break;
                    } else if (!TextUtils.isEmpty(editable) && passcodeActivity.s.getVisibility() != 0) {
                        ul.V3(passcodeActivity.s, true, 0.1f, true, true);
                        break;
                    }
                }
                break;
            case 7:
                qo8 qo8Var = ((oo8) obj).d;
                lo8 lo8Var = (lo8) this.b;
                if (lo8Var.getTag() == null) {
                    ef9 L2 = qo8Var.c.L(qo8Var.j0);
                    if (L2 != null && qo8Var.R != null) {
                        for (ImageSpan imageSpan3 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan3);
                        }
                        yx3.l(editable, lo8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        qo8Var.R.setDirection(1);
                        qo8Var.R.setDelegate(lo8Var);
                        qo8Var.R.setTranslationY(L2.a.getY());
                        qo8Var.R.e();
                    }
                    qo8Var.F = editable;
                    if (L2 != null) {
                        qo8Var.t0(qo8Var.j0, L2.a);
                    }
                    qo8Var.k0();
                    break;
                }
                break;
            case 8:
                qo8 qo8Var2 = ((oo8) obj).d;
                mo8 mo8Var = (mo8) this.b;
                if (mo8Var.getTag() == null) {
                    ef9 L3 = qo8Var2.c.L(qo8Var2.j0);
                    if (L3 != null && qo8Var2.R != null) {
                        for (ImageSpan imageSpan4 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                            editable.removeSpan(imageSpan4);
                        }
                        yx3.l(editable, mo8Var.getEditField().getPaint().getFontMetricsInt(), false);
                        qo8Var2.R.setDirection(1);
                        qo8Var2.R.setDelegate(mo8Var);
                        qo8Var2.R.setTranslationY(L3.a.getY());
                        qo8Var2.R.e();
                    }
                    qo8Var2.G = editable;
                    if (L3 != null) {
                        qo8Var2.t0(qo8Var2.k0, L3.a);
                    }
                    qo8Var2.k0();
                    break;
                }
                break;
            case 9:
                qo8 qo8Var3 = ((oo8) obj).d;
                iwb iwbVar2 = qo8Var3.c;
                no8 no8Var = (no8) this.b;
                View G2 = iwbVar2.G(no8Var);
                ef9 U2 = G2 != null ? iwbVar2.U(G2) : null;
                if (U2 != null) {
                    View view2 = U2.a;
                    int b5 = U2.b() - qo8Var3.o0;
                    if (b5 >= 0 && b5 < qo8Var3.w.length) {
                        if (qo8Var3.R != null) {
                            for (ImageSpan imageSpan5 : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                                editable.removeSpan(imageSpan5);
                            }
                            yx3.l(editable, no8Var.getEditField().getPaint().getFontMetricsInt(), false);
                            float y2 = (view2.getY() - ul.M(166.0f)) + view2.getMeasuredHeight();
                            if (y2 > 0.0f) {
                                qo8Var3.R.setDirection(0);
                                qo8Var3.R.setTranslationY(y2);
                            } else {
                                qo8Var3.R.setDirection(1);
                                qo8Var3.R.setTranslationY(view2.getY());
                            }
                            qo8Var3.R.setDelegate(no8Var);
                            qo8Var3.R.e();
                        }
                        qo8Var3.w[b5] = editable;
                        qo8Var3.t0(b5, no8Var);
                        qo8Var3.k0();
                        break;
                    }
                }
                break;
            case 10:
                Runnable[] runnableArr = (Runnable[]) obj;
                if (((TextView) this.b).getAlpha() > 0.0f) {
                    ul.r(runnableArr[0]);
                    ul.e3(runnableArr[0]);
                    break;
                }
                break;
            case 11:
                ((String[]) this.b)[0] = editable.toString();
                ((l54) obj).h3.O(true);
                break;
            case 12:
                ((String[]) this.b)[0] = editable.toString();
                ((l54) obj).h3.O(true);
                break;
            case 13:
                ((String[]) this.b)[0] = editable.toString();
                ((l54) obj).h3.O(true);
                break;
            case 14:
                ((String[]) this.b)[0] = editable.toString();
                ((l54) obj).h3.O(true);
                break;
            case 15:
                ((String[]) this.b)[0] = editable.toString();
                ((l54) obj).h3.O(true);
                break;
            case 16:
                ((String[]) this.b)[0] = editable.toString();
                ((l54) obj).h3.O(true);
                break;
            case 17:
                ((String[]) this.b)[0] = editable.toString();
                ((l54) obj).h3.O(true);
                break;
            default:
                ((geb) this.b).run();
                jgb jgbVar = (jgb) obj;
                hw3 hw3Var = jgbVar.P1;
                if (!jgbVar.T1) {
                    if (!jgbVar.U1 || editable == null) {
                        jgbVar.T0(editable != null ? editable.toString() : null);
                        break;
                    } else {
                        String substring = editable.toString().substring(8);
                        jgbVar.T1 = true;
                        hw3Var.d.setText(substring);
                        gw3 gw3Var = hw3Var.d;
                        gw3Var.setSelection(0, gw3Var.getText().length());
                        jgbVar.T1 = false;
                        jgbVar.U1 = false;
                        jgbVar.T0(substring);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 4:
                this.b = charSequence.toString();
                break;
            case 5:
                EditText editText = (EditText) this.b;
                editText.post(new dx5(this, editText, (AtomicReference) this.c, (byte) 23));
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        int i4;
        switch (this.a) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
                break;
            default:
                jgb jgbVar = (jgb) this.c;
                if (!jgbVar.T1) {
                    boolean z = false;
                    if (charSequence != null && i == 8 && charSequence.subSequence(0, i).toString().equals("https://") && charSequence.length() >= (i4 = i3 + i) && charSequence.subSequence(i, i4).toString().startsWith("https://")) {
                        z = true;
                    }
                    jgbVar.U1 = z;
                    break;
                }
                break;
        }
    }

    public /* synthetic */ vz(Object obj, Object obj2, boolean z, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    public vz(lo2 lo2Var) {
        this.a = (byte) 4;
        this.c = lo2Var;
    }

    private final void a(Editable editable) {
    }

    private final void A(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void B(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void C(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void D(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void E(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void F(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void G(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void H(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void I(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void J(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void b(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void c(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void d(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void e(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void f(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void g(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void h(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void i(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void j(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void k(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void l(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void m(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void n(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void o(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void p(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void q(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void r(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void s(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void t(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void u(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void v(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void w(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void x(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void y(int i, int i2, int i3, CharSequence charSequence) {
    }

    private final void z(int i, int i2, int i3, CharSequence charSequence) {
    }
}

// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y32 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ y32(KeyEvent.Callback callback, byte b) {
        this.a = b;
        this.d = callback;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        byte b = this.a;
        boolean z2 = false;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                a52 a52Var = (a52) callback;
                h8c h8cVar = a52Var.a;
                kp kpVar = a52Var.E0;
                x32 x32Var = a52Var.Q1;
                kp kpVar2 = a52Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    o42 o42Var = a52Var.K1;
                    if (o42Var != null) {
                        o42Var.O(o42Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    u24.l(editable, x32Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                a52Var.P0 = codePointCount;
                a52Var.y0.a(codePointCount > 0, true);
                int i2 = a52Var.O0;
                if (i2 <= 0 || (i = i2 - a52Var.P0) > 100) {
                    kpVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new q01(this, (byte) 16));
                    kpVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    kpVar2.c(xo6.E(j, ','), kpVar2.getVisibility() == 0, true);
                    if (kpVar2.getVisibility() != 0) {
                        kpVar2.setVisibility(0);
                        kpVar2.setAlpha(0.0f);
                        kpVar2.setScaleX(0.5f);
                        kpVar2.setScaleY(0.5f);
                    }
                    kpVar2.animate().setListener(null).cancel();
                    kpVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        n9c.U(kpVar2, l8c.j7, h8cVar);
                        z = false;
                    } else {
                        n9c.U(kpVar2, l8c.s6, h8cVar);
                        z = true;
                    }
                    kpVar.c(xo6.E(j, ','), false, true);
                    kpVar.setAlpha(1.0f);
                }
                if (a52Var.g2 != z) {
                    a52Var.g2 = z;
                    a52Var.U1.invalidate();
                }
                if (!a52Var.k1) {
                    if (x32Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(x32Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    a52Var.Z0(z2);
                }
                a52Var.O(true);
                return;
            default:
                shd shdVar = (shd) callback;
                if (!this.b) {
                    shdVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    shdVar.c.setSelection(editable.length());
                    return;
                } catch (Throwable th) {
                    this.c = false;
                    throw th;
                }
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        switch (this.a) {
            case 0:
                break;
            default:
                shd shdVar = (shd) this.d;
                ohd ohdVar = shdVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && ohdVar.getLayout() != null) {
                    shdVar.R = ohdVar.getLayout().getLineLeft(0) - ohdVar.getScrollX();
                    break;
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        byte b = this.a;
        KeyEvent.Callback callback = this.d;
        switch (b) {
            case 0:
                a52 a52Var = (a52) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (a52Var.J4 == null) {
                    a52Var.T();
                }
                if (a52Var.J4.getAdapter() != null) {
                    a52Var.J4.setReversed(false);
                    a52Var.J4.getAdapter().U(charSequence, a52Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    a52Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                shd shdVar = (shd) callback;
                if (!shdVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        ofd ofdVar = shdVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (ofdVar.y && ofdVar.r && ofdVar.H == -1) {
                            yj9 yj9Var = ofdVar.h;
                            if (yj9Var == null) {
                                ofdVar.h0 = xyb.y(ofdVar.h0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!yj9Var.b()) {
                                ofdVar.h.setProgress(0.0f);
                                ofdVar.h.d();
                                break;
                            }
                        }
                    }
                }
                break;
        }
    }

    private final void a(int i, int i2, int i3, CharSequence charSequence) {
    }
}

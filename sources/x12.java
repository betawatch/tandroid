// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class x12 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ x12(KeyEvent.Callback callback, byte b) {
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
                w22 w22Var = (w22) callback;
                ule uleVar = w22Var.a;
                vo voVar = w22Var.E0;
                w12 w12Var = w22Var.Q1;
                vo voVar2 = w22Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    k22 k22Var = w22Var.K1;
                    if (k22Var != null) {
                        k22Var.O(k22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    oz3.l(editable, w12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                w22Var.P0 = codePointCount;
                w22Var.y0.a(codePointCount > 0, true);
                int i2 = w22Var.O0;
                if (i2 <= 0 || (i = i2 - w22Var.P0) > 100) {
                    voVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sz0(this, (byte) 15));
                    voVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    voVar2.c(fj6.E(j, ','), voVar2.getVisibility() == 0, true);
                    if (voVar2.getVisibility() != 0) {
                        voVar2.setVisibility(0);
                        voVar2.setAlpha(0.0f);
                        voVar2.setScaleX(0.5f);
                        voVar2.setScaleY(0.5f);
                    }
                    voVar2.animate().setListener(null).cancel();
                    voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        ane.U(voVar2, yle.j7, uleVar);
                        z = false;
                    } else {
                        ane.U(voVar2, yle.s6, uleVar);
                        z = true;
                    }
                    voVar.c(fj6.E(j, ','), false, true);
                    voVar.setAlpha(1.0f);
                }
                if (w22Var.g2 != z) {
                    w22Var.g2 = z;
                    w22Var.U1.invalidate();
                }
                if (!w22Var.k1) {
                    if (w12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(w12Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    w22Var.Z0(z2);
                }
                w22Var.O(true);
                return;
            default:
                fvf fvfVar = (fvf) callback;
                if (!this.b) {
                    fvfVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    fvfVar.c.setSelection(editable.length());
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
                fvf fvfVar = (fvf) this.d;
                bvf bvfVar = fvfVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && bvfVar.getLayout() != null) {
                    fvfVar.R = bvfVar.getLayout().getLineLeft(0) - bvfVar.getScrollX();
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
                w22 w22Var = (w22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (w22Var.J4 == null) {
                    w22Var.T();
                }
                if (w22Var.J4.getAdapter() != null) {
                    w22Var.J4.setReversed(false);
                    w22Var.J4.getAdapter().U(charSequence, w22Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    w22Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                fvf fvfVar = (fvf) callback;
                if (!fvfVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        btf btfVar = fvfVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (btfVar.y && btfVar.r && btfVar.H == -1) {
                            lc9 lc9Var = btfVar.h;
                            if (lc9Var == null) {
                                btfVar.h0 = mob.y(btfVar.h0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!lc9Var.b()) {
                                btfVar.h.setProgress(0.0f);
                                btfVar.h.d();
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

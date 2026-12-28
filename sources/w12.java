// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class w12 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ w12(KeyEvent.Callback callback, byte b) {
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
                v22 v22Var = (v22) callback;
                wie wieVar = v22Var.a;
                vo voVar = v22Var.E0;
                v12 v12Var = v22Var.Q1;
                vo voVar2 = v22Var.D0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    j22 j22Var = v22Var.K1;
                    if (j22Var != null) {
                        j22Var.O(j22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    nz3.l(editable, v12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                v22Var.P0 = codePointCount;
                v22Var.y0.a(codePointCount > 0, true);
                int i2 = v22Var.O0;
                if (i2 <= 0 || (i = i2 - v22Var.P0) > 100) {
                    voVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new sz0(this, (byte) 15));
                    voVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    voVar2.c(ki6.E(j, ','), voVar2.getVisibility() == 0, true);
                    if (voVar2.getVisibility() != 0) {
                        voVar2.setVisibility(0);
                        voVar2.setAlpha(0.0f);
                        voVar2.setScaleX(0.5f);
                        voVar2.setScaleY(0.5f);
                    }
                    voVar2.animate().setListener(null).cancel();
                    voVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        cke.U(voVar2, aje.j7, wieVar);
                        z = false;
                    } else {
                        cke.U(voVar2, aje.s6, wieVar);
                        z = true;
                    }
                    voVar.c(ki6.E(j, ','), false, true);
                    voVar.setAlpha(1.0f);
                }
                if (v22Var.g2 != z) {
                    v22Var.g2 = z;
                    v22Var.U1.invalidate();
                }
                if (!v22Var.k1) {
                    if (v12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(v12Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    v22Var.Z0(z2);
                }
                v22Var.O(true);
                return;
            default:
                mrf mrfVar = (mrf) callback;
                if (!this.b) {
                    mrfVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    mrfVar.c.setSelection(editable.length());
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
                mrf mrfVar = (mrf) this.d;
                irf irfVar = mrfVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && irfVar.getLayout() != null) {
                    mrfVar.R = irfVar.getLayout().getLineLeft(0) - irfVar.getScrollX();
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
                v22 v22Var = (v22) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (v22Var.J4 == null) {
                    v22Var.T();
                }
                if (v22Var.J4.getAdapter() != null) {
                    v22Var.J4.setReversed(false);
                    v22Var.J4.getAdapter().U(charSequence, v22Var.Q1.getEditText().getSelectionStart(), null, false, false);
                    v22Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                mrf mrfVar = (mrf) callback;
                if (!mrfVar.V && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        hpf hpfVar = mrfVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (hpfVar.y && hpfVar.r && hpfVar.H == -1) {
                            sa9 sa9Var = hpfVar.h;
                            if (sa9Var == null) {
                                hpfVar.h0 = emb.y(hpfVar.h0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!sa9Var.b()) {
                                hpfVar.h.setProgress(0.0f);
                                hpfVar.h.d();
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

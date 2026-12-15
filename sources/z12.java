// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z12 implements TextWatcher {
    public final /* synthetic */ byte a;
    public boolean b;
    public boolean c;
    public final /* synthetic */ KeyEvent.Callback d;

    public /* synthetic */ z12(KeyEvent.Callback callback, byte b) {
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
                b32 b32Var = (b32) callback;
                cyb cybVar = b32Var.a;
                jo joVar = b32Var.B0;
                y12 y12Var = b32Var.N1;
                jo joVar2 = b32Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    p22 p22Var = b32Var.H1;
                    if (p22Var != null) {
                        p22Var.Q(p22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    ry3.l(editable, y12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                b32Var.M0 = codePointCount;
                b32Var.v0.a(codePointCount > 0, true);
                int i2 = b32Var.L0;
                if (i2 <= 0 || (i = i2 - b32Var.M0) > 100) {
                    joVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new o91((Object) this, (byte) 13));
                    joVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    joVar2.c(ki6.E(j, ','), joVar2.getVisibility() == 0, true);
                    if (joVar2.getVisibility() != 0) {
                        joVar2.setVisibility(0);
                        joVar2.setAlpha(0.0f);
                        joVar2.setScaleX(0.5f);
                        joVar2.setScaleY(0.5f);
                    }
                    joVar2.animate().setListener(null).cancel();
                    joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        izb.U(joVar2, gyb.j7, cybVar);
                        z = false;
                    } else {
                        izb.U(joVar2, gyb.s6, cybVar);
                        z = true;
                    }
                    joVar.c(ki6.E(j, ','), false, true);
                    joVar.setAlpha(1.0f);
                }
                if (b32Var.d2 != z) {
                    b32Var.d2 = z;
                    b32Var.R1.invalidate();
                }
                if (!b32Var.h1) {
                    if (y12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(y12Var.getText().toString().trim())) {
                        z2 = true;
                    }
                    b32Var.Z0(z2);
                }
                b32Var.P(true);
                return;
            default:
                w4d w4dVar = (w4d) callback;
                if (!this.b) {
                    w4dVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    w4dVar.c.setSelection(editable.length());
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
                w4d w4dVar = (w4d) this.d;
                s4d s4dVar = w4dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && s4dVar.getLayout() != null) {
                    w4dVar.O = s4dVar.getLayout().getLineLeft(0) - s4dVar.getScrollX();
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
                b32 b32Var = (b32) callback;
                if (i3 - i2 >= 1) {
                    this.b = true;
                }
                if (b32Var.G4 == null) {
                    b32Var.U();
                }
                if (b32Var.G4.getAdapter() != null) {
                    b32Var.G4.setReversed(false);
                    b32Var.G4.getAdapter().U(charSequence, b32Var.N1.getEditText().getSelectionStart(), null, false, false);
                    b32Var.l1();
                    break;
                }
                break;
            default:
                this.b = i3 > 0 && TextUtils.equals(charSequence, "0");
                w4d w4dVar = (w4d) callback;
                if (!w4dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        t2d t2dVar = w4dVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (t2dVar.y && t2dVar.r && t2dVar.E == -1) {
                            jb9 jb9Var = t2dVar.h;
                            if (jb9Var == null) {
                                t2dVar.e0 = ss9.y(t2dVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!jb9Var.b()) {
                                t2dVar.h.setProgress(0.0f);
                                t2dVar.h.d();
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

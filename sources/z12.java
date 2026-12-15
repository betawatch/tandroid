// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                rxb rxbVar = b32Var.a;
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
                    oy3.l(editable, y12Var.getEditText().getPaint().getFontMetricsInt(), false);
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
                    joVar2.c(fi6.E(j, ','), joVar2.getVisibility() == 0, true);
                    if (joVar2.getVisibility() != 0) {
                        joVar2.setVisibility(0);
                        joVar2.setAlpha(0.0f);
                        joVar2.setScaleX(0.5f);
                        joVar2.setScaleY(0.5f);
                    }
                    joVar2.animate().setListener(null).cancel();
                    joVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        xyb.U(joVar2, vxb.j7, rxbVar);
                        z = false;
                    } else {
                        xyb.U(joVar2, vxb.s6, rxbVar);
                        z = true;
                    }
                    joVar.c(fi6.E(j, ','), false, true);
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
                i4d i4dVar = (i4d) callback;
                if (!this.b) {
                    i4dVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    i4dVar.c.setSelection(editable.length());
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
                i4d i4dVar = (i4d) this.d;
                e4d e4dVar = i4dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && e4dVar.getLayout() != null) {
                    i4dVar.O = e4dVar.getLayout().getLineLeft(0) - e4dVar.getScrollX();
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
                i4d i4dVar = (i4d) callback;
                if (!i4dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        f2d f2dVar = i4dVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (f2dVar.y && f2dVar.r && f2dVar.E == -1) {
                            db9 db9Var = f2dVar.h;
                            if (db9Var == null) {
                                f2dVar.e0 = ms9.y(f2dVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!db9Var.b()) {
                                f2dVar.h.setProgress(0.0f);
                                f2dVar.h.d();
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

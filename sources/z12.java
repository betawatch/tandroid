// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import android.view.KeyEvent;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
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
                ewb ewbVar = b32Var.a;
                io ioVar = b32Var.B0;
                y12 y12Var = b32Var.N1;
                io ioVar2 = b32Var.A0;
                if (this.c != TextUtils.isEmpty(editable)) {
                    p22 p22Var = b32Var.H1;
                    if (p22Var != null) {
                        p22Var.P(p22Var.getSelectedItemsCount());
                    }
                    this.c = !this.c;
                }
                if (this.b) {
                    for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                        editable.removeSpan(imageSpan);
                    }
                    ay3.l(editable, y12Var.getEditText().getPaint().getFontMetricsInt(), false);
                    this.b = false;
                }
                int codePointCount = Character.codePointCount(editable, 0, editable.length());
                b32Var.M0 = codePointCount;
                b32Var.v0.a(codePointCount > 0, true);
                int i2 = b32Var.L0;
                if (i2 <= 0 || (i = i2 - b32Var.M0) > 100) {
                    ioVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new l91((Object) this, (byte) 13));
                    ioVar.setAlpha(0.0f);
                    z = true;
                } else {
                    if (i < -9999) {
                        i = -9999;
                    }
                    long j = i;
                    ioVar2.c(jh6.E(j, ','), ioVar2.getVisibility() == 0, true);
                    if (ioVar2.getVisibility() != 0) {
                        ioVar2.setVisibility(0);
                        ioVar2.setAlpha(0.0f);
                        ioVar2.setScaleX(0.5f);
                        ioVar2.setScaleY(0.5f);
                    }
                    ioVar2.animate().setListener(null).cancel();
                    ioVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
                    if (i < 0) {
                        hxb.U(ioVar2, jwb.p7, ewbVar);
                        z = false;
                    } else {
                        hxb.U(ioVar2, jwb.y6, ewbVar);
                        z = true;
                    }
                    ioVar.c(jh6.E(j, ','), false, true);
                    ioVar.setAlpha(1.0f);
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
                o2d o2dVar = (o2d) callback;
                if (!this.b) {
                    o2dVar.f(editable);
                    return;
                }
                this.b = false;
                this.c = true;
                try {
                    editable.append('.');
                    this.c = false;
                    o2dVar.c.setSelection(editable.length());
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
                o2d o2dVar = (o2d) this.d;
                k2d k2dVar = o2dVar.c;
                if (charSequence.length() > 0 && i2 == charSequence.length() && i3 == 0 && k2dVar.getLayout() != null) {
                    o2dVar.O = k2dVar.getLayout().getLineLeft(0) - k2dVar.getScrollX();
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
                o2d o2dVar = (o2d) callback;
                if (!o2dVar.S && !this.c) {
                    if (i2 != 0 || i3 != 0) {
                        m0d m0dVar = o2dVar.d;
                        boolean z = i3 > 0 && i3 >= i2;
                        if (m0dVar.y && m0dVar.r && m0dVar.E == -1) {
                            ca9 ca9Var = m0dVar.h;
                            if (ca9Var == null) {
                                m0dVar.e0 = gwb.f(m0dVar.e0, z ? -160.0f : 160.0f, 360.0f, -360.0f);
                                break;
                            } else if (!ca9Var.b()) {
                                m0dVar.h.setProgress(0.0f);
                                m0dVar.h.d();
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

// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class x12 implements TextWatcher {
    public boolean a;
    public boolean b;
    public final /* synthetic */ e c;
    public final /* synthetic */ w22 d;

    public x12(w22 w22Var, e eVar) {
        this.d = w22Var;
        this.c = eVar;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        boolean z;
        int i;
        w22 w22Var = this.d;
        rtb rtbVar = w22Var.a;
        un unVar = w22Var.A0;
        w12 w12Var = w22Var.Y1;
        int i2 = w22Var.N2;
        un unVar2 = w22Var.B0;
        if (this.b != TextUtils.isEmpty(editable)) {
            k22 k22Var = w22Var.H1;
            if (k22Var != null) {
                k22Var.P(k22Var.getSelectedItemsCount());
            }
            this.b = !this.b;
        }
        boolean z2 = false;
        if (this.a) {
            for (ImageSpan imageSpan : (ImageSpan[]) editable.getSpans(0, editable.length(), ImageSpan.class)) {
                editable.removeSpan(imageSpan);
            }
            sx3.l(editable, w12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        w22Var.M0 = codePointCount;
        w22Var.v0.a(codePointCount > 0, true);
        int i3 = w22Var.L0;
        if (i3 <= 0 || (i = i3 - w22Var.M0) > 100) {
            unVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new z81(this, (byte) 14));
            unVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            unVar2.c(of6.E(j, ','), unVar2.getVisibility() == 0, true);
            if (unVar2.getVisibility() != 0) {
                unVar2.setVisibility(0);
                unVar2.setAlpha(0.0f);
                unVar2.setScaleX(0.5f);
                unVar2.setScaleY(0.5f);
            }
            unVar2.animate().setListener(null).cancel();
            unVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                uub.U(unVar2, wtb.p7, rtbVar);
                z = false;
            } else {
                uub.U(unVar2, wtb.y6, rtbVar);
                z = true;
            }
            unVar.c(of6.E(j, ','), false, true);
            unVar.setAlpha(1.0f);
        }
        if (w22Var.d2 != z) {
            w22Var.d2 = z;
            w22Var.R1.invalidate();
        }
        if (!w22Var.i3 && !yg7.s1(i2).L3() && !xgc.h(i2).p() && w22Var.M0 > yg7.s1(i2).l4.q1.f() && w22Var.M0 < yg7.s1(i2).l4.r1.f()) {
            w22Var.i3 = true;
            w22Var.b1(this.c);
        }
        if (w22Var.h1) {
            if (w12Var.getEditText().getLineCount() > 2 && !TextUtils.isEmpty(w12Var.getText().toString().trim())) {
                z2 = true;
            }
            w22Var.Z0(z2);
        }
        w22Var.P(true);
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        if (i3 - i2 >= 1) {
            this.a = true;
        }
        w22 w22Var = this.d;
        if (w22Var.G4 == null) {
            w22Var.U();
        }
        if (w22Var.G4.getAdapter() != null) {
            w22Var.G4.setReversed(true);
            w22Var.G4.getAdapter().U(charSequence, w22Var.Y1.getEditText().getSelectionStart(), null, false, false);
            w22Var.l1();
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
    }
}

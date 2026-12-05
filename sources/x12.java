// default package

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ImageSpan;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
        hvb hvbVar = w22Var.a;
        vn vnVar = w22Var.A0;
        w12 w12Var = w22Var.Y1;
        int i2 = w22Var.N2;
        vn vnVar2 = w22Var.B0;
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
            ux3.l(editable, w12Var.getEditText().getPaint().getFontMetricsInt(), false);
            this.a = false;
        }
        int codePointCount = Character.codePointCount(editable, 0, editable.length());
        w22Var.M0 = codePointCount;
        w22Var.v0.a(codePointCount > 0, true);
        int i3 = w22Var.L0;
        if (i3 <= 0 || (i = i3 - w22Var.M0) > 100) {
            vnVar2.animate().alpha(0.0f).scaleX(0.5f).scaleY(0.5f).setDuration(100L).setListener(new a91(this, (byte) 14));
            vnVar.setAlpha(0.0f);
            z = true;
        } else {
            if (i < -9999) {
                i = -9999;
            }
            long j = i;
            vnVar2.c(ag6.E(j, ','), vnVar2.getVisibility() == 0, true);
            if (vnVar2.getVisibility() != 0) {
                vnVar2.setVisibility(0);
                vnVar2.setAlpha(0.0f);
                vnVar2.setScaleX(0.5f);
                vnVar2.setScaleY(0.5f);
            }
            vnVar2.animate().setListener(null).cancel();
            vnVar2.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(100L).start();
            if (i < 0) {
                jwb.U(vnVar2, lvb.p7, hvbVar);
                z = false;
            } else {
                jwb.U(vnVar2, lvb.y6, hvbVar);
                z = true;
            }
            vnVar.c(ag6.E(j, ','), false, true);
            vnVar.setAlpha(1.0f);
        }
        if (w22Var.d2 != z) {
            w22Var.d2 = z;
            w22Var.R1.invalidate();
        }
        if (!w22Var.i3 && !kh7.s1(i2).N3() && !nic.h(i2).p() && w22Var.M0 > kh7.s1(i2).n4.r1.f() && w22Var.M0 < kh7.s1(i2).n4.s1.f()) {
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

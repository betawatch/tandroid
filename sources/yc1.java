// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final /* synthetic */ dd1 c;

    public yc1(dd1 dd1Var) {
        this.c = dd1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        dd1 dd1Var = this.c;
        vc1 vc1Var = dd1Var.d0;
        jo joVar = dd1Var.w;
        dd1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = dd1Var.getCaptionLimit();
        int i = dd1Var.x;
        String valueOf = i + 25 > captionLimit ? String.valueOf(captionLimit - i) : null;
        joVar.a();
        joVar.setText(valueOf);
        joVar.setTextColor(dd1Var.x >= captionLimit ? -1280137 : -1);
        if (dd1Var.x > captionLimit && !dlc.h(dd1Var.V).p() && dd1Var.x < dd1Var.getCaptionPremiumLimit() && dd1Var.x > this.a && (dd1Var.e() || lj7.s1(dd1Var.V).N3())) {
            int i2 = -dd1Var.O;
            dd1Var.O = i2;
            bm.D3(i2, joVar, null);
            gy0.E.a();
        }
        int i3 = dd1Var.x;
        this.a = i3;
        boolean z = i3 > captionLimit;
        if (z != this.b) {
            dd1Var.q(z);
        }
        this.b = z;
        if (!dd1Var.W) {
            bm.r(vc1Var);
            bm.g3(vc1Var, 1500L);
        }
        dd1Var.W = false;
        bm.f3(new ct0(this, (byte) 21));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dd1 dd1Var = this.c;
        ObjectAnimator objectAnimator = dd1Var.g0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            dd1Var.b0 = dd1Var.f.getEditText().getScrollY();
            dd1Var.a0 = true;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        dd1 dd1Var = this.c;
        xc1 xc1Var = dd1Var.f;
        if (xc1Var.getEditText().h) {
            return;
        }
        if (dd1Var.N == null) {
            zc1 zc1Var = new zc1(dd1Var, dd1Var.getContext(), dd1Var.y, LaunchActivity.Q(), new s83(), (byte) 0);
            dd1Var.N = zc1Var;
            dd1Var.U = new gn0(dd1Var.P, zc1Var, 0, false);
            dd1Var.N.p(new xi9(dd1Var));
            tm0 tm0Var = dd1Var.h0;
            if (tm0Var != null) {
                zc1 zc1Var2 = dd1Var.N;
                rm0 c = tm0Var.c(zc1Var2, null, false);
                c.q(q4e.i(dd1Var.a));
                zc1Var2.setBackgroundDrawable(c);
            }
            dd1Var.b.addView(dd1Var.N, h3f.e(-1, -1, 83));
            dd1Var.w();
        }
        if (dd1Var.N.getAdapter() != null) {
            w77 adapter = dd1Var.N.getAdapter();
            lj7.s1(dd1Var.V).X1(Long.valueOf(dd1Var.y));
            TLRPC.Chat M0 = lj7.s1(dd1Var.V).M0(Long.valueOf(-dd1Var.y));
            adapter.getClass();
            adapter.m0 = M0;
            dd1Var.N.getAdapter().U(charSequence, xc1Var.getEditText().getSelectionStart(), null, false, false);
        }
    }
}

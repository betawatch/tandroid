// default package

import android.animation.ObjectAnimator;
import android.text.Editable;
import android.text.TextWatcher;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class vc1 implements TextWatcher {
    public int a;
    public boolean b;
    public final /* synthetic */ ad1 c;

    public vc1(ad1 ad1Var) {
        this.c = ad1Var;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ad1 ad1Var = this.c;
        sc1 sc1Var = ad1Var.d0;
        io ioVar = ad1Var.w;
        ad1Var.x = Character.codePointCount(editable, 0, editable.length());
        int captionLimit = ad1Var.getCaptionLimit();
        int i = ad1Var.x;
        String valueOf = i + 25 > captionLimit ? String.valueOf(captionLimit - i) : null;
        ioVar.a();
        ioVar.setText(valueOf);
        ioVar.setTextColor(ad1Var.x >= captionLimit ? -1280137 : -1);
        if (ad1Var.x > captionLimit && !djc.h(ad1Var.V).p() && ad1Var.x < ad1Var.getCaptionPremiumLimit() && ad1Var.x > this.a && (ad1Var.e() || li7.s1(ad1Var.V).N3())) {
            int i2 = -ad1Var.O;
            ad1Var.O = i2;
            am.D3(i2, ioVar, null);
            gy0.E.a();
        }
        int i3 = ad1Var.x;
        this.a = i3;
        boolean z = i3 > captionLimit;
        if (z != this.b) {
            ad1Var.q(z);
        }
        this.b = z;
        if (!ad1Var.W) {
            am.r(sc1Var);
            am.g3(sc1Var, 1500L);
        }
        ad1Var.W = false;
        am.f3(new ct0(this, (byte) 21));
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ad1 ad1Var = this.c;
        ObjectAnimator objectAnimator = ad1Var.g0;
        if (objectAnimator == null || !objectAnimator.isRunning()) {
            ad1Var.b0 = ad1Var.f.getEditText().getScrollY();
            ad1Var.a0 = true;
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        ad1 ad1Var = this.c;
        uc1 uc1Var = ad1Var.f;
        if (uc1Var.getEditText().h) {
            return;
        }
        if (ad1Var.N == null) {
            wc1 wc1Var = new wc1(ad1Var, ad1Var.getContext(), ad1Var.y, LaunchActivity.Q(), new e83(), (byte) 0);
            ad1Var.N = wc1Var;
            ad1Var.U = new gn0(ad1Var.P, wc1Var, 0, false);
            ad1Var.N.p(new no6(ad1Var));
            tm0 tm0Var = ad1Var.h0;
            if (tm0Var != null) {
                wc1 wc1Var2 = ad1Var.N;
                rm0 c = tm0Var.c(wc1Var2, null, false);
                c.q(o2e.i(ad1Var.a));
                wc1Var2.setBackgroundDrawable(c);
            }
            ad1Var.b.addView(ad1Var.N, b1f.e(-1, -1, 83));
            ad1Var.w();
        }
        if (ad1Var.N.getAdapter() != null) {
            y67 adapter = ad1Var.N.getAdapter();
            li7.s1(ad1Var.V).X1(Long.valueOf(ad1Var.y));
            TLRPC.Chat M0 = li7.s1(ad1Var.V).M0(Long.valueOf(-ad1Var.y));
            adapter.getClass();
            adapter.m0 = M0;
            ad1Var.N.getAdapter().U(charSequence, uc1Var.getEditText().getSelectionStart(), null, false, false);
        }
    }
}

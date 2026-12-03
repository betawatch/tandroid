// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class yj6 extends vsa {
    public final /* synthetic */ tl6 E;
    public final ej6 a;
    public final TextView b;
    public final TextView c;
    public final lva d;
    public final o79 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final wj6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yj6(tl6 tl6Var, Context context) {
        super(context);
        int i;
        this.E = tl6Var;
        this.y = new wj6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        o79 o79Var = new o79(context);
        this.e = o79Var;
        o79Var.f(R.raw.tsv_setup_mail, es7.E1, es7.E1, null);
        o79Var.setAutoRepeat(false);
        frameLayout.addView(o79Var, sye.e(es7.E1, es7.E1, 1));
        if (!pl.O1()) {
            Point point = pl.q;
            if (point.x <= point.y || pl.Q1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, sye.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pl.o());
                textView.setText(qf6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(pl.M(2.0f), 1.0f);
                addView(textView, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(pl.M(2.0f), 1.0f);
                textView2.setText(qf6.M0(2131745791, null));
                addView(textView2, sye.t(-2, -2, 1, 12, 8, 12, 0));
                ej6 ej6Var = new ej6((byte) 1, context, this);
                this.a = ej6Var;
                ej6Var.b(6, 1);
                for (fm2 fm2Var : ej6Var.f) {
                    fm2Var.setShowSoftInputOnFocusCompat(pl.C1());
                    fm2Var.addTextChangedListener(new b7(this, (byte) 28));
                    fm2Var.setOnFocusChangeListener(new st0(this, (byte) 10));
                }
                addView(this.a, sye.t(-2, 42, 1, 0, 32, 0, 0));
                lva lvaVar = new lva(null, context, false);
                this.d = lvaVar;
                lvaVar.setGravity(17);
                lvaVar.setTextSize(1, 14.0f);
                lvaVar.setLineSpacing(pl.M(2.0f), 1.0f);
                lvaVar.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
                lvaVar.setMaxLines(2);
                lvaVar.setOnClickListener(new oe5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(lvaVar, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, sye.l(1.0f, -1, 0));
                ys9.b(lvaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, sye.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(pl.o());
        textView3.setText(qf6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(pl.M(2.0f), 1.0f);
        addView(textView3, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(pl.M(2.0f), 1.0f);
        textView22.setText(qf6.M0(2131745791, null));
        addView(textView22, sye.t(-2, -2, 1, 12, 8, 12, 0));
        ej6 ej6Var2 = new ej6((byte) 1, context, this);
        this.a = ej6Var2;
        ej6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, sye.t(-2, 42, 1, 0, 32, 0, 0));
        lva lvaVar2 = new lva(null, context, false);
        this.d = lvaVar2;
        lvaVar2.setGravity(17);
        lvaVar2.setTextSize(1, 14.0f);
        lvaVar2.setLineSpacing(pl.M(2.0f), 1.0f);
        lvaVar2.setPadding(pl.M(16.0f), pl.M(16.0f), pl.M(16.0f), pl.M(16.0f));
        lvaVar2.setMaxLines(2);
        lvaVar2.setOnClickListener(new oe5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(lvaVar2, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, sye.l(1.0f, -1, 0));
        ys9.b(lvaVar2);
    }

    @Override // vsa
    public final boolean a() {
        return true;
    }

    @Override // vsa
    public final boolean b() {
        return true;
    }

    @Override // vsa
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // vsa
    public final void e() {
        this.n = false;
    }

    @Override // vsa
    public String getHeaderName() {
        return qf6.M0(2131748469, "LoginPassword");
    }

    @Override // vsa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        ej6 ej6Var = this.a;
        ej6Var.e = true;
        for (fm2 fm2Var : ej6Var.f) {
            fm2Var.C(0.0f);
        }
        String code = ej6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        tl6 tl6Var = this.E;
        tl6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new qy3(this, code, (byte) 20), 10);
    }

    @Override // vsa
    public final void j() {
        pl.f3(new wj6(this, (byte) 0), tl6.A0);
    }

    @Override // vsa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("recoveryview_params");
        this.f = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
        String string = bundle.getString("recoveryview_code");
        if (string != null) {
            this.a.setText(string);
        }
    }

    @Override // vsa
    public final void l(Bundle bundle) {
        String code = this.a.getCode();
        if (code != null && code.length() != 0) {
            bundle.putString("recoveryview_code", code);
        }
        Bundle bundle2 = this.f;
        if (bundle2 != null) {
            bundle.putBundle("recoveryview_params", bundle2);
        }
    }

    @Override // vsa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        ej6 ej6Var = this.a;
        ej6Var.setText("");
        this.f = bundle;
        this.h = bundle.getString("password");
        this.r = this.f.getString("requestPhone");
        this.s = this.f.getString("phoneHash");
        this.w = this.f.getString("phoneCode");
        String string = this.f.getString("email_unconfirmed_pattern");
        SpannableStringBuilder valueOf = SpannableStringBuilder.valueOf(string);
        int indexOf = string.indexOf(42);
        int lastIndexOf = string.lastIndexOf(42);
        if (indexOf != lastIndexOf && indexOf != -1 && lastIndexOf != -1) {
            psb psbVar = new psb();
            psbVar.a |= 256;
            psbVar.b = indexOf;
            int i = lastIndexOf + 1;
            psbVar.c = i;
            valueOf.setSpan(new qsb(psbVar, 0), indexOf, i, 0);
        }
        this.d.setText(pl.n0(qf6.M0(2131745793, null), valueOf));
        this.E.M1(ej6Var);
        ej6Var.requestFocus();
    }

    public final void n(boolean z) {
        ej6 ej6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            ej6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (fm2 fm2Var : ej6Var.f) {
                fm2Var.setText("");
            }
        }
        for (fm2 fm2Var2 : ej6Var.f) {
            fm2Var2.B(1.0f);
        }
        ej6Var.f[0].requestFocus();
        pl.C3(10.0f, ej6Var, new wj6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // vsa
    public final void updateColors() {
        this.b.setTextColor(wtb.w0(null, wtb.G6, false));
        this.c.setTextColor(wtb.w0(null, wtb.D6, false));
        this.d.setTextColor(wtb.w0(null, wtb.q6, false));
        this.a.invalidate();
    }
}

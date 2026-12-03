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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class xj6 extends vsa {
    public final /* synthetic */ sl6 E;
    public final dj6 a;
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
    public final vj6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public xj6(sl6 sl6Var, Context context) {
        super(context);
        int i;
        this.E = sl6Var;
        this.y = new vj6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        o79 o79Var = new o79(context);
        this.e = o79Var;
        o79Var.f(R.raw.tsv_setup_mail, es7.E1, es7.E1, null);
        o79Var.setAutoRepeat(false);
        frameLayout.addView(o79Var, tye.e(es7.E1, es7.E1, 1));
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, tye.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(ol.o());
                textView.setText(pf6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(ol.M(2.0f), 1.0f);
                addView(textView, tye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(ol.M(2.0f), 1.0f);
                textView2.setText(pf6.M0(2131745793, null));
                addView(textView2, tye.t(-2, -2, 1, 12, 8, 12, 0));
                dj6 dj6Var = new dj6((byte) 1, context, this);
                this.a = dj6Var;
                dj6Var.b(6, 1);
                for (em2 em2Var : dj6Var.f) {
                    em2Var.setShowSoftInputOnFocusCompat(ol.B1());
                    em2Var.addTextChangedListener(new b7(this, (byte) 28));
                    em2Var.setOnFocusChangeListener(new rt0(this, (byte) 10));
                }
                addView(this.a, tye.t(-2, 42, 1, 0, 32, 0, 0));
                lva lvaVar = new lva(null, context, false);
                this.d = lvaVar;
                lvaVar.setGravity(17);
                lvaVar.setTextSize(1, 14.0f);
                lvaVar.setLineSpacing(ol.M(2.0f), 1.0f);
                lvaVar.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                lvaVar.setMaxLines(2);
                lvaVar.setOnClickListener(new ne5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(lvaVar, tye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, tye.l(1.0f, -1, 0));
                ys9.b(lvaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, tye.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(ol.o());
        textView3.setText(pf6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView3, tye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(ol.M(2.0f), 1.0f);
        textView22.setText(pf6.M0(2131745793, null));
        addView(textView22, tye.t(-2, -2, 1, 12, 8, 12, 0));
        dj6 dj6Var2 = new dj6((byte) 1, context, this);
        this.a = dj6Var2;
        dj6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, tye.t(-2, 42, 1, 0, 32, 0, 0));
        lva lvaVar2 = new lva(null, context, false);
        this.d = lvaVar2;
        lvaVar2.setGravity(17);
        lvaVar2.setTextSize(1, 14.0f);
        lvaVar2.setLineSpacing(ol.M(2.0f), 1.0f);
        lvaVar2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        lvaVar2.setMaxLines(2);
        lvaVar2.setOnClickListener(new ne5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(lvaVar2, tye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, tye.l(1.0f, -1, 0));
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
        return pf6.M0(2131748469, "LoginPassword");
    }

    @Override // vsa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        dj6 dj6Var = this.a;
        dj6Var.e = true;
        for (em2 em2Var : dj6Var.f) {
            em2Var.C(0.0f);
        }
        String code = dj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        sl6 sl6Var = this.E;
        sl6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) sl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new py3(this, code, (byte) 20), 10);
    }

    @Override // vsa
    public final void j() {
        ol.e3(new vj6(this, (byte) 0), sl6.A0);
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
        dj6 dj6Var = this.a;
        dj6Var.setText("");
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
        this.d.setText(ol.n0(pf6.M0(2131745795, null), valueOf));
        this.E.M1(dj6Var);
        dj6Var.requestFocus();
    }

    public final void n(boolean z) {
        dj6 dj6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            dj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (em2 em2Var : dj6Var.f) {
                em2Var.setText("");
            }
        }
        for (em2 em2Var2 : dj6Var.f) {
            em2Var2.B(1.0f);
        }
        dj6Var.f[0].requestFocus();
        ol.B3(10.0f, dj6Var, new vj6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // vsa
    public final void updateColors() {
        this.b.setTextColor(xtb.w0(null, xtb.G6, false));
        this.c.setTextColor(xtb.w0(null, xtb.D6, false));
        this.d.setTextColor(xtb.w0(null, xtb.q6, false));
        this.a.invalidate();
    }
}

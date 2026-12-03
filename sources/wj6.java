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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wj6 extends usa {
    public final /* synthetic */ rl6 E;
    public final cj6 a;
    public final TextView b;
    public final TextView c;
    public final kva d;
    public final n79 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final uj6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wj6(rl6 rl6Var, Context context) {
        super(context);
        int i;
        this.E = rl6Var;
        this.y = new uj6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        n79 n79Var = new n79(context);
        this.e = n79Var;
        n79Var.f(R.raw.tsv_setup_mail, ds7.E1, ds7.E1, null);
        n79Var.setAutoRepeat(false);
        frameLayout.addView(n79Var, sye.e(ds7.E1, ds7.E1, 1));
        if (!ol.N1()) {
            Point point = ol.q;
            if (point.x <= point.y || ol.P1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, sye.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(ol.o());
                textView.setText(of6.M0(2131751080, null));
                textView.setGravity(17);
                textView.setLineSpacing(ol.M(2.0f), 1.0f);
                addView(textView, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(ol.M(2.0f), 1.0f);
                textView2.setText(of6.M0(2131745793, null));
                addView(textView2, sye.t(-2, -2, 1, 12, 8, 12, 0));
                cj6 cj6Var = new cj6((byte) 1, context, this);
                this.a = cj6Var;
                cj6Var.b(6, 1);
                for (em2 em2Var : cj6Var.f) {
                    em2Var.setShowSoftInputOnFocusCompat(ol.B1());
                    em2Var.addTextChangedListener(new b7(this, (byte) 28));
                    em2Var.setOnFocusChangeListener(new rt0(this, (byte) 10));
                }
                addView(this.a, sye.t(-2, 42, 1, 0, 32, 0, 0));
                kva kvaVar = new kva(null, context, false);
                this.d = kvaVar;
                kvaVar.setGravity(17);
                kvaVar.setTextSize(1, 14.0f);
                kvaVar.setLineSpacing(ol.M(2.0f), 1.0f);
                kvaVar.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
                kvaVar.setMaxLines(2);
                kvaVar.setOnClickListener(new me5(this, (byte) 21));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(kvaVar, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, sye.l(1.0f, -1, 0));
                xs9.b(kvaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, sye.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(ol.o());
        textView3.setText(of6.M0(2131751080, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(ol.M(2.0f), 1.0f);
        addView(textView3, sye.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(ol.M(2.0f), 1.0f);
        textView22.setText(of6.M0(2131745793, null));
        addView(textView22, sye.t(-2, -2, 1, 12, 8, 12, 0));
        cj6 cj6Var2 = new cj6((byte) 1, context, this);
        this.a = cj6Var2;
        cj6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, sye.t(-2, 42, 1, 0, 32, 0, 0));
        kva kvaVar2 = new kva(null, context, false);
        this.d = kvaVar2;
        kvaVar2.setGravity(17);
        kvaVar2.setTextSize(1, 14.0f);
        kvaVar2.setLineSpacing(ol.M(2.0f), 1.0f);
        kvaVar2.setPadding(ol.M(16.0f), ol.M(16.0f), ol.M(16.0f), ol.M(16.0f));
        kvaVar2.setMaxLines(2);
        kvaVar2.setOnClickListener(new me5(this, (byte) 21));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(kvaVar2, sye.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, sye.l(1.0f, -1, 0));
        xs9.b(kvaVar2);
    }

    @Override // usa
    public final boolean a() {
        return true;
    }

    @Override // usa
    public final boolean b() {
        return true;
    }

    @Override // usa
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // usa
    public final void e() {
        this.n = false;
    }

    @Override // usa
    public String getHeaderName() {
        return of6.M0(2131748469, "LoginPassword");
    }

    @Override // usa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        cj6 cj6Var = this.a;
        cj6Var.e = true;
        for (em2 em2Var : cj6Var.f) {
            em2Var.C(0.0f);
        }
        String code = cj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        rl6 rl6Var = this.E;
        rl6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) rl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new py3(this, code, (byte) 20), 10);
    }

    @Override // usa
    public final void j() {
        ol.e3(new uj6(this, (byte) 0), rl6.A0);
    }

    @Override // usa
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

    @Override // usa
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

    @Override // usa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        cj6 cj6Var = this.a;
        cj6Var.setText("");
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
            osb osbVar = new osb();
            osbVar.a |= 256;
            osbVar.b = indexOf;
            int i = lastIndexOf + 1;
            osbVar.c = i;
            valueOf.setSpan(new psb(osbVar, 0), indexOf, i, 0);
        }
        this.d.setText(ol.n0(of6.M0(2131745795, null), valueOf));
        this.E.M1(cj6Var);
        cj6Var.requestFocus();
    }

    public final void n(boolean z) {
        cj6 cj6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            cj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (em2 em2Var : cj6Var.f) {
                em2Var.setText("");
            }
        }
        for (em2 em2Var2 : cj6Var.f) {
            em2Var2.B(1.0f);
        }
        cj6Var.f[0].requestFocus();
        ol.B3(10.0f, cj6Var, new uj6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // usa
    public final void updateColors() {
        this.b.setTextColor(wtb.w0(null, wtb.G6, false));
        this.c.setTextColor(wtb.w0(null, wtb.D6, false));
        this.d.setTextColor(wtb.w0(null, wtb.q6, false));
        this.a.invalidate();
    }
}

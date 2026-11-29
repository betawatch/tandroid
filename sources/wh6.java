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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wh6 extends ypa {
    public final /* synthetic */ rj6 E;
    public final bh6 a;
    public final TextView b;
    public final TextView c;
    public final osa d;
    public final t49 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final uh6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wh6(rj6 rj6Var, Context context) {
        super(context);
        int i;
        this.E = rj6Var;
        byte b = 1;
        this.y = new uh6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        t49 t49Var = new t49(context);
        this.e = t49Var;
        t49Var.f(R.raw.tsv_setup_mail, op7.E1, op7.E1, null);
        t49Var.setAutoRepeat(false);
        frameLayout.addView(t49Var, dve.e(op7.E1, op7.E1, 1));
        if (!hm.M1()) {
            Point point = hm.q;
            if (point.x <= point.y || hm.O1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, dve.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(hm.o());
                textView.setText(nd6.M0(2131751056, null));
                textView.setGravity(17);
                textView.setLineSpacing(hm.L(2.0f), 1.0f);
                addView(textView, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(hm.L(2.0f), 1.0f);
                textView2.setText(nd6.M0(2131745774, null));
                addView(textView2, dve.t(-2, -2, 1, 12, 8, 12, 0));
                bh6 bh6Var = new bh6((byte) 1, context, this);
                this.a = bh6Var;
                bh6Var.b(6, 1);
                for (vl2 vl2Var : bh6Var.f) {
                    vl2Var.setShowSoftInputOnFocusCompat(hm.A1());
                    vl2Var.addTextChangedListener(new j0d(this, b));
                    vl2Var.setOnFocusChangeListener(new ut0(this, (byte) 10));
                }
                addView(this.a, dve.t(-2, 42, 1, 0, 32, 0, 0));
                osa osaVar = new osa(null, context, false);
                this.d = osaVar;
                osaVar.setGravity(17);
                osaVar.setTextSize(1, 14.0f);
                osaVar.setLineSpacing(hm.L(2.0f), 1.0f);
                osaVar.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
                osaVar.setMaxLines(2);
                osaVar.setOnClickListener(new fc5(this, (byte) 22));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(osaVar, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, dve.l(1.0f, -1, 0));
                gq9.c(osaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, dve.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(hm.o());
        textView3.setText(nd6.M0(2131751056, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(hm.L(2.0f), 1.0f);
        addView(textView3, dve.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(hm.L(2.0f), 1.0f);
        textView22.setText(nd6.M0(2131745774, null));
        addView(textView22, dve.t(-2, -2, 1, 12, 8, 12, 0));
        bh6 bh6Var2 = new bh6((byte) 1, context, this);
        this.a = bh6Var2;
        bh6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, dve.t(-2, 42, 1, 0, 32, 0, 0));
        osa osaVar2 = new osa(null, context, false);
        this.d = osaVar2;
        osaVar2.setGravity(17);
        osaVar2.setTextSize(1, 14.0f);
        osaVar2.setLineSpacing(hm.L(2.0f), 1.0f);
        osaVar2.setPadding(hm.L(16.0f), hm.L(16.0f), hm.L(16.0f), hm.L(16.0f));
        osaVar2.setMaxLines(2);
        osaVar2.setOnClickListener(new fc5(this, (byte) 22));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(osaVar2, dve.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, dve.l(1.0f, -1, 0));
        gq9.c(osaVar2);
    }

    @Override // ypa
    public final boolean a() {
        return true;
    }

    @Override // ypa
    public final boolean b() {
        return true;
    }

    @Override // ypa
    public final boolean c(boolean z) {
        this.E.y1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // ypa
    public final void d() {
        this.n = false;
    }

    @Override // ypa
    public String getHeaderName() {
        return nd6.M0(2131748448, "LoginPassword");
    }

    @Override // ypa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        bh6 bh6Var = this.a;
        bh6Var.e = true;
        for (vl2 vl2Var : bh6Var.f) {
            vl2Var.B(0.0f);
        }
        String code = bh6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        rj6 rj6Var = this.E;
        rj6Var.B1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) rj6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new sx3(this, code, (byte) 20), 10);
    }

    @Override // ypa
    public final void j() {
        hm.d3(new uh6(this, (byte) 0), rj6.A0);
    }

    @Override // ypa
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

    @Override // ypa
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

    @Override // ypa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        bh6 bh6Var = this.a;
        bh6Var.setText("");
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
            spb spbVar = new spb();
            spbVar.a |= 256;
            spbVar.b = indexOf;
            int i = lastIndexOf + 1;
            spbVar.c = i;
            valueOf.setSpan(new tpb(spbVar, 0), indexOf, i, 0);
        }
        this.d.setText(hm.m0(nd6.M0(2131745776, null), valueOf));
        this.E.M1(bh6Var);
        bh6Var.requestFocus();
    }

    public final void n(boolean z) {
        bh6 bh6Var = this.a;
        if (this.E.getParentActivity() == null) {
            return;
        }
        try {
            bh6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (vl2 vl2Var : bh6Var.f) {
                vl2Var.setText("");
            }
        }
        for (vl2 vl2Var2 : bh6Var.f) {
            vl2Var2.A(1.0f);
        }
        bh6Var.f[0].requestFocus();
        hm.A3(10.0f, bh6Var, new uh6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // ypa
    public final void updateColors() {
        this.b.setTextColor(brb.w0(null, brb.G6, false));
        this.c.setTextColor(brb.w0(null, brb.D6, false));
        this.d.setTextColor(brb.w0(null, brb.q6, false));
        this.a.invalidate();
    }
}

// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class yj6 extends iqa {
    public final /* synthetic */ tl6 H;
    public final cj6 a;
    public final TextView b;
    public final TextView c;
    public final ysa d;
    public final d79 e;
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
        this.H = tl6Var;
        this.y = new wj6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        d79 d79Var = new d79(context);
        this.e = d79Var;
        d79Var.f(R.raw.tsv_setup_mail, ws7.E1, ws7.E1, null);
        d79Var.setAutoRepeat(false);
        frameLayout.addView(d79Var, g2i.e(ws7.E1, ws7.E1, 1));
        if (!pm.Q1()) {
            Point point = pm.q;
            if (point.x <= point.y || pm.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, g2i.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(pm.o());
                textView.setText(rf6.M0(2131751046, null));
                textView.setGravity(17);
                textView.setLineSpacing(pm.M(2.0f), 1.0f);
                addView(textView, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(pm.M(2.0f), 1.0f);
                textView2.setText(rf6.M0(2131745607, null));
                addView(textView2, g2i.t(-2, -2, 1, 12, 8, 12, 0));
                cj6 cj6Var = new cj6((byte) 1, context, this);
                this.a = cj6Var;
                cj6Var.b(6, 1);
                for (vk2 vk2Var : cj6Var.f) {
                    vk2Var.setShowSoftInputOnFocusCompat(pm.E1());
                    vk2Var.addTextChangedListener(new ez4(this, (byte) 9));
                    vk2Var.setOnFocusChangeListener(new au0(this, (byte) 10));
                }
                addView(this.a, g2i.t(-2, 42, 1, 0, 32, 0, 0));
                ysa ysaVar = new ysa(null, context, false);
                this.d = ysaVar;
                ysaVar.setGravity(17);
                ysaVar.setTextSize(1, 14.0f);
                ysaVar.setLineSpacing(pm.M(2.0f), 1.0f);
                ysaVar.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
                ysaVar.setMaxLines(2);
                ysaVar.setOnClickListener(new c15(this, (byte) 27));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(ysaVar, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, g2i.l(1.0f, -1, 0));
                c27.r(ysaVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, g2i.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(pm.o());
        textView3.setText(rf6.M0(2131751046, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(pm.M(2.0f), 1.0f);
        addView(textView3, g2i.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(pm.M(2.0f), 1.0f);
        textView22.setText(rf6.M0(2131745607, null));
        addView(textView22, g2i.t(-2, -2, 1, 12, 8, 12, 0));
        cj6 cj6Var2 = new cj6((byte) 1, context, this);
        this.a = cj6Var2;
        cj6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, g2i.t(-2, 42, 1, 0, 32, 0, 0));
        ysa ysaVar2 = new ysa(null, context, false);
        this.d = ysaVar2;
        ysaVar2.setGravity(17);
        ysaVar2.setTextSize(1, 14.0f);
        ysaVar2.setLineSpacing(pm.M(2.0f), 1.0f);
        ysaVar2.setPadding(pm.M(16.0f), pm.M(16.0f), pm.M(16.0f), pm.M(16.0f));
        ysaVar2.setMaxLines(2);
        ysaVar2.setOnClickListener(new c15(this, (byte) 27));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(ysaVar2, g2i.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, g2i.l(1.0f, -1, 0));
        c27.r(ysaVar2);
    }

    @Override // iqa
    public final boolean a() {
        return true;
    }

    @Override // iqa
    public final boolean b() {
        return true;
    }

    @Override // iqa
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // iqa
    public final void d() {
        this.n = false;
    }

    @Override // iqa
    public String getHeaderName() {
        return rf6.M0(2131748332, "LoginPassword");
    }

    @Override // iqa
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        cj6 cj6Var = this.a;
        cj6Var.e = true;
        for (vk2 vk2Var : cj6Var.f) {
            vk2Var.C(0.0f);
        }
        String code = cj6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        tl6 tl6Var = this.H;
        tl6Var.R1(0, true);
        k0e k0eVar = new k0e();
        k0eVar.code = code;
        i = ((e) tl6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(k0eVar, new sy3(this, code, (byte) 21), 10);
    }

    @Override // iqa
    public final void j() {
        pm.i3(new wj6(this, (byte) 0), tl6.G0);
    }

    @Override // iqa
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

    @Override // iqa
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

    @Override // iqa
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
            qte qteVar = new qte();
            qteVar.a |= 256;
            qteVar.b = indexOf;
            int i = lastIndexOf + 1;
            qteVar.c = i;
            valueOf.setSpan(new rte(qteVar, 0), indexOf, i, 0);
        }
        this.d.setText(pm.n0(rf6.M0(2131745609, null), valueOf));
        this.H.d2(cj6Var);
        cj6Var.requestFocus();
    }

    public final void n(boolean z) {
        cj6 cj6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            cj6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (vk2 vk2Var : cj6Var.f) {
                vk2Var.setText("");
            }
        }
        for (vk2 vk2Var2 : cj6Var.f) {
            vk2Var2.B(1.0f);
        }
        cj6Var.f[0].requestFocus();
        pm.F3(10.0f, cj6Var, new wj6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // iqa
    public final void updateColors() {
        this.b.setTextColor(ave.v0(null, ave.A6, false));
        this.c.setTextColor(ave.v0(null, ave.x6, false));
        this.d.setTextColor(ave.v0(null, ave.k6, false));
        this.a.invalidate();
    }
}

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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zs6 extends i5b {
    public final /* synthetic */ vu6 H;
    public final es6 a;
    public final TextView b;
    public final TextView c;
    public final y7b d;
    public final ti9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final xs6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zs6(vu6 vu6Var, Context context) {
        super(context);
        int i;
        this.H = vu6Var;
        this.y = new xs6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ti9 ti9Var = new ti9(context);
        this.e = ti9Var;
        ti9Var.f(R.raw.tsv_setup_mail, q28.E1, q28.E1, null);
        ti9Var.setAutoRepeat(false);
        frameLayout.addView(ti9Var, hyg.e(q28.E1, q28.E1, 1));
        if (!an.Q1()) {
            Point point = an.q;
            if (point.x <= point.y || an.S1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, hyg.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(an.o());
                textView.setText(oo6.M0(2131751046, null));
                textView.setGravity(17);
                textView.setLineSpacing(an.M(2.0f), 1.0f);
                addView(textView, hyg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(an.M(2.0f), 1.0f);
                textView2.setText(oo6.M0(2131745640, null));
                addView(textView2, hyg.t(-2, -2, 1, 12, 8, 12, 0));
                es6 es6Var = new es6((byte) 1, context, this);
                this.a = es6Var;
                es6Var.b(6, 1);
                for (vo2 vo2Var : es6Var.f) {
                    vo2Var.setShowSoftInputOnFocusCompat(an.E1());
                    vo2Var.addTextChangedListener(new gs6(this, (byte) 1));
                    vo2Var.setOnFocusChangeListener(new lv0(this, (byte) 10));
                }
                addView(this.a, hyg.t(-2, 42, 1, 0, 32, 0, 0));
                y7b y7bVar = new y7b(null, context, false);
                this.d = y7bVar;
                y7bVar.setGravity(17);
                y7bVar.setTextSize(1, 14.0f);
                y7bVar.setLineSpacing(an.M(2.0f), 1.0f);
                y7bVar.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
                y7bVar.setMaxLines(2);
                y7bVar.setOnClickListener(new s75(this, (byte) 27));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(y7bVar, hyg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, hyg.l(1.0f, -1, 0));
                sg8.o(y7bVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, hyg.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(an.o());
        textView3.setText(oo6.M0(2131751046, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(an.M(2.0f), 1.0f);
        addView(textView3, hyg.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(an.M(2.0f), 1.0f);
        textView22.setText(oo6.M0(2131745640, null));
        addView(textView22, hyg.t(-2, -2, 1, 12, 8, 12, 0));
        es6 es6Var2 = new es6((byte) 1, context, this);
        this.a = es6Var2;
        es6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, hyg.t(-2, 42, 1, 0, 32, 0, 0));
        y7b y7bVar2 = new y7b(null, context, false);
        this.d = y7bVar2;
        y7bVar2.setGravity(17);
        y7bVar2.setTextSize(1, 14.0f);
        y7bVar2.setLineSpacing(an.M(2.0f), 1.0f);
        y7bVar2.setPadding(an.M(16.0f), an.M(16.0f), an.M(16.0f), an.M(16.0f));
        y7bVar2.setMaxLines(2);
        y7bVar2.setOnClickListener(new s75(this, (byte) 27));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(y7bVar2, hyg.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, hyg.l(1.0f, -1, 0));
        sg8.o(y7bVar2);
    }

    @Override // i5b
    public final boolean a() {
        return true;
    }

    @Override // i5b
    public final boolean b() {
        return true;
    }

    @Override // i5b
    public final boolean c(boolean z) {
        this.H.O1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // i5b
    public final void d() {
        this.n = false;
    }

    @Override // i5b
    public String getHeaderName() {
        return oo6.M0(2131748365, "LoginPassword");
    }

    @Override // i5b
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        es6 es6Var = this.a;
        es6Var.e = true;
        for (vo2 vo2Var : es6Var.f) {
            vo2Var.C(0.0f);
        }
        String code = es6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        vu6 vu6Var = this.H;
        vu6Var.R1(0, true);
        bvc bvcVar = new bvc();
        bvcVar.code = code;
        i = ((e) vu6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(bvcVar, new k34(this, code, (byte) 21), 10);
    }

    @Override // i5b
    public final void j() {
        an.i3(new xs6(this, (byte) 0), vu6.G0);
    }

    @Override // i5b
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

    @Override // i5b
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

    @Override // i5b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        es6 es6Var = this.a;
        es6Var.setText("");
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
            xod xodVar = new xod();
            xodVar.a |= 256;
            xodVar.b = indexOf;
            int i = lastIndexOf + 1;
            xodVar.c = i;
            valueOf.setSpan(new yod(xodVar, 0), indexOf, i, 0);
        }
        this.d.setText(an.n0(oo6.M0(2131745642, null), valueOf));
        this.H.d2(es6Var);
        es6Var.requestFocus();
    }

    public final void n(boolean z) {
        es6 es6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            es6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (vo2 vo2Var : es6Var.f) {
                vo2Var.setText("");
            }
        }
        for (vo2 vo2Var2 : es6Var.f) {
            vo2Var2.B(1.0f);
        }
        es6Var.f[0].requestFocus();
        an.F3(10.0f, es6Var, new xs6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // i5b
    public final void updateColors() {
        this.b.setTextColor(fqd.v0(null, fqd.A6, false));
        this.c.setTextColor(fqd.v0(null, fqd.x6, false));
        this.d.setTextColor(fqd.v0(null, fqd.k6, false));
        this.a.invalidate();
    }
}

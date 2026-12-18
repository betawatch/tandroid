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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class yr6 extends r4b {
    public final /* synthetic */ ut6 H;
    public final dr6 a;
    public final TextView b;
    public final TextView c;
    public final h7b d;
    public final ei9 e;
    public Bundle f;
    public String h;
    public boolean n;
    public String r;
    public String s;
    public String w;
    public boolean x;
    public final vr6 y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:10:0x00df A[LOOP:0: B:9:0x00dd->B:10:0x00df, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public yr6(ut6 ut6Var, Context context) {
        super(context);
        int i;
        this.H = ut6Var;
        this.y = new vr6(this, (byte) 1);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        ei9 ei9Var = new ei9(context);
        this.e = ei9Var;
        ei9Var.f(R.raw.tsv_setup_mail, v18.E1, v18.E1, null);
        ei9Var.setAutoRepeat(false);
        frameLayout.addView(ei9Var, zdf.e(v18.E1, v18.E1, 1));
        if (!cm.P1()) {
            Point point = cm.q;
            if (point.x <= point.y || cm.R1()) {
                i = 0;
                frameLayout.setVisibility(i);
                addView(frameLayout, zdf.e(-1, -2, 1));
                TextView textView = new TextView(context);
                this.b = textView;
                textView.setTextSize(1, 18.0f);
                textView.setTypeface(cm.o());
                textView.setText(on6.M0(2131751082, null));
                textView.setGravity(17);
                textView.setLineSpacing(cm.M(2.0f), 1.0f);
                addView(textView, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
                TextView textView2 = new TextView(context);
                this.c = textView2;
                textView2.setTextSize(1, 14.0f);
                textView2.setGravity(17);
                textView2.setLineSpacing(cm.M(2.0f), 1.0f);
                textView2.setText(on6.M0(2131745682, null));
                addView(textView2, zdf.t(-2, -2, 1, 12, 8, 12, 0));
                dr6 dr6Var = new dr6((byte) 1, context, this);
                this.a = dr6Var;
                dr6Var.b(6, 1);
                for (co2 co2Var : dr6Var.f) {
                    co2Var.setShowSoftInputOnFocusCompat(cm.D1());
                    co2Var.addTextChangedListener(new xr6(this, (byte) 0));
                    co2Var.setOnFocusChangeListener(new qu0(this, (byte) 10));
                }
                addView(this.a, zdf.t(-2, 42, 1, 0, 32, 0, 0));
                h7b h7bVar = new h7b(null, context, false);
                this.d = h7bVar;
                h7bVar.setGravity(17);
                h7bVar.setTextSize(1, 14.0f);
                h7bVar.setLineSpacing(cm.M(2.0f), 1.0f);
                h7bVar.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
                h7bVar.setMaxLines(2);
                h7bVar.setOnClickListener(new ck5(this, (byte) 25));
                FrameLayout frameLayout2 = new FrameLayout(context);
                frameLayout2.addView(h7bVar, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
                addView(frameLayout2, zdf.l(1.0f, -1, 0));
                e29.w(h7bVar);
            }
        }
        i = 8;
        frameLayout.setVisibility(i);
        addView(frameLayout, zdf.e(-1, -2, 1));
        TextView textView3 = new TextView(context);
        this.b = textView3;
        textView3.setTextSize(1, 18.0f);
        textView3.setTypeface(cm.o());
        textView3.setText(on6.M0(2131751082, null));
        textView3.setGravity(17);
        textView3.setLineSpacing(cm.M(2.0f), 1.0f);
        addView(textView3, zdf.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView22 = new TextView(context);
        this.c = textView22;
        textView22.setTextSize(1, 14.0f);
        textView22.setGravity(17);
        textView22.setLineSpacing(cm.M(2.0f), 1.0f);
        textView22.setText(on6.M0(2131745682, null));
        addView(textView22, zdf.t(-2, -2, 1, 12, 8, 12, 0));
        dr6 dr6Var2 = new dr6((byte) 1, context, this);
        this.a = dr6Var2;
        dr6Var2.b(6, 1);
        while (r12 < r11) {
        }
        addView(this.a, zdf.t(-2, 42, 1, 0, 32, 0, 0));
        h7b h7bVar2 = new h7b(null, context, false);
        this.d = h7bVar2;
        h7bVar2.setGravity(17);
        h7bVar2.setTextSize(1, 14.0f);
        h7bVar2.setLineSpacing(cm.M(2.0f), 1.0f);
        h7bVar2.setPadding(cm.M(16.0f), cm.M(16.0f), cm.M(16.0f), cm.M(16.0f));
        h7bVar2.setMaxLines(2);
        h7bVar2.setOnClickListener(new ck5(this, (byte) 25));
        FrameLayout frameLayout22 = new FrameLayout(context);
        frameLayout22.addView(h7bVar2, zdf.d(-1, -2.0f, 80, 0.0f, 0.0f, 0.0f, 32.0f));
        addView(frameLayout22, zdf.l(1.0f, -1, 0));
        e29.w(h7bVar2);
    }

    @Override // r4b
    public final boolean a() {
        return true;
    }

    @Override // r4b
    public final boolean b() {
        return true;
    }

    @Override // r4b
    public final boolean c(boolean z) {
        this.H.G1(true, true);
        this.f = null;
        this.n = false;
        return true;
    }

    @Override // r4b
    public final void d() {
        this.n = false;
    }

    @Override // r4b
    public String getHeaderName() {
        return on6.M0(2131748408, "LoginPassword");
    }

    @Override // r4b
    public final void h(String str) {
        int i;
        if (this.n) {
            return;
        }
        dr6 dr6Var = this.a;
        dr6Var.e = true;
        for (co2 co2Var : dr6Var.f) {
            co2Var.C(0.0f);
        }
        String code = dr6Var.getCode();
        if (code.length() == 0) {
            n(false);
            return;
        }
        this.n = true;
        ut6 ut6Var = this.H;
        ut6Var.J1(0, true);
        TLRPC.TL_auth_checkRecoveryPassword tL_auth_checkRecoveryPassword = new TLRPC.TL_auth_checkRecoveryPassword();
        tL_auth_checkRecoveryPassword.code = code;
        i = ((e) ut6Var).currentAccount;
        ConnectionsManager.getInstance(i).sendRequest(tL_auth_checkRecoveryPassword, new i24(this, code, (byte) 20), 10);
    }

    @Override // r4b
    public final void j() {
        cm.g3(new vr6(this, (byte) 0), ut6.F0);
    }

    @Override // r4b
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

    @Override // r4b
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

    @Override // r4b
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        dr6 dr6Var = this.a;
        dr6Var.setText("");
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
            a5c a5cVar = new a5c();
            a5cVar.a |= 256;
            a5cVar.b = indexOf;
            int i = lastIndexOf + 1;
            a5cVar.c = i;
            valueOf.setSpan(new b5c(a5cVar, 0), indexOf, i, 0);
        }
        this.d.setText(cm.n0(on6.M0(2131745684, null), valueOf));
        this.H.V1(dr6Var);
        dr6Var.requestFocus();
    }

    public final void n(boolean z) {
        dr6 dr6Var = this.a;
        if (this.H.getParentActivity() == null) {
            return;
        }
        try {
            dr6Var.performHapticFeedback(3, 2);
        } catch (Exception unused) {
        }
        if (z) {
            for (co2 co2Var : dr6Var.f) {
                co2Var.setText("");
            }
        }
        for (co2 co2Var2 : dr6Var.f) {
            co2Var2.B(1.0f);
        }
        dr6Var.f[0].requestFocus();
        cm.D3(10.0f, dr6Var, new vr6(this, (byte) 2));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.y);
    }

    @Override // r4b
    public final void updateColors() {
        this.b.setTextColor(j6c.v0(null, j6c.A6, false));
        this.c.setTextColor(j6c.v0(null, j6c.x6, false));
        this.d.setTextColor(j6c.v0(null, j6c.k6, false));
        this.a.invalidate();
    }
}

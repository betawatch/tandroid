// default package

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yn6 extends axa {
    public Boolean H;
    public int I;
    public int J;
    public final /* synthetic */ kp6 K;
    public final lc9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public ru3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn6(kp6 kp6Var, Context context) {
        super(context);
        this.K = kp6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        lc9 lc9Var = new lc9(context);
        this.a = lc9Var;
        lc9Var.setAutoRepeat(true);
        lc9Var.f(R.raw.sandclock, ex7.E1, ex7.E1, null);
        frameLayout.addView(lc9Var, euh.e(ex7.E1, ex7.E1, 1));
        Point point = nm.q;
        frameLayout.setVisibility((point.x <= point.y || nm.S1()) ? 0 : 8);
        linearLayout.addView(frameLayout, euh.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(nm.o());
        textView.setText(fj6.M0(2131745645, null));
        textView.setGravity(17);
        textView.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(textView, euh.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(nm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, euh.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, euh.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        y69.p(textView3, 1, "ResetAccountStatus", 2131745641);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView3, euh.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(nm.o());
        textView4.setLineSpacing(nm.M(2.0f), 1.0f);
        addView(textView4, euh.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(fj6.M0(2131745645, null));
        textView5.setTypeface(nm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(nm.M(2.0f), 1.0f);
        textView5.setPadding(nm.M(34.0f), 0, nm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, euh.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new t35(this, (byte) 28));
    }

    @Override // axa
    public final boolean b() {
        return true;
    }

    @Override // axa
    public final boolean c(boolean z) {
        this.K.O1(true, true);
        nm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // axa
    public String getHeaderName() {
        return fj6.M0(2131745645, "ResetAccount");
    }

    @Override // axa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // axa
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // axa
    public final void m(Bundle bundle, boolean z) {
        if (bundle == null) {
            return;
        }
        this.n = bundle;
        this.r = bundle.getString("phoneFormated");
        this.s = bundle.getString("phoneHash");
        this.w = bundle.getString("code");
        this.x = bundle.getInt("startTime");
        this.y = bundle.getInt("waitTime");
        y69.q("ResetAccountInfo", null, 2131745642, new Object[]{fj6.a(kh8.g().f("+" + this.r))}, this.c);
        n();
        ru3 ru3Var = new ru3(this, (byte) 28);
        this.h = ru3Var;
        nm.i3(ru3Var, 1000L);
    }

    public final void n() {
        int i;
        int i2 = this.y;
        i = ((e) this.K).currentAccount;
        int max = Math.max(0, i2 - (ConnectionsManager.getInstance(i).getCurrentTime() - this.x));
        int i3 = max / 86400;
        int round = Math.round(max / 86400.0f);
        int i4 = max / 3600;
        int i5 = (max / 60) % 60;
        int i6 = max % 60;
        TextView textView = this.e;
        if (i3 >= 2) {
            textView.setText(fj6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.H;
        if (bool == null || bool.booleanValue() != z) {
            lc9 lc9Var = this.a;
            if (z) {
                lc9Var.getAnimatedDrawable().G(0);
            } else {
                lc9Var.setAutoRepeat(true);
                if (!lc9Var.b()) {
                    lc9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.H = Boolean.valueOf(z);
        }
    }

    @Override // axa
    public final void updateColors() {
        int i = yle.A6;
        this.b.setTextColor(yle.v0(null, i, false));
        this.c.setTextColor(yle.v0(null, i, false));
        this.f.setTextColor(yle.v0(null, i, false));
        this.e.setTextColor(yle.v0(null, i, false));
        int v0 = yle.v0(null, yle.Fi, false);
        int v02 = yle.v0(null, yle.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = nm.M(6.0f);
            textView.setBackground(yle.h0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.I || v02 != this.J) {
            yle.G1(textView.getBackground(), v0, false);
            yle.G1(textView.getBackground(), v02, true);
        }
        this.I = v0;
        this.J = v02;
    }
}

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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vk6 extends qua {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ im6 H;
    public final g99 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public lw3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk6(im6 im6Var, Context context) {
        super(context);
        this.H = im6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        g99 g99Var = new g99(context);
        this.a = g99Var;
        g99Var.setAutoRepeat(true);
        g99Var.f(R.raw.sandclock, yt7.E1, yt7.E1, null);
        frameLayout.addView(g99Var, n0f.e(yt7.E1, yt7.E1, 1));
        Point point = ul.q;
        frameLayout.setVisibility((point.x <= point.y || ul.Q1()) ? 0 : 8);
        linearLayout.addView(frameLayout, n0f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(ul.o());
        textView.setText(fg6.M0(2131745789, null));
        textView.setGravity(17);
        textView.setLineSpacing(ul.M(2.0f), 1.0f);
        linearLayout.addView(textView, n0f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(ul.M(2.0f), 1.0f);
        linearLayout.addView(textView2, n0f.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, n0f.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        to9.q(textView3, 1, "ResetAccountStatus", 2131745785);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView3, n0f.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(ul.o());
        textView4.setLineSpacing(ul.M(2.0f), 1.0f);
        addView(textView4, n0f.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(fg6.M0(2131745789, null));
        textView5.setTypeface(ul.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(ul.M(2.0f), 1.0f);
        textView5.setPadding(ul.M(34.0f), 0, ul.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, n0f.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new bf5(this, (byte) 22));
    }

    @Override // qua
    public final boolean b() {
        return true;
    }

    @Override // qua
    public final boolean c(boolean z) {
        this.H.y1(true, true);
        ul.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // qua
    public String getHeaderName() {
        return fg6.M0(2131745789, "ResetAccount");
    }

    @Override // qua
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // qua
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // qua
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
        to9.r("ResetAccountInfo", null, 2131745786, new Object[]{fg6.a(ud8.g().f("+" + this.r))}, this.c);
        n();
        lw3 lw3Var = new lw3(this, (byte) 25);
        this.h = lw3Var;
        ul.f3(lw3Var, 1000L);
    }

    public final void n() {
        int i;
        int i2 = this.y;
        i = ((e) this.H).currentAccount;
        int max = Math.max(0, i2 - (ConnectionsManager.getInstance(i).getCurrentTime() - this.x));
        int i3 = max / 86400;
        int round = Math.round(max / 86400.0f);
        int i4 = max / 3600;
        int i5 = (max / 60) % 60;
        int i6 = max % 60;
        TextView textView = this.e;
        if (i3 >= 2) {
            textView.setText(fg6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            g99 g99Var = this.a;
            if (z) {
                g99Var.getAnimatedDrawable().G(0);
            } else {
                g99Var.setAutoRepeat(true);
                if (!g99Var.b()) {
                    g99Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // qua
    public final void updateColors() {
        int i = svb.G6;
        this.b.setTextColor(svb.x0(null, i, false));
        this.c.setTextColor(svb.x0(null, i, false));
        this.f.setTextColor(svb.x0(null, i, false));
        this.e.setTextColor(svb.x0(null, i, false));
        int x0 = svb.x0(null, svb.Li, false);
        int x02 = svb.x0(null, svb.Q9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = ul.M(6.0f);
            textView.setBackground(svb.i0(M, M, M, M, x0, x02, x02));
        } else if (x0 != this.F || x02 != this.G) {
            svb.H1(textView.getBackground(), x0, false);
            svb.H1(textView.getBackground(), x02, true);
        }
        this.F = x0;
        this.G = x02;
    }
}

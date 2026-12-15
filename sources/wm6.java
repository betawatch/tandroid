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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class wm6 extends pwa {
    public Boolean E;
    public int F;
    public int G;
    public final /* synthetic */ io6 H;
    public final db9 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public bx3 h;
    public Bundle n;
    public String r;
    public String s;
    public String w;
    public int x;
    public int y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wm6(io6 io6Var, Context context) {
        super(context);
        this.H = io6Var;
        setOrientation(1);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(context);
        db9 db9Var = new db9(context);
        this.a = db9Var;
        db9Var.setAutoRepeat(true);
        db9Var.f(R.raw.sandclock, ov7.E1, ov7.E1, null);
        frameLayout.addView(db9Var, x2f.e(ov7.E1, ov7.E1, 1));
        Point point = bm.q;
        frameLayout.setVisibility((point.x <= point.y || bm.R1()) ? 0 : 8);
        linearLayout.addView(frameLayout, x2f.e(-1, -2, 1));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 18.0f);
        textView.setTypeface(bm.o());
        textView.setText(fi6.M0(2131745756, null));
        textView.setGravity(17);
        textView.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView, x2f.d(-1, -2.0f, 1, 32.0f, 16.0f, 32.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.c = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setGravity(1);
        textView2.setLineSpacing(bm.M(2.0f), 1.0f);
        linearLayout.addView(textView2, x2f.t(-2, -2, 1, 12, 8, 12, 0));
        addView(linearLayout, x2f.l(1.0f, -1, 0));
        TextView textView3 = new TextView(context);
        this.f = textView3;
        ms9.p(textView3, 1, "ResetAccountStatus", 2131745752);
        textView3.setTextSize(1, 14.0f);
        textView3.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView3, x2f.t(-2, -2, 49, 0, 24, 0, 0));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setGravity(1);
        textView4.setTextSize(1, 20.0f);
        textView4.setTypeface(bm.o());
        textView4.setLineSpacing(bm.M(2.0f), 1.0f);
        addView(textView4, x2f.t(-2, -2, 1, 0, 8, 0, 0));
        TextView textView5 = new TextView(context);
        this.d = textView5;
        textView5.setGravity(17);
        textView5.setText(fi6.M0(2131745756, null));
        textView5.setTypeface(bm.o());
        textView5.setTextSize(1, 15.0f);
        textView5.setLineSpacing(bm.M(2.0f), 1.0f);
        textView5.setPadding(bm.M(34.0f), 0, bm.M(34.0f), 0);
        textView5.setTextColor(-1);
        addView(textView5, x2f.t(-1, 50, 1, 16, 32, 16, 48));
        textView5.setOnClickListener(new og5(this, (byte) 25));
    }

    @Override // pwa
    public final boolean b() {
        return true;
    }

    @Override // pwa
    public final boolean c(boolean z) {
        this.H.z1(true, true);
        bm.r(this.h);
        this.h = null;
        this.n = null;
        return true;
    }

    @Override // pwa
    public String getHeaderName() {
        return fi6.M0(2131745756, "ResetAccount");
    }

    @Override // pwa
    public final void k(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("resetview_params");
        this.n = bundle2;
        if (bundle2 != null) {
            m(bundle2, true);
        }
    }

    @Override // pwa
    public final void l(Bundle bundle) {
        Bundle bundle2 = this.n;
        if (bundle2 != null) {
            bundle.putBundle("resetview_params", bundle2);
        }
    }

    @Override // pwa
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
        ms9.q("ResetAccountInfo", null, 2131745753, new Object[]{fi6.a(sf8.g().f("+" + this.r))}, this.c);
        n();
        bx3 bx3Var = new bx3(this, (byte) 25);
        this.h = bx3Var;
        bm.g3(bx3Var, 1000L);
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
            textView.setText(fi6.G(round, "Days", new Object[0]));
        } else {
            textView.setText(String.format(Locale.getDefault(), "%02d:%02d:%02d", Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i6)));
        }
        boolean z = max == 0;
        Boolean bool = this.E;
        if (bool == null || bool.booleanValue() != z) {
            db9 db9Var = this.a;
            if (z) {
                db9Var.getAnimatedDrawable().G(0);
            } else {
                db9Var.setAutoRepeat(true);
                if (!db9Var.b()) {
                    db9Var.d();
                }
            }
            textView.setVisibility(z ? 4 : 0);
            this.f.setVisibility(z ? 4 : 0);
            this.d.setVisibility(z ? 0 : 4);
            this.E = Boolean.valueOf(z);
        }
    }

    @Override // pwa
    public final void updateColors() {
        int i = vxb.A6;
        this.b.setTextColor(vxb.v0(null, i, false));
        this.c.setTextColor(vxb.v0(null, i, false));
        this.f.setTextColor(vxb.v0(null, i, false));
        this.e.setTextColor(vxb.v0(null, i, false));
        int v0 = vxb.v0(null, vxb.Fi, false);
        int v02 = vxb.v0(null, vxb.K9, false);
        TextView textView = this.d;
        if (textView.getBackground() == null) {
            int M = bm.M(6.0f);
            textView.setBackground(vxb.g0(M, M, M, M, v0, v02, v02));
        } else if (v0 != this.F || v02 != this.G) {
            vxb.F1(textView.getBackground(), v0, false);
            vxb.F1(textView.getBackground(), v02, true);
        }
        this.F = v0;
        this.G = v02;
    }
}

// default package

import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.Layout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class zza extends ny0 {
    public final xm8 k1;
    public boolean l1;
    public final boolean m1;
    public wi3 n1;
    public final kqa o1;

    /* JADX WARN: Multi-variable type inference failed */
    public zza(Context context, float f, int i, ave aveVar) {
        super(1, aveVar, context, false);
        this.o1 = new kqa((Object) this, (byte) 13);
        this.m1 = i;
        ay4 ay4Var = new ay4(this, getContext(), f);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        int M = pm.M(80.0f);
        int i2 = eve.xi;
        ShapeDrawable I = eve.I(M, eve.v0(null, i2, false));
        bwe M2 = fwe.M(i2);
        imageView.setBackground(I);
        fwe.j(imageView, I, M2, null, null);
        imageView.setImageResource(R.drawable.large_stealth);
        ay4Var.addView(imageView, f2i.d(80, 80.0f, 1, 0.0f, 18.0f, 0.0f, 0.0f));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        ay4Var.addView(linearLayout, f2i.d(-1, -2.0f, 0, 0.0f, 116.0f, 0.0f, 0.0f));
        TextView textView = new TextView(getContext());
        sr2.s(textView, 1, 20.0f);
        qm8.y(textView, eve.A6, aveVar, null, 2131744261);
        linearLayout.addView(textView, f2i.r(-2, -2, 1));
        nka nkaVar = new nka(getContext());
        nkaVar.setTextSize(14);
        nkaVar.setAlignment(Layout.Alignment.ALIGN_CENTER);
        nkaVar.setMaxLines(100);
        fwe.W(nkaVar, eve.s6, aveVar);
        if (yhf.h(this.a).p()) {
            nkaVar.l(md6.M0(2131744275, null), false);
        } else {
            nkaVar.l(md6.M0(2131744262, null), false);
        }
        linearLayout.addView(nkaVar, f2i.t(-2, -2, 1, 36, 10, 36, 0));
        a10 a10Var = new a10(this, getContext());
        ((ImageView) a10Var.d).setImageResource(R.drawable.msg_stealth_5min);
        ((TextView) a10Var.b).setText(md6.M0(2131748953, null));
        ((TextView) a10Var.c).setText(md6.M0(2131748952, null));
        linearLayout.addView(a10Var, f2i.t(-1, -2, 0, 0, 20, 0, 0));
        a10 a10Var2 = new a10(this, getContext());
        ((ImageView) a10Var2.d).setImageResource(R.drawable.msg_stealth_25min);
        ((TextView) a10Var2.b).setText(md6.M0(2131748960, null));
        ((TextView) a10Var2.c).setText(md6.M0(2131748959, null));
        linearLayout.addView(a10Var2, f2i.t(-1, -2, 0, 0, 10, 0, 0));
        xm8 xm8Var = new xm8(pm.M(8.0f), aveVar, context, true);
        this.k1 = xm8Var;
        xm8Var.P = false;
        xm8Var.r.getDrawable().E = false;
        xm8Var.setIcon(R.raw.unlock_icon);
        bai.a(xm8Var);
        w8d f2 = yhf.h(this.a).f();
        if (f2.premium) {
            A0(false);
        } else {
            xm8Var.setIcon(R.raw.unlock_icon);
            xm8Var.b(md6.M0(2131743202, null), new baa(this, (byte) 15), false);
        }
        linearLayout.addView(xm8Var, f2i.t(-1, 48, 80, 14, 24, 14, 16));
        this.Q = ay4Var;
        xm8Var.setOnClickListener(new m63(this, f2, i, aveVar));
    }

    public static void z0() {
        e R = LaunchActivity.R();
        d41 d41Var = R.getLastStoryViewer() != null ? new d41(R.getLastStoryViewer().s, R.getLastStoryViewer().H) : d41.Y();
        if (d41Var != null) {
            String M0 = md6.M0(2131744267, null);
            String M02 = md6.M0(2131744266, null);
            s31 s31Var = new s31(d41Var.X(), d41Var.c);
            s31Var.a.setImageResource(R.drawable.msg_stories_stealth2);
            s31Var.b.setText(M0);
            TextView textView = s31Var.c;
            textView.setText(M02);
            textView.setSingleLine(false);
            textView.setMaxLines(5);
            d41Var.b(s31Var, 5000).j();
        }
    }

    public final void A0(boolean z) {
        f0d f0dVar = rd7.w1(this.a).S1().B;
        xm8 xm8Var = this.k1;
        if (f0dVar != null) {
            if (ConnectionsManager.getInstance(this.a).getCurrentTime() < f0dVar.active_until_date) {
                this.l1 = true;
                xm8Var.c(md6.M0(2131744274, null), true, z);
                fwe.U(xm8Var.r, eve.Bi, null);
                return;
            }
            int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
            int i = f0dVar.cooldown_until_date;
            if (currentTime <= i) {
                long currentTime2 = i - ConnectionsManager.getInstance(this.a).getCurrentTime();
                int i2 = (int) (currentTime2 % 60);
                long j = currentTime2 / 60;
                Locale locale = Locale.ENGLISH;
                xm8Var.c(md6.a0("AvailableIn", null, 2131753714, String.format(locale, "%02d", Integer.valueOf((int) (j / 60))) + String.format(locale, ":%02d", Integer.valueOf((int) (j % 60))) + String.format(locale, ":%02d", Integer.valueOf(i2))), true, z);
                vm8 vm8Var = xm8Var.r;
                bwe g = fwe.g(eve.Bi, jq7.I1);
                fwe.m(vm8Var, g.a, -1, 1, g.d, null);
                kqa kqaVar = this.o1;
                pm.r(kqaVar);
                pm.i3(kqaVar, 1000L);
                return;
            }
        }
        boolean z2 = this.m1;
        if (!z2) {
            xm8Var.c(md6.M0(2131751069, null), true, z);
        } else if (z2) {
            xm8Var.c(md6.M0(2131751068, null), true, z);
        }
        fwe.U(xm8Var.r, eve.Bi, null);
    }
}

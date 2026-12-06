// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wi1 extends FrameLayout implements kvb {
    public final aa8 a;
    public final vi1 b;
    public final tta c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ dj1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wi1(dj1 dj1Var, Activity activity) {
        super(activity);
        nvb nvbVar;
        int i;
        nvb nvbVar2;
        this.h = dj1Var;
        Context context = getContext();
        nvbVar = ((e) dj1Var).resourceProvider;
        aa8 aa8Var = new aa8(context, nvbVar);
        this.a = aa8Var;
        aa8Var.setProgressToGradient(1.0f);
        aa8Var.G = true;
        addView(aa8Var, n0f.e(-1, -1, yt7.D1));
        Context context2 = getContext();
        i = ((e) dj1Var).currentAccount;
        long j = dj1Var.a;
        nvbVar2 = ((e) dj1Var).resourceProvider;
        vi1 vi1Var = new vi1(this, context2, i, j, nvbVar2);
        this.b = vi1Var;
        boolean z = dj1Var.d;
        addView(vi1Var, n0f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (dj1Var instanceof mg5) {
            tta ttaVar = new tta(getContext());
            this.c = ttaVar;
            ttaVar.setGravity(19);
            int i2 = svb.A8;
            ttaVar.setTextColor(dj1Var.getThemedColor(i2));
            ttaVar.setTypeface(ul.o());
            ttaVar.l(fg6.M0(2131752525, null), false);
            ttaVar.setAlpha(0.0f);
            a();
            addView(ttaVar, n0f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(svb.g0(svb.r1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(ul.M(4.0f), ul.M(4.0f), ul.M(4.0f), ul.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(vi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((dj1Var.d && dj1Var.s == -1) ? dj1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = dj1Var.c;
            textView.setText(ul.U2(fg6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(fg6.M0(2131753339, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, n0f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, n0f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (ul.Q1() || !z) ? 20 : 18;
        tta ttaVar = this.c;
        ttaVar.setTextSize(i);
        if (ul.Q1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        ttaVar.setTranslationY(ul.M(f));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.A8));
    }

    @Override // kvb
    public final void updateColors() {
        tta ttaVar = this.c;
        if (ttaVar != null) {
            dj1 dj1Var = this.h;
            int i = -1;
            ttaVar.setTextColor((!dj1Var.d || dj1Var.s == -1) ? dj1Var.getThemedColor(svb.A8) : -1);
            if (dj1Var.d && dj1Var.s == -1) {
                i = dj1Var.getThemedColor(svb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}

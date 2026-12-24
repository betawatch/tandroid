// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class yi1 extends FrameLayout implements h0c {
    public final td8 a;
    public final xi1 b;
    public final xxa c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ fj1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi1(fj1 fj1Var, Activity activity) {
        super(activity);
        k0c k0cVar;
        int i;
        k0c k0cVar2;
        this.h = fj1Var;
        Context context = getContext();
        k0cVar = ((e) fj1Var).resourceProvider;
        td8 td8Var = new td8(context, k0cVar);
        this.a = td8Var;
        td8Var.setProgressToGradient(1.0f);
        td8Var.G = true;
        addView(td8Var, n6f.e(-1, -1, xw7.D1));
        Context context2 = getContext();
        i = ((e) fj1Var).currentAccount;
        long j = fj1Var.a;
        k0cVar2 = ((e) fj1Var).resourceProvider;
        xi1 xi1Var = new xi1(this, context2, i, j, k0cVar2);
        this.b = xi1Var;
        boolean z = fj1Var.d;
        addView(xi1Var, n6f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (fj1Var instanceof bj5) {
            xxa xxaVar = new xxa(getContext());
            this.c = xxaVar;
            xxaVar.setGravity(19);
            int i2 = p0c.u8;
            xxaVar.setTextColor(fj1Var.getThemedColor(i2));
            xxaVar.setTypeface(bm.o());
            xxaVar.l(wi6.M0(2131752526, null), false);
            xxaVar.setAlpha(0.0f);
            a();
            addView(xxaVar, n6f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(p0c.e0(p0c.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(bm.M(4.0f), bm.M(4.0f), bm.M(4.0f), bm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(xi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((fj1Var.d && fj1Var.s == -1) ? fj1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = fj1Var.c;
            textView.setText(bm.W2(wi6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(wi6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, n6f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, n6f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (bm.S1() || !z) ? 20 : 18;
        xxa xxaVar = this.c;
        xxaVar.setTextSize(i);
        if (bm.S1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        xxaVar.setTranslationY(bm.M(f));
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.u8));
    }

    @Override // h0c
    public final void updateColors() {
        xxa xxaVar = this.c;
        if (xxaVar != null) {
            fj1 fj1Var = this.h;
            int i = -1;
            xxaVar.setTextColor((!fj1Var.d || fj1Var.s == -1) ? fj1Var.getThemedColor(p0c.u8) : -1);
            if (fj1Var.d && fj1Var.s == -1) {
                i = fj1Var.getThemedColor(p0c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}

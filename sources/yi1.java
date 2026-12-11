// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class yi1 extends FrameLayout implements bwb {
    public final wa8 a;
    public final xi1 b;
    public final kua c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ fj1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yi1(fj1 fj1Var, Activity activity) {
        super(activity);
        ewb ewbVar;
        int i;
        ewb ewbVar2;
        this.h = fj1Var;
        Context context = getContext();
        ewbVar = ((e) fj1Var).resourceProvider;
        wa8 wa8Var = new wa8(context, ewbVar);
        this.a = wa8Var;
        wa8Var.setProgressToGradient(1.0f);
        wa8Var.G = true;
        addView(wa8Var, b1f.e(-1, -1, ru7.D1));
        Context context2 = getContext();
        i = ((e) fj1Var).currentAccount;
        long j = fj1Var.a;
        ewbVar2 = ((e) fj1Var).resourceProvider;
        xi1 xi1Var = new xi1(this, context2, i, j, ewbVar2);
        this.b = xi1Var;
        boolean z = fj1Var.d;
        addView(xi1Var, b1f.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (fj1Var instanceof qh5) {
            kua kuaVar = new kua(getContext());
            this.c = kuaVar;
            kuaVar.setGravity(19);
            int i2 = jwb.A8;
            kuaVar.setTextColor(fj1Var.getThemedColor(i2));
            kuaVar.setTypeface(am.o());
            kuaVar.l(jh6.M0(2131752526, null), false);
            kuaVar.setAlpha(0.0f);
            a();
            addView(kuaVar, b1f.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(jwb.g0(jwb.r1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(am.M(4.0f), am.M(4.0f), am.M(4.0f), am.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(xi1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((fj1Var.d && fj1Var.s == -1) ? fj1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = fj1Var.c;
            textView.setText(am.V2(jh6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(jh6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, b1f.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, b1f.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (am.R1() || !z) ? 20 : 18;
        kua kuaVar = this.c;
        kuaVar.setTextSize(i);
        if (am.R1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        kuaVar.setTranslationY(am.M(f));
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.A8));
    }

    @Override // bwb
    public final void updateColors() {
        kua kuaVar = this.c;
        if (kuaVar != null) {
            fj1 fj1Var = this.h;
            int i = -1;
            kuaVar.setTextColor((!fj1Var.d || fj1Var.s == -1) ? fj1Var.getThemedColor(jwb.A8) : -1);
            if (fj1Var.d && fj1Var.s == -1) {
                i = fj1Var.getThemedColor(jwb.A8);
            }
            this.e.setTextColor(i);
        }
    }
}

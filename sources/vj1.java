// default package

import android.app.Activity;
import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vj1 extends FrameLayout implements c6c {
    public final vi8 a;
    public final uj1 b;
    public final t3b c;
    public final TextView d;
    public final TextView e;
    public final LinearLayout f;
    public final /* synthetic */ ck1 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vj1(ck1 ck1Var, Activity activity) {
        super(activity);
        f6c f6cVar;
        int i;
        f6c f6cVar2;
        this.h = ck1Var;
        Context context = getContext();
        f6cVar = ((e) ck1Var).resourceProvider;
        vi8 vi8Var = new vi8(context, f6cVar);
        this.a = vi8Var;
        vi8Var.setProgressToGradient(1.0f);
        vi8Var.J = true;
        addView(vi8Var, zdf.e(-1, -1, v18.D1));
        Context context2 = getContext();
        i = ((e) ck1Var).currentAccount;
        long j = ck1Var.a;
        f6cVar2 = ((e) ck1Var).resourceProvider;
        uj1 uj1Var = new uj1(this, context2, i, j, f6cVar2);
        this.b = uj1Var;
        boolean z = ck1Var.d;
        addView(uj1Var, zdf.d(-1, z ? 230.0f : 190.0f, 80, 0.0f, 0.0f, 0.0f, z ? 24.0f : 0.0f));
        if (ck1Var instanceof jn5) {
            t3b t3bVar = new t3b(getContext());
            this.c = t3bVar;
            t3bVar.setGravity(19);
            int i2 = j6c.u8;
            t3bVar.setTextColor(ck1Var.getThemedColor(i2));
            t3bVar.setTypeface(cm.o());
            t3bVar.l(on6.M0(2131752526, null), false);
            t3bVar.setAlpha(0.0f);
            a();
            addView(t3bVar, zdf.d(-1, -2.0f, 80, 72.0f, 0.0f, 0.0f, 16.0f));
            LinearLayout linearLayout = new LinearLayout(activity);
            this.f = linearLayout;
            linearLayout.setOrientation(0);
            linearLayout.setBackground(j6c.d0(j6c.p1(0.065f, -16777216), -16777216));
            linearLayout.setGravity(17);
            linearLayout.setPadding(cm.M(4.0f), cm.M(4.0f), cm.M(4.0f), cm.M(4.0f));
            TextView textView = new TextView(activity);
            this.d = textView;
            textView.setTextSize(1, 12.0f);
            textView.setTextColor(uj1Var.h.getTextColor());
            TextView textView2 = new TextView(activity);
            this.e = textView2;
            textView2.setTextSize(1, 12.0f);
            textView2.setTextColor((ck1Var.d && ck1Var.s == -1) ? ck1Var.getThemedColor(i2) : -1);
            TL_stories.TL_premium_boostsStatus tL_premium_boostsStatus = ck1Var.c;
            textView.setText(cm.V2(on6.G(tL_premium_boostsStatus != null ? tL_premium_boostsStatus.boosts : 0, "BoostingGroupBoostCount", new Object[0])));
            textView2.setText(on6.M0(2131753340, null));
            linearLayout.addView(textView);
            linearLayout.addView(textView2, zdf.k(3.0f, 0.0f, 0.0f, 0.0f, -2, -2));
            addView(linearLayout, zdf.e(-1, -2, 80));
        }
    }

    public final void a() {
        float f;
        boolean z = getResources().getConfiguration().orientation == 2;
        int i = (cm.R1() || !z) ? 20 : 18;
        t3b t3bVar = this.c;
        t3bVar.setTextSize(i);
        if (cm.R1()) {
            f = -2.0f;
        } else {
            f = z ? 4 : 0;
        }
        t3bVar.setTranslationY(cm.M(f));
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.u8));
    }

    @Override // c6c
    public final void updateColors() {
        t3b t3bVar = this.c;
        if (t3bVar != null) {
            ck1 ck1Var = this.h;
            int i = -1;
            t3bVar.setTextColor((!ck1Var.d || ck1Var.s == -1) ? ck1Var.getThemedColor(j6c.u8) : -1);
            if (ck1Var.d && ck1Var.s == -1) {
                i = ck1Var.getThemedColor(j6c.u8);
            }
            this.e.setTextColor(i);
        }
    }
}

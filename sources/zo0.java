// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class zo0 extends yo0 {
    @Override // yo0, qg0
    public final void d() {
        this.c.setLayoutParams(b1f.d(40, 40.0f, (jh6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = jh6.a0;
        this.d.setLayoutParams(b1f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = jh6.a0;
        this.e.setLayoutParams(b1f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        hxb.W(this.e, jwb.r5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        ng0 ng0Var = this.d;
        zc0 zc0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            zc0Var.f(26);
            ng0Var.k(jh6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(jh6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            ng0Var.k(jh6.M0(2131753315, null));
            zc0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                zc0Var.h(-31392, -2796986);
            } else if (i == 6) {
                zc0Var.h(-10703110, -12481584);
            } else {
                zc0Var.h(-6631068, -11945404);
            }
            setSubtitle(jh6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", jh6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        lf0 lf0Var = this.c;
        lf0Var.setImageDrawable(zc0Var);
        lf0Var.setRoundRadius(am.M(20.0f));
    }
}

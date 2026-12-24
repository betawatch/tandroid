// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class xo0 extends wo0 {
    @Override // wo0, qg0
    public final void d() {
        this.c.setLayoutParams(n6f.d(40, 40.0f, (wi6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = wi6.a0;
        this.d.setLayoutParams(n6f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = wi6.a0;
        this.e.setLayoutParams(n6f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        r1c.W(this.e, p0c.l5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        og0 og0Var = this.d;
        ad0 ad0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            ad0Var.f(26);
            og0Var.k(wi6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(wi6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            og0Var.k(wi6.M0(2131753315, null));
            ad0Var.f(16);
            TL_stories.TL_prepaidGiveaway tL_prepaidGiveaway = (TL_stories.TL_prepaidGiveaway) prepaidGiveaway;
            int i = tL_prepaidGiveaway.months;
            if (i == 12) {
                ad0Var.h(-31392, -2796986);
            } else if (i == 6) {
                ad0Var.h(-10703110, -12481584);
            } else {
                ad0Var.h(-6631068, -11945404);
            }
            setSubtitle(wi6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", wi6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        mf0 mf0Var = this.c;
        mf0Var.setImageDrawable(ad0Var);
        mf0Var.setRoundRadius(bm.M(20.0f));
    }
}

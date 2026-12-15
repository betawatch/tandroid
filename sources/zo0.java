// default package

import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class zo0 extends yo0 {
    @Override // yo0, qg0
    public final void d() {
        this.c.setLayoutParams(j3f.d(40, 40.0f, (ii6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        boolean z = ii6.a0;
        this.d.setLayoutParams(j3f.d(-1, -2.0f, (z ? 5 : 3) | 16, z ? 20.0f : 69.0f, 0.0f, z ? 69.0f : 20.0f, 0.0f));
        boolean z2 = ii6.a0;
        this.e.setLayoutParams(j3f.d(-1, -2.0f, (z2 ? 5 : 3) | 16, z2 ? 20.0f : 69.0f, 0.0f, z2 ? 69.0f : 20.0f, 0.0f));
    }

    public void setGiveaway(TL_stories.PrepaidGiveaway prepaidGiveaway) {
        gzb.W(this.e, eyb.l5, this.a);
        boolean z = prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway;
        og0 og0Var = this.d;
        ad0 ad0Var = this.b;
        if (z) {
            TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
            ad0Var.f(26);
            og0Var.k(ii6.H(',', "BoostingStarsPreparedGiveawaySubscriptionsPlural", (int) tL_prepaidStarsGiveaway.stars));
            setSubtitle(ii6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]));
        } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
            og0Var.k(ii6.M0(2131753315, null));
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
            setSubtitle(ii6.G(prepaidGiveaway.quantity, "BoostingPreparedGiveawaySubscriptionsPlural", ii6.G(tL_prepaidGiveaway.months, "Months", new Object[0])));
        }
        mf0 mf0Var = this.c;
        mf0Var.setImageDrawable(ad0Var);
        mf0Var.setRoundRadius(bm.M(20.0f));
    }
}

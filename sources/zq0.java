// default package

import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import j$.util.Objects;
import java.util.Locale;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ScrollSlidingTextTabStrip;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class zq0 extends oa {
    public final /* synthetic */ fr0 d;

    public zq0(fr0 fr0Var) {
        this.d = fr0Var;
    }

    @Override // on9
    public final boolean D(qo9 qo9Var) {
        return ((er0) this.d.g0.get(qo9Var.b())).b;
    }

    @Override // un9
    public final int b() {
        return this.d.g0.size();
    }

    @Override // un9
    public final int d(int i) {
        return ((er0) this.d.g0.get(i)).a;
    }

    @Override // un9
    public final void t(qo9 qo9Var, int i) {
        fr0 fr0Var;
        int i2;
        int i3 = qo9Var.f;
        if (i3 == 4 || i3 == 14 || i3 == 15) {
            return;
        }
        if (i3 == 1 || i3 == 12 || i3 == 16) {
            pn1 pn1Var = (pn1) qo9Var.a;
            pn1Var.setTitle(((er0) this.d.g0.get(i)).c);
            pn1Var.c(false);
            if (qo9Var.f == 12) {
                pn1Var.setPadding(an.M(3.0f), pn1Var.getPaddingTop(), pn1Var.getPaddingRight(), pn1Var.getPaddingBottom());
                return;
            }
            return;
        }
        if (i3 == 0) {
            akb akbVar = (akb) qo9Var.a;
            akbVar.a(Integer.toString(this.d.X.level), 0, null, oo6.M0(2131753114, null));
            fr0 fr0Var2 = this.d;
            d8c d8cVar = fr0Var2.X.premium_audience;
            if (d8cVar != null) {
                double d = d8cVar.total;
                if (d != 0.0d) {
                    akbVar.a("≈" + ((int) this.d.X.premium_audience.part), 1, String.format(Locale.US, "%.1f", Float.valueOf((((float) d8cVar.part) / ((float) d)) * 100.0f)).concat("%"), oo6.M0(xg2.V(this.d.m0) ? 2131746495 : 2131746605, null));
                    akbVar.a(String.valueOf(this.d.X.boosts), 2, null, oo6.M0(2131753117, null));
                    goc gocVar = this.d.X;
                    akbVar.a(String.valueOf(Math.max(0, gocVar.next_level_boosts - gocVar.boosts)), 3, null, oo6.M0(2131753112, null));
                    akbVar.setPadding(an.M(23.0f), akbVar.getPaddingTop(), an.M(23.0f), akbVar.getPaddingBottom());
                    return;
                }
            }
            akbVar.a("~0", 1, "0%", oo6.M0(xg2.V(fr0Var2.m0) ? 2131746495 : 2131746605, null));
            akbVar.a(String.valueOf(this.d.X.boosts), 2, null, oo6.M0(2131753117, null));
            goc gocVar2 = this.d.X;
            akbVar.a(String.valueOf(Math.max(0, gocVar2.next_level_boosts - gocVar2.boosts)), 3, null, oo6.M0(2131753112, null));
            akbVar.setPadding(an.M(23.0f), akbVar.getPaddingTop(), an.M(23.0f), akbVar.getPaddingBottom());
            return;
        }
        if (i3 == 5) {
            TL_stories.Boost boost = ((er0) this.d.g0.get(i)).d;
            TLRPC.User b2 = wp7.w1(this.d.W).b2(Long.valueOf(boost.user_id));
            x85 x85Var = (x85) qo9Var.a;
            int i4 = boost.multiplier;
            long j = boost.expires;
            x85Var.d(b2, a03.p(b2), i4 > 1 ? oo6.a0("BoostsExpireOn", null, 2131753116, oo6.r(j, false)) : oo6.a0("BoostExpireOn", null, 2131753616, oo6.r(j, false)), !((er0) this.d.g0.get(i)).f);
            x85Var.setStatus(boost);
            x85Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 6) {
            ond ondVar = (ond) qo9Var.a;
            ondVar.setText(((er0) this.d.g0.get(i)).c);
            ondVar.setTextColor(fqd.q1(0.875f, -1));
            return;
        }
        if (i3 == 9) {
            mw6 mw6Var = (mw6) qo9Var.a;
            fr0 fr0Var3 = this.d;
            if (fr0Var3.h0 == 0) {
                mw6Var.b(R.drawable.arrow_more, 5, oo6.G(fr0Var3.d0, "BoostingShowMoreBoosts", new Object[0]), false);
                return;
            } else {
                mw6Var.b(R.drawable.arrow_more, 5, oo6.G(fr0Var3.f0, "BoostingShowMoreGifts", new Object[0]), false);
                return;
            }
        }
        if (i3 == 3) {
            ((hi6) qo9Var.a).setLink(((er0) this.d.g0.get(i)).c);
            return;
        }
        if (i3 == 11) {
            TL_stories.PrepaidGiveaway prepaidGiveaway = ((er0) this.d.g0.get(i)).e;
            a95 a95Var = (a95) qo9Var.a;
            if (prepaidGiveaway instanceof TL_stories.TL_prepaidGiveaway) {
                a95Var.d(prepaidGiveaway, oo6.G(prepaidGiveaway.quantity, "BoostingTelegramPremiumCountPlural", new Object[0]), oo6.G(prepaidGiveaway.quantity, "BoostingSubscriptionsCountPlural", oo6.G(((TL_stories.TL_prepaidGiveaway) prepaidGiveaway).months, "PrepaidGiveawayMonths", new Object[0])), !r12.f);
            } else if (prepaidGiveaway instanceof TL_stories.TL_prepaidStarsGiveaway) {
                TL_stories.TL_prepaidStarsGiveaway tL_prepaidStarsGiveaway = (TL_stories.TL_prepaidStarsGiveaway) prepaidGiveaway;
                a95Var.d(prepaidGiveaway, oo6.H(',', "BoostingStarsCountPlural", (int) tL_prepaidStarsGiveaway.stars), oo6.G(tL_prepaidStarsGiveaway.quantity, "AmongWinners", new Object[0]), !r12.f);
            }
            a95Var.setImage(prepaidGiveaway);
            a95Var.setAvatarPadding(5);
            return;
        }
        if (i3 == 13) {
            if (this.d.Z.getTag() == null || ((Integer) this.d.Z.getTag()).intValue() != Objects.hash(Integer.valueOf(this.d.s0), Integer.valueOf(this.d.r0))) {
                fr0 fr0Var4 = this.d;
                fr0Var4.Z.setTag(Integer.valueOf(Objects.hash(Integer.valueOf(fr0Var4.s0), Integer.valueOf(this.d.r0))));
                this.d.Z.g();
                fr0 fr0Var5 = this.d;
                fr0Var5.Z.a(0, oo6.G(fr0Var5.s0, "BoostingBoostsCount", new Object[0]), null);
                if (wp7.w1(this.d.W).r4.e2.f && (i2 = (fr0Var = this.d).r0) > 0 && i2 != fr0Var.s0) {
                    fr0Var.Z.a(1, oo6.G(i2, "BoostingGiftsCount", new Object[0]), null);
                }
                fr0 fr0Var6 = this.d;
                fr0Var6.Z.setInitialTabId(fr0Var6.h0);
                this.d.Z.c();
            }
        }
    }

    @Override // un9
    public final qo9 x(ViewGroup viewGroup, int i) {
        ViewGroup akbVar;
        View view;
        bqd bqdVar;
        bqd bqdVar2;
        bqd bqdVar3 = null;
        byte b = 0;
        fr0 fr0Var = this.d;
        switch (i) {
            case 0:
                akbVar = new akb(fr0Var.getParentActivity(), 2);
                view = akbVar;
                return cz6.h(view, view, -1, -2);
            case 1:
            case 16:
                pn1 pn1Var = new pn1(fr0Var.getParentActivity(), null);
                pn1Var.setPadding(pn1Var.getPaddingLeft(), an.M(16.0f), pn1Var.getRight(), an.M(16.0f));
                view = pn1Var;
                return cz6.h(view, view, -1, -2);
            case 2:
                view = new iua(viewGroup.getContext(), 0, 0);
                return cz6.h(view, view, -1, -2);
            case 3:
                hi6 hi6Var = new hi6(fr0Var.getParentActivity(), fr0Var, null, false, false);
                hi6Var.d.setVisibility(8);
                hi6Var.a.setGravity(17);
                hi6Var.h.setVisibility(8);
                hi6Var.w.setVisibility(8);
                hi6Var.setPadding(an.M(11.0f), 0, an.M(11.0f), an.M(24.0f));
                view = hi6Var;
                return cz6.h(view, view, -1, -2);
            case 4:
            default:
                j9f.a();
                return null;
            case 5:
                view = new x85(fr0Var.getParentActivity());
                return cz6.h(view, view, -1, -2);
            case 6:
                Context context = viewGroup.getContext();
                bqdVar = ((e) fr0Var).resourceProvider;
                view = new ond(20, bqdVar, context);
                return cz6.h(view, view, -1, -2);
            case 7:
                view = new ns4(fr0Var.getParentActivity(), 8, (byte) 0);
                return cz6.h(view, view, -1, -2);
            case 8:
                akbVar = new b6(fr0Var.getParentActivity(), (byte) 2);
                TextView textView = new TextView(fr0Var.getParentActivity());
                jl4.u(14.0f, xg2.V(fr0Var.m0) ? 2131747803 : 2131747804, 1, textView, null);
                hrd.X(textView, fqd.s6, null);
                textView.setGravity(17);
                akbVar.addView(textView, hyg.d(-1, -2.0f, 0, 0.0f, 16.0f, 0.0f, 0.0f));
                view = akbVar;
                return cz6.h(view, view, -1, -2);
            case 9:
                yq0 yq0Var = new yq0(fr0Var.getParentActivity(), bqdVar3, b);
                yq0Var.a(fqd.p6, fqd.o6);
                view = yq0Var;
                return cz6.h(view, view, -1, -2);
            case 10:
                ymd ymdVar = new ymd(fr0Var.getParentActivity());
                ymdVar.o(R.drawable.msg_gift_premium, oo6.a0(null, null, 2131753467, new Object[0]), false);
                ymdVar.s = 64;
                int i2 = fqd.k6;
                ymdVar.g(i2, i2);
                view = ymdVar;
                return cz6.h(view, view, -1, -2);
            case 11:
                view = new a95(fr0Var.getParentActivity());
                return cz6.h(view, view, -1, -2);
            case 12:
                pn1 pn1Var2 = new pn1(fr0Var.getParentActivity(), null);
                pn1Var2.setPadding(pn1Var2.getPaddingLeft(), an.M(16.0f), pn1Var2.getRight(), an.M(8.0f));
                view = pn1Var2;
                return cz6.h(view, view, -1, -2);
            case 13:
                Activity parentActivity = fr0Var.getParentActivity();
                bqdVar2 = ((e) fr0Var).resourceProvider;
                ScrollSlidingTextTabStrip scrollSlidingTextTabStrip = new ScrollSlidingTextTabStrip(parentActivity, bqdVar2);
                fr0Var.Z = scrollSlidingTextTabStrip;
                int i3 = fqd.oi;
                int i4 = fqd.ni;
                scrollSlidingTextTabStrip.P = i3;
                scrollSlidingTextTabStrip.Q = i4;
                scrollSlidingTextTabStrip.updateColors();
                fr0Var.Z.setCompactPills(true);
                qfa qfaVar = new qfa(this, fr0Var.getParentActivity());
                fr0Var.Z.setDelegate(new xef((Object) this, (byte) 11));
                qfaVar.addView(fr0Var.Z, hyg.c(48.0f, -2));
                view = qfaVar;
                return cz6.h(view, view, -1, -2);
            case 14:
                view = fr0Var.w0(fr0Var.getParentActivity());
                return cz6.h(view, view, -1, -2);
            case 15:
                wb wbVar = new wb((byte) 1, fr0Var.getParentActivity(), this);
                wbVar.setTag(-33024);
                view = wbVar;
                return cz6.h(view, view, -1, -2);
        }
    }
}

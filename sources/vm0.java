// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class vm0 extends ka {
    public final atb d;
    public ub9 f;
    public do0 h;
    public do0 n;
    public ki5 r;
    public do0 s;
    public TLRPC.Chat w;
    public ArrayList e = new ArrayList();
    public final HashMap x = new HashMap();

    public vm0(atb atbVar) {
        this.d = atbVar;
        wf2 wf2Var = new wf2(this, (byte) 5);
        vi7 a0 = vi7.a0(dgc.t0);
        a0.a.c(new j30(a0, wf2Var, (byte) 8));
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int i = zc9Var.f;
        return i == 2 || i == 11 || i == 8 || i == 10 || i == 15 || i == 12 || i == 17 || i == 18;
    }

    public final int F(TLRPC.Chat chat) {
        Integer num;
        int i;
        TLRPC.ChatFull N0 = fg7.s1(dgc.t0).N0(chat.id);
        if (N0 != null && (i = N0.participants_count) > 0) {
            return i;
        }
        HashMap hashMap = this.x;
        return (hashMap.isEmpty() || (num = (Integer) hashMap.get(Long.valueOf(chat.id))) == null) ? chat.participants_count : num.intValue();
    }

    public final void G() {
        for (int i = 0; i < this.e.size(); i++) {
            if (((um0) this.e.get(i)).a == 7) {
                g(i);
            }
        }
    }

    @Override // cc9
    public final int b() {
        return this.e.size();
    }

    @Override // cc9
    public final int d(int i) {
        return ((um0) this.e.get(i)).a;
    }

    @Override // cc9
    public final void t(zc9 zc9Var, int i) {
        int i2 = zc9Var.f;
        View view = zc9Var.a;
        um0 um0Var = (um0) this.e.get(i);
        if (i2 == 0) {
            ki5 ki5Var = (ki5) view;
            this.r = ki5Var;
            ki5Var.setBoostViaGifsText(this.w);
            this.r.setStars(um0Var.g);
            return;
        }
        if (i2 == 2) {
            ao0 ao0Var = (ao0) view;
            byte b = um0Var.l;
            int i3 = um0Var.i;
            TLRPC.User user = (TLRPC.User) um0Var.f;
            boolean z = um0Var.b;
            ne0 ne0Var = ao0Var.c;
            atb atbVar = ao0Var.a;
            pf0 pf0Var = ao0Var.d;
            era eraVar = ao0Var.e;
            bc0 bc0Var = ao0Var.b;
            boolean z2 = ao0Var.s == b;
            ao0Var.s = b;
            if (b == 0) {
                pf0Var.k(ue6.M0(2131753526, null));
                ao0Var.setSubtitle(ue6.M0(2131753152, null));
                cub.W(eraVar, etb.r5, atbVar);
                bc0Var.f(16);
                bc0Var.h(-15292942, -15630089);
                ao0Var.setDivider(true);
                cub.Z(ao0Var, ao0Var.getContext(), R.drawable.greydivider_bottom, etb.b7);
            } else if (b == 1) {
                pf0Var.k(ue6.M0(2131753578, null));
                if (i3 == 1 && user != null) {
                    ao0Var.setSubtitle(ao0Var.e(m00.f(eraVar, rgc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    ao0Var.setSubtitle(ao0Var.e(ue6.G(i3, "Recipient", new Object[0])));
                } else {
                    ao0Var.setSubtitle(ao0Var.e(ue6.M0(2131753270, null)));
                }
                cub.W(eraVar, etb.n5, atbVar);
                bc0Var.f(6);
                bc0Var.h(-3905294, -6923014);
                ao0Var.setDivider(false);
                cub.Z(ao0Var, ao0Var.getContext(), R.drawable.greydivider_top, etb.b7);
            } else if (b == 2) {
                pf0Var.k(ue6.M0(2131753317, null));
                if (i3 == 1 && user != null) {
                    ao0Var.setSubtitle(ao0Var.e(m00.f(eraVar, rgc.r(user), false, null, 0)));
                } else if (i3 > 0) {
                    ao0Var.setSubtitle(ao0Var.e(ue6.G(i3, "Recipient", new Object[0])));
                } else {
                    ao0Var.setSubtitle(ao0Var.e(ue6.M0(2131753152, null)));
                }
                cub.W(eraVar, etb.n5, atbVar);
                bc0Var.f(25);
                bc0Var.h(-3905294, -6923014);
                ao0Var.setDivider(true);
                cub.Z(ao0Var, ao0Var.getContext(), R.drawable.greydivider_bottom, etb.b7);
            } else if (b == 3) {
                pf0Var.k(xpb.b(ue6.M0(2131753242, null)));
                ao0Var.setSubtitle(ue6.M0(2131753152, null));
                cub.W(eraVar, etb.r5, atbVar);
                bc0Var.f(26);
                bc0Var.h(-146917, -625593);
                ao0Var.setDivider(false);
                cub.Z(ao0Var, ao0Var.getContext(), R.drawable.greydivider_top, etb.b7);
            }
            ao0Var.f.a(z, z2);
            ne0Var.setImageDrawable(bc0Var);
            ne0Var.setRoundRadius(gl.M(20.0f));
            return;
        }
        if (i2 == 5) {
            dsa dsaVar = (dsa) view;
            List list = um0Var.k;
            int i4 = um0Var.i;
            dsaVar.getClass();
            String[] strArr = new String[list.size()];
            for (int i5 = 0; i5 < list.size(); i5++) {
                strArr[i5] = String.valueOf((Integer) list.get(i5));
            }
            dsaVar.a.b(i4, null, strArr);
            dsaVar.setCallBack(this.h);
            return;
        }
        if (i2 == 6) {
            ((li5) view).setText(um0Var.c);
            return;
        }
        if (i2 == 7) {
            mqb mqbVar = (mqb) view;
            mqbVar.setText(um0Var.c);
            mqbVar.setBackground(um0Var.g);
            return;
        }
        switch (i2) {
            case 9:
                k92 k92Var = (k92) view;
                TLRPC.InputPeer inputPeer = um0Var.d;
                if (inputPeer == null) {
                    TLRPC.Chat chat = um0Var.e;
                    k92Var.f(chat, um0Var.i, um0Var.g, F(chat));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChat) {
                    TLRPC.Chat M0 = fg7.s1(dgc.t0).M0(Long.valueOf(inputPeer.chat_id));
                    k92Var.f(M0, um0Var.i, um0Var.g, F(M0));
                } else if (inputPeer instanceof TLRPC.TL_inputPeerChannel) {
                    TLRPC.Chat M02 = fg7.s1(dgc.t0).M0(Long.valueOf(inputPeer.channel_id));
                    k92Var.f(M02, um0Var.i, um0Var.g, F(M02));
                }
                k92Var.setChatDeleteListener(this.n);
                break;
            case 10:
                ((ka3) view).setDate(um0Var.h);
                break;
            case 11:
                t28 t28Var = (t28) view;
                byte b2 = um0Var.l;
                boolean z3 = um0Var.b;
                boolean z4 = um0Var.g;
                List list2 = (List) um0Var.f;
                TLRPC.Chat chat2 = this.w;
                pf0 pf0Var2 = t28Var.d;
                t28Var.s = b2;
                boolean V = ae2.V(chat2);
                if (b2 == 0) {
                    pf0Var2.k(ue6.a0(null, null, V ? 2131753583 : 2131753584, new Object[0]));
                } else if (b2 == 1) {
                    pf0Var2.k(ue6.a0(null, null, V ? 2131753321 : 2131753322, new Object[0]));
                }
                t28Var.f.a(z3, false);
                t28Var.setDivider(z4);
                cub.W(t28Var.e, etb.n5, t28Var.a);
                if (list2.size() == 0) {
                    t28Var.setSubtitle(t28Var.e(ue6.M0(2131753507, null)));
                    break;
                } else if (list2.size() <= 3) {
                    if (list2.size() == 1) {
                        t28Var.setSubtitle(t28Var.e(ue6.a0("BoostingFromAllCountries1", null, 2131753506, ((TLRPC.TL_help_country) list2.get(0)).default_name)));
                        break;
                    } else if (list2.size() == 2) {
                        t28Var.setSubtitle(t28Var.e(ue6.a0("BoostingFromAllCountries2", null, 2131753505, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name)));
                        break;
                    } else {
                        t28Var.setSubtitle(t28Var.e(ue6.a0("BoostingFromAllCountries3", null, 2131753504, ((TLRPC.TL_help_country) list2.get(0)).default_name, ((TLRPC.TL_help_country) list2.get(1)).default_name, ((TLRPC.TL_help_country) list2.get(2)).default_name)));
                        break;
                    }
                } else {
                    t28Var.setSubtitle(t28Var.e(ue6.G(list2.size(), "BoostingFromCountriesCount", new Object[0])));
                    break;
                }
            case 12:
                kt3 kt3Var = (kt3) view;
                TLObject tLObject = um0Var.m;
                int i6 = um0Var.i;
                int i7 = um0Var.j;
                long j = um0Var.h;
                CharSequence charSequence = um0Var.c;
                boolean z5 = um0Var.g;
                boolean z6 = um0Var.b;
                kt3Var.w = tLObject;
                pf0 pf0Var3 = kt3Var.d;
                if (i6 >= 12) {
                    pf0Var3.k(ue6.G(1, "Years", new Object[0]));
                } else {
                    pf0Var3.k(ue6.G(i6, "Months", new Object[0]));
                }
                StringBuilder sb = new StringBuilder();
                sb.append(ni0.h().e(i7 > 0 ? j / i7 : j, charSequence.toString()));
                sb.append(" x ");
                sb.append(i7);
                kt3Var.setSubtitle(sb.toString());
                era eraVar2 = kt3Var.s;
                ni0 h = ni0.h();
                if (i7 <= 0) {
                    j = 0;
                }
                eraVar2.l(h.e(j, charSequence.toString()), false);
                kt3Var.setDivider(z5);
                kt3Var.f.a(z6, false);
                break;
            case 13:
                xjb xjbVar = (xjb) view;
                xjbVar.setText(um0Var.c);
                int i8 = um0Var.i;
                hn hnVar = xjbVar.r;
                String G = i8 > 0 ? ue6.G(i8, "BoostingBoostsCountTitle", Integer.valueOf(i8)) : "";
                hnVar.a();
                hnVar.c(G, true, true);
                break;
            case 14:
                ((bo0) view).setGiveaway((TL_stories.PrepaidGiveaway) um0Var.f);
                break;
            case 15:
                rlb rlbVar = (rlb) view;
                CharSequence charSequence2 = um0Var.c;
                boolean z7 = um0Var.b;
                boolean z8 = um0Var.g;
                rlbVar.L = um0Var.l;
                rlbVar.f(charSequence2, z7, z8);
                break;
            case 16:
                f54 f54Var = (f54) view;
                f54Var.setCount(um0Var.i);
                f54Var.setAfterTextChangedListener(this.s);
                break;
            case 17:
                b0b b0bVar = (b0b) view;
                TLObject tLObject2 = um0Var.m;
                TL_stars.TL_starsGiveawayOption tL_starsGiveawayOption = tLObject2 != null ? (TL_stars.TL_starsGiveawayOption) tLObject2 : null;
                int i9 = um0Var.i;
                long j2 = um0Var.h;
                boolean z9 = um0Var.b;
                TextView textView = b0bVar.f;
                hn hnVar2 = b0bVar.e;
                boolean z10 = b0bVar.r == tL_starsGiveawayOption;
                b0bVar.a.a(z9, z10);
                b0bVar.r = tL_starsGiveawayOption;
                if (z10) {
                    hnVar2.a();
                }
                hn hnVar3 = b0bVar.d;
                if (tL_starsGiveawayOption == null) {
                    hnVar3.c(b0bVar.h, false, true);
                    hnVar2.c(b0bVar.n, z10, true);
                    textView.setText("");
                } else {
                    hnVar3.c(ue6.H(' ', "GiveawayStars", (int) tL_starsGiveawayOption.stars), false, true);
                    hnVar2.c(ue6.H(',', "BoostingStarOptionPerUser", (int) j2), z10, true);
                    textView.setText(ni0.h().e(tL_starsGiveawayOption.amount, tL_starsGiveawayOption.currency));
                }
                int i10 = i9 + 1;
                b0bVar.s = i10;
                if (!z10) {
                    b0bVar.w.e(true, i10);
                }
                b0bVar.invalidate();
                break;
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        atb atbVar = this.d;
        switch (i) {
            case 2:
                view = new ao0(context, atbVar);
                break;
            case 3:
                view = new View(context);
                break;
            case 4:
                int i2 = etb.a7;
                View phaVar = new pha(context, etb.v0(i2, atbVar), 0);
                cub.h(i2, atbVar, phaVar);
                view = phaVar;
                break;
            case 5:
                view = new dsa(context, atbVar);
                break;
            case 6:
                View li5Var = new li5(context, etb.L6, 21, 15, 3, false, false, this.d);
                cub.h(etb.h5, atbVar, li5Var);
                view = li5Var;
                break;
            case 7:
                view = new mqb(context, atbVar);
                break;
            case 8:
                view = new na(context, atbVar);
                break;
            case 9:
                view = new k92(context, atbVar);
                break;
            case 10:
                view = new ka3(context, atbVar);
                break;
            case 11:
                t28 t28Var = new t28(context, atbVar);
                t28Var.c.setVisibility(8);
                view = t28Var;
                break;
            case 12:
                view = new kt3(context, atbVar);
                break;
            case 13:
                View xjbVar = new xjb(context, atbVar);
                cub.h(etb.h5, atbVar, xjbVar);
                view = xjbVar;
                break;
            case 14:
                view = new bo0(context, atbVar);
                break;
            case 15:
                rlb rlbVar = new rlb(context, atbVar);
                rlbVar.setHeight(50);
                view = rlbVar;
                break;
            case 16:
                view = new f54(context, atbVar);
                break;
            case 17:
                view = new b0b(context, atbVar);
                break;
            case 18:
                w3b w3bVar = new w3b(context);
                String M0 = ue6.M0(2131747553, null);
                boolean z = w3bVar.c == -1;
                w3bVar.c = -1;
                hn hnVar = w3bVar.a;
                hnVar.c(M0, z, true);
                int i3 = etb.o6;
                etb.u0(i3);
                cub.U(hnVar, i3, null);
                PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
                ImageView imageView = w3bVar.b;
                cub.s(imageView, i3, null, mode);
                if (z) {
                    imageView.animate().rotation(0.0f).setDuration(340L).setInterpolator(q53.h);
                } else {
                    imageView.setRotation(0.0f);
                }
                w3bVar.d = false;
                w3bVar.setWillNotDraw(true);
                view = w3bVar;
                break;
            default:
                view = new ki5(context, atbVar);
                break;
        }
        return rw6.h(view, view, -1, -2);
    }
}

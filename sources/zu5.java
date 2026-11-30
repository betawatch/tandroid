// default package

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class zu5 extends qa9 {
    public final /* synthetic */ ev5 c;

    public zu5(ev5 ev5Var) {
        this.c = ev5Var;
    }

    @Override // qa9
    public final boolean D(ub9 ub9Var) {
        int b = ub9Var.b();
        ev5 ev5Var = this.c;
        if (b == ev5Var.r1) {
            return ev5Var.l1.admin_id != wec.h(ev5Var.a).n;
        }
        if (b < ev5Var.w1 || b >= ev5Var.x1) {
            return b >= ev5Var.I1 && b < ev5Var.J1;
        }
        return true;
    }

    @Override // xa9
    public final int b() {
        return this.c.M1;
    }

    @Override // xa9
    public final int d(int i) {
        ev5 ev5Var = this.c;
        if (i == ev5Var.q1 || i == ev5Var.H1 || i == ev5Var.v1 || i == ev5Var.o1) {
            return 0;
        }
        if (i == ev5Var.r1) {
            return 1;
        }
        if (i >= ev5Var.I1 && i < ev5Var.J1) {
            return 1;
        }
        if (i >= ev5Var.w1 && i < ev5Var.x1) {
            return 1;
        }
        if (i == ev5Var.s1 || i == ev5Var.t1) {
            return 2;
        }
        if (i == ev5Var.B1) {
            return 3;
        }
        if (i == ev5Var.C1) {
            return 4;
        }
        if (i == ev5Var.D1) {
            return 5;
        }
        if (i == 0 || i == ev5Var.E1 || i == ev5Var.F1) {
            return 6;
        }
        if (i == ev5Var.u1) {
            return 7;
        }
        if (i == ev5Var.G1) {
            return 8;
        }
        return i == ev5Var.p1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // xa9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ub9 ub9Var, int i) {
        int i2;
        int i3;
        long j;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter;
        TLRPC.ChatParticipant chatParticipant;
        TLRPC.User user;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        ev5 ev5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = ub9Var.f;
        if (i4 == 0) {
            p75 p75Var = (p75) ub9Var.a;
            ev5 ev5Var2 = this.c;
            if (i == ev5Var2.q1) {
                p75Var.setText(xd6.M0(2131748664, null));
                p75Var.setRightText(null);
                return;
            }
            if (i == ev5Var2.o1) {
                p75Var.setText(xd6.M0(2131748639, null));
                p75Var.setRightText(null);
                return;
            }
            if (i != ev5Var2.v1) {
                if (i == ev5Var2.y1) {
                    p75Var.setText(xd6.G(ev5Var2.l1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    p75Var.setRightText(null);
                    return;
                } else {
                    if (i == ev5Var2.H1) {
                        p75Var.setText(xd6.G(ev5Var2.l1.requested, "JoinRequests", new Object[0]));
                        p75Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = ev5Var2.l1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                p75Var.setText(xd6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                p75Var.setText(xd6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747910 : 2131747908, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.l1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                p75Var.setRightText(null);
                return;
            } else {
                p75Var.setRightText(xd6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                p76 p76Var = (p76) ub9Var.a;
                p76Var.d(0, null, false);
                p76Var.setLink(this.c.l1.link);
                p76Var.setRevoke(this.c.l1.revoked);
                p76Var.setPermanent(this.c.l1.permanent);
                p76Var.setCanEdit(this.c.e2);
                p76Var.b(!this.c.e2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    av5 av5Var = (av5) ub9Var.a;
                    int i6 = this.c.l1.usage_limit;
                    if (i6 <= 0) {
                        av5Var.a.setVisibility(8);
                        return;
                    } else {
                        av5Var.a.setText(xd6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        av5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    bv5 bv5Var = (bv5) ub9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.l1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    bv5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            bv5Var.b.setText(h3b.a1(false, xd6.a0(null, null, 2131748638, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? jl9.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = bv5Var.c;
                            if (i7 == 0) {
                                a0 = xd6.M0(2131747908, null);
                            } else {
                                di0 h = di0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                ev5 ev5Var3 = bv5Var.f;
                                int i9 = ev5.h2;
                                a0 = xd6.a0(null, null, 2131748637, h.e((long) (d * ef7.s1(ev5Var3.a).l4.B3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = bv5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(h3b.a1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? jl9.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = bv5Var.c;
                        if (i7 == 0) {
                            format = xd6.M0(2131747908, null);
                        } else {
                            di0 h2 = di0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            ev5 ev5Var4 = bv5Var.f;
                            int i10 = ev5.h2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * ef7.s1(ev5Var4.a).l4.B3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            dv5 dv5Var = (dv5) ub9Var.a;
            hl.r(dv5Var.x);
            dv5Var.y = false;
            vsb.X(dv5Var.getTextView(), xrb.B6, null);
            dv5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.l1;
            if (tL_chatInviteExported4.revoked) {
                dv5Var.setText(xd6.M0(2131748647, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    dv5Var.setText(xd6.M0(2131748648, null));
                    return;
                } else {
                    dv5Var.setText(xd6.M0(2131748649, null));
                    vsb.X(dv5Var.getTextView(), xrb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                dv5Var.setFixedSize(-1);
                dv5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            ev5 ev5Var5 = this.c;
            long j2 = (ev5Var5.c2 * 1000) + currentTimeMillis;
            long j3 = ev5Var5.l1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                dv5Var.setText(xd6.a0("LinkExpiresIn", null, 2131748662, xd6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            dv5Var.y = true;
            l04 l04Var = dv5Var.x;
            hl.r(l04Var);
            if (dv5Var.y) {
                hl.e3(l04Var, 500L);
            }
            dv5Var.setText(xd6.a0("LinkExpiresInTime", null, 2131748661, str5));
            return;
        }
        cv5 cv5Var = (cv5) ub9Var.a;
        ev5 ev5Var6 = this.c;
        if (i == ev5Var6.r1) {
            j = ev5Var6.l1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = ev5Var6.w1;
            ArrayList arrayList = ev5Var6.X1;
            int i14 = ev5Var6.z1;
            if (i14 != -1 && i >= i14) {
                arrayList = ev5Var6.Y1;
                i13 = i14;
            }
            int i15 = ev5Var6.I1;
            if (i15 != -1 && i >= i15) {
                arrayList = ev5Var6.Z1;
                i13 = i15;
            }
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) arrayList.get(i - i13);
            j = tL_chatInviteImporter2.user_id;
            tL_chatInviteImporter = tL_chatInviteImporter2;
        }
        TLRPC.User user2 = (TLRPC.User) this.c.m1.get(Long.valueOf(j));
        TLRPC.ChatFull chatFull = this.c.n1;
        if (chatFull != null && chatFull.participants != null) {
            for (int i16 = 0; i16 < this.c.n1.participants.participants.size(); i16++) {
                if (this.c.n1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.n1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        ev5 ev5Var7 = this.c;
        if (i == ev5Var7.r1) {
            user2 = (TLRPC.User) ev5Var7.m1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = ef7.s1(this.c.a).X1(Long.valueOf(this.c.l1.admin_id));
            }
            if (user2 != null) {
                str = xd6.s(this.c.l1.date, false);
                user = user2;
                if (i != this.c.r1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = xd6.M0(2131752389, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = xd6.M0(2131752487, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == wec.h(this.c.a).e();
                            str3 = str6;
                            z6 = false;
                            z5 = true;
                        } else {
                            str3 = str6;
                            z4 = false;
                            z5 = false;
                            z6 = false;
                        }
                        z = z4;
                        z2 = z5;
                        z3 = z6;
                        str2 = str3;
                    } else {
                        String str7 = chatParticipant.rank;
                        if (chatParticipant instanceof TLRPC.TL_chatParticipantCreator) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = xd6.M0(2131752389, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = xd6.M0(2131752487, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == wec.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    cv5Var.a(str2, z2, z3, !jfc.D(user) && gd2.h(ef7.s1(this.c.a).M0(Long.valueOf(this.c.a2))), new uu5(this, user, str2, z2, z3, z, (byte) 0));
                    cv5Var.d(user, null, str, false);
                    ev5Var = this.c;
                    if (i == ev5Var.r1 || (tL_starsSubscriptionPricing = ev5Var.l1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = cv5Var.d0;
                    TextView textView5 = cv5Var.c0;
                    SpannableStringBuilder a1 = h3b.a1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? xd6.M0(2131744705, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(a1);
                    textView4.setText(M0);
                    cv5Var.h((int) Math.max(ni5.h(a1, textView5.getPaint()), ni5.h(M0, textView4.getPaint())), true);
                    cv5Var.c.l(xd6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                cv5Var.a(str2, z2, z3, !jfc.D(user) && gd2.h(ef7.s1(this.c.a).M0(Long.valueOf(this.c.a2))), new uu5(this, user, str2, z2, z3, z, (byte) 0));
                cv5Var.d(user, null, str, false);
                ev5Var = this.c;
                if (i == ev5Var.r1) {
                    return;
                } else {
                    return;
                }
            }
        }
        user = user2;
        str = null;
        if (i != this.c.r1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        cv5Var.a(str2, z2, z3, !jfc.D(user) && gd2.h(ef7.s1(this.c.a).M0(Long.valueOf(this.c.a2))), new uu5(this, user, str2, z2, z3, z, (byte) 0));
        cv5Var.d(user, null, str, false);
        ev5Var = this.c;
        if (i == ev5Var.r1) {
        }
    }

    @Override // xa9
    public final ub9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        ev5 ev5Var = this.c;
        switch (i) {
            case 1:
                view2 = new cv5(context);
                break;
            case 2:
                int i2 = xrb.a7;
                View kgaVar = new kga(context, xrb.w0(null, i2, false), 0);
                vsb.h(i2, null, kgaVar);
                view2 = kgaVar;
                break;
            case 3:
                vu5 vu5Var = new vu5(this, context, ev5Var.O1, ev5Var, ev5Var.b2);
                vu5Var.setDelegate(new yu5(this));
                vu5Var.setLayoutParams(new gb9(-1, -2));
                view2 = vu5Var;
                break;
            case 4:
                view2 = new dv5(ev5Var, context);
                break;
            case 5:
                ul4 ul4Var = new ul4(context, null);
                ul4Var.setIsSingleCell(true);
                ul4Var.setViewType(10);
                ul4Var.x = false;
                ul4Var.setPaddingLeft(hl.M(10.0f));
                view = ul4Var;
                view2 = view;
                break;
            case 6:
                view = new a72(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new kga(context, (jl9) null);
                break;
            case 8:
                av5 av5Var = new av5(context);
                TextView textView = new TextView(context);
                av5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                vsb.X(textView, xrb.y6, null);
                textView.setGravity(1);
                av5Var.addView(textView, rwe.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = av5Var;
                break;
            case 9:
                view2 = new bv5(ev5Var, context);
                break;
            default:
                view2 = new p75(context, ev5Var.J0);
                break;
        }
        return uv6.h(view2, view2, -1, -2);
    }
}

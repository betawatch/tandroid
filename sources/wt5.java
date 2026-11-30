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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class wt5 extends k99 {
    public final /* synthetic */ bu5 c;

    public wt5(bu5 bu5Var) {
        this.c = bu5Var;
    }

    @Override // k99
    public final boolean D(na9 na9Var) {
        int b = na9Var.b();
        bu5 bu5Var = this.c;
        if (b == bu5Var.r1) {
            return bu5Var.l1.admin_id != pdc.h(bu5Var.a).n;
        }
        if (b < bu5Var.w1 || b >= bu5Var.x1) {
            return b >= bu5Var.I1 && b < bu5Var.J1;
        }
        return true;
    }

    @Override // r99
    public final int b() {
        return this.c.M1;
    }

    @Override // r99
    public final int d(int i) {
        bu5 bu5Var = this.c;
        if (i == bu5Var.q1 || i == bu5Var.H1 || i == bu5Var.v1 || i == bu5Var.o1) {
            return 0;
        }
        if (i == bu5Var.r1) {
            return 1;
        }
        if (i >= bu5Var.I1 && i < bu5Var.J1) {
            return 1;
        }
        if (i >= bu5Var.w1 && i < bu5Var.x1) {
            return 1;
        }
        if (i == bu5Var.s1 || i == bu5Var.t1) {
            return 2;
        }
        if (i == bu5Var.B1) {
            return 3;
        }
        if (i == bu5Var.C1) {
            return 4;
        }
        if (i == bu5Var.D1) {
            return 5;
        }
        if (i == 0 || i == bu5Var.E1 || i == bu5Var.F1) {
            return 6;
        }
        if (i == bu5Var.u1) {
            return 7;
        }
        if (i == bu5Var.G1) {
            return 8;
        }
        return i == bu5Var.p1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // r99
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(na9 na9Var, int i) {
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
        bu5 bu5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = na9Var.f;
        if (i4 == 0) {
            m65 m65Var = (m65) na9Var.a;
            bu5 bu5Var2 = this.c;
            if (i == bu5Var2.q1) {
                m65Var.setText(sc6.M0(2131748664, null));
                m65Var.setRightText(null);
                return;
            }
            if (i == bu5Var2.o1) {
                m65Var.setText(sc6.M0(2131748639, null));
                m65Var.setRightText(null);
                return;
            }
            if (i != bu5Var2.v1) {
                if (i == bu5Var2.y1) {
                    m65Var.setText(sc6.G(bu5Var2.l1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    m65Var.setRightText(null);
                    return;
                } else {
                    if (i == bu5Var2.H1) {
                        m65Var.setText(sc6.G(bu5Var2.l1.requested, "JoinRequests", new Object[0]));
                        m65Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = bu5Var2.l1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                m65Var.setText(sc6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                m65Var.setText(sc6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747910 : 2131747908, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.l1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                m65Var.setRightText(null);
                return;
            } else {
                m65Var.setRightText(sc6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                l66 l66Var = (l66) na9Var.a;
                l66Var.d(0, null, false);
                l66Var.setLink(this.c.l1.link);
                l66Var.setRevoke(this.c.l1.revoked);
                l66Var.setPermanent(this.c.l1.permanent);
                l66Var.setCanEdit(this.c.e2);
                l66Var.b(!this.c.e2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    xt5 xt5Var = (xt5) na9Var.a;
                    int i6 = this.c.l1.usage_limit;
                    if (i6 <= 0) {
                        xt5Var.a.setVisibility(8);
                        return;
                    } else {
                        xt5Var.a.setText(sc6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        xt5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    yt5 yt5Var = (yt5) na9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.l1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    yt5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            yt5Var.b.setText(b2b.a1(false, sc6.a0(null, null, 2131748638, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? ck9.k(i7, " x ") : ""), 0.8f, null));
                            TextView textView = yt5Var.c;
                            if (i7 == 0) {
                                a0 = sc6.M0(2131747908, null);
                            } else {
                                di0 h = di0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                bu5 bu5Var3 = yt5Var.f;
                                int i9 = bu5.h2;
                                a0 = sc6.a0(null, null, 2131748637, h.e((long) (d * ce7.s1(bu5Var3.a).l4.A3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = yt5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(b2b.a1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? ck9.k(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = yt5Var.c;
                        if (i7 == 0) {
                            format = sc6.M0(2131747908, null);
                        } else {
                            di0 h2 = di0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            bu5 bu5Var4 = yt5Var.f;
                            int i10 = bu5.h2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * ce7.s1(bu5Var4.a).l4.A3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            au5 au5Var = (au5) na9Var.a;
            gl.r(au5Var.x);
            au5Var.y = false;
            nrb.X(au5Var.getTextView(), pqb.B6, null);
            au5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.l1;
            if (tL_chatInviteExported4.revoked) {
                au5Var.setText(sc6.M0(2131748647, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    au5Var.setText(sc6.M0(2131748648, null));
                    return;
                } else {
                    au5Var.setText(sc6.M0(2131748649, null));
                    nrb.X(au5Var.getTextView(), pqb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                au5Var.setFixedSize(-1);
                au5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            bu5 bu5Var5 = this.c;
            long j2 = (bu5Var5.c2 * 1000) + currentTimeMillis;
            long j3 = bu5Var5.l1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                au5Var.setText(sc6.a0("LinkExpiresIn", null, 2131748662, sc6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            au5Var.y = true;
            i04 i04Var = au5Var.x;
            gl.r(i04Var);
            if (au5Var.y) {
                gl.e3(i04Var, 500L);
            }
            au5Var.setText(sc6.a0("LinkExpiresInTime", null, 2131748661, str5));
            return;
        }
        zt5 zt5Var = (zt5) na9Var.a;
        bu5 bu5Var6 = this.c;
        if (i == bu5Var6.r1) {
            j = bu5Var6.l1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = bu5Var6.w1;
            ArrayList arrayList = bu5Var6.X1;
            int i14 = bu5Var6.z1;
            if (i14 != -1 && i >= i14) {
                arrayList = bu5Var6.Y1;
                i13 = i14;
            }
            int i15 = bu5Var6.I1;
            if (i15 != -1 && i >= i15) {
                arrayList = bu5Var6.Z1;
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
        bu5 bu5Var7 = this.c;
        if (i == bu5Var7.r1) {
            user2 = (TLRPC.User) bu5Var7.m1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = ce7.s1(this.c.a).X1(Long.valueOf(this.c.l1.admin_id));
            }
            if (user2 != null) {
                str = sc6.s(this.c.l1.date, false);
                user = user2;
                if (i != this.c.r1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = sc6.M0(2131752389, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = sc6.M0(2131752487, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == pdc.h(this.c.a).e();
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
                                str7 = sc6.M0(2131752389, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = sc6.M0(2131752487, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == pdc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    zt5Var.a(str2, z2, z3, !cec.D(user) && fd2.h(ce7.s1(this.c.a).M0(Long.valueOf(this.c.a2))), new rt5(this, user, str2, z2, z3, z, (byte) 0));
                    zt5Var.d(user, null, str, false);
                    bu5Var = this.c;
                    if (i == bu5Var.r1 || (tL_starsSubscriptionPricing = bu5Var.l1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = zt5Var.d0;
                    TextView textView5 = zt5Var.c0;
                    SpannableStringBuilder a1 = b2b.a1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? sc6.M0(2131744705, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(a1);
                    textView4.setText(M0);
                    zt5Var.h((int) Math.max(jh5.h(a1, textView5.getPaint()), jh5.h(M0, textView4.getPaint())), true);
                    zt5Var.c.l(sc6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                zt5Var.a(str2, z2, z3, !cec.D(user) && fd2.h(ce7.s1(this.c.a).M0(Long.valueOf(this.c.a2))), new rt5(this, user, str2, z2, z3, z, (byte) 0));
                zt5Var.d(user, null, str, false);
                bu5Var = this.c;
                if (i == bu5Var.r1) {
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
        zt5Var.a(str2, z2, z3, !cec.D(user) && fd2.h(ce7.s1(this.c.a).M0(Long.valueOf(this.c.a2))), new rt5(this, user, str2, z2, z3, z, (byte) 0));
        zt5Var.d(user, null, str, false);
        bu5Var = this.c;
        if (i == bu5Var.r1) {
        }
    }

    @Override // r99
    public final na9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        bu5 bu5Var = this.c;
        switch (i) {
            case 1:
                view2 = new zt5(context);
                break;
            case 2:
                int i2 = pqb.a7;
                View efaVar = new efa(context, pqb.w0(null, i2, false), 0);
                nrb.h(i2, null, efaVar);
                view2 = efaVar;
                break;
            case 3:
                st5 st5Var = new st5(this, context, bu5Var.O1, bu5Var, bu5Var.b2);
                st5Var.setDelegate(new vt5(this));
                st5Var.setLayoutParams(new z99(-1, -2));
                view2 = st5Var;
                break;
            case 4:
                view2 = new au5(bu5Var, context);
                break;
            case 5:
                pl4 pl4Var = new pl4(context, null);
                pl4Var.setIsSingleCell(true);
                pl4Var.setViewType(10);
                pl4Var.x = false;
                pl4Var.setPaddingLeft(gl.M(10.0f));
                view = pl4Var;
                view2 = view;
                break;
            case 6:
                view = new z62(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new efa(context, (ck9) null);
                break;
            case 8:
                xt5 xt5Var = new xt5(context);
                TextView textView = new TextView(context);
                xt5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                nrb.X(textView, pqb.y6, null);
                textView.setGravity(1);
                xt5Var.addView(textView, que.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = xt5Var;
                break;
            case 9:
                view2 = new yt5(bu5Var, context);
                break;
            default:
                view2 = new m65(context, bu5Var.J0);
                break;
        }
        return uv6.h(view2, view2, -1, -2);
    }
}

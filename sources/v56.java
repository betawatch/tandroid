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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class v56 extends to9 {
    public final /* synthetic */ a66 c;

    public v56(a66 a66Var) {
        this.c = a66Var;
    }

    @Override // to9
    public final boolean D(vp9 vp9Var) {
        int b = vp9Var.b();
        a66 a66Var = this.c;
        if (b == a66Var.q1) {
            return a66Var.k1.admin_id != hwc.h(a66Var.a).n;
        }
        if (b < a66Var.v1 || b >= a66Var.w1) {
            return b >= a66Var.H1 && b < a66Var.I1;
        }
        return true;
    }

    @Override // zo9
    public final int b() {
        return this.c.L1;
    }

    @Override // zo9
    public final int d(int i) {
        a66 a66Var = this.c;
        if (i == a66Var.p1 || i == a66Var.G1 || i == a66Var.u1 || i == a66Var.n1) {
            return 0;
        }
        if (i == a66Var.q1) {
            return 1;
        }
        if (i >= a66Var.H1 && i < a66Var.I1) {
            return 1;
        }
        if (i >= a66Var.v1 && i < a66Var.w1) {
            return 1;
        }
        if (i == a66Var.r1 || i == a66Var.s1) {
            return 2;
        }
        if (i == a66Var.A1) {
            return 3;
        }
        if (i == a66Var.B1) {
            return 4;
        }
        if (i == a66Var.C1) {
            return 5;
        }
        if (i == 0 || i == a66Var.D1 || i == a66Var.E1) {
            return 6;
        }
        if (i == a66Var.t1) {
            return 7;
        }
        if (i == a66Var.F1) {
            return 8;
        }
        return i == a66Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // zo9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(vp9 vp9Var, int i) {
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
        a66 a66Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = vp9Var.f;
        if (i4 == 0) {
            vh5 vh5Var = (vh5) vp9Var.a;
            a66 a66Var2 = this.c;
            if (i == a66Var2.p1) {
                vh5Var.setText(xo6.M0(2131748554, null));
                vh5Var.setRightText(null);
                return;
            }
            if (i == a66Var2.n1) {
                vh5Var.setText(xo6.M0(2131748529, null));
                vh5Var.setRightText(null);
                return;
            }
            if (i != a66Var2.u1) {
                if (i == a66Var2.x1) {
                    vh5Var.setText(xo6.G(a66Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    vh5Var.setRightText(null);
                    return;
                } else {
                    if (i == a66Var2.G1) {
                        vh5Var.setText(xo6.G(a66Var2.k1.requested, "JoinRequests", new Object[0]));
                        vh5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = a66Var2.k1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                vh5Var.setText(xo6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                vh5Var.setText(xo6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747753 : 2131747751, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.k1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                vh5Var.setRightText(null);
                return;
            } else {
                vh5Var.setRightText(xo6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                pi6 pi6Var = (pi6) vp9Var.a;
                pi6Var.e(0, null, false);
                pi6Var.setLink(this.c.k1.link);
                pi6Var.setRevoke(this.c.k1.revoked);
                pi6Var.setPermanent(this.c.k1.permanent);
                pi6Var.setCanEdit(this.c.d2);
                pi6Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    w56 w56Var = (w56) vp9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        w56Var.a.setVisibility(8);
                        return;
                    } else {
                        w56Var.a.setText(xo6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        w56Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    x56 x56Var = (x56) vp9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.k1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    x56Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            x56Var.b.setText(djb.j1(false, xo6.a0(null, null, 2131748528, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? dg9.m(i7, " x ") : ""), 0.8f, null));
                            TextView textView = x56Var.c;
                            if (i7 == 0) {
                                a0 = xo6.M0(2131747751, null);
                            } else {
                                yk0 h = yk0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                a66 a66Var3 = x56Var.f;
                                int i9 = a66.g2;
                                a0 = xo6.a0(null, null, 2131748527, h.e((long) (d * pq7.v1(a66Var3.a).r4.H3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = x56Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(djb.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? dg9.m(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = x56Var.c;
                        if (i7 == 0) {
                            format = xo6.M0(2131747751, null);
                        } else {
                            yk0 h2 = yk0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            a66 a66Var4 = x56Var.f;
                            int i10 = a66.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * pq7.v1(a66Var4.a).r4.H3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            z56 z56Var = (z56) vp9Var.a;
            cn.r(z56Var.x);
            z56Var.y = false;
            n9c.X(z56Var.getTextView(), l8c.v6, null);
            z56Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.k1;
            if (tL_chatInviteExported4.revoked) {
                z56Var.setText(xo6.M0(2131748537, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    z56Var.setText(xo6.M0(2131748538, null));
                    return;
                } else {
                    z56Var.setText(xo6.M0(2131748539, null));
                    n9c.X(z56Var.getTextView(), l8c.j7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                z56Var.setFixedSize(-1);
                z56Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            a66 a66Var5 = this.c;
            long j2 = (a66Var5.b2 * 1000) + currentTimeMillis;
            long j3 = a66Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                z56Var.setText(xo6.a0("LinkExpiresIn", null, 2131748552, xo6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            z56Var.y = true;
            z04 z04Var = z56Var.x;
            cn.r(z04Var);
            if (z56Var.y) {
                cn.h3(z04Var, 500L);
            }
            z56Var.setText(xo6.a0("LinkExpiresInTime", null, 2131748551, str5));
            return;
        }
        y56 y56Var = (y56) vp9Var.a;
        a66 a66Var6 = this.c;
        if (i == a66Var6.q1) {
            j = a66Var6.k1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = a66Var6.v1;
            ArrayList arrayList = a66Var6.W1;
            int i14 = a66Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = a66Var6.X1;
                i13 = i14;
            }
            int i15 = a66Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = a66Var6.Y1;
                i13 = i15;
            }
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) arrayList.get(i - i13);
            j = tL_chatInviteImporter2.user_id;
            tL_chatInviteImporter = tL_chatInviteImporter2;
        }
        TLRPC.User user2 = (TLRPC.User) this.c.l1.get(Long.valueOf(j));
        TLRPC.ChatFull chatFull = this.c.m1;
        if (chatFull != null && chatFull.participants != null) {
            for (int i16 = 0; i16 < this.c.m1.participants.participants.size(); i16++) {
                if (this.c.m1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.m1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        a66 a66Var7 = this.c;
        if (i == a66Var7.q1) {
            user2 = (TLRPC.User) a66Var7.l1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = pq7.v1(this.c.a).a2(Long.valueOf(this.c.k1.admin_id));
            }
            if (user2 != null) {
                str = xo6.s(this.c.k1.date, false);
                user = user2;
                if (i != this.c.q1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = xo6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = xo6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == hwc.h(this.c.a).e();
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
                                str7 = xo6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = xo6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == hwc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    y56Var.a(str2, z2, z3, !uwc.D(user) && hh2.h(pq7.v1(this.c.a).N0(Long.valueOf(this.c.Z1))), new q56(this, user, str2, z2, z3, z, (byte) 0));
                    y56Var.d(user, null, str, false);
                    a66Var = this.c;
                    if (i == a66Var.q1 || (tL_starsSubscriptionPricing = a66Var.k1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = y56Var.g0;
                    TextView textView5 = y56Var.f0;
                    SpannableStringBuilder j1 = djb.j1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? xo6.M0(2131744506, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    y56Var.h((int) Math.max(ws5.h(j1, textView5.getPaint()), ws5.h(M0, textView4.getPaint())), true);
                    y56Var.c.l(xo6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                y56Var.a(str2, z2, z3, !uwc.D(user) && hh2.h(pq7.v1(this.c.a).N0(Long.valueOf(this.c.Z1))), new q56(this, user, str2, z2, z3, z, (byte) 0));
                y56Var.d(user, null, str, false);
                a66Var = this.c;
                if (i == a66Var.q1) {
                    return;
                } else {
                    return;
                }
            }
        }
        user = user2;
        str = null;
        if (i != this.c.q1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        y56Var.a(str2, z2, z3, !uwc.D(user) && hh2.h(pq7.v1(this.c.a).N0(Long.valueOf(this.c.Z1))), new q56(this, user, str2, z2, z3, z, (byte) 0));
        y56Var.d(user, null, str, false);
        a66Var = this.c;
        if (i == a66Var.q1) {
        }
    }

    @Override // zo9
    public final vp9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        a66 a66Var = this.c;
        switch (i) {
            case 1:
                view2 = new y56(context);
                break;
            case 2:
                int i2 = l8c.U6;
                View qvaVar = new qva(context, l8c.v0(null, i2, false), 0);
                n9c.h(i2, null, qvaVar);
                view2 = qvaVar;
                break;
            case 3:
                r56 r56Var = new r56(this, context, a66Var.N1, a66Var, a66Var.a2);
                r56Var.setDelegate(new u56(this));
                r56Var.setLayoutParams(new hp9(-1, -2));
                view2 = r56Var;
                break;
            case 4:
                view2 = new z56(a66Var, context);
                break;
            case 5:
                pt4 pt4Var = new pt4(context, null);
                pt4Var.setIsSingleCell(true);
                pt4Var.setViewType(10);
                pt4Var.x = false;
                pt4Var.setPaddingLeft(cn.M(10.0f));
                view = pt4Var;
                view2 = view;
                break;
            case 6:
                view = new na2(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new qva(context, (dg9) null);
                break;
            case 8:
                w56 w56Var = new w56(context);
                TextView textView = new TextView(context);
                w56Var.a = textView;
                textView.setTextSize(1, 14.0f);
                n9c.X(textView, l8c.s6, null);
                textView.setGravity(1);
                w56Var.addView(textView, mgf.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = w56Var;
                break;
            case 9:
                view2 = new x56(a66Var, context);
                break;
            default:
                view2 = new vh5(context, a66Var.K0);
                break;
        }
        return yz6.g(view2, view2, -1, -2);
    }
}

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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class xv5 extends tb9 {
    public final /* synthetic */ cw5 c;

    public xv5(cw5 cw5Var) {
        this.c = cw5Var;
    }

    @Override // tb9
    public final boolean D(zc9 zc9Var) {
        int b = zc9Var.b();
        cw5 cw5Var = this.c;
        if (b == cw5Var.n1) {
            return cw5Var.h1.admin_id != dgc.h(cw5Var.a).n;
        }
        if (b < cw5Var.s1 || b >= cw5Var.t1) {
            return b >= cw5Var.E1 && b < cw5Var.F1;
        }
        return true;
    }

    @Override // cc9
    public final int b() {
        return this.c.I1;
    }

    @Override // cc9
    public final int d(int i) {
        cw5 cw5Var = this.c;
        if (i == cw5Var.m1 || i == cw5Var.D1 || i == cw5Var.r1 || i == cw5Var.k1) {
            return 0;
        }
        if (i == cw5Var.n1) {
            return 1;
        }
        if (i >= cw5Var.E1 && i < cw5Var.F1) {
            return 1;
        }
        if (i >= cw5Var.s1 && i < cw5Var.t1) {
            return 1;
        }
        if (i == cw5Var.o1 || i == cw5Var.p1) {
            return 2;
        }
        if (i == cw5Var.x1) {
            return 3;
        }
        if (i == cw5Var.y1) {
            return 4;
        }
        if (i == cw5Var.z1) {
            return 5;
        }
        if (i == 0 || i == cw5Var.A1 || i == cw5Var.B1) {
            return 6;
        }
        if (i == cw5Var.q1) {
            return 7;
        }
        if (i == cw5Var.C1) {
            return 8;
        }
        return i == cw5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // cc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(zc9 zc9Var, int i) {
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
        cw5 cw5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = zc9Var.f;
        if (i4 == 0) {
            m85 m85Var = (m85) zc9Var.a;
            cw5 cw5Var2 = this.c;
            if (i == cw5Var2.m1) {
                m85Var.setText(ue6.M0(2131748664, null));
                m85Var.setRightText(null);
                return;
            }
            if (i == cw5Var2.k1) {
                m85Var.setText(ue6.M0(2131748639, null));
                m85Var.setRightText(null);
                return;
            }
            if (i != cw5Var2.r1) {
                if (i == cw5Var2.u1) {
                    m85Var.setText(ue6.G(cw5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    m85Var.setRightText(null);
                    return;
                } else {
                    if (i == cw5Var2.D1) {
                        m85Var.setText(ue6.G(cw5Var2.h1.requested, "JoinRequests", new Object[0]));
                        m85Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = cw5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                m85Var.setText(ue6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                m85Var.setText(ue6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747908 : 2131747906, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                m85Var.setRightText(null);
                return;
            } else {
                m85Var.setRightText(ue6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                l86 l86Var = (l86) zc9Var.a;
                l86Var.d(0, null, false);
                l86Var.setLink(this.c.h1.link);
                l86Var.setRevoke(this.c.h1.revoked);
                l86Var.setPermanent(this.c.h1.permanent);
                l86Var.setCanEdit(this.c.a2);
                l86Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    yv5 yv5Var = (yv5) zc9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        yv5Var.a.setVisibility(8);
                        return;
                    } else {
                        yv5Var.a.setText(ue6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        yv5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    zv5 zv5Var = (zv5) zc9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    zv5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            zv5Var.b.setText(m4b.b1(false, ue6.a0(null, null, 2131748638, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? nm9.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = zv5Var.c;
                            if (i7 == 0) {
                                a0 = ue6.M0(2131747906, null);
                            } else {
                                ni0 h = ni0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                cw5 cw5Var3 = zv5Var.f;
                                int i9 = cw5.d2;
                                a0 = ue6.a0(null, null, 2131748637, h.e((long) (d * fg7.s1(cw5Var3.a).l4.B3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = zv5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(m4b.b1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? nm9.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = zv5Var.c;
                        if (i7 == 0) {
                            format = ue6.M0(2131747906, null);
                        } else {
                            ni0 h2 = ni0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            cw5 cw5Var4 = zv5Var.f;
                            int i10 = cw5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * fg7.s1(cw5Var4.a).l4.B3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            bw5 bw5Var = (bw5) zc9Var.a;
            gl.r(bw5Var.x);
            bw5Var.y = false;
            cub.X(bw5Var.getTextView(), etb.B6, null);
            bw5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                bw5Var.setText(ue6.M0(2131748647, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    bw5Var.setText(ue6.M0(2131748648, null));
                    return;
                } else {
                    bw5Var.setText(ue6.M0(2131748649, null));
                    cub.X(bw5Var.getTextView(), etb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                bw5Var.setFixedSize(-1);
                bw5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            cw5 cw5Var5 = this.c;
            long j2 = (cw5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = cw5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                bw5Var.setText(ue6.a0("LinkExpiresIn", null, 2131748662, ue6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            bw5Var.y = true;
            lv3 lv3Var = bw5Var.x;
            gl.r(lv3Var);
            if (bw5Var.y) {
                gl.e3(lv3Var, 500L);
            }
            bw5Var.setText(ue6.a0("LinkExpiresInTime", null, 2131748661, str5));
            return;
        }
        aw5 aw5Var = (aw5) zc9Var.a;
        cw5 cw5Var6 = this.c;
        if (i == cw5Var6.n1) {
            j = cw5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = cw5Var6.s1;
            ArrayList arrayList = cw5Var6.T1;
            int i14 = cw5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = cw5Var6.U1;
                i13 = i14;
            }
            int i15 = cw5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = cw5Var6.V1;
                i13 = i15;
            }
            TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = (TLRPC.TL_chatInviteImporter) arrayList.get(i - i13);
            j = tL_chatInviteImporter2.user_id;
            tL_chatInviteImporter = tL_chatInviteImporter2;
        }
        TLRPC.User user2 = (TLRPC.User) this.c.i1.get(Long.valueOf(j));
        TLRPC.ChatFull chatFull = this.c.j1;
        if (chatFull != null && chatFull.participants != null) {
            for (int i16 = 0; i16 < this.c.j1.participants.participants.size(); i16++) {
                if (this.c.j1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.j1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        cw5 cw5Var7 = this.c;
        if (i == cw5Var7.n1) {
            user2 = (TLRPC.User) cw5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = fg7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = ue6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ue6.M0(2131752389, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ue6.M0(2131752487, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == dgc.h(this.c.a).e();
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
                                str7 = ue6.M0(2131752389, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = ue6.M0(2131752487, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == dgc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    aw5Var.a(str2, z2, z3, !rgc.D(user) && ae2.h(fg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new rv5(this, user, str2, z2, z3, z, (byte) 0));
                    aw5Var.d(user, null, str, false);
                    cw5Var = this.c;
                    if (i == cw5Var.n1 || (tL_starsSubscriptionPricing = cw5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = aw5Var.d0;
                    TextView textView5 = aw5Var.c0;
                    SpannableStringBuilder b1 = m4b.b1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? ue6.M0(2131744703, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(b1);
                    textView4.setText(M0);
                    aw5Var.h((int) Math.max(kj5.h(b1, textView5.getPaint()), kj5.h(M0, textView4.getPaint())), true);
                    aw5Var.c.l(ue6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                aw5Var.a(str2, z2, z3, !rgc.D(user) && ae2.h(fg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new rv5(this, user, str2, z2, z3, z, (byte) 0));
                aw5Var.d(user, null, str, false);
                cw5Var = this.c;
                if (i == cw5Var.n1) {
                    return;
                } else {
                    return;
                }
            }
        }
        user = user2;
        str = null;
        if (i != this.c.n1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        aw5Var.a(str2, z2, z3, !rgc.D(user) && ae2.h(fg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new rv5(this, user, str2, z2, z3, z, (byte) 0));
        aw5Var.d(user, null, str, false);
        cw5Var = this.c;
        if (i == cw5Var.n1) {
        }
    }

    @Override // cc9
    public final zc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        cw5 cw5Var = this.c;
        switch (i) {
            case 1:
                view2 = new aw5(context);
                break;
            case 2:
                int i2 = etb.a7;
                View phaVar = new pha(context, etb.w0(null, i2, false), 0);
                cub.h(i2, null, phaVar);
                view2 = phaVar;
                break;
            case 3:
                sv5 sv5Var = new sv5(this, context, cw5Var.K1, cw5Var, cw5Var.X1);
                sv5Var.setDelegate(new wv5(this));
                sv5Var.setLayoutParams(new lc9(-1, -2));
                view2 = sv5Var;
                break;
            case 4:
                view2 = new bw5(cw5Var, context);
                break;
            case 5:
                rm4 rm4Var = new rm4(context, null);
                rm4Var.setIsSingleCell(true);
                rm4Var.setViewType(10);
                rm4Var.x = false;
                rm4Var.setPaddingLeft(gl.M(10.0f));
                view = rm4Var;
                view2 = view;
                break;
            case 6:
                view = new u72(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new pha(context, (nm9) null);
                break;
            case 8:
                yv5 yv5Var = new yv5(context);
                TextView textView = new TextView(context);
                yv5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                cub.X(textView, etb.y6, null);
                textView.setGravity(1);
                yv5Var.addView(textView, vxe.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = yv5Var;
                break;
            case 9:
                view2 = new zv5(cw5Var, context);
                break;
            default:
                view2 = new m85(context, cw5Var.H0);
                break;
        }
        return rw6.h(view2, view2, -1, -2);
    }
}

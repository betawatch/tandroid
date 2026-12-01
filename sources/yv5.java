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

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yv5 extends sb9 {
    public final /* synthetic */ dw5 c;

    public yv5(dw5 dw5Var) {
        this.c = dw5Var;
    }

    @Override // sb9
    public final boolean D(yc9 yc9Var) {
        int b = yc9Var.b();
        dw5 dw5Var = this.c;
        if (b == dw5Var.n1) {
            return dw5Var.h1.admin_id != bgc.h(dw5Var.a).n;
        }
        if (b < dw5Var.s1 || b >= dw5Var.t1) {
            return b >= dw5Var.E1 && b < dw5Var.F1;
        }
        return true;
    }

    @Override // bc9
    public final int b() {
        return this.c.I1;
    }

    @Override // bc9
    public final int d(int i) {
        dw5 dw5Var = this.c;
        if (i == dw5Var.m1 || i == dw5Var.D1 || i == dw5Var.r1 || i == dw5Var.k1) {
            return 0;
        }
        if (i == dw5Var.n1) {
            return 1;
        }
        if (i >= dw5Var.E1 && i < dw5Var.F1) {
            return 1;
        }
        if (i >= dw5Var.s1 && i < dw5Var.t1) {
            return 1;
        }
        if (i == dw5Var.o1 || i == dw5Var.p1) {
            return 2;
        }
        if (i == dw5Var.x1) {
            return 3;
        }
        if (i == dw5Var.y1) {
            return 4;
        }
        if (i == dw5Var.z1) {
            return 5;
        }
        if (i == 0 || i == dw5Var.A1 || i == dw5Var.B1) {
            return 6;
        }
        if (i == dw5Var.q1) {
            return 7;
        }
        if (i == dw5Var.C1) {
            return 8;
        }
        return i == dw5Var.l1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // bc9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(yc9 yc9Var, int i) {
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
        dw5 dw5Var;
        TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = yc9Var.f;
        if (i4 == 0) {
            n85 n85Var = (n85) yc9Var.a;
            dw5 dw5Var2 = this.c;
            if (i == dw5Var2.m1) {
                n85Var.setText(ve6.M0(2131748664, null));
                n85Var.setRightText(null);
                return;
            }
            if (i == dw5Var2.k1) {
                n85Var.setText(ve6.M0(2131748639, null));
                n85Var.setRightText(null);
                return;
            }
            if (i != dw5Var2.r1) {
                if (i == dw5Var2.u1) {
                    n85Var.setText(ve6.G(dw5Var2.h1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    n85Var.setRightText(null);
                    return;
                } else {
                    if (i == dw5Var2.D1) {
                        n85Var.setText(ve6.G(dw5Var2.h1.requested, "JoinRequests", new Object[0]));
                        n85Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported = dw5Var2.h1;
            int i5 = tL_chatInviteExported.usage;
            if (i5 > 0) {
                n85Var.setText(ve6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                n85Var.setText(ve6.M0(tL_chatInviteExported.subscription_pricing == null ? 2131747910 : 2131747908, null));
            }
            TLRPC.TL_chatInviteExported tL_chatInviteExported2 = this.c.h1;
            if (tL_chatInviteExported2.expired || tL_chatInviteExported2.revoked || (i2 = tL_chatInviteExported2.usage_limit) <= 0 || (i3 = tL_chatInviteExported2.usage) <= 0) {
                n85Var.setRightText(null);
                return;
            } else {
                n85Var.setRightText(ve6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                m86 m86Var = (m86) yc9Var.a;
                m86Var.d(0, null, false);
                m86Var.setLink(this.c.h1.link);
                m86Var.setRevoke(this.c.h1.revoked);
                m86Var.setPermanent(this.c.h1.permanent);
                m86Var.setCanEdit(this.c.a2);
                m86Var.b(!this.c.a2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    zv5 zv5Var = (zv5) yc9Var.a;
                    int i6 = this.c.h1.usage_limit;
                    if (i6 <= 0) {
                        zv5Var.a.setVisibility(8);
                        return;
                    } else {
                        zv5Var.a.setText(ve6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        zv5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    aw5 aw5Var = (aw5) yc9Var.a;
                    TLRPC.TL_chatInviteExported tL_chatInviteExported3 = this.c.h1;
                    TL_stars.TL_starsSubscriptionPricing tL_starsSubscriptionPricing2 = tL_chatInviteExported3.subscription_pricing;
                    int i7 = tL_chatInviteExported3.usage;
                    aw5Var.getClass();
                    if (tL_starsSubscriptionPricing2 != null) {
                        int i8 = tL_starsSubscriptionPricing2.period;
                        if (i8 == 2592000) {
                            aw5Var.b.setText(l4b.a1(false, ve6.a0(null, null, 2131748638, Long.valueOf(tL_starsSubscriptionPricing2.amount)).concat(i7 > 0 ? mm9.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = aw5Var.c;
                            if (i7 == 0) {
                                a0 = ve6.M0(2131747908, null);
                            } else {
                                ni0 h = ni0.h();
                                double d = tL_starsSubscriptionPricing2.amount / 1000.0d;
                                dw5 dw5Var3 = aw5Var.f;
                                int i9 = dw5.d2;
                                a0 = ve6.a0(null, null, 2131748637, h.e((long) (d * fg7.s1(dw5Var3.a).l4.B3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = aw5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(l4b.a1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(tL_starsSubscriptionPricing2.amount), str4).concat(i7 > 0 ? mm9.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = aw5Var.c;
                        if (i7 == 0) {
                            format = ve6.M0(2131747908, null);
                        } else {
                            ni0 h2 = ni0.h();
                            double d2 = tL_starsSubscriptionPricing2.amount / 1000.0d;
                            dw5 dw5Var4 = aw5Var.f;
                            int i10 = dw5.d2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * fg7.s1(dw5Var4.a).l4.B3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            cw5 cw5Var = (cw5) yc9Var.a;
            gl.r(cw5Var.x);
            cw5Var.y = false;
            aub.X(cw5Var.getTextView(), ctb.B6, null);
            cw5Var.setFixedSize(0);
            TLRPC.TL_chatInviteExported tL_chatInviteExported4 = this.c.h1;
            if (tL_chatInviteExported4.revoked) {
                cw5Var.setText(ve6.M0(2131748647, null));
                return;
            }
            if (tL_chatInviteExported4.expired) {
                int i11 = tL_chatInviteExported4.usage_limit;
                if (i11 > 0 && i11 == tL_chatInviteExported4.usage) {
                    cw5Var.setText(ve6.M0(2131748648, null));
                    return;
                } else {
                    cw5Var.setText(ve6.M0(2131748649, null));
                    aub.X(cw5Var.getTextView(), ctb.p7, null);
                    return;
                }
            }
            if (tL_chatInviteExported4.expire_date <= 0) {
                cw5Var.setFixedSize(-1);
                cw5Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            dw5 dw5Var5 = this.c;
            long j2 = (dw5Var5.Y1 * 1000) + currentTimeMillis;
            long j3 = dw5Var5.h1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                cw5Var.setText(ve6.a0("LinkExpiresIn", null, 2131748662, ve6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            cw5Var.y = true;
            mv3 mv3Var = cw5Var.x;
            gl.r(mv3Var);
            if (cw5Var.y) {
                gl.e3(mv3Var, 500L);
            }
            cw5Var.setText(ve6.a0("LinkExpiresInTime", null, 2131748661, str5));
            return;
        }
        bw5 bw5Var = (bw5) yc9Var.a;
        dw5 dw5Var6 = this.c;
        if (i == dw5Var6.n1) {
            j = dw5Var6.h1.admin_id;
            tL_chatInviteImporter = null;
        } else {
            int i13 = dw5Var6.s1;
            ArrayList arrayList = dw5Var6.T1;
            int i14 = dw5Var6.v1;
            if (i14 != -1 && i >= i14) {
                arrayList = dw5Var6.U1;
                i13 = i14;
            }
            int i15 = dw5Var6.E1;
            if (i15 != -1 && i >= i15) {
                arrayList = dw5Var6.V1;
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
        dw5 dw5Var7 = this.c;
        if (i == dw5Var7.n1) {
            user2 = (TLRPC.User) dw5Var7.i1.get(Long.valueOf(j));
            if (user2 == null) {
                user2 = fg7.s1(this.c.a).X1(Long.valueOf(this.c.h1.admin_id));
            }
            if (user2 != null) {
                str = ve6.s(this.c.h1.date, false);
                user = user2;
                if (i != this.c.n1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ve6.M0(2131752389, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ve6.M0(2131752487, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == bgc.h(this.c.a).e();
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
                                str7 = ve6.M0(2131752389, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = ve6.M0(2131752487, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == bgc.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    bw5Var.a(str2, z2, z3, !ogc.D(user) && ae2.h(fg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new sv5(this, user, str2, z2, z3, z, (byte) 0));
                    bw5Var.d(user, null, str, false);
                    dw5Var = this.c;
                    if (i == dw5Var.n1 || (tL_starsSubscriptionPricing = dw5Var.h1.subscription_pricing) == null || tL_chatInviteImporter == null) {
                        return;
                    }
                    int i17 = tL_chatInviteImporter.date;
                    TextView textView4 = bw5Var.d0;
                    TextView textView5 = bw5Var.c0;
                    SpannableStringBuilder a1 = l4b.a1(false, "⭐️" + tL_starsSubscriptionPricing.amount, 0.7f, null);
                    int i18 = tL_starsSubscriptionPricing.period;
                    String M0 = i18 == 2592000 ? ve6.M0(2131744705, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(a1);
                    textView4.setText(M0);
                    bw5Var.h((int) Math.max(lj5.h(a1, textView5.getPaint()), lj5.h(M0, textView4.getPaint())), true);
                    bw5Var.c.l(ve6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                bw5Var.a(str2, z2, z3, !ogc.D(user) && ae2.h(fg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new sv5(this, user, str2, z2, z3, z, (byte) 0));
                bw5Var.d(user, null, str, false);
                dw5Var = this.c;
                if (i == dw5Var.n1) {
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
        bw5Var.a(str2, z2, z3, !ogc.D(user) && ae2.h(fg7.s1(this.c.a).M0(Long.valueOf(this.c.W1))), new sv5(this, user, str2, z2, z3, z, (byte) 0));
        bw5Var.d(user, null, str, false);
        dw5Var = this.c;
        if (i == dw5Var.n1) {
        }
    }

    @Override // bc9
    public final yc9 x(ViewGroup viewGroup, int i) {
        View view;
        View view2;
        Context context = viewGroup.getContext();
        byte b = 10;
        dw5 dw5Var = this.c;
        switch (i) {
            case 1:
                view2 = new bw5(context);
                break;
            case 2:
                int i2 = ctb.a7;
                View ohaVar = new oha(context, ctb.w0(null, i2, false), 0);
                aub.h(i2, null, ohaVar);
                view2 = ohaVar;
                break;
            case 3:
                tv5 tv5Var = new tv5(this, context, dw5Var.K1, dw5Var, dw5Var.X1);
                tv5Var.setDelegate(new xv5(this));
                tv5Var.setLayoutParams(new kc9(-1, -2));
                view2 = tv5Var;
                break;
            case 4:
                view2 = new cw5(dw5Var, context);
                break;
            case 5:
                sm4 sm4Var = new sm4(context, null);
                sm4Var.setIsSingleCell(true);
                sm4Var.setViewType(10);
                sm4Var.x = false;
                sm4Var.setPaddingLeft(gl.M(10.0f));
                view = sm4Var;
                view2 = view;
                break;
            case 6:
                view = new u72(context, b);
                view2 = view;
                break;
            case 7:
                view2 = new oha(context, (mm9) null);
                break;
            case 8:
                zv5 zv5Var = new zv5(context);
                TextView textView = new TextView(context);
                zv5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                aub.X(textView, ctb.y6, null);
                textView.setGravity(1);
                zv5Var.addView(textView, uxe.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view2 = zv5Var;
                break;
            case 9:
                view2 = new aw5(dw5Var, context);
                break;
            default:
                view2 = new n85(context, dw5Var.H0);
                break;
        }
        return sw6.h(view2, view2, -1, -2);
    }
}

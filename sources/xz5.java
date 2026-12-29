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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xz5 extends bh9 {
    public final /* synthetic */ c06 c;

    public xz5(c06 c06Var) {
        this.c = c06Var;
    }

    @Override // bh9
    public final boolean D(ci9 ci9Var) {
        int b = ci9Var.b();
        c06 c06Var = this.c;
        if (b == c06Var.q1) {
            return c06Var.k1.admin_id != t9f.h(c06Var.a).n;
        }
        if (b < c06Var.v1 || b >= c06Var.w1) {
            return b >= c06Var.H1 && b < c06Var.I1;
        }
        return true;
    }

    @Override // gh9
    public final int b() {
        return this.c.L1;
    }

    @Override // gh9
    public final int d(int i) {
        c06 c06Var = this.c;
        if (i == c06Var.p1 || i == c06Var.G1 || i == c06Var.u1 || i == c06Var.n1) {
            return 0;
        }
        if (i == c06Var.q1) {
            return 1;
        }
        if (i >= c06Var.H1 && i < c06Var.I1) {
            return 1;
        }
        if (i >= c06Var.v1 && i < c06Var.w1) {
            return 1;
        }
        if (i == c06Var.r1 || i == c06Var.s1) {
            return 2;
        }
        if (i == c06Var.A1) {
            return 3;
        }
        if (i == c06Var.B1) {
            return 4;
        }
        if (i == c06Var.C1) {
            return 5;
        }
        if (i == 0 || i == c06Var.D1 || i == c06Var.E1) {
            return 6;
        }
        if (i == c06Var.t1) {
            return 7;
        }
        if (i == c06Var.F1) {
            return 8;
        }
        return i == c06Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // gh9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(ci9 ci9Var, int i) {
        int i2;
        int i3;
        long j;
        myb mybVar;
        TLRPC.ChatParticipant chatParticipant;
        k2d k2dVar;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        c06 c06Var;
        jtc jtcVar;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = ci9Var.f;
        if (i4 == 0) {
            kd5 kd5Var = (kd5) ci9Var.a;
            c06 c06Var2 = this.c;
            if (i == c06Var2.p1) {
                kd5Var.setText(fj6.M0(2131748554, null));
                kd5Var.setRightText(null);
                return;
            }
            if (i == c06Var2.n1) {
                kd5Var.setText(fj6.M0(2131748529, null));
                kd5Var.setRightText(null);
                return;
            }
            if (i != c06Var2.u1) {
                if (i == c06Var2.x1) {
                    kd5Var.setText(fj6.G(c06Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    kd5Var.setRightText(null);
                    return;
                } else {
                    if (i == c06Var2.G1) {
                        kd5Var.setText(fj6.G(c06Var2.k1.requested, "JoinRequests", new Object[0]));
                        kd5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            o2c o2cVar = c06Var2.k1;
            int i5 = o2cVar.usage;
            if (i5 > 0) {
                kd5Var.setText(fj6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                kd5Var.setText(fj6.M0(o2cVar.subscription_pricing == null ? 2131747723 : 2131747721, null));
            }
            o2c o2cVar2 = this.c.k1;
            if (o2cVar2.expired || o2cVar2.revoked || (i2 = o2cVar2.usage_limit) <= 0 || (i3 = o2cVar2.usage) <= 0) {
                kd5Var.setRightText(null);
                return;
            } else {
                kd5Var.setRightText(fj6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                jc6 jc6Var = (jc6) ci9Var.a;
                jc6Var.e(0, null, false);
                jc6Var.setLink(this.c.k1.link);
                jc6Var.setRevoke(this.c.k1.revoked);
                jc6Var.setPermanent(this.c.k1.permanent);
                jc6Var.setCanEdit(this.c.d2);
                jc6Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    yz5 yz5Var = (yz5) ci9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        yz5Var.a.setVisibility(8);
                        return;
                    } else {
                        yz5Var.a.setText(fj6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        yz5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    zz5 zz5Var = (zz5) ci9Var.a;
                    o2c o2cVar3 = this.c.k1;
                    jtc jtcVar2 = o2cVar3.subscription_pricing;
                    int i7 = o2cVar3.usage;
                    zz5Var.getClass();
                    if (jtcVar2 != null) {
                        int i8 = jtcVar2.period;
                        if (i8 == 2592000) {
                            zz5Var.b.setText(l9b.j1(false, fj6.a0(null, null, 2131748528, Long.valueOf(jtcVar2.amount)).concat(i7 > 0 ? mob.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = zz5Var.c;
                            if (i7 == 0) {
                                a0 = fj6.M0(2131747721, null);
                            } else {
                                ck0 h = ck0.h();
                                double d = jtcVar2.amount / 1000.0d;
                                c06 c06Var3 = zz5Var.f;
                                int i9 = c06.g2;
                                a0 = fj6.a0(null, null, 2131748527, h.e((long) (d * mk7.w1(c06Var3.a).r4.K3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = zz5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(l9b.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(jtcVar2.amount), str4).concat(i7 > 0 ? mob.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = zz5Var.c;
                        if (i7 == 0) {
                            format = fj6.M0(2131747721, null);
                        } else {
                            ck0 h2 = ck0.h();
                            double d2 = jtcVar2.amount / 1000.0d;
                            c06 c06Var4 = zz5Var.f;
                            int i10 = c06.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * mk7.w1(c06Var4.a).r4.K3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            b06 b06Var = (b06) ci9Var.a;
            nm.r(b06Var.x);
            b06Var.y = false;
            ane.X(b06Var.getTextView(), yle.v6, null);
            b06Var.setFixedSize(0);
            o2c o2cVar4 = this.c.k1;
            if (o2cVar4.revoked) {
                b06Var.setText(fj6.M0(2131748537, null));
                return;
            }
            if (o2cVar4.expired) {
                int i11 = o2cVar4.usage_limit;
                if (i11 > 0 && i11 == o2cVar4.usage) {
                    b06Var.setText(fj6.M0(2131748538, null));
                    return;
                } else {
                    b06Var.setText(fj6.M0(2131748539, null));
                    ane.X(b06Var.getTextView(), yle.j7, null);
                    return;
                }
            }
            if (o2cVar4.expire_date <= 0) {
                b06Var.setFixedSize(-1);
                b06Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            c06 c06Var5 = this.c;
            long j2 = (c06Var5.b2 * 1000) + currentTimeMillis;
            long j3 = c06Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                b06Var.setText(fj6.a0("LinkExpiresIn", null, 2131748552, fj6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            b06Var.y = true;
            ru3 ru3Var = b06Var.x;
            nm.r(ru3Var);
            if (b06Var.y) {
                nm.i3(ru3Var, 500L);
            }
            b06Var.setText(fj6.a0("LinkExpiresInTime", null, 2131748551, str5));
            return;
        }
        a06 a06Var = (a06) ci9Var.a;
        c06 c06Var6 = this.c;
        if (i == c06Var6.q1) {
            j = c06Var6.k1.admin_id;
            mybVar = null;
        } else {
            int i13 = c06Var6.v1;
            ArrayList arrayList = c06Var6.W1;
            int i14 = c06Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = c06Var6.X1;
                i13 = i14;
            }
            int i15 = c06Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = c06Var6.Y1;
                i13 = i15;
            }
            myb mybVar2 = (myb) arrayList.get(i - i13);
            j = mybVar2.user_id;
            mybVar = mybVar2;
        }
        k2d k2dVar2 = (k2d) this.c.l1.get(Long.valueOf(j));
        dxb dxbVar = this.c.m1;
        if (dxbVar != null && dxbVar.participants != null) {
            for (int i16 = 0; i16 < this.c.m1.participants.participants.size(); i16++) {
                if (this.c.m1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.m1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        c06 c06Var7 = this.c;
        if (i == c06Var7.q1) {
            k2dVar2 = (k2d) c06Var7.l1.get(Long.valueOf(j));
            if (k2dVar2 == null) {
                k2dVar2 = mk7.w1(this.c.a).b2(Long.valueOf(this.c.k1.admin_id));
            }
            if (k2dVar2 != null) {
                str = fj6.s(this.c.k1.date, false);
                k2dVar = k2dVar2;
                if (i != this.c.q1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = fj6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = fj6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == t9f.h(this.c.a).e();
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
                                str7 = fj6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = fj6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == t9f.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    a06Var.a(str2, z2, z3, !faf.D(k2dVar) && qe2.h(mk7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new tz5(this, k2dVar, str2, z2, z3, z, (byte) 0));
                    a06Var.e(k2dVar, null, str, false);
                    c06Var = this.c;
                    if (i == c06Var.q1 || (jtcVar = c06Var.k1.subscription_pricing) == null || mybVar == null) {
                        return;
                    }
                    int i17 = mybVar.date;
                    TextView textView4 = a06Var.g0;
                    TextView textView5 = a06Var.f0;
                    SpannableStringBuilder j1 = l9b.j1(false, "⭐️" + jtcVar.amount, 0.7f, null);
                    int i18 = jtcVar.period;
                    String M0 = i18 == 2592000 ? fj6.M0(2131744476, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    a06Var.h((int) Math.max(an5.h(j1, textView5.getPaint()), an5.h(M0, textView4.getPaint())), true);
                    a06Var.c.l(fj6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                a06Var.a(str2, z2, z3, !faf.D(k2dVar) && qe2.h(mk7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new tz5(this, k2dVar, str2, z2, z3, z, (byte) 0));
                a06Var.e(k2dVar, null, str, false);
                c06Var = this.c;
                if (i == c06Var.q1) {
                    return;
                } else {
                    return;
                }
            }
        }
        k2dVar = k2dVar2;
        str = null;
        if (i != this.c.q1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        a06Var.a(str2, z2, z3, !faf.D(k2dVar) && qe2.h(mk7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new tz5(this, k2dVar, str2, z2, z3, z, (byte) 0));
        a06Var.e(k2dVar, null, str, false);
        c06Var = this.c;
        if (i == c06Var.q1) {
        }
    }

    @Override // gh9
    public final ci9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        c06 c06Var = this.c;
        switch (i) {
            case 1:
                view = new a06(context);
                break;
            case 2:
                int i2 = yle.U6;
                View tmaVar = new tma(context, yle.v0(null, i2, false), 0);
                ane.h(i2, null, tmaVar);
                view = tmaVar;
                break;
            case 3:
                uz5 uz5Var = new uz5(this, context, c06Var.N1, c06Var, c06Var.a2);
                uz5Var.setDelegate(new wz5(this));
                uz5Var.setLayoutParams(new oh9(-1, -2));
                view = uz5Var;
                break;
            case 4:
                view = new b06(c06Var, context);
                break;
            case 5:
                lp4 lp4Var = new lp4(context, null);
                lp4Var.setIsSingleCell(true);
                lp4Var.setViewType(10);
                lp4Var.x = false;
                lp4Var.setPaddingLeft(nm.M(10.0f));
                view = lp4Var;
                break;
            case 6:
                view = new h82(context, (byte) 11);
                break;
            case 7:
                view = new tma(context, (y69) null);
                break;
            case 8:
                yz5 yz5Var = new yz5(context);
                TextView textView = new TextView(context);
                yz5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                ane.X(textView, yle.s6, null);
                textView.setGravity(1);
                yz5Var.addView(textView, euh.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view = yz5Var;
                break;
            case 9:
                view = new zz5(c06Var, context);
                break;
            default:
                view = new kd5(context, c06Var.K0);
                break;
        }
        return zt6.i(view, view, -1, -2);
    }
}

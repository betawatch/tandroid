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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class wz5 extends jf9 {
    public final /* synthetic */ b06 c;

    public wz5(b06 b06Var) {
        this.c = b06Var;
    }

    @Override // jf9
    public final boolean D(kg9 kg9Var) {
        int b = kg9Var.b();
        b06 b06Var = this.c;
        if (b == b06Var.q1) {
            return b06Var.k1.admin_id != b6f.h(b06Var.a).n;
        }
        if (b < b06Var.v1 || b >= b06Var.w1) {
            return b >= b06Var.H1 && b < b06Var.I1;
        }
        return true;
    }

    @Override // of9
    public final int b() {
        return this.c.L1;
    }

    @Override // of9
    public final int d(int i) {
        b06 b06Var = this.c;
        if (i == b06Var.p1 || i == b06Var.G1 || i == b06Var.u1 || i == b06Var.n1) {
            return 0;
        }
        if (i == b06Var.q1) {
            return 1;
        }
        if (i >= b06Var.H1 && i < b06Var.I1) {
            return 1;
        }
        if (i >= b06Var.v1 && i < b06Var.w1) {
            return 1;
        }
        if (i == b06Var.r1 || i == b06Var.s1) {
            return 2;
        }
        if (i == b06Var.A1) {
            return 3;
        }
        if (i == b06Var.B1) {
            return 4;
        }
        if (i == b06Var.C1) {
            return 5;
        }
        if (i == 0 || i == b06Var.D1 || i == b06Var.E1) {
            return 6;
        }
        if (i == b06Var.t1) {
            return 7;
        }
        if (i == b06Var.F1) {
            return 8;
        }
        return i == b06Var.o1 ? 9 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:133:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    @Override // of9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(kg9 kg9Var, int i) {
        int i2;
        int i3;
        long j;
        ewb ewbVar;
        TLRPC.ChatParticipant chatParticipant;
        qzc qzcVar;
        String str;
        String str2;
        boolean z;
        boolean z2;
        boolean z3;
        b06 b06Var;
        rqc rqcVar;
        String str3;
        boolean z4;
        boolean z5;
        boolean z6;
        String format;
        String a0;
        int i4 = kg9Var.f;
        if (i4 == 0) {
            id5 id5Var = (id5) kg9Var.a;
            b06 b06Var2 = this.c;
            if (i == b06Var2.p1) {
                id5Var.setText(ki6.M0(2131748557, null));
                id5Var.setRightText(null);
                return;
            }
            if (i == b06Var2.n1) {
                id5Var.setText(ki6.M0(2131748532, null));
                id5Var.setRightText(null);
                return;
            }
            if (i != b06Var2.u1) {
                if (i == b06Var2.x1) {
                    id5Var.setText(ki6.G(b06Var2.k1.subscription_expired, "PeopleSubscriptionExpired", new Object[0]));
                    id5Var.setRightText(null);
                    return;
                } else {
                    if (i == b06Var2.G1) {
                        id5Var.setText(ki6.G(b06Var2.k1.requested, "JoinRequests", new Object[0]));
                        id5Var.setRightText(null);
                        return;
                    }
                    return;
                }
            }
            xzb xzbVar = b06Var2.k1;
            int i5 = xzbVar.usage;
            if (i5 > 0) {
                id5Var.setText(ki6.G(i5, "PeopleJoined", new Object[0]));
            } else {
                id5Var.setText(ki6.M0(xzbVar.subscription_pricing == null ? 2131747756 : 2131747754, null));
            }
            xzb xzbVar2 = this.c.k1;
            if (xzbVar2.expired || xzbVar2.revoked || (i2 = xzbVar2.usage_limit) <= 0 || (i3 = xzbVar2.usage) <= 0) {
                id5Var.setRightText(null);
                return;
            } else {
                id5Var.setRightText(ki6.G(i2 - i3, "PeopleJoinedRemaining", new Object[0]));
                return;
            }
        }
        if (i4 != 1) {
            if (i4 == 3) {
                fc6 fc6Var = (fc6) kg9Var.a;
                fc6Var.e(0, null, false);
                fc6Var.setLink(this.c.k1.link);
                fc6Var.setRevoke(this.c.k1.revoked);
                fc6Var.setPermanent(this.c.k1.permanent);
                fc6Var.setCanEdit(this.c.d2);
                fc6Var.b(!this.c.d2);
                return;
            }
            if (i4 != 4) {
                if (i4 == 8) {
                    xz5 xz5Var = (xz5) kg9Var.a;
                    int i6 = this.c.k1.usage_limit;
                    if (i6 <= 0) {
                        xz5Var.a.setVisibility(8);
                        return;
                    } else {
                        xz5Var.a.setText(ki6.G(i6, "PeopleCanJoinViaLinkCount", new Object[0]));
                        xz5Var.a.setVisibility(0);
                        return;
                    }
                }
                if (i4 == 9) {
                    yz5 yz5Var = (yz5) kg9Var.a;
                    xzb xzbVar3 = this.c.k1;
                    rqc rqcVar2 = xzbVar3.subscription_pricing;
                    int i7 = xzbVar3.usage;
                    yz5Var.getClass();
                    if (rqcVar2 != null) {
                        int i8 = rqcVar2.period;
                        if (i8 == 2592000) {
                            yz5Var.b.setText(s7b.j1(false, ki6.a0(null, null, 2131748531, Long.valueOf(rqcVar2.amount)).concat(i7 > 0 ? emb.j(i7, " x ") : ""), 0.8f, null));
                            TextView textView = yz5Var.c;
                            if (i7 == 0) {
                                a0 = ki6.M0(2131747754, null);
                            } else {
                                ck0 h = ck0.h();
                                double d = rqcVar2.amount / 1000.0d;
                                b06 b06Var3 = yz5Var.f;
                                int i9 = b06.g2;
                                a0 = ki6.a0(null, null, 2131748530, h.e((long) (d * gj7.w1(b06Var3.a).r4.I3.i * i7), "USD"));
                            }
                            textView.setText(a0);
                            return;
                        }
                        String str4 = i8 == 300 ? "5min" : "min";
                        TextView textView2 = yz5Var.b;
                        Locale locale = Locale.US;
                        textView2.setText(s7b.j1(false, String.format(locale, "⭐%1$d/%2$s", Long.valueOf(rqcVar2.amount), str4).concat(i7 > 0 ? emb.j(i7, " x ") : ""), 0.8f, null));
                        TextView textView3 = yz5Var.c;
                        if (i7 == 0) {
                            format = ki6.M0(2131747754, null);
                        } else {
                            ck0 h2 = ck0.h();
                            double d2 = rqcVar2.amount / 1000.0d;
                            b06 b06Var4 = yz5Var.f;
                            int i10 = b06.g2;
                            format = String.format(locale, "you get approximately %1$s %2$s", h2.e((long) (d2 * gj7.w1(b06Var4.a).r4.I3.i * i7), "USD"), "for ".concat(str4));
                        }
                        textView3.setText(format);
                        return;
                    }
                    return;
                }
                return;
            }
            a06 a06Var = (a06) kg9Var.a;
            nm.r(a06Var.x);
            a06Var.y = false;
            cke.X(a06Var.getTextView(), aje.v6, null);
            a06Var.setFixedSize(0);
            xzb xzbVar4 = this.c.k1;
            if (xzbVar4.revoked) {
                a06Var.setText(ki6.M0(2131748540, null));
                return;
            }
            if (xzbVar4.expired) {
                int i11 = xzbVar4.usage_limit;
                if (i11 > 0 && i11 == xzbVar4.usage) {
                    a06Var.setText(ki6.M0(2131748541, null));
                    return;
                } else {
                    a06Var.setText(ki6.M0(2131748542, null));
                    cke.X(a06Var.getTextView(), aje.j7, null);
                    return;
                }
            }
            if (xzbVar4.expire_date <= 0) {
                a06Var.setFixedSize(-1);
                a06Var.setText(null);
                return;
            }
            long currentTimeMillis = System.currentTimeMillis();
            b06 b06Var5 = this.c;
            long j2 = (b06Var5.b2 * 1000) + currentTimeMillis;
            long j3 = b06Var5.k1.expire_date;
            long j4 = (j3 * 1000) - j2;
            if (j4 < 0) {
                j4 = 0;
            }
            if (j4 > 86400000) {
                a06Var.setText(ki6.a0("LinkExpiresIn", null, 2131748555, ki6.s(j3, false)));
                return;
            }
            long j5 = j4 / 1000;
            int i12 = (int) (j5 % 60);
            long j6 = j5 / 60;
            Locale locale2 = Locale.ENGLISH;
            String str5 = String.format(locale2, "%02d", Integer.valueOf((int) (j6 / 60))) + String.format(locale2, ":%02d", Integer.valueOf((int) (j6 % 60))) + String.format(locale2, ":%02d", Integer.valueOf(i12));
            a06Var.y = true;
            qu3 qu3Var = a06Var.x;
            nm.r(qu3Var);
            if (a06Var.y) {
                nm.i3(qu3Var, 500L);
            }
            a06Var.setText(ki6.a0("LinkExpiresInTime", null, 2131748554, str5));
            return;
        }
        zz5 zz5Var = (zz5) kg9Var.a;
        b06 b06Var6 = this.c;
        if (i == b06Var6.q1) {
            j = b06Var6.k1.admin_id;
            ewbVar = null;
        } else {
            int i13 = b06Var6.v1;
            ArrayList arrayList = b06Var6.W1;
            int i14 = b06Var6.y1;
            if (i14 != -1 && i >= i14) {
                arrayList = b06Var6.X1;
                i13 = i14;
            }
            int i15 = b06Var6.H1;
            if (i15 != -1 && i >= i15) {
                arrayList = b06Var6.Y1;
                i13 = i15;
            }
            ewb ewbVar2 = (ewb) arrayList.get(i - i13);
            j = ewbVar2.user_id;
            ewbVar = ewbVar2;
        }
        qzc qzcVar2 = (qzc) this.c.l1.get(Long.valueOf(j));
        vub vubVar = this.c.m1;
        if (vubVar != null && vubVar.participants != null) {
            for (int i16 = 0; i16 < this.c.m1.participants.participants.size(); i16++) {
                if (this.c.m1.participants.participants.get(i16).user_id == j) {
                    chatParticipant = this.c.m1.participants.participants.get(i16);
                    break;
                }
            }
        }
        chatParticipant = null;
        b06 b06Var7 = this.c;
        if (i == b06Var7.q1) {
            qzcVar2 = (qzc) b06Var7.l1.get(Long.valueOf(j));
            if (qzcVar2 == null) {
                qzcVar2 = gj7.w1(this.c.a).b2(Long.valueOf(this.c.k1.admin_id));
            }
            if (qzcVar2 != null) {
                str = ki6.s(this.c.k1.date, false);
                qzcVar = qzcVar2;
                if (i != this.c.q1 && chatParticipant != null) {
                    if (chatParticipant instanceof TLRPC.TL_chatChannelParticipant) {
                        TLRPC.ChannelParticipant channelParticipant = ((TLRPC.TL_chatChannelParticipant) chatParticipant).channelParticipant;
                        String str6 = channelParticipant.rank;
                        if (channelParticipant instanceof TLRPC.TL_channelParticipantCreator) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ki6.M0(2131752356, "ChannelCreator");
                            }
                            str3 = str6;
                            z4 = false;
                            z5 = true;
                            z6 = true;
                        } else if (channelParticipant instanceof TLRPC.TL_channelParticipantAdmin) {
                            if (TextUtils.isEmpty(str6)) {
                                str6 = ki6.M0(2131752457, "ChannelAdmin");
                            }
                            z4 = channelParticipant.promoted_by == b6f.h(this.c.a).e();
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
                                str7 = ki6.M0(2131752356, "ChannelCreator");
                            }
                            str2 = str7;
                            z = false;
                            z2 = true;
                            z3 = true;
                        } else if (chatParticipant instanceof TLRPC.TL_chatParticipantAdmin) {
                            if (TextUtils.isEmpty(str7)) {
                                str7 = ki6.M0(2131752457, "ChannelAdmin");
                            }
                            String str8 = str7;
                            z = chatParticipant.inviter_id == b6f.h(this.c.a).e();
                            str2 = str8;
                            z3 = false;
                            z2 = true;
                        } else {
                            str2 = str7;
                        }
                    }
                    zz5Var.a(str2, z2, z3, !n6f.D(qzcVar) && pe2.h(gj7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new sz5(this, qzcVar, str2, z2, z3, z, (byte) 0));
                    zz5Var.e(qzcVar, null, str, false);
                    b06Var = this.c;
                    if (i == b06Var.q1 || (rqcVar = b06Var.k1.subscription_pricing) == null || ewbVar == null) {
                        return;
                    }
                    int i17 = ewbVar.date;
                    TextView textView4 = zz5Var.g0;
                    TextView textView5 = zz5Var.f0;
                    SpannableStringBuilder j1 = s7b.j1(false, "⭐️" + rqcVar.amount, 0.7f, null);
                    int i18 = rqcVar.period;
                    String M0 = i18 == 2592000 ? ki6.M0(2131744509, null) : i18 == 300 ? "per 5 minutes" : "per each minute";
                    textView5.setText(j1);
                    textView4.setText(M0);
                    zz5Var.h((int) Math.max(ym5.h(j1, textView5.getPaint()), ym5.h(M0, textView4.getPaint())), true);
                    zz5Var.c.l(ki6.B(i17), false);
                    return;
                }
                str2 = null;
                z = false;
                z2 = false;
                z3 = false;
                zz5Var.a(str2, z2, z3, !n6f.D(qzcVar) && pe2.h(gj7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new sz5(this, qzcVar, str2, z2, z3, z, (byte) 0));
                zz5Var.e(qzcVar, null, str, false);
                b06Var = this.c;
                if (i == b06Var.q1) {
                    return;
                } else {
                    return;
                }
            }
        }
        qzcVar = qzcVar2;
        str = null;
        if (i != this.c.q1) {
        }
        str2 = null;
        z = false;
        z2 = false;
        z3 = false;
        zz5Var.a(str2, z2, z3, !n6f.D(qzcVar) && pe2.h(gj7.w1(this.c.a).O0(Long.valueOf(this.c.Z1))), new sz5(this, qzcVar, str2, z2, z3, z, (byte) 0));
        zz5Var.e(qzcVar, null, str, false);
        b06Var = this.c;
        if (i == b06Var.q1) {
        }
    }

    @Override // of9
    public final kg9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        b06 b06Var = this.c;
        switch (i) {
            case 1:
                view = new zz5(context);
                break;
            case 2:
                int i2 = aje.U6;
                View ykaVar = new yka(context, aje.v0(null, i2, false), 0);
                cke.h(i2, null, ykaVar);
                view = ykaVar;
                break;
            case 3:
                tz5 tz5Var = new tz5(this, context, b06Var.N1, b06Var, b06Var.a2);
                tz5Var.setDelegate(new vz5(this));
                tz5Var.setLayoutParams(new wf9(-1, -2));
                view = tz5Var;
                break;
            case 4:
                view = new a06(b06Var, context);
                break;
            case 5:
                kp4 kp4Var = new kp4(context, null);
                kp4Var.setIsSingleCell(true);
                kp4Var.setViewType(10);
                kp4Var.x = false;
                kp4Var.setPaddingLeft(nm.M(10.0f));
                view = kp4Var;
                break;
            case 6:
                view = new g82(context, (byte) 11);
                break;
            case 7:
                view = new yka(context, (g59) null);
                break;
            case 8:
                xz5 xz5Var = new xz5(context);
                TextView textView = new TextView(context);
                xz5Var.a = textView;
                textView.setTextSize(1, 14.0f);
                cke.X(textView, aje.s6, null);
                textView.setGravity(1);
                xz5Var.addView(textView, nqh.d(-1, -2.0f, 16, 60.0f, 0.0f, 60.0f, 0.0f));
                view = xz5Var;
                break;
            case 9:
                view = new yz5(b06Var, context);
                break;
            default:
                view = new id5(context, b06Var.K0);
                break;
        }
        return ss6.i(view, view, -1, -2);
    }
}

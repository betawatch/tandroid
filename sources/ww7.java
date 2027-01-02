// default package

import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.StrikethroughSpan;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class ww7 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = wk.j(j, xk.b).f();
        if (f <= 0.0d) {
            return null;
        }
        vj0.h();
        return vj0.f((long) (f * 100.0d), "USD", 2, false);
    }

    public static boolean B(cwc cwcVar) {
        if (!(cwcVar instanceof kxc)) {
            return false;
        }
        kxc kxcVar = (kxc) cwcVar;
        return kxcVar.onchain_sale || kxcVar.fixed_sale;
    }

    public static void a(vv7 vv7Var, String str, ewc ewcVar) {
        if (ewcVar == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String z1 = bta.z1(ewcVar.rarity, numArr);
        rqe rqeVar = vv7Var.X1;
        String str2 = ewcVar.name;
        if (TextUtils.isEmpty(z1)) {
            z1 = null;
        }
        rqeVar.f(str, str2, z1, null, numArr[0]);
    }

    public static void b(vv7 vv7Var, cwc cwcVar) {
        swc swcVar = (swc) nva.i(cwcVar.attributes, swc.class);
        wwc wwcVar = (wwc) nva.i(cwcVar.attributes, wwc.class);
        qwc qwcVar = (qwc) nva.i(cwcVar.attributes, qwc.class);
        a(vv7Var, md6.M0(2131750267, null), swcVar);
        a(vv7Var, md6.M0(2131750260, null), wwcVar);
        a(vv7Var, md6.M0(2131750268, null), qwcVar);
    }

    public static void c(vv7 vv7Var, long j, int i, ave aveVar) {
        rqe rqeVar = vv7Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            rqeVar.g(md6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", b61.b(i(i), null, aveVar, null)), null, null);
        }
        rqeVar.g(md6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final kxc kxcVar, final long j, final h1d h1dVar, final boolean z, final ave aveVar, final xjf xjfVar, final d41 d41Var, final Runnable runnable, final Runnable runnable2, final xs8 xs8Var, final cqa cqaVar) {
        if (kxcVar == null || TextUtils.isEmpty(kxcVar.slug)) {
            return;
        }
        final long e = yhf.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        r2c n1 = j2 != 0 ? rd7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                xjfVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: vw7
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        xjf xjfVar2 = xjf.this;
                        xjfVar2.a(bool);
                        ecd ecdVar = F.e;
                        d41 d41Var2 = d41Var;
                        if (ecdVar != null) {
                            ww7.d(context, i, kxcVar, j, h1dVar, z, aveVar, xjfVar2, d41Var2, runnable, runnable2, xs8Var, cqaVar);
                        } else if (d41Var2 != null) {
                            d41Var2.Z(null).j();
                        }
                    }
                };
                if (F.e != null) {
                    runnable3.run();
                    return;
                }
                F.w.add(runnable3);
                if (F.D == -1) {
                    F.o0();
                    return;
                }
                return;
            }
            final long j3 = vci.c(kxcVar, xk.b).b;
            r2c r2cVar = n1;
            long C = F.C();
            if (C < j3 && u45.c(i)) {
                xjfVar.a(Boolean.TRUE);
                gw7 gw7Var = new gw7(xjfVar, C, j3, context, i, aveVar, kxcVar, j, h1dVar, z, d41Var, runnable, runnable2, xs8Var, cqaVar);
                boolean z2 = i21.a;
                zu4 zu4Var = new zu4((Object) gw7Var, (byte) 4);
                oie oieVar = new oie();
                oieVar.ton = true;
                oieVar.peer = new a3c();
                ConnectionsManager.getInstance(i).sendRequest(oieVar, new l45(zu4Var, (byte) 0));
                return;
            }
            if (vv7.U0(context, i, aveVar, j3, 2131749475)) {
                wge wgeVar = new wge();
                wgeVar.slug = kxcVar.slug;
                wgeVar.expected_amount = j3;
                wgeVar.peer = r2cVar;
                wgeVar.message = h1dVar;
                wgeVar.show_name = z;
                final String j4 = j(kxcVar);
                final long j5 = j2;
                final hw7 hw7Var = new hw7(context, i, kxcVar, j3, aveVar, xjfVar, d41Var, j, h1dVar, z, runnable, runnable2, xs8Var, cqaVar);
                s(context, i, wgeVar, Boolean.valueOf(kxcVar.fixed_sale), aveVar, xjfVar, d41Var, new qjf() { // from class: iw7
                    @Override // qjf
                    public final void a(Object obj, Object obj2) {
                        String str;
                        x55 x55Var = (x55) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && x55Var.b != j6) {
                            hw7Var.run();
                            return;
                        }
                        x55Var.h = new ubd();
                        long j7 = x55Var.b;
                        final kxc kxcVar2 = kxcVar;
                        x55Var.i = kxcVar2;
                        Context context2 = context;
                        final int i2 = i;
                        ave aveVar2 = aveVar;
                        vv7 vv7Var = new vv7(context2, i2, kxcVar2, aveVar2);
                        String M0 = md6.M0(2131749523, null);
                        int i3 = bool.booleanValue() ? 2131749524 : 2131749525;
                        String a0 = md6.a0(null, null, 2131749483, wk.j(j6, xk.b).d());
                        final String str2 = j4;
                        vv7Var.c1(pm.X2(md6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = md6.M0(2131749396, null);
                        SpannableStringBuilder o = ww7.o(j6);
                        rqe rqeVar = vv7Var.X1;
                        rqeVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            rqeVar.g(md6.M0(2131749401, null), ww7.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            rqeVar.g(md6.M0(2131742363, null), pth.k(i2, j8), null, null);
                            h1d h1dVar2 = h1dVar;
                            if (h1dVar2 == null || TextUtils.isEmpty(h1dVar2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h1dVar2.text);
                                n57.b(spannableStringBuilder, h1dVar2.entities, false, false, false, false, 0);
                                str = null;
                                rqeVar.g(md6.M0(2131748209, null), lw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            rqeVar.g(md6.M0(2131749393, null), str2, null, null);
                        }
                        ww7.b(vv7Var, kxcVar2);
                        vv7Var.Z0(md6.M0(2131749526, str));
                        vv7Var.o2 = 2131749475;
                        vv7Var.a1(x55Var);
                        Runnable runnable4 = runnable;
                        final cqa cqaVar2 = cqaVar;
                        xi xiVar = new xi(runnable4, kxcVar2, j8, str2, i2, cqaVar2);
                        final xs8 xs8Var2 = xs8Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        vv7Var.Y0(xiVar, new xjf() { // from class: nw7
                            @Override // xjf
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                kxc kxcVar3 = kxcVar2;
                                String str3 = str2;
                                cqa cqaVar3 = cqaVar2;
                                if (!booleanValue2) {
                                    xs8 xs8Var3 = xs8.this;
                                    if (xs8Var3 != null) {
                                        xs8Var3.run();
                                    }
                                    ww7.x(kxcVar3, md6.a0(null, null, 2131749484, str3), cqaVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                nva.v(i4, false).O(kxcVar3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    nva.v(i4, false).M(j10);
                                    ww7.x(kxcVar3, md6.a0(null, null, 2131749527, str3, pth.r(i4, j10)), cqaVar3);
                                    return;
                                }
                                nva.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = kxcVar3.gift_address;
                                v45 v45Var = F2.C;
                                pm.r(v45Var);
                                F2.z = str4;
                                F2.A = null;
                                F2.B = 0;
                                F2.D().d();
                                F2.J().h();
                                F2.O();
                                int i5 = F2.B;
                                long[] jArr = c.V;
                                if (i5 < 7) {
                                    F2.B = i5 + 1;
                                    pm.i3(v45Var, jArr[i5]);
                                }
                                ww7.x(kxcVar3, md6.a0(null, null, 2131749528, str3), cqaVar3);
                            }
                        }, new ow7(context2, i2, aveVar2, vv7Var, bool, (byte) 0));
                        vv7Var.show();
                    }
                }, new h12(hw7Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final kxc kxcVar, final long j, final h1d h1dVar, final boolean z, final ave aveVar, final lqa lqaVar, final d41 d41Var, final mqa mqaVar, final nqa nqaVar) {
        if (TextUtils.isEmpty(kxcVar.slug) || j < 0) {
            return;
        }
        final long e = yhf.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final r2c n1 = j2 != 0 ? rd7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            String str = kxcVar.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, aveVar, md6.M0(2131749289, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = vci.c(kxcVar, xk.a).a();
            final String j3 = j(kxcVar);
            t(i, kxcVar, n1, h1dVar, z, 0L, lqaVar, new qjf() { // from class: pw7
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [a61[], java.lang.String, jm2[], qqe[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [a61[], java.lang.String, qqe[]] */
                @Override // qjf
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    x55 x55Var = (x55) obj;
                    bvb bvbVar = (bvb) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final ave aveVar2 = aveVar;
                    final d41 d41Var2 = d41Var;
                    final long j4 = j2;
                    if (x55Var == null) {
                        ww7.y(context2, i2, aveVar2, d41Var2, bvbVar, j4);
                        return;
                    }
                    if (vv7.U0(context2, i2, aveVar2, x55Var.b, 2131749475)) {
                        final long j5 = x55Var.b;
                        final kxc kxcVar2 = kxcVar;
                        final vv7 vv7Var = new vv7(context2, i2, kxcVar2, aveVar2);
                        long j6 = a2;
                        String H = md6.H(',', "Stars", (int) j6);
                        String a02 = md6.a0(null, null, 2131749483, wk.j(j5, xk.b).d());
                        String M0 = md6.M0(2131749293, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, pth.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = md6.a0(null, null, 2131749294, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = md6.a0(null, null, 2131749295, str5, str3, str2);
                        }
                        vv7Var.c1(pm.X2(a0), M0);
                        String M02 = md6.M0(2131749396, r10);
                        SpannableStringBuilder j1 = oxa.j1(false, "⭐️ ".concat(md6.E(j6, ',')), 0.8f, r10);
                        rqe rqeVar = vv7Var.X1;
                        rqeVar.g(M02, j1, r10, r10);
                        rqeVar.g(md6.M0(2131749282, r10), ww7.o(j5), r10, r10);
                        final h1d h1dVar2 = h1dVar;
                        if (j4 != 0) {
                            rqeVar.g(md6.M0(2131742363, r10), pth.k(i2, j4), r10, r10);
                            if (h1dVar2 == null || TextUtils.isEmpty(h1dVar2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(h1dVar2.text);
                                n57.b(spannableStringBuilder, h1dVar2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                rqeVar.g(md6.M0(2131748209, null), lw3.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            rqeVar.g(md6.M0(2131749393, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        ww7.b(vv7Var, kxcVar2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        vv7Var.b1(md6.a0(str4, str4, 2131749285, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        vv7Var.Z0(md6.a0(str4, str4, 2131749283, objArr3));
                        vv7Var.o2 = 2131749475;
                        vv7Var.a1(x55Var);
                        final r2c r2cVar = n1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final lqa lqaVar2 = lqaVar;
                        final mqa mqaVar2 = mqaVar;
                        final nqa nqaVar2 = nqaVar;
                        vv7Var.w2 = new xjf() { // from class: rw7
                            @Override // xjf
                            public final void a(Object obj3) {
                                long j8 = j5;
                                vv7 vv7Var2 = vv7Var;
                                kxc kxcVar3 = kxcVar2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                h1d h1dVar3 = h1dVar2;
                                boolean z3 = z2;
                                ww7.t(i3, kxcVar3, r2cVar, h1dVar3, z3, j8, null, new gw7(j8, (xjf) obj3, vv7Var2, kxcVar3, context3, i3, j9, h1dVar3, z3, aveVar2, lqaVar2, d41Var2, mqaVar2, nqaVar2, j4));
                            }
                        };
                        final long j8 = e;
                        vv7Var.Y0(new yb2(i2, kxcVar2, j4, j8, mqaVar2, str5, (byte) 6), new lo2(i2, kxcVar2, str5, nqaVar2, (byte) 4), new xjf() { // from class: tw7
                            @Override // xjf
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    kxc kxcVar3 = kxcVar2;
                                    ww7.q(i3, kxcVar3.slug, true);
                                    String str7 = kxcVar3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    jq7 f = jq7.f(i3);
                                    sw7 sw7Var = new sw7(new fq7[]{r5}, f);
                                    uw7 uw7Var = new uw7(str7, i3, j10, sw7Var);
                                    f.a(uw7Var, 1);
                                    pm.i3(sw7Var, 600000L);
                                }
                                ww7.y(context2, i3, aveVar2, vv7Var.j(), str6, j9);
                            }
                        });
                        vv7Var.show();
                    }
                }
            });
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        return bool == null ? i3 : bool.booleanValue() ? i2 : i;
    }

    public static boolean g(int i, kxc kxcVar, long j) {
        if (TextUtils.isEmpty(kxcVar.slug) || kxcVar.resale_ton_only || p(kxcVar) || kxcVar.onchain_sale || kxcVar.fixed_sale || j < 0) {
            return false;
        }
        us usVar = rd7.w1(i).r4;
        return usVar.y.f && usVar.D0.f && vci.c(kxcVar, xk.a).a() > 0;
    }

    public static int h(kxc kxcVar) {
        int i;
        if (kxcVar == null || (kxcVar.flags & TLObject.FLAG_20) == 0 || (i = kxcVar.fee_bps) < 0) {
            return -1;
        }
        return i;
    }

    public static String i(int i) {
        StringBuilder sb = new StringBuilder();
        BigDecimal movePointLeft = new BigDecimal(i).movePointLeft(2);
        sb.append((movePointLeft.signum() == 0 ? new BigDecimal(BigInteger.ZERO, 0) : movePointLeft.stripTrailingZeros()).toPlainString());
        sb.append("%");
        return sb.toString();
    }

    public static String j(cwc cwcVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(cwcVar.title);
        sb.append(" #");
        return tm6.n(cwcVar.num, ',', sb);
    }

    public static String k(long j) {
        return md6.a0(null, null, 2131749483, wk.j(j, xk.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return oxa.j1(true, "⭐️ ".concat(wk.j(j, xk.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return md6.a0(null, null, 2131749483, c.u(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String A = A(j);
        if (A != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) A).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(cwc cwcVar) {
        ArrayList<ayc> arrayList;
        return (!B(cwcVar) || (arrayList = cwcVar.resell_amount) == null || arrayList.isEmpty()) ? false : true;
    }

    public static void q(int i, String str, boolean z) {
        HashMap hashMap = a;
        if (z) {
            hashMap.put(i + "_" + str, Long.valueOf(SystemClock.elapsedRealtime()));
            return;
        }
        hashMap.remove(i + "_" + str);
    }

    public static long r(int i, long j) {
        if (j <= 0 || i <= 0) {
            return 0L;
        }
        long j2 = i;
        return (((j % 10000) * j2) / 10000) + ((j / 10000) * j2);
    }

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final ave aveVar, final xjf xjfVar, final d41 d41Var, final qjf qjfVar, final h12 h12Var) {
        xjfVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new mc((byte) 0), new qjf() { // from class: lw7
            @Override // qjf
            public final void a(Object obj, Object obj2) {
                String str;
                mrd mrdVar = (mrd) obj;
                bvb bvbVar = (bvb) obj2;
                xjf.this.a(Boolean.FALSE);
                boolean z = mrdVar instanceof nrd;
                Context context2 = context;
                int i2 = i;
                ave aveVar2 = aveVar;
                d41 d41Var2 = d41Var;
                x55 x55Var = null;
                try {
                    if (z) {
                        nrd nrdVar = (nrd) mrdVar;
                        ArrayList<lrd> arrayList = nrdVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            x55 b2 = x55.b(nrdVar.messages);
                            ArrayList<lrd> arrayList2 = nrdVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                x55 b3 = x55.b(nrdVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        x55Var = b3;
                                        break;
                                    } else if (((x55) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                b2.f = x55Var;
                            }
                            x55Var = b2;
                        }
                    } else if (mrdVar instanceof ord) {
                        ord ordVar = (ord) mrdVar;
                        if (!TextUtils.isEmpty(ordVar.nft_address)) {
                            x55Var = new x55(ordVar.nft_address, ordVar.amount, ordVar.payload, null, 3);
                        }
                    }
                    if (x55Var == null) {
                        h12 h12Var2 = h12Var;
                        if (h12Var2 == null || bvbVar == null || (str = bvbVar.text) == null || !((Boolean) h12Var2.a(str)).booleanValue()) {
                            ww7.v(context2, i2, aveVar2, d41Var2, bvbVar, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = x55Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(x55Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((x55) it2.next()).e != 3) {
                            ww7.w(context2, i2, aveVar2, d41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    qjfVar.a(x55Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    xc4.g(e, true);
                    ww7.w(context2, i2, aveVar2, d41Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, kxc kxcVar, r2c r2cVar, h1d h1dVar, boolean z, long j, lqa lqaVar, qjf qjfVar) {
        wge wgeVar = new wge();
        wgeVar.slug = kxcVar.slug;
        wgeVar.expected_amount = j;
        wgeVar.peer = r2cVar;
        wgeVar.message = h1dVar;
        wgeVar.show_name = z;
        if (lqaVar != null) {
            lqaVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(wgeVar, new mc((byte) 0), new p((Object) lqaVar, (Object) qjfVar, (Object) kxcVar, (byte) 25), 2);
    }

    public static void u(Context context, ave aveVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
        String M0 = md6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749490 : 2131749491, null);
        bf bfVar = alertDialog$Builder.a;
        bfVar.V = M0;
        bfVar.X = str;
        b50.v(null, 2131747363, alertDialog$Builder, null);
    }

    public static void v(Context context, int i, ave aveVar, d41 d41Var, bvb bvbVar, Boolean bool) {
        String str;
        if (bvbVar == null || (str = bvbVar.text) == null) {
            str = "NULL_ERROR";
        }
        w(context, i, aveVar, d41Var, str, bool);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void w(Context context, int i, ave aveVar, d41 d41Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 12;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = md6.M0(2131749459, null);
                if (!z && d41Var != null) {
                    d41Var.t(M0, aveVar).j();
                    break;
                } else {
                    u(context, aveVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = md6.M0(2131749461, null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = md6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = md6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                us usVar = rd7.w1(i).r4;
                long f = usVar.q.f();
                long f2 = usVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? md6.M0(2131749503, null) : md6.a0(null, null, 2131749502, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = md6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = md6.M0(2131742467, null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = md6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = md6.M0(2131749492, null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = md6.M0(2131749487, null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = md6.M0(2131749493, null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = md6.M0(2131749489, null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = md6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = md6.M0(2131749488, null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = md6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = md6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = md6.M0(2131749506, null);
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = md6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, aveVar, context);
                String M02 = md6.M0(2131749370, null);
                bf bfVar = alertDialog$Builder.a;
                bfVar.V = M02;
                bfVar.X = md6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(md6.M0(2131752532, null), null);
                alertDialog$Builder.j(md6.M0(2131749405, null), new ig7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = md6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                if (!z) {
                }
                u(context, aveVar, M0, bool);
                break;
            default:
                if (d41Var == null) {
                    d41.d0(str);
                    break;
                } else {
                    d41Var.g0(str, false);
                    break;
                }
        }
    }

    public static void x(cwc cwcVar, String str, cqa cqaVar) {
        pm.h3(new uv7((Object) cqaVar, (Object) cwcVar, (Object) str, (byte) 2));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, ave aveVar, d41 d41Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof bvb) {
            str2 = ((bvb) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    w(context, i, aveVar, d41Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, aveVar, md6.a0(null, null, 2131749291, j != 0 ? pth.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (d41Var == null) {
                            u(context, aveVar, md6.M0(2131749290, null), null);
                            break;
                        } else {
                            dja.u(null, 2131749290, d41Var, aveVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, aveVar, md6.M0(2131749292, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, aveVar, md6.M0(2131749286, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, aveVar, md6.M0(2131749287, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, aveVar, md6.M0(2131749288, null), null);
                        break;
                    default:
                        w(context, i, aveVar, d41Var, str, null);
                        break;
                }
                return;
            }
            str2 = (String) obj;
        }
        str = str2;
        if (str != null) {
        }
    }

    public static void z(int i, String str, boolean z, lo2 lo2Var) {
        if (!TextUtils.isEmpty(str)) {
            pm.i3(new g31(i, 0, lo2Var, str, z), c[0]);
        } else if (lo2Var != null) {
            lo2Var.a(Boolean.FALSE);
        }
    }
}

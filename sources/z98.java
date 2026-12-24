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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_payments_buyStarGiftOnchain;
import org.telegram.tlgen.TLMethod_payments_getStarsRevenueStats;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public abstract class z98 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = jl.j(j, kl.b).f();
        if (f <= 0.0d) {
            return null;
        }
        yk0.h();
        return yk0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }

    public static void a(x88 x88Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = meb.y1(starGiftAttribute.rarity, numArr);
        r3c r3cVar = x88Var.X1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        r3cVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(x88 x88Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) ygb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) ygb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) ygb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(x88Var, xo6.M0(2131750268, null), stargiftattributemodel);
        a(x88Var, xo6.M0(2131750261, null), stargiftattributepattern);
        a(x88Var, xo6.M0(2131750269, null), stargiftattributebackdrop);
    }

    public static void c(x88 x88Var, long j, int i, h8c h8cVar) {
        r3c r3cVar = x88Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            r3cVar.g(xo6.M0(2131749433, null), TextUtils.concat(l(r(i, j)), " ", c81.b(i(i), null, h8cVar, null)), null, null);
        }
        r3cVar.g(xo6.M0(2131749390, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final h8c h8cVar, final kyc kycVar, final d61 d61Var, final Runnable runnable, final Runnable runnable2, final h99 h99Var, final cbb cbbVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = hwc.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer m1 = j2 != 0 ? pq7.v1(i).m1(j2) : null;
        if (j2 == 0 || m1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                kycVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: y98
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        kyc kycVar2 = kyc.this;
                        kycVar2.a(bool);
                        TL_wallet.WalletState walletState = F.e;
                        d61 d61Var2 = d61Var;
                        if (walletState != null) {
                            z98.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, h8cVar, kycVar2, d61Var2, runnable, runnable2, h99Var, cbbVar);
                        } else if (d61Var2 != null) {
                            d61Var2.Z(null).j();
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
            final long j3 = tL_starGiftUnique.getResellAmount(kl.b).b;
            TLRPC.InputPeer inputPeer = m1;
            long C = F.C();
            if (C < j3 && ud5.c(i)) {
                kycVar.a(Boolean.TRUE);
                o98 o98Var = new o98(kycVar, C, j3, context, i, h8cVar, tL_starGiftUnique, j, tL_textWithEntities, z, d61Var, runnable, runnable2, h99Var, cbbVar);
                boolean z2 = g41.a;
                o35 o35Var = new o35((Object) o98Var, (byte) 4);
                TLMethod_payments_getStarsRevenueStats tLMethod_payments_getStarsRevenueStats = new TLMethod_payments_getStarsRevenueStats();
                tLMethod_payments_getStarsRevenueStats.ton = true;
                tLMethod_payments_getStarsRevenueStats.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(tLMethod_payments_getStarsRevenueStats, new kd5(o35Var, (byte) 0));
                return;
            }
            if (x88.U0(context, i, h8cVar, j3, 2131749472)) {
                TLMethod_payments_buyStarGiftOnchain tLMethod_payments_buyStarGiftOnchain = new TLMethod_payments_buyStarGiftOnchain();
                tLMethod_payments_buyStarGiftOnchain.slug = tL_starGiftUnique.slug;
                tLMethod_payments_buyStarGiftOnchain.expected_amount = j3;
                tLMethod_payments_buyStarGiftOnchain.peer = inputPeer;
                tLMethod_payments_buyStarGiftOnchain.message = tL_textWithEntities;
                tLMethod_payments_buyStarGiftOnchain.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final i98 i98Var = new i98(context, i, tL_starGiftUnique, j3, h8cVar, kycVar, d61Var, j, tL_textWithEntities, z, runnable, runnable2, h99Var, cbbVar);
                s(context, i, tLMethod_payments_buyStarGiftOnchain, Boolean.valueOf(tL_starGiftUnique.fixed_sale), h8cVar, kycVar, d61Var, new dyc() { // from class: j98
                    @Override // dyc
                    public final void a(Object obj, Object obj2) {
                        String str;
                        we5 we5Var = (we5) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && we5Var.b != j6) {
                            i98Var.run();
                            return;
                        }
                        we5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = we5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        we5Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        h8c h8cVar2 = h8cVar;
                        x88 x88Var = new x88(context2, i2, tL_starGiftUnique2, h8cVar2);
                        String M0 = xo6.M0(2131749520, null);
                        int i3 = bool.booleanValue() ? 2131749521 : 2131749522;
                        String a0 = xo6.a0(null, null, 2131749480, jl.j(j6, kl.b).d());
                        final String str2 = j4;
                        x88Var.c1(cn.W2(xo6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = xo6.M0(2131749393, null);
                        SpannableStringBuilder o = z98.o(j6);
                        r3c r3cVar = x88Var.X1;
                        r3cVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            r3cVar.g(xo6.M0(2131749398, null), z98.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            r3cVar.g(xo6.M0(2131742459, null), km3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                fi7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                r3cVar.g(xo6.M0(2131748239, null), u24.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            r3cVar.g(xo6.M0(2131749390, null), str2, null, null);
                        }
                        z98.b(x88Var, tL_starGiftUnique2);
                        x88Var.Z0(xo6.M0(2131749523, str));
                        x88Var.o2 = 2131749472;
                        x88Var.a1(we5Var);
                        Runnable runnable4 = runnable;
                        final cbb cbbVar2 = cbbVar;
                        dg dgVar = new dg(runnable4, tL_starGiftUnique2, j8, str2, i2, cbbVar2);
                        final h99 h99Var2 = h99Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        x88Var.Y0(dgVar, new kyc() { // from class: k98
                            @Override // kyc
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                cbb cbbVar3 = cbbVar2;
                                if (!booleanValue2) {
                                    h99 h99Var3 = h99.this;
                                    if (h99Var3 != null) {
                                        h99Var3.run();
                                    }
                                    z98.x(tL_starGiftUnique3, xo6.a0(null, null, 2131749481, str3), cbbVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                ygb.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    ygb.v(i4, false).M(j10);
                                    z98.x(tL_starGiftUnique3, xo6.a0(null, null, 2131749524, str3, km3.r(i4, j10)), cbbVar3);
                                    return;
                                }
                                ygb.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                vd5 vd5Var = F2.C;
                                cn.r(vd5Var);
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
                                    cn.h3(vd5Var, jArr[i5]);
                                }
                                z98.x(tL_starGiftUnique3, xo6.a0(null, null, 2131749525, str3), cbbVar3);
                            }
                        }, new l98(context2, i2, h8cVar2, x88Var, bool, (byte) 0));
                        x88Var.show();
                    }
                }, new c52(i98Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final h8c h8cVar, final ibb ibbVar, final d61 d61Var, final jbb jbbVar, final kbb kbbVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = hwc.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer m1 = j2 != 0 ? pq7.v1(i).m1(j2) : null;
        if (j2 == 0 || m1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, h8cVar, xo6.M0(2131749286, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(kl.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, m1, tL_textWithEntities, z, 0L, ibbVar, new dyc() { // from class: s98
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [b81[], java.lang.String, pr2[], q3c[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [b81[], java.lang.String, q3c[]] */
                @Override // dyc
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    we5 we5Var = (we5) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final h8c h8cVar2 = h8cVar;
                    final d61 d61Var2 = d61Var;
                    final long j4 = j2;
                    if (we5Var == null) {
                        z98.y(context2, i2, h8cVar2, d61Var2, tL_error, j4);
                        return;
                    }
                    if (x88.U0(context2, i2, h8cVar2, we5Var.b, 2131749472)) {
                        final long j5 = we5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final x88 x88Var = new x88(context2, i2, tL_starGiftUnique2, h8cVar2);
                        long j6 = a2;
                        String H = xo6.H(',', "Stars", (int) j6);
                        String a02 = xo6.a0(null, null, 2131749480, jl.j(j5, kl.b).d());
                        String M0 = xo6.M0(2131749290, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, km3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = xo6.a0(null, null, 2131749291, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = xo6.a0(null, null, 2131749292, str5, str3, str2);
                        }
                        x88Var.c1(cn.W2(a0), M0);
                        String M02 = xo6.M0(2131749393, r10);
                        SpannableStringBuilder j1 = djb.j1(false, "⭐️ ".concat(xo6.E(j6, ',')), 0.8f, r10);
                        r3c r3cVar = x88Var.X1;
                        r3cVar.g(M02, j1, r10, r10);
                        r3cVar.g(xo6.M0(2131749279, r10), z98.o(j5), r10, r10);
                        final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            r3cVar.g(xo6.M0(2131742459, r10), km3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                fi7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                r3cVar.g(xo6.M0(2131748239, null), u24.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            r3cVar.g(xo6.M0(2131749390, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        z98.b(x88Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        x88Var.b1(xo6.a0(str4, str4, 2131749282, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        x88Var.Z0(xo6.a0(str4, str4, 2131749280, objArr3));
                        x88Var.o2 = 2131749472;
                        x88Var.a1(we5Var);
                        final TLRPC.InputPeer inputPeer = m1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final ibb ibbVar2 = ibbVar;
                        final jbb jbbVar2 = jbbVar;
                        final kbb kbbVar2 = kbbVar;
                        x88Var.w2 = new kyc() { // from class: t98
                            @Override // kyc
                            public final void a(Object obj3) {
                                long j8 = j5;
                                x88 x88Var2 = x88Var;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                boolean z3 = z2;
                                z98.t(i3, tL_starGiftUnique3, inputPeer, tL_textWithEntities3, z3, j8, null, new o98(j8, (kyc) obj3, x88Var2, tL_starGiftUnique3, context3, i3, j9, tL_textWithEntities3, z3, h8cVar2, ibbVar2, d61Var2, jbbVar2, kbbVar2, j4));
                            }
                        };
                        final long j8 = e;
                        x88Var.Y0(new sg2(i2, tL_starGiftUnique2, j4, j8, jbbVar2, str5, (byte) 6), new st2(i2, tL_starGiftUnique2, str5, kbbVar2, (byte) 4), new kyc() { // from class: v98
                            @Override // kyc
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    z98.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    j38 f = j38.f(i3);
                                    u98 u98Var = new u98(new f38[]{r5}, f);
                                    x98 x98Var = new x98(str7, i3, j10, u98Var);
                                    f.a(x98Var, 1);
                                    cn.h3(u98Var, 600000L);
                                }
                                z98.y(context2, i3, h8cVar2, x88Var.j(), str6, j9);
                            }
                        });
                        x88Var.show();
                    }
                }
            });
        }
    }

    public static int f(Boolean bool, int i, int i2, int i3) {
        return bool == null ? i3 : bool.booleanValue() ? i2 : i;
    }

    public static boolean g(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, long j) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || tL_starGiftUnique.resale_ton_only || p(tL_starGiftUnique) || tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale || j < 0) {
            return false;
        }
        ht htVar = pq7.v1(i).r4;
        return htVar.x.f && htVar.B0.f && tL_starGiftUnique.getResellAmount(kl.a).a() > 0;
    }

    public static int h(TL_stars.TL_starGiftUnique tL_starGiftUnique) {
        int i;
        if (tL_starGiftUnique == null || (tL_starGiftUnique.flags & TLObject.FLAG_20) == 0 || (i = tL_starGiftUnique.fee_bps) < 0) {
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

    public static String j(TL_stars.StarGift starGift) {
        StringBuilder sb = new StringBuilder();
        sb.append(starGift.title);
        sb.append(" #");
        return yz6.k(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return xo6.a0(null, null, 2131749480, jl.j(j, kl.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return djb.j1(true, "⭐️ ".concat(jl.j(j, kl.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return xo6.a0(null, null, 2131749480, c.u(j, false));
    }

    public static SpannableStringBuilder o(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        String A = A(j);
        if (A != null) {
            spannableStringBuilder.append((CharSequence) " (~").append((CharSequence) A).append((CharSequence) ")");
        }
        return spannableStringBuilder;
    }

    public static boolean p(TL_stars.StarGift starGift) {
        ArrayList<TL_stars.StarsAmount> arrayList;
        return (!B(starGift) || (arrayList = starGift.resell_amount) == null || arrayList.isEmpty()) ? false : true;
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final h8c h8cVar, final kyc kycVar, final d61 d61Var, final dyc dycVar, final c52 c52Var) {
        kycVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new dyc() { // from class: p98
            @Override // dyc
            public final void a(Object obj, Object obj2) {
                String str;
                TL_stars.StarGiftOnchainSalePayload starGiftOnchainSalePayload = (TL_stars.StarGiftOnchainSalePayload) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                kyc.this.a(Boolean.FALSE);
                boolean z = starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainFixedSalePayload;
                Context context2 = context;
                int i2 = i;
                h8c h8cVar2 = h8cVar;
                d61 d61Var2 = d61Var;
                we5 we5Var = null;
                try {
                    if (z) {
                        TL_stars.TL_payments_starGiftOnchainFixedSalePayload tL_payments_starGiftOnchainFixedSalePayload = (TL_stars.TL_payments_starGiftOnchainFixedSalePayload) starGiftOnchainSalePayload;
                        ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList = tL_payments_starGiftOnchainFixedSalePayload.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            we5 a2 = we5.a(tL_payments_starGiftOnchainFixedSalePayload.messages);
                            ArrayList<TL_stars.TL_payments_starGiftOnchainOfferTxMessage> arrayList2 = tL_payments_starGiftOnchainFixedSalePayload.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                we5 a3 = we5.a(tL_payments_starGiftOnchainFixedSalePayload.gasless_messages);
                                List list = a3.g;
                                if (list == null) {
                                    list = Collections.singletonList(a3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        we5Var = a3;
                                        break;
                                    } else if (((we5) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                a2.f = we5Var;
                            }
                            we5Var = a2;
                        }
                    } else if (starGiftOnchainSalePayload instanceof TL_stars.TL_payments_starGiftOnchainSalePayload) {
                        TL_stars.TL_payments_starGiftOnchainSalePayload tL_payments_starGiftOnchainSalePayload = (TL_stars.TL_payments_starGiftOnchainSalePayload) starGiftOnchainSalePayload;
                        if (!TextUtils.isEmpty(tL_payments_starGiftOnchainSalePayload.nft_address)) {
                            we5Var = new we5(tL_payments_starGiftOnchainSalePayload.nft_address, tL_payments_starGiftOnchainSalePayload.amount, tL_payments_starGiftOnchainSalePayload.payload, null, 3);
                        }
                    }
                    if (we5Var == null) {
                        c52 c52Var2 = c52Var;
                        if (c52Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) c52Var2.a(str)).booleanValue()) {
                            z98.w(context2, i2, h8cVar2, d61Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = we5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(we5Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((we5) it2.next()).e != 3) {
                            z98.v(context2, i2, h8cVar2, d61Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    dycVar.a(we5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    tk4.g(e, true);
                    z98.v(context2, i2, h8cVar2, d61Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, ibb ibbVar, dyc dycVar) {
        TLMethod_payments_buyStarGiftOnchain tLMethod_payments_buyStarGiftOnchain = new TLMethod_payments_buyStarGiftOnchain();
        tLMethod_payments_buyStarGiftOnchain.slug = tL_starGiftUnique.slug;
        tLMethod_payments_buyStarGiftOnchain.expected_amount = j;
        tLMethod_payments_buyStarGiftOnchain.peer = inputPeer;
        tLMethod_payments_buyStarGiftOnchain.message = tL_textWithEntities;
        tLMethod_payments_buyStarGiftOnchain.show_name = z;
        if (ibbVar != null) {
            ibbVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod_payments_buyStarGiftOnchain, new oc((byte) 0), new o((Object) ibbVar, (Object) dycVar, (Object) tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, h8c h8cVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
        String M0 = xo6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749487 : 2131749488, null);
        ef efVar = alertDialog$Builder.a;
        efVar.V = M0;
        efVar.X = str;
        y50.v(null, 2131747393, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, h8c h8cVar, d61 d61Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 13;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = xo6.M0(2131749456, null);
                if (!z && d61Var != null) {
                    d61Var.t(M0, h8cVar).j();
                    break;
                } else {
                    u(context, h8cVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = xo6.M0(2131749458, null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = xo6.M0(f(bool, 2131749509, 2131749508, 2131749508), null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = xo6.M0(f(bool, 2131749498, 2131749497, 2131749497), null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                ht htVar = pq7.v1(i).r4;
                long f = htVar.q.f();
                long f2 = htVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? xo6.M0(2131749500, null) : xo6.a0(null, null, 2131749499, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = xo6.M0(f(bool, 2131749494, 2131749493, 2131749493), null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = xo6.M0(2131742563, null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = xo6.M0(f(bool, 2131749496, 2131749495, 2131749495), null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = xo6.M0(2131749489, null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = xo6.M0(2131749484, null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = xo6.M0(2131749490, null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = xo6.M0(2131749486, null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = xo6.M0(f(bool, 2131749511, 2131749510, 2131749510), null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = xo6.M0(2131749485, null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = xo6.M0(f(bool, 2131749505, 2131749504, 2131749505), null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = xo6.M0(f(bool, 2131749507, 2131749506, 2131749506), null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = xo6.M0(2131749503, null);
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = xo6.M0(f(bool, 2131749492, 2131749491, 2131749491), null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, context);
                String M02 = xo6.M0(2131749367, null);
                ef efVar = alertDialog$Builder.a;
                efVar.V = M02;
                efVar.X = xo6.M0(f(bool, 2131749483, 2131749482, 2131749482), null);
                alertDialog$Builder.g(xo6.M0(2131752532, null), null);
                alertDialog$Builder.j(xo6.M0(2131749402, null), new ft7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = xo6.M0(f(bool, 2131749502, 2131749501, 2131749501), null);
                z = false;
                if (!z) {
                }
                u(context, h8cVar, M0, bool);
                break;
            default:
                if (d61Var == null) {
                    d61.c0(str);
                    break;
                } else {
                    d61Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, h8c h8cVar, d61 d61Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, h8cVar, d61Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, cbb cbbVar) {
        cn.g3(new r98((Object) cbbVar, (Object) starGift, (Object) str, (byte) 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, h8c h8cVar, d61 d61Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, h8cVar, d61Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, h8cVar, xo6.a0(null, null, 2131749288, j != 0 ? km3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (d61Var == null) {
                            u(context, h8cVar, xo6.M0(2131749287, null), null);
                            break;
                        } else {
                            xyb.v(null, 2131749287, d61Var, h8cVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, h8cVar, xo6.M0(2131749289, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, h8cVar, xo6.M0(2131749283, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, h8cVar, xo6.M0(2131749284, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, h8cVar, xo6.M0(2131749285, null), null);
                        break;
                    default:
                        v(context, i, h8cVar, d61Var, str, null);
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

    public static void z(int i, String str, boolean z, st2 st2Var) {
        if (!TextUtils.isEmpty(str)) {
            cn.h3(new f51(i, 0, st2Var, str, z), c[0]);
        } else if (st2Var != null) {
            st2Var.a(Boolean.FALSE);
        }
    }
}

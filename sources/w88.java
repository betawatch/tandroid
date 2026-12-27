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
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class w88 {
    public static final HashMap a = new HashMap();
    public static final int[] b = {3000, 3000, 4000, 5000, 10000, 15000, 30000, 60000};
    public static final int[] c = {5000, 10000, 15000, 30000, 60000, 120000, 180000, 300000};

    public static String A(long j) {
        double f = hl.j(j, il.b).f();
        if (f <= 0.0d) {
            return null;
        }
        vk0.h();
        return vk0.f("USD", 2, (long) (f * 100.0d), false);
    }

    public static boolean B(TL_stars.StarGift starGift) {
        if (!(starGift instanceof TL_stars.TL_starGiftUnique)) {
            return false;
        }
        TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) starGift;
        return tL_starGiftUnique.onchain_sale || tL_starGiftUnique.fixed_sale;
    }

    public static void a(v78 v78Var, String str, TL_stars.StarGiftAttribute starGiftAttribute) {
        if (starGiftAttribute == null) {
            return;
        }
        Integer[] numArr = new Integer[1];
        String y1 = hdb.y1(starGiftAttribute.rarity, numArr);
        nld nldVar = v78Var.X1;
        String str2 = starGiftAttribute.name;
        if (TextUtils.isEmpty(y1)) {
            y1 = null;
        }
        nldVar.f(str, str2, y1, null, numArr[0]);
    }

    public static void b(v78 v78Var, TL_stars.StarGift starGift) {
        TL_stars.starGiftAttributeModel stargiftattributemodel = (TL_stars.starGiftAttributeModel) tfb.i(starGift.attributes, TL_stars.starGiftAttributeModel.class);
        TL_stars.starGiftAttributePattern stargiftattributepattern = (TL_stars.starGiftAttributePattern) tfb.i(starGift.attributes, TL_stars.starGiftAttributePattern.class);
        TL_stars.starGiftAttributeBackdrop stargiftattributebackdrop = (TL_stars.starGiftAttributeBackdrop) tfb.i(starGift.attributes, TL_stars.starGiftAttributeBackdrop.class);
        a(v78Var, oo6.M0(2131750267, null), stargiftattributemodel);
        a(v78Var, oo6.M0(2131750260, null), stargiftattributepattern);
        a(v78Var, oo6.M0(2131750268, null), stargiftattributebackdrop);
    }

    public static void c(v78 v78Var, long j, int i, bqd bqdVar) {
        nld nldVar = v78Var.X1;
        if (i < 0) {
            return;
        }
        if (i > 0) {
            nldVar.g(oo6.M0(2131749436, null), TextUtils.concat(l(r(i, j)), " ", v71.b(i(i), null, bqdVar, null)), null, null);
        }
        nldVar.g(oo6.M0(2131749393, null), l(j - r(i, j)), null, null);
    }

    public static void d(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final bqd bqdVar, final ege egeVar, final w51 w51Var, final Runnable runnable, final Runnable runnable2, final e89 e89Var, final v9b v9bVar) {
        if (tL_starGiftUnique == null || TextUtils.isEmpty(tL_starGiftUnique.slug)) {
            return;
        }
        final long e = aee.h(i).e();
        long j2 = (j == 0 || j == e) ? 0L : j;
        TLRPC.InputPeer n1 = j2 != 0 ? wp7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            final c F = c.F(i);
            if (F.e == null) {
                egeVar.a(Boolean.TRUE);
                Runnable runnable3 = new Runnable() { // from class: v88
                    @Override // java.lang.Runnable
                    public final void run() {
                        Boolean bool = Boolean.FALSE;
                        ege egeVar2 = ege.this;
                        egeVar2.a(bool);
                        TL_wallet.WalletState walletState = F.e;
                        w51 w51Var2 = w51Var;
                        if (walletState != null) {
                            w88.d(context, i, tL_starGiftUnique, j, tL_textWithEntities, z, bqdVar, egeVar2, w51Var2, runnable, runnable2, e89Var, v9bVar);
                        } else if (w51Var2 != null) {
                            w51Var2.Z(null).j();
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
            final long j3 = tL_starGiftUnique.getResellAmount(il.b).b;
            TLRPC.InputPeer inputPeer = n1;
            long C = F.C();
            if (C < j3 && md5.c(i)) {
                egeVar.a(Boolean.TRUE);
                m88 m88Var = new m88(egeVar, C, j3, context, i, bqdVar, tL_starGiftUnique, j, tL_textWithEntities, z, w51Var, runnable, runnable2, e89Var, v9bVar);
                boolean z2 = z31.a;
                i35 i35Var = new i35((Object) m88Var, (byte) 4);
                add addVar = new add();
                addVar.ton = true;
                addVar.peer = new TLRPC.TL_inputPeerSelf();
                ConnectionsManager.getInstance(i).sendRequest(addVar, new dd5(i35Var, (byte) 0));
                return;
            }
            if (v78.U0(context, i, bqdVar, j3, 2131749475)) {
                ibd ibdVar = new ibd();
                ibdVar.slug = tL_starGiftUnique.slug;
                ibdVar.expected_amount = j3;
                ibdVar.peer = inputPeer;
                ibdVar.message = tL_textWithEntities;
                ibdVar.show_name = z;
                final String j4 = j(tL_starGiftUnique);
                final long j5 = j2;
                final g88 g88Var = new g88(context, i, tL_starGiftUnique, j3, bqdVar, egeVar, w51Var, j, tL_textWithEntities, z, runnable, runnable2, e89Var, v9bVar);
                s(context, i, ibdVar, Boolean.valueOf(tL_starGiftUnique.fixed_sale), bqdVar, egeVar, w51Var, new xfe() { // from class: h88
                    @Override // xfe
                    public final void a(Object obj, Object obj2) {
                        String str;
                        oe5 oe5Var = (oe5) obj;
                        Boolean bool = (Boolean) obj2;
                        boolean booleanValue = bool.booleanValue();
                        long j6 = j3;
                        if (!booleanValue && oe5Var.b != j6) {
                            g88Var.run();
                            return;
                        }
                        oe5Var.h = new TL_wallet.walletOnchainGiftActionBuy();
                        long j7 = oe5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        oe5Var.i = tL_starGiftUnique2;
                        Context context2 = context;
                        final int i2 = i;
                        bqd bqdVar2 = bqdVar;
                        v78 v78Var = new v78(context2, i2, tL_starGiftUnique2, bqdVar2);
                        String M0 = oo6.M0(2131749523, null);
                        int i3 = bool.booleanValue() ? 2131749524 : 2131749525;
                        String a0 = oo6.a0(null, null, 2131749483, hl.j(j6, il.b).d());
                        final String str2 = j4;
                        v78Var.c1(an.X2(oo6.a0(null, null, i3, str2, a0)), M0);
                        String M02 = oo6.M0(2131749396, null);
                        SpannableStringBuilder o = w88.o(j6);
                        nld nldVar = v78Var.X1;
                        nldVar.g(M02, o, null, null);
                        if (j7 > j6) {
                            nldVar.g(oo6.M0(2131749401, null), w88.l(j7 - j6), null, null);
                        }
                        final long j8 = j5;
                        if (j8 != 0) {
                            nldVar.g(oo6.M0(2131742462, null), cm3.k(i2, j8), null, null);
                            TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str = null;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                hh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str = null;
                                nldVar.g(oo6.M0(2131748242, null), o24.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            str = null;
                            nldVar.g(oo6.M0(2131749393, null), str2, null, null);
                        }
                        w88.b(v78Var, tL_starGiftUnique2);
                        v78Var.Z0(oo6.M0(2131749526, str));
                        v78Var.o2 = 2131749475;
                        v78Var.a1(oe5Var);
                        Runnable runnable4 = runnable;
                        final v9b v9bVar2 = v9bVar;
                        cg cgVar = new cg(runnable4, tL_starGiftUnique2, j8, str2, i2, v9bVar2);
                        final e89 e89Var2 = e89Var;
                        final Runnable runnable5 = runnable2;
                        final long j9 = e;
                        v78Var.Y0(cgVar, new ege() { // from class: i88
                            @Override // ege
                            public final void a(Object obj3) {
                                boolean booleanValue2 = ((Boolean) obj3).booleanValue();
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                String str3 = str2;
                                v9b v9bVar3 = v9bVar2;
                                if (!booleanValue2) {
                                    e89 e89Var3 = e89.this;
                                    if (e89Var3 != null) {
                                        e89Var3.run();
                                    }
                                    w88.x(tL_starGiftUnique3, oo6.a0(null, null, 2131749484, str3), v9bVar3);
                                    return;
                                }
                                runnable5.run();
                                int i4 = i2;
                                tfb.v(i4, false).O(tL_starGiftUnique3.slug);
                                long j10 = j8;
                                if (j10 != 0) {
                                    tfb.v(i4, false).M(j10);
                                    w88.x(tL_starGiftUnique3, oo6.a0(null, null, 2131749527, str3, cm3.r(i4, j10)), v9bVar3);
                                    return;
                                }
                                tfb.v(i4, false).M(j9);
                                c F2 = c.F(i4);
                                String str4 = tL_starGiftUnique3.gift_address;
                                nd5 nd5Var = F2.C;
                                an.r(nd5Var);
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
                                    an.i3(nd5Var, jArr[i5]);
                                }
                                w88.x(tL_starGiftUnique3, oo6.a0(null, null, 2131749528, str3), v9bVar3);
                            }
                        }, new j88(context2, i2, bqdVar2, v78Var, bool, (byte) 0));
                        v78Var.show();
                    }
                }, new u42(g88Var, (byte) 6));
            }
        }
    }

    public static void e(final Context context, final int i, final TL_stars.TL_starGiftUnique tL_starGiftUnique, final long j, final TLRPC.TL_textWithEntities tL_textWithEntities, final boolean z, final bqd bqdVar, final aab aabVar, final w51 w51Var, final bab babVar, final cab cabVar) {
        if (TextUtils.isEmpty(tL_starGiftUnique.slug) || j < 0) {
            return;
        }
        final long e = aee.h(i).e();
        final long j2 = (j == 0 || j == e) ? 0L : j;
        final TLRPC.InputPeer n1 = j2 != 0 ? wp7.w1(i).n1(j2) : null;
        if (j2 == 0 || n1 != null) {
            String str = tL_starGiftUnique.slug;
            HashMap hashMap = a;
            Long l = (Long) hashMap.get(i + "_" + str);
            if (l != null) {
                if (SystemClock.elapsedRealtime() - l.longValue() <= 600000) {
                    u(context, bqdVar, oo6.M0(2131749289, null), null);
                    return;
                }
                hashMap.remove(i + "_" + str);
            }
            final long a2 = tL_starGiftUnique.getResellAmount(il.a).a();
            final String j3 = j(tL_starGiftUnique);
            t(i, tL_starGiftUnique, n1, tL_textWithEntities, z, 0L, aabVar, new xfe() { // from class: p88
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r10v16 */
                /* JADX WARN: Type inference failed for: r10v4 */
                /* JADX WARN: Type inference failed for: r10v5, types: [gr2[], java.lang.String, mld[], u71[]] */
                /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.String, mld[], u71[]] */
                @Override // xfe
                public final void a(Object obj, Object obj2) {
                    String str2;
                    String str3;
                    ?? r10;
                    String a0;
                    char c2;
                    String str4;
                    oe5 oe5Var = (oe5) obj;
                    TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                    final Context context2 = context;
                    final int i2 = i;
                    final bqd bqdVar2 = bqdVar;
                    final w51 w51Var2 = w51Var;
                    final long j4 = j2;
                    if (oe5Var == null) {
                        w88.y(context2, i2, bqdVar2, w51Var2, tL_error, j4);
                        return;
                    }
                    if (v78.U0(context2, i2, bqdVar2, oe5Var.b, 2131749475)) {
                        final long j5 = oe5Var.b;
                        final TL_stars.TL_starGiftUnique tL_starGiftUnique2 = tL_starGiftUnique;
                        final v78 v78Var = new v78(context2, i2, tL_starGiftUnique2, bqdVar2);
                        long j6 = a2;
                        String H = oo6.H(',', "Stars", (int) j6);
                        String a02 = oo6.a0(null, null, 2131749483, hl.j(j5, il.b).d());
                        String M0 = oo6.M0(2131749293, null);
                        String str5 = j3;
                        if (j4 != 0) {
                            Object[] objArr = {str5, H, a02, cm3.r(i2, j4)};
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = oo6.a0(null, null, 2131749294, objArr);
                        } else {
                            str2 = a02;
                            str3 = H;
                            r10 = 0;
                            a0 = oo6.a0(null, null, 2131749295, str5, str3, str2);
                        }
                        v78Var.c1(an.X2(a0), M0);
                        String M02 = oo6.M0(2131749396, r10);
                        SpannableStringBuilder j1 = xhb.j1(false, "⭐️ ".concat(oo6.E(j6, ',')), 0.8f, r10);
                        nld nldVar = v78Var.X1;
                        nldVar.g(M02, j1, r10, r10);
                        nldVar.g(oo6.M0(2131749282, r10), w88.o(j5), r10, r10);
                        final TLRPC.TL_textWithEntities tL_textWithEntities2 = tL_textWithEntities;
                        if (j4 != 0) {
                            nldVar.g(oo6.M0(2131742462, r10), cm3.k(i2, j4), r10, r10);
                            if (tL_textWithEntities2 == null || TextUtils.isEmpty(tL_textWithEntities2.text)) {
                                str4 = null;
                                c2 = 0;
                            } else {
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_textWithEntities2.text);
                                hh7.b(spannableStringBuilder, tL_textWithEntities2.entities, false, false, false, false, 0);
                                str4 = null;
                                c2 = 0;
                                nldVar.g(oo6.M0(2131748242, null), o24.m(spannableStringBuilder, null, false, null, 0), null, null);
                            }
                        } else {
                            ?? r12 = r10;
                            c2 = 0;
                            nldVar.g(oo6.M0(2131749393, r12), str5, r12, r12);
                            str4 = r12;
                        }
                        w88.b(v78Var, tL_starGiftUnique2);
                        Object[] objArr2 = new Object[1];
                        objArr2[c2] = str3;
                        v78Var.b1(oo6.a0(str4, str4, 2131749285, objArr2));
                        Object[] objArr3 = new Object[1];
                        objArr3[c2] = str2;
                        v78Var.Z0(oo6.a0(str4, str4, 2131749283, objArr3));
                        v78Var.o2 = 2131749475;
                        v78Var.a1(oe5Var);
                        final TLRPC.InputPeer inputPeer = n1;
                        final boolean z2 = z;
                        final long j7 = j;
                        final aab aabVar2 = aabVar;
                        final bab babVar2 = babVar;
                        final cab cabVar2 = cabVar;
                        v78Var.w2 = new ege() { // from class: q88
                            @Override // ege
                            public final void a(Object obj3) {
                                long j8 = j5;
                                v78 v78Var2 = v78Var;
                                TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                Context context3 = context2;
                                int i3 = i2;
                                long j9 = j7;
                                TLRPC.TL_textWithEntities tL_textWithEntities3 = tL_textWithEntities2;
                                boolean z3 = z2;
                                w88.t(i3, tL_starGiftUnique3, inputPeer, tL_textWithEntities3, z3, j8, null, new m88(j8, (ege) obj3, v78Var2, tL_starGiftUnique3, context3, i3, j9, tL_textWithEntities3, z3, bqdVar2, aabVar2, w51Var2, babVar2, cabVar2, j4));
                            }
                        };
                        final long j8 = e;
                        v78Var.Y0(new ig2(i2, tL_starGiftUnique2, j4, j8, babVar2, str5, (byte) 6), new jt2(i2, tL_starGiftUnique2, str5, cabVar2, (byte) 4), new ege() { // from class: s88
                            @Override // ege
                            public final void a(Object obj3) {
                                String str6 = (String) obj3;
                                boolean equals = "WALLET_SEND_UNCERTAIN".equals(str6);
                                int i3 = i2;
                                long j9 = j4;
                                if (equals) {
                                    TL_stars.TL_starGiftUnique tL_starGiftUnique3 = tL_starGiftUnique2;
                                    w88.q(i3, tL_starGiftUnique3.slug, true);
                                    String str7 = tL_starGiftUnique3.slug;
                                    long j10 = j9 != 0 ? j9 : j8;
                                    q28 f = q28.f(i3);
                                    r88 r88Var = new r88(new m28[]{r5}, f);
                                    u88 u88Var = new u88(str7, i3, j10, r88Var);
                                    f.a(u88Var, 1);
                                    an.i3(r88Var, 600000L);
                                }
                                w88.y(context2, i3, bqdVar2, v78Var.j(), str6, j9);
                            }
                        });
                        v78Var.show();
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
        ft ftVar = wp7.w1(i).r4;
        return ftVar.y.f && ftVar.C0.f && tL_starGiftUnique.getResellAmount(il.a).a() > 0;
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
        return cz6.l(starGift.num, ',', sb);
    }

    public static String k(long j) {
        return oo6.a0(null, null, 2131749483, hl.j(j, il.b).d());
    }

    public static SpannableStringBuilder l(long j) {
        return xhb.j1(true, "⭐️ ".concat(hl.j(j, il.b).d()), 0.8f, null);
    }

    public static SpannableStringBuilder m(long j) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(l(j));
        spannableStringBuilder.setSpan(new StrikethroughSpan(), TextUtils.indexOf((CharSequence) spannableStringBuilder, ' ') + 1, spannableStringBuilder.length(), 33);
        return spannableStringBuilder;
    }

    public static String n(long j) {
        return oo6.a0(null, null, 2131749483, c.u(j, false));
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

    public static void s(final Context context, final int i, TLMethod tLMethod, final Boolean bool, final bqd bqdVar, final ege egeVar, final w51 w51Var, final xfe xfeVar, final u42 u42Var) {
        egeVar.a(Boolean.TRUE);
        ConnectionsManager.getInstance(i).sendRequestTyped(tLMethod, new oc((byte) 0), new xfe() { // from class: n88
            @Override // xfe
            public final void a(Object obj, Object obj2) {
                String str;
                mnc mncVar = (mnc) obj;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                ege.this.a(Boolean.FALSE);
                boolean z = mncVar instanceof nnc;
                Context context2 = context;
                int i2 = i;
                bqd bqdVar2 = bqdVar;
                w51 w51Var2 = w51Var;
                oe5 oe5Var = null;
                try {
                    if (z) {
                        nnc nncVar = (nnc) mncVar;
                        ArrayList<lnc> arrayList = nncVar.messages;
                        if (arrayList != null && !arrayList.isEmpty()) {
                            oe5 b2 = oe5.b(nncVar.messages);
                            ArrayList<lnc> arrayList2 = nncVar.gasless_messages;
                            if (arrayList2 != null && !arrayList2.isEmpty()) {
                                oe5 b3 = oe5.b(nncVar.gasless_messages);
                                List list = b3.g;
                                if (list == null) {
                                    list = Collections.singletonList(b3);
                                }
                                Iterator it = list.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        oe5Var = b3;
                                        break;
                                    } else if (((oe5) it.next()).e != 3) {
                                        break;
                                    }
                                }
                                b2.f = oe5Var;
                            }
                            oe5Var = b2;
                        }
                    } else if (mncVar instanceof onc) {
                        onc oncVar = (onc) mncVar;
                        if (!TextUtils.isEmpty(oncVar.nft_address)) {
                            oe5Var = new oe5(oncVar.nft_address, oncVar.amount, oncVar.payload, null, 3);
                        }
                    }
                    if (oe5Var == null) {
                        u42 u42Var2 = u42Var;
                        if (u42Var2 == null || tL_error == null || (str = tL_error.text) == null || !((Boolean) u42Var2.a(str)).booleanValue()) {
                            w88.w(context2, i2, bqdVar2, w51Var2, tL_error, bool);
                            return;
                        }
                        return;
                    }
                    List list2 = oe5Var.g;
                    if (list2 == null) {
                        list2 = Collections.singletonList(oe5Var);
                    }
                    Iterator it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((oe5) it2.next()).e != 3) {
                            w88.v(context2, i2, bqdVar2, w51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                            return;
                        }
                    }
                    xfeVar.a(oe5Var, Boolean.valueOf(z));
                } catch (Exception e) {
                    lk4.g(e, true);
                    w88.v(context2, i2, bqdVar2, w51Var2, "WALLET_UNSUPPORTED_SEND_MODE", Boolean.valueOf(z));
                }
            }
        });
    }

    public static void t(int i, TL_stars.TL_starGiftUnique tL_starGiftUnique, TLRPC.InputPeer inputPeer, TLRPC.TL_textWithEntities tL_textWithEntities, boolean z, long j, aab aabVar, xfe xfeVar) {
        ibd ibdVar = new ibd();
        ibdVar.slug = tL_starGiftUnique.slug;
        ibdVar.expected_amount = j;
        ibdVar.peer = inputPeer;
        ibdVar.message = tL_textWithEntities;
        ibdVar.show_name = z;
        if (aabVar != null) {
            aabVar.a(Boolean.TRUE);
        }
        ConnectionsManager.getInstance(i).sendRequestTyped(ibdVar, new oc((byte) 0), new o((Object) aabVar, (Object) xfeVar, (Object) tL_starGiftUnique, (byte) 25), 2);
    }

    public static void u(Context context, bqd bqdVar, String str, Boolean bool) {
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
        String M0 = oo6.M0(bool == null ? R.string.AppName : bool.booleanValue() ? 2131749490 : 2131749491, null);
        df dfVar = alertDialog$Builder.a;
        dfVar.V = M0;
        dfVar.X = str;
        w50.v(null, 2131747396, alertDialog$Builder, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0296 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(Context context, int i, bqd bqdVar, w51 w51Var, String str, Boolean bool) {
        byte b2;
        boolean z;
        String M0;
        str.getClass();
        b2 = 13;
        z = true;
        switch (str) {
            case "STARGIFT_ONCHAIN_OFFER_INTENT_CONFLICT":
                M0 = oo6.M0(2131749459, null);
                if (!z && w51Var != null) {
                    w51Var.t(M0, bqdVar).j();
                    break;
                } else {
                    u(context, bqdVar, M0, bool);
                    break;
                }
            case "STARGIFT_ONCHAIN_OFFER_ALREADY_ACTIVE":
                M0 = oo6.M0(2131749461, null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_ITEM_NOT_FOUND":
            case "STARGIFT_ONCHAIN_NOT_FOR_SALE":
                M0 = oo6.M0(f(bool, 2131749512, 2131749511, 2131749511), null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_ACTIVE":
                M0 = oo6.M0(f(bool, 2131749501, 2131749500, 2131749500), null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_PRICE_INVALID":
                ft ftVar = wp7.w1(i).r4;
                long f = ftVar.q.f();
                long f2 = ftVar.r.f();
                M0 = (f <= 0 || f2 <= f) ? oo6.M0(2131749503, null) : oo6.a0(null, null, 2131749502, n(f), n(f2));
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_INACTIVE":
                M0 = oo6.M0(f(bool, 2131749497, 2131749496, 2131749496), null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "WALLET_UNLOCK_FAILED":
            case "LOCAL_STORAGE_ERROR":
                M0 = oo6.M0(2131742566, null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SALE_DISABLED":
                M0 = oo6.M0(f(bool, 2131749499, 2131749498, 2131749498), null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "WALLET_SEND_UNCERTAIN":
                M0 = oo6.M0(2131749492, null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "WALLET_CREATING":
                M0 = oo6.M0(2131749487, null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "WALLET_SEND_FAILED":
            case "WALLET_TRANSFER_SEND_FAILED":
                M0 = oo6.M0(2131749493, null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "TRANSACTION_CREATION_FAILED":
                M0 = oo6.M0(2131749489, null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "PEER_INVALID":
                M0 = oo6.M0(f(bool, 2131749514, 2131749513, 2131749513), null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "WALLET_UNSUPPORTED_SEND_MODE":
                M0 = oo6.M0(2131749488, null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_NOT_OWNER":
                M0 = oo6.M0(f(bool, 2131749508, 2131749507, 2131749508), null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "PASSCODE_FAILED":
            case "WALLET_SEND_CANCELLED":
                break;
            case "STARGIFT_ONCHAIN_NOT_MINTED":
                M0 = oo6.M0(f(bool, 2131749510, 2131749509, 2131749509), null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_OFFER_NOT_ACTIVE":
                M0 = oo6.M0(2131749506, null);
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "STARGIFT_ONCHAIN_SELF_PURCHASE":
                M0 = oo6.M0(f(bool, 2131749495, 2131749494, 2131749494), null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            case "WALLET_UNAVAILABLE":
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, bqdVar, context);
                String M02 = oo6.M0(2131749370, null);
                df dfVar = alertDialog$Builder.a;
                dfVar.V = M02;
                dfVar.X = oo6.M0(f(bool, 2131749486, 2131749485, 2131749485), null);
                alertDialog$Builder.g(oo6.M0(2131752532, null), null);
                alertDialog$Builder.j(oo6.M0(2131749405, null), new ns7(b2));
                alertDialog$Builder.o();
                break;
            case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                M0 = oo6.M0(f(bool, 2131749505, 2131749504, 2131749504), null);
                z = false;
                if (!z) {
                }
                u(context, bqdVar, M0, bool);
                break;
            default:
                if (w51Var == null) {
                    w51.c0(str);
                    break;
                } else {
                    w51Var.f0(str, false);
                    break;
                }
        }
    }

    public static void w(Context context, int i, bqd bqdVar, w51 w51Var, TLRPC.TL_error tL_error, Boolean bool) {
        String str;
        if (tL_error == null || (str = tL_error.text) == null) {
            str = "NULL_ERROR";
        }
        v(context, i, bqdVar, w51Var, str, bool);
    }

    public static void x(TL_stars.StarGift starGift, String str, v9b v9bVar) {
        an.h3(new cn7(v9bVar, starGift, str, (byte) 29));
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void y(Context context, int i, bqd bqdVar, w51 w51Var, Object obj, long j) {
        String str;
        String str2;
        if (obj instanceof TLRPC.TL_error) {
            str2 = ((TLRPC.TL_error) obj).text;
        } else {
            if (!(obj instanceof String)) {
                str = null;
                if (str != null) {
                    v(context, i, bqdVar, w51Var, "NULL_ERROR", null);
                    return;
                }
                switch (str) {
                    case "USER_DISALLOWED_STARGIFTS":
                        u(context, bqdVar, oo6.a0(null, null, 2131749291, j != 0 ? cm3.r(i, j) : ""), null);
                        break;
                    case "STARGIFT_NOT_FOUND":
                    case "STARGIFT_RESELL_NOT_ALLOWED":
                        if (w51Var == null) {
                            u(context, bqdVar, oo6.M0(2131749290, null), null);
                            break;
                        } else {
                            uwb.v(null, 2131749290, w51Var, bqdVar);
                            break;
                        }
                    case "STARGIFT_ONCHAIN_SALE_DISABLED":
                        u(context, bqdVar, oo6.M0(2131749292, null), null);
                        break;
                    case "PEER_INVALID":
                        u(context, bqdVar, oo6.M0(2131749286, null), null);
                        break;
                    case "STARGIFT_ONCHAIN_PRICE_CHANGED":
                        u(context, bqdVar, oo6.M0(2131749287, null), null);
                        break;
                    case "STARGIFT_MESSAGE_INVALID":
                        u(context, bqdVar, oo6.M0(2131749288, null), null);
                        break;
                    default:
                        v(context, i, bqdVar, w51Var, str, null);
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

    public static void z(int i, String str, boolean z, jt2 jt2Var) {
        if (!TextUtils.isEmpty(str)) {
            an.i3(new y41(i, 0, jt2Var, str, z), c[0]);
        } else if (jt2Var != null) {
            jt2Var.a(Boolean.FALSE);
        }
    }
}

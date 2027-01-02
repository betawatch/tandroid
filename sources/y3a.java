// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class y3a implements qjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h4a b;

    public /* synthetic */ y3a(h4a h4aVar, byte b) {
        this.a = b;
        this.b = h4aVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // qjf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj, Object obj2) {
        boolean z;
        int i;
        String a0;
        int i2;
        int i3;
        String a02;
        CharSequence I2;
        byte b = this.a;
        h4a h4aVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                cz4 cz4Var = h4aVar.Y1;
                FrameLayout frameLayout = h4aVar.j2;
                boolean z2 = h4aVar.U1;
                boolean z3 = h4aVar.V1;
                cwc cwcVar = h4aVar.W1;
                String str = h4aVar.Z1;
                boolean z4 = h4aVar.R1;
                int i4 = h4aVar.S1;
                rd7 w1 = rd7.w1(i4);
                long j = h4aVar.T1;
                long Q1 = w1.Q1(j);
                arrayList.add(zef.j(-1, h4aVar.b2));
                if (Q1 <= 0) {
                    z = 0;
                    arrayList.add(zef.j(-2, h4aVar.n2));
                    arrayList.add(zef.F(pm.M(12.0f)));
                } else {
                    z = 0;
                }
                if (cwcVar != null) {
                    if (!cwcVar.can_upgrade || z4) {
                        arrayList.add(zef.D(-5, null));
                    } else {
                        arrayList.add(zef.D(-3, null));
                        int i5 = z4 ? 2131749720 : 2131749744;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) cwcVar.upgrade_stars);
                        zef i6 = zef.i(2, oxa.j1(z, md6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.N(h4aVar.l2);
                        arrayList.add(i6);
                        if (z3) {
                            I2 = md6.a0(null, null, j < 0 ? 2131749971 : 2131749970, str);
                        } else if (z2) {
                            I2 = md6.a0(null, null, j < 0 ? 2131749739 : 2131749723, str);
                        } else {
                            if (z4) {
                                a02 = md6.M0(2131749719, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = md6.a0(null, null, j >= 0 ? 2131749722 : 2131749738, str);
                            }
                            I2 = pm.I2(pm.S2(a02, -1, i3, new a4a(h4aVar, (byte) 3), null), true);
                        }
                        zef D = zef.D(-5, I2);
                        D.g = (z2 || z3) ? false : true;
                        arrayList.add(D);
                    }
                    zef i7 = zef.i(1, md6.M0(z4 ? 2131750063 : 2131750068, null));
                    i7.N(h4aVar.k2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750062;
                    } else if (j < 0) {
                        i2 = 2131750067;
                    } else {
                        i = 0;
                        a0 = md6.a0(null, null, 2131750064, str);
                        arrayList.add(zef.D(-6, a0));
                        if (frameLayout != null) {
                            int i8 = cwcVar.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder I22 = pm.I2(pm.S2(md6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new a4a(h4aVar, (byte) 4), null), true);
                            arrayList.add(zef.j(-43, frameLayout));
                            arrayList.add(zef.D(-44, I22));
                        }
                    }
                    a0 = md6.M0(i2, null);
                    i = 0;
                    arrayList.add(zef.D(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (Q1 <= 0) {
                        arrayList.add(zef.D(-3, md6.a0(null, null, 2131749996, str)));
                    }
                    if (cz4Var != null && cz4Var.c != null) {
                        zef i9 = zef.i(3, oxa.j1(false, md6.a0(null, null, 2131749995, Integer.valueOf((int) cz4Var.g())), 0.78f, null));
                        i9.N(h4aVar.m2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(md6.E(nva.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new wef(pm.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(zef.D(-7, TextUtils.concat(oxa.j1(false, md6.V(null, null, 2131749994, spannableStringBuilder), 0.66f, null), " ", pm.J2(pm.S2(md6.M0(2131749993, null), -1, 0, new a4a(h4aVar, (byte) 5), null), true, pm.M(2.6666667f), pm.M(1.0f)))));
                    }
                }
                if (h4aVar.I1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                cwc cwcVar2 = h4aVar.W1;
                d4a d4aVar = h4aVar.n2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            pm.x1(d4aVar);
                            h4aVar.dismiss();
                            d41 V0 = h4aVar.V0();
                            if (V0 != null && cwcVar2 != null && cwcVar2.limited_per_user) {
                                V0.R(vci.b(cwcVar2), pm.X2(md6.H(',', "Gift2PerUserLimit", cwcVar2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        pm.x1(d4aVar);
                        h4aVar.dismiss();
                        nva v = nva.v(h4aVar.S1, false);
                        int i10 = v.a;
                        if (cwcVar2 != null && v.D) {
                            cwcVar2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            hg7 c0 = hg7.c0(i10);
                            c0.a.b(new we7(c0, arrayList2, i11, j2));
                            jq7.f(i10).k(jq7.O3, cwcVar2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = h4aVar.a2;
                    if (runnable != null) {
                        runnable.run();
                    }
                    pm.x1(d4aVar);
                    h4aVar.dismiss();
                }
                h4aVar.i2.setLoading(false);
                break;
        }
    }
}

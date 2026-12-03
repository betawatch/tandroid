// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z9a implements iic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kaa b;

    public /* synthetic */ z9a(kaa kaaVar, byte b) {
        this.a = b;
        this.b = kaaVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01ee  */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v6 */
    @Override // iic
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
        CharSequence E2;
        byte b = this.a;
        kaa kaaVar = this.b;
        switch (b) {
            case 0:
                ArrayList arrayList = (ArrayList) obj;
                xz4 xz4Var = kaaVar.V1;
                FrameLayout frameLayout = kaaVar.g2;
                boolean z2 = kaaVar.R1;
                boolean z3 = kaaVar.S1;
                TL_stars.StarGift starGift = kaaVar.T1;
                String str = kaaVar.W1;
                boolean z4 = kaaVar.O1;
                int i4 = kaaVar.P1;
                yg7 s1 = yg7.s1(i4);
                long j = kaaVar.Q1;
                long M1 = s1.M1(j);
                arrayList.add(bec.j(-1, kaaVar.Y1));
                if (M1 <= 0) {
                    z = 0;
                    arrayList.add(bec.j(-2, kaaVar.k2));
                    arrayList.add(bec.E(ol.M(12.0f)));
                } else {
                    z = 0;
                }
                if (starGift != null) {
                    if (!starGift.can_upgrade || z4) {
                        arrayList.add(bec.C(-5, null));
                    } else {
                        arrayList.add(bec.C(-3, null));
                        int i5 = z4 ? 2131749792 : 2131749816;
                        Object[] objArr = new Object[1];
                        objArr[z] = Integer.valueOf((int) starGift.upgrade_stars);
                        bec i6 = bec.i(2, e5b.b1(z, of6.a0(null, null, i5, objArr), 0.78f, null));
                        i6.M(kaaVar.i2);
                        arrayList.add(i6);
                        if (z3) {
                            E2 = of6.a0(null, null, j < 0 ? 2131750044 : 2131750043, str);
                        } else if (z2) {
                            E2 = of6.a0(null, null, j < 0 ? 2131749811 : 2131749795, str);
                        } else {
                            if (z4) {
                                a02 = of6.M0(2131749791, null);
                                i3 = 0;
                            } else {
                                i3 = 0;
                                a02 = of6.a0(null, null, j >= 0 ? 2131749794 : 2131749810, str);
                            }
                            E2 = ol.E2(ol.O2(a02, -1, i3, new baa(kaaVar, (byte) 2), null), true);
                        }
                        bec C = bec.C(-5, E2);
                        C.g = (z2 || z3) ? false : true;
                        arrayList.add(C);
                    }
                    bec i7 = bec.i(1, of6.M0(z4 ? 2131750136 : 2131750141, null));
                    i7.M(kaaVar.h2);
                    arrayList.add(i7);
                    if (z4) {
                        i2 = 2131750135;
                    } else if (j < 0) {
                        i2 = 2131750140;
                    } else {
                        i = 0;
                        a0 = of6.a0(null, null, 2131750137, str);
                        arrayList.add(bec.C(-6, a0));
                        if (frameLayout != null) {
                            int i8 = starGift.gifts_per_round;
                            Object[] objArr2 = new Object[1];
                            objArr2[i] = Integer.valueOf(i8);
                            SpannableStringBuilder E22 = ol.E2(ol.O2(of6.G(i8, "Gift2AuctionInfoLearnMore2", objArr2), -1, i, new baa(kaaVar, (byte) 3), null), true);
                            arrayList.add(bec.j(-43, frameLayout));
                            arrayList.add(bec.C(-44, E22));
                        }
                    }
                    a0 = of6.M0(i2, null);
                    i = 0;
                    arrayList.add(bec.C(-6, a0));
                    if (frameLayout != null) {
                    }
                } else {
                    if (M1 <= 0) {
                        arrayList.add(bec.C(-3, of6.a0(null, null, 2131750069, str)));
                    }
                    if (xz4Var != null && (xz4Var.c != null || xz4Var.d != null)) {
                        bec i9 = bec.i(3, e5b.b1(false, of6.a0(null, null, 2131750068, Integer.valueOf((int) xz4Var.g())), 0.78f, null));
                        i9.M(kaaVar.j2);
                        arrayList.add(i9);
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(of6.E(b3b.v(i4, false).m().amount, ','));
                        spannableStringBuilder.setSpan(new ydc(ol.o()), 0, spannableStringBuilder.length(), 33);
                        arrayList.add(bec.C(-7, TextUtils.concat(e5b.b1(false, of6.V(null, null, 2131750067, spannableStringBuilder), 0.66f, null), " ", ol.F2(ol.O2(of6.M0(2131750066, null), -1, 0, new baa(kaaVar, (byte) 4), null), true, ol.M(2.6666667f), ol.M(1.0f)))));
                    }
                }
                if (kaaVar.F1) {
                    Collections.reverse(arrayList);
                    break;
                }
                break;
            default:
                String str2 = (String) obj2;
                TL_stars.StarGift starGift2 = kaaVar.T1;
                faa faaVar = kaaVar.k2;
                if (!((Boolean) obj).booleanValue()) {
                    if (!"STARGIFT_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                        if ("STARGIFT_USER_USAGE_LIMITED".equalsIgnoreCase(str2)) {
                            ol.u1(faaVar);
                            kaaVar.dismiss();
                            b41 U0 = kaaVar.U0();
                            if (U0 != null && starGift2 != null && starGift2.limited_per_user) {
                                U0.R(starGift2.getDocument(), ol.T2(of6.H(',', "Gift2PerUserLimit", starGift2.per_user_total))).j();
                                break;
                            }
                        }
                    } else {
                        ol.u1(faaVar);
                        kaaVar.dismiss();
                        b3b v = b3b.v(kaaVar.P1, false);
                        int i10 = v.a;
                        if (starGift2 != null && v.D) {
                            starGift2.availability_remains = 0;
                            ArrayList arrayList2 = v.H;
                            int i11 = v.F;
                            long j2 = v.G;
                            oj7 a03 = oj7.a0(i10);
                            a03.a.c(new zh7(a03, arrayList2, i11, j2));
                            ds7.f(i10).k(ds7.J3, starGift2);
                            break;
                        }
                    }
                } else {
                    Runnable runnable = kaaVar.X1;
                    if (runnable != null) {
                        runnable.run();
                    }
                    ol.u1(faaVar);
                    kaaVar.dismiss();
                }
                kaaVar.f2.setLoading(false);
                break;
        }
    }
}

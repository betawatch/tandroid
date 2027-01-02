// default package

import android.content.Context;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xo8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xo8(lda ldaVar, xj6 xj6Var, int i, byte b) {
        this.a = b;
        this.b = ldaVar;
        this.c = xj6Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:267:0x06b0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        u38 u38Var;
        boolean z;
        boolean z2;
        byte b;
        k71 k71Var;
        ArrayList arrayList;
        String str;
        String str2;
        boolean z3;
        String[] strArr;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z4 = true;
        switch (this.a) {
            case 0:
                cp8 cp8Var = (cp8) this.b;
                ap8 ap8Var = (ap8) this.c;
                synchronized (cp8Var.a) {
                    if (cp8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) cp8Var.d.get(ap8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            if (((bp8) obj).a != null) {
                                yo8 yo8Var = (yo8) cp8Var.c.get(ap8Var);
                                if (yo8Var == null) {
                                    if (cp8Var.a()) {
                                        try {
                                            s36 d = cp8Var.h.a.d(ap8Var.a, ap8Var.b);
                                            d.b();
                                            u38Var = new u38(d, null, false, (byte) 4);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                xc4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            z = false;
                                            u38Var = new u38(null, e, z, (byte) 4);
                                        }
                                    } else {
                                        z = false;
                                        u38Var = new u38(null, cp8Var.n, z, (byte) 4);
                                    }
                                    synchronized (cp8Var.a) {
                                        if (cp8Var.f) {
                                            return;
                                        }
                                        if (yo8Var == null && ((Throwable) u38Var.c) == null) {
                                            cp8Var.d(ap8Var, u38Var);
                                        }
                                        ArrayList arrayList3 = (ArrayList) cp8Var.d.remove(ap8Var);
                                        if (arrayList3 != null) {
                                            int size2 = arrayList3.size();
                                            int i3 = z;
                                            while (i3 < size2) {
                                                Object obj2 = arrayList3.get(i3);
                                                i3++;
                                                bp8 bp8Var = (bp8) obj2;
                                                try {
                                                    zo8 zo8Var = bp8Var.a;
                                                    bp8Var.a = null;
                                                    if (zo8Var != null) {
                                                        zo8Var.a(u38Var);
                                                    }
                                                } catch (LinkageError | RuntimeException e2) {
                                                    try {
                                                        xc4.g(e2, true);
                                                    } catch (LinkageError | RuntimeException unused2) {
                                                    }
                                                }
                                            }
                                            return;
                                        }
                                        return;
                                    }
                                }
                                u38Var = yo8Var.a;
                                z = false;
                                synchronized (cp8Var.a) {
                                }
                            }
                        }
                    }
                    cp8Var.d.remove(ap8Var);
                    return;
                }
            case 1:
                ((PrivacyControlActivity) this.b).Q0((TLObject) this.c);
                return;
            case 2:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.J0();
                    return;
                }
                return;
            case 3:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                ase aseVar = (ase) this.c;
                boolean z5 = !privacySettingsActivity.Z;
                privacySettingsActivity.Z = z5;
                aseVar.setChecked(z5);
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                privacySettingsActivity2.d = (oed) this.c;
                privacySettingsActivity2.J0();
                return;
            case 5:
                ((up8) this.b).getMessagesController().y5(null, ((Long) this.c).longValue());
                return;
            case 6:
                ar8 ar8Var = (ar8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = ar8Var.a;
                int i4 = ar8Var.s;
                int size3 = arrayList4.size();
                ar8Var.s = size3;
                if (i4 != size3 && ar8Var.T != null) {
                    ar8Var.g();
                }
                int size4 = arrayList5.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    xq8 xq8Var = (xq8) arrayList5.get(i5);
                    if (xq8Var.o && !xq8Var.p) {
                        arrayList4.add(xq8Var);
                    } else if (ar8.i(xq8Var.a, arrayList4) == null) {
                        ar8 ar8Var2 = xq8Var.y;
                        float f = ar8Var2.O;
                        RectF rectF = xq8Var.c;
                        RectF rectF2 = xq8Var.f;
                        ec6 ec6Var = xq8Var.r;
                        if (ec6Var != null) {
                            ec6Var.a();
                            xq8Var.t = false;
                            xq8Var.s = false;
                        }
                        xq8Var.o = true;
                        boolean z6 = rectF.left - 1.0f <= f;
                        boolean z7 = rectF.right + 1.0f >= ((float) ar8Var2.getMeasuredWidth()) - f;
                        if (z6 && z7) {
                            z7 = false;
                            z6 = false;
                        }
                        xq8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z6) {
                            rectF2.right = rectF2.left;
                        } else if (z7) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = xq8Var.a;
                            if (b2 == 3 || b2 == 2) {
                                z2 = true;
                                if (ar8Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    xq8Var.e.f(z2, 0.0f);
                                    arrayList4.add(xq8Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            xq8Var.e.f(z2, 0.0f);
                            arrayList4.add(xq8Var);
                        }
                        z2 = true;
                        xq8Var.e.f(z2, 0.0f);
                        arrayList4.add(xq8Var);
                    }
                }
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                ar8Var.invalidate();
                return;
            case 7:
                ar8 ar8Var3 = (ar8) this.b;
                xq8 xq8Var2 = (xq8) this.c;
                zq8 zq8Var = ar8Var3.y;
                byte b3 = xq8Var2.a;
                RectF rectF3 = xq8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((br8) zq8Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b3);
                return;
            case 8:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                qnb qnbVar = (qnb) this.c;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    w8d b22 = profileActivity2.getMessagesController().b2(Long.valueOf(j));
                    profileActivity2.getMessagesController().e0(profileActivity2.i1, b22);
                    if (profileActivity2.I2 != null && b22 != null && d41.a(profileActivity2)) {
                        d41.D(profileActivity2, b22, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(qnbVar)) {
                        profileActivity2.w4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (pm.S1()) {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.i1));
                } else {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().e0(profileActivity2.i1, profileActivity2.getMessagesController().b2(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.M1 = b;
                profileActivity2.finishFragment();
                return;
            case 9:
                oc ocVar = (oc) this.b;
                String str7 = (String) this.c;
                RectF rectF6 = ProfileActivity.o7;
                xzd xzdVar = new xzd();
                xzdVar.provider = str7;
                ConnectionsManager.getInstance(ocVar.a).sendRequestTyped(xzdVar, new mc((byte) 0), new nc(ocVar, (byte) 4));
                return;
            case 10:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((wre) view).setChecked(profileActivity3.w2.f());
                return;
            case 11:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                jlb jlbVar = (jlb) this.c;
                RectF rectF8 = ProfileActivity.o7;
                pm.g("https://" + profileActivity4.getMessagesController().S2 + "/" + lc2.K(false, jlbVar));
                return;
            case 12:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                kjd kjdVar = (kjd) this.c;
                RectF rectF9 = ProfileActivity.o7;
                w31.e();
                i4h.u(profileActivity5.getParentActivity(), kjdVar.url);
                return;
            case 13:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                x72 x72Var = (x72) this.c;
                RectF rectF10 = ProfileActivity.o7;
                u72 u72Var = x72Var.e;
                View A2 = profileActivity6.A2();
                RectF rectF11 = profileActivity6.z6;
                profileActivity6.y6 = vrf.c(u72Var, A2, rectF11) ? rectF11.left : 0.0f;
                profileActivity6.j2();
                return;
            case 14:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF12 = ProfileActivity.o7;
                profileActivity7.I2 = profileActivity7.getMessagesStorage().R(profileActivity7.i1);
                countDownLatch.countDown();
                return;
            case 15:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF13 = ProfileActivity.o7;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                eub eubVar = (eub) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", eubVar.id);
                profileActivity8.presentFragment(new ku1(bundle), true);
                return;
            case 16:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                RectF rectF14 = ProfileActivity.o7;
                if (!zArr2[0] && (k71Var = profileActivity9.M5) != null) {
                    k71Var.run();
                }
                profileActivity9.M5 = null;
                return;
            case 17:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF15 = ProfileActivity.o7;
                profileActivity10.K2 = ((jhd) tLObject).participant;
                return;
            case 18:
                v vVar = (v) this.b;
                xj6 xj6Var = (xj6) this.c;
                ProfileActivity profileActivity11 = ((hs8) vVar.U2).c;
                d41.x(profileActivity11.getParentActivity(), profileActivity11.B5, xj6Var.m(), xj6Var.m() == 1 ? ((krb) xj6Var.n(0)).id : 0L, eve.u0(eve.oj, vVar.K0), eve.u0(eve.qj, vVar.K0)).j();
                return;
            case 19:
                v vVar2 = (v) this.b;
                xj6 xj6Var2 = (xj6) this.c;
                ProfileActivity profileActivity12 = (ProfileActivity) vVar2.U2;
                d41.x(profileActivity12.getParentActivity(), profileActivity12.B5, xj6Var2.m(), xj6Var2.m() == 1 ? ((krb) xj6Var2.n(0)).id : 0L, eve.u0(eve.oj, vVar2.K0), eve.u0(eve.qj, vVar2.K0)).j();
                return;
            case 20:
                ((qt8) this.b).e.presentFragment(ProfileActivity.m3(((Long) this.c).longValue()));
                return;
            case 21:
                e eVar = (e) this.b;
                ave aveVar = (ave) this.c;
                ff1 ff1Var = new ff1(null);
                ff1Var.f = -4;
                ff1Var.e = aveVar;
                eVar.presentFragment(ff1Var);
                return;
            case 22:
                au8 au8Var = (au8) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                au8Var.d.addAll(arrayList6);
                int i6 = au8Var.f;
                rd7.w1(i6).n2 = arrayList6;
                rd7.w1(i6).o2 = au8Var.I;
                if (au8Var.x) {
                    return;
                }
                au8Var.f();
                return;
            case 23:
                au8 au8Var2 = (au8) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList7 = au8Var2.d;
                e eVar2 = au8Var2.e;
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                String str9 = " ";
                String[] split = str8.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i7 = 0; i7 < split.length; i7++) {
                    String S0 = md6.D0().S0(split[i7], true, false);
                    strArr2[i7] = S0;
                    if (S0.equals(split[i7])) {
                        strArr2[i7] = null;
                    }
                }
                int i8 = 0;
                while (true) {
                    zt8[] zt8VarArr = au8Var2.c;
                    if (i8 >= zt8VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str10 = str8;
                        if (au8Var2.I != null) {
                            int size5 = arrayList7.size();
                            int i9 = 0;
                            while (i9 < size5) {
                                ed7 ed7Var = (ed7) arrayList7.get(i9);
                                String str11 = str9 + ed7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i10 = 0;
                                while (true) {
                                    if (i10 < split.length) {
                                        if (split[i10].length() != 0) {
                                            String str12 = split[i10];
                                            int indexOf = str11.indexOf(str9 + str12);
                                            arrayList = arrayList7;
                                            if (indexOf < 0 && (str2 = strArr3[i10]) != null) {
                                                indexOf = str11.indexOf(str9.concat(str2));
                                                str12 = str2;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = new SpannableStringBuilder(ed7Var.a);
                                                }
                                                str = str9;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(eve.k6)), indexOf, str12.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList7;
                                            str = str9;
                                        }
                                        if (spannableStringBuilder != null && i10 == split.length - 1) {
                                            arrayList9.add(ed7Var);
                                            arrayList10.add(spannableStringBuilder);
                                        }
                                        i10++;
                                        arrayList7 = arrayList;
                                        str9 = str;
                                    } else {
                                        arrayList = arrayList7;
                                    }
                                }
                                i9++;
                                arrayList7 = arrayList;
                                str9 = str9;
                            }
                        }
                        pm.h3(new wf7(au8Var2, str10, arrayList8, arrayList9, arrayList10, (byte) 16));
                        return;
                    }
                    zt8 zt8Var = zt8VarArr[i8];
                    if (zt8Var == null) {
                        strArr = strArr2;
                        i = i8;
                        z3 = z4;
                    } else {
                        short s = zt8Var.f;
                        z3 = z4;
                        String str13 = zt8Var.a;
                        String str14 = " " + str13.toLowerCase();
                        strArr = strArr2;
                        i = i8;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i11 = 0;
                        while (i11 < split.length) {
                            if (split[i11].length() != 0) {
                                String str15 = split[i11];
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                int indexOf2 = str14.indexOf(" " + str15);
                                if (indexOf2 >= 0 || (str6 = strArr[i11]) == null) {
                                    str6 = str15;
                                } else {
                                    indexOf2 = str14.indexOf(" ".concat(str6));
                                }
                                if (indexOf2 >= 0) {
                                    String str16 = str6;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3 == null ? new SpannableStringBuilder(str13) : spannableStringBuilder3;
                                    str3 = str14;
                                    str4 = str13;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(eve.k6));
                                    int length = str16.length() + indexOf2;
                                    str5 = str8;
                                    spannableStringBuilder4.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    spannableStringBuilder2 = spannableStringBuilder4;
                                }
                            } else {
                                str3 = str14;
                                str4 = str13;
                                str5 = str8;
                            }
                            if (spannableStringBuilder2 != null && i11 == split.length - 1 && au8.G(au8Var2.f, s)) {
                                if (s == 502) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= 4) {
                                            i12 = -1;
                                        } else if (yhf.h(i12).o()) {
                                            i12++;
                                        }
                                    }
                                    if (i12 < 0) {
                                    }
                                }
                                arrayList8.add(zt8Var);
                                arrayList10.add(spannableStringBuilder2);
                            }
                            i11++;
                            str8 = str5;
                            str14 = str3;
                            str13 = str4;
                        }
                    }
                    i8 = i + 1;
                    z4 = z3;
                    strArr2 = strArr;
                    str8 = str8;
                }
                break;
            case 24:
                ox6 ox6Var = (ox6) this.b;
                ((ArrayList) ox6Var.h).add((fu8) this.c);
                ox6Var.b();
                return;
            case 25:
                cfa cfaVar = (cfa) this.b;
                hxc hxcVar = (hxc) this.c;
                cfaVar.i(new m55((Object) cfaVar, (Object) hxcVar, (byte) 27), hxcVar.title);
                return;
            case 26:
                uv8 uv8Var = (uv8) this.b;
                pm.g((String) this.c);
                d41.b0(uv8Var.a.a).k(false).j();
                return;
            case 27:
                ((vx8) this.b).A((qy9) this.c);
                return;
            case 28:
                e09 e09Var = (e09) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = e09Var.a;
                b5i b5iVar = new b5i();
                b5iVar.a = 256;
                atomicReference.set(new sg0(new wog(context, b5iVar)));
                e09Var.a((k8b) e09Var.f);
                return;
            default:
                ((o7b) ((e09) this.b).c).a((c09) this.c);
                return;
        }
    }

    public /* synthetic */ xo8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

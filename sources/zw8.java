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
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class zw8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zw8(noa noaVar, sp6 sp6Var, int i, byte b) {
        this.a = b;
        this.b = noaVar;
        this.c = sp6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:267:0x06a7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ey3 ey3Var;
        ey3 ey3Var2;
        boolean z;
        byte b;
        c81 c81Var;
        ArrayList arrayList;
        String str;
        String str2;
        boolean z2;
        String[] strArr;
        int i;
        String str3;
        String str4;
        String str5;
        String str6;
        boolean z3 = true;
        switch (this.a) {
            case 0:
                ex8 ex8Var = (ex8) this.b;
                cx8 cx8Var = (cx8) this.c;
                synchronized (ex8Var.a) {
                    if (ex8Var.f) {
                        return;
                    }
                    ArrayList arrayList2 = (ArrayList) ex8Var.d.get(cx8Var);
                    if (arrayList2 != null) {
                        int size = arrayList2.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList2.get(i2);
                            i2++;
                            if (((dx8) obj).a != null) {
                                ax8 ax8Var = (ax8) ex8Var.c.get(cx8Var);
                                if (ax8Var != null) {
                                    ey3Var2 = ax8Var.a;
                                } else {
                                    byte b2 = 26;
                                    if (ex8Var.a()) {
                                        try {
                                            i96 d = ex8Var.h.a.d(cx8Var.a, cx8Var.b);
                                            d.b();
                                            ey3Var = new ey3(d, (Object) null, b2);
                                        } catch (LinkageError | OutOfMemoryError | RuntimeException e) {
                                            try {
                                                ug4.g(e, true);
                                            } catch (LinkageError | RuntimeException unused) {
                                            }
                                            ey3Var = new ey3((Object) null, e, b2);
                                        }
                                        synchronized (ex8Var.a) {
                                            if (ex8Var.f) {
                                                return;
                                            }
                                            if (ax8Var == null && ((Throwable) ey3Var.c) == null) {
                                                ex8Var.d(cx8Var, ey3Var);
                                            }
                                            ArrayList arrayList3 = (ArrayList) ex8Var.d.remove(cx8Var);
                                            if (arrayList3 != null) {
                                                int size2 = arrayList3.size();
                                                int i3 = 0;
                                                while (i3 < size2) {
                                                    Object obj2 = arrayList3.get(i3);
                                                    i3++;
                                                    dx8 dx8Var = (dx8) obj2;
                                                    try {
                                                        bx8 bx8Var = dx8Var.a;
                                                        dx8Var.a = null;
                                                        if (bx8Var != null) {
                                                            bx8Var.c(ey3Var);
                                                        }
                                                    } catch (LinkageError | RuntimeException e2) {
                                                        try {
                                                            ug4.g(e2, true);
                                                        } catch (LinkageError | RuntimeException unused2) {
                                                        }
                                                    }
                                                }
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    ey3Var2 = new ey3((Object) null, ex8Var.n, b2);
                                }
                                ey3Var = ey3Var2;
                                synchronized (ex8Var.a) {
                                }
                            }
                        }
                    }
                    ex8Var.d.remove(cx8Var);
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
                privacySettingsActivity.d = (j6d) this.c;
                privacySettingsActivity.J0();
                return;
            case 4:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) this.b;
                tie tieVar = (tie) this.c;
                boolean z4 = !privacySettingsActivity2.Z;
                privacySettingsActivity2.Z = z4;
                tieVar.setChecked(z4);
                return;
            case 5:
                ((xx8) this.b).getMessagesController().y5(null, ((Long) this.c).longValue());
                return;
            case 6:
                dz8 dz8Var = (dz8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                ArrayList arrayList5 = dz8Var.a;
                int i4 = dz8Var.s;
                int size3 = arrayList4.size();
                dz8Var.s = size3;
                if (i4 != size3 && dz8Var.T != null) {
                    dz8Var.g();
                }
                int size4 = arrayList5.size();
                for (int i5 = 0; i5 < size4; i5++) {
                    az8 az8Var = (az8) arrayList5.get(i5);
                    if (az8Var.o && !az8Var.p) {
                        arrayList4.add(az8Var);
                    } else if (dz8.i(az8Var.a, arrayList4) == null) {
                        dz8 dz8Var2 = az8Var.y;
                        float f = dz8Var2.O;
                        RectF rectF = az8Var.c;
                        RectF rectF2 = az8Var.f;
                        uh6 uh6Var = az8Var.r;
                        if (uh6Var != null) {
                            uh6Var.a();
                            az8Var.t = false;
                            az8Var.s = false;
                        }
                        az8Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f;
                        boolean z6 = rectF.right + 1.0f >= ((float) dz8Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        az8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b3 = az8Var.a;
                            if (b3 == 3 || b3 == 2) {
                                z = true;
                                if (dz8Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    az8Var.e.f(z, 0.0f);
                                    arrayList4.add(az8Var);
                                }
                            } else {
                                z = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            az8Var.e.f(z, 0.0f);
                            arrayList4.add(az8Var);
                        }
                        z = true;
                        az8Var.e.f(z, 0.0f);
                        arrayList4.add(az8Var);
                    }
                }
                arrayList5.clear();
                arrayList5.addAll(arrayList4);
                dz8Var.invalidate();
                return;
            case 7:
                dz8 dz8Var3 = (dz8) this.b;
                az8 az8Var2 = (az8) this.c;
                cz8 cz8Var = dz8Var3.y;
                byte b4 = az8Var2.a;
                RectF rectF3 = az8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((ez8) cz8Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b4);
                return;
            case 8:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    k2d b22 = profileActivity2.getMessagesController().b2(Long.valueOf(j));
                    profileActivity2.getMessagesController().e0(profileActivity2.i1, b22);
                    if (profileActivity2.I2 != null && b22 != null && v41.a(profileActivity2)) {
                        v41.D(profileActivity2, b22, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.w4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (nm.S1()) {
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
                nc ncVar = (nc) this.b;
                String str7 = (String) this.c;
                RectF rectF6 = ProfileActivity.o7;
                qqd qqdVar = new qqd();
                qqdVar.provider = str7;
                ConnectionsManager.getInstance(ncVar.a).sendRequestTyped(qqdVar, new lc((byte) 0), new mc(ncVar, (byte) 4));
                return;
            case 10:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((pie) view).setChecked(profileActivity3.w2.f());
                return;
            case 11:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                bxb bxbVar = (bxb) this.c;
                RectF rectF8 = ProfileActivity.o7;
                nm.g("https://" + profileActivity4.getMessagesController().S2 + "/" + qe2.K(bxbVar, false));
                return;
            case 12:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                dbd dbdVar = (dbd) this.c;
                RectF rectF9 = ProfileActivity.o7;
                o41.e();
                f21.u(profileActivity5.getParentActivity(), dbdVar.url);
                return;
            case 13:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                v92 v92Var = (v92) this.c;
                RectF rectF10 = ProfileActivity.o7;
                s92 s92Var = v92Var.e;
                View A2 = profileActivity6.A2();
                RectF rectF11 = profileActivity6.z6;
                profileActivity6.y6 = tjf.c(s92Var, A2, rectF11) ? rectF11.left : 0.0f;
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
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new yv1(bundle), true);
                return;
            case 16:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.o7;
                profileActivity9.K2 = ((e9d) tLObject).participant;
                return;
            case 17:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                RectF rectF15 = ProfileActivity.o7;
                if (!zArr2[0] && (c81Var = profileActivity10.M5) != null) {
                    c81Var.run();
                }
                profileActivity10.M5 = null;
                return;
            case 18:
                l09 l09Var = (l09) this.b;
                sp6 sp6Var = (sp6) this.c;
                ProfileActivity profileActivity11 = l09Var.T2.c;
                v41.x(profileActivity11.getParentActivity(), profileActivity11.B5, sp6Var.m(), sp6Var.m() == 1 ? ((g0c) sp6Var.n(0)).id : 0L, yle.u0(yle.oj, l09Var.K0), yle.u0(yle.qj, l09Var.K0)).j();
                return;
            case 19:
                z09 z09Var = (z09) this.b;
                sp6 sp6Var2 = (sp6) this.c;
                ProfileActivity profileActivity12 = z09Var.T2;
                v41.x(profileActivity12.getParentActivity(), profileActivity12.B5, sp6Var2.m(), sp6Var2.m() == 1 ? ((g0c) sp6Var2.n(0)).id : 0L, yle.u0(yle.oj, z09Var.K0), yle.u0(yle.qj, z09Var.K0)).j();
                return;
            case 20:
                ((z19) this.b).e.presentFragment(ProfileActivity.m3(((Long) this.c).longValue()));
                return;
            case 21:
                e eVar = (e) this.b;
                ule uleVar = (ule) this.c;
                ag1 ag1Var = new ag1(null);
                ag1Var.f = -4;
                ag1Var.e = uleVar;
                eVar.presentFragment(ag1Var);
                return;
            case 22:
                j29 j29Var = (j29) this.b;
                ArrayList arrayList6 = (ArrayList) this.c;
                j29Var.d.addAll(arrayList6);
                int i6 = j29Var.f;
                mk7.w1(i6).n2 = arrayList6;
                mk7.w1(i6).o2 = j29Var.I;
                if (j29Var.x) {
                    return;
                }
                j29Var.f();
                return;
            case 23:
                j29 j29Var2 = (j29) this.b;
                String str8 = (String) this.c;
                ArrayList arrayList7 = j29Var2.d;
                e eVar2 = j29Var2.e;
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                ArrayList arrayList10 = new ArrayList();
                String str9 = " ";
                String[] split = str8.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i7 = 0; i7 < split.length; i7++) {
                    String S0 = fj6.D0().S0(split[i7], true, false);
                    strArr2[i7] = S0;
                    if (S0.equals(split[i7])) {
                        strArr2[i7] = null;
                    }
                }
                int i8 = 0;
                while (true) {
                    i29[] i29VarArr = j29Var2.c;
                    if (i8 >= i29VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str10 = str8;
                        if (j29Var2.I != null) {
                            int size5 = arrayList7.size();
                            int i9 = 0;
                            while (i9 < size5) {
                                zj7 zj7Var = (zj7) arrayList7.get(i9);
                                String str11 = str9 + zj7Var.a.toLowerCase();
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
                                                    spannableStringBuilder = new SpannableStringBuilder(zj7Var.a);
                                                }
                                                str = str9;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(yle.k6)), indexOf, str12.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList7;
                                            str = str9;
                                        }
                                        if (spannableStringBuilder != null && i10 == split.length - 1) {
                                            arrayList9.add(zj7Var);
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
                        nm.h3(new rm7(j29Var2, str10, arrayList8, arrayList9, arrayList10, (byte) 16));
                        return;
                    }
                    i29 i29Var = i29VarArr[i8];
                    if (i29Var == null) {
                        strArr = strArr2;
                        i = i8;
                        z2 = z3;
                    } else {
                        short s = i29Var.f;
                        z2 = z3;
                        String str13 = i29Var.a;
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
                                    str3 = str14;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3 == null ? new SpannableStringBuilder(str13) : spannableStringBuilder3;
                                    String str16 = str6;
                                    str4 = str13;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(yle.k6));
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
                            if (spannableStringBuilder2 != null && i11 == split.length - 1 && j29.G(j29Var2.f, s)) {
                                if (s == 502) {
                                    int i12 = 0;
                                    while (true) {
                                        if (i12 >= 4) {
                                            i12 = -1;
                                        } else if (t9f.h(i12).o()) {
                                            i12++;
                                        }
                                    }
                                    if (i12 < 0) {
                                    }
                                }
                                arrayList8.add(i29Var);
                                arrayList10.add(spannableStringBuilder2);
                            }
                            i11++;
                            str14 = str3;
                            str8 = str5;
                            str13 = str4;
                        }
                    }
                    i8 = i + 1;
                    z3 = z2;
                    strArr2 = strArr;
                    str8 = str8;
                }
                break;
            case 24:
                o29 o29Var = (o29) this.b;
                o29Var.f.add((q29) this.c);
                o29Var.a();
                return;
            case 25:
                eqa eqaVar = (eqa) this.b;
                atc atcVar = (atc) this.c;
                eqaVar.i(new ca5((Object) eqaVar, (Object) atcVar, (byte) 27), atcVar.title);
                return;
            case 26:
                i49 i49Var = (i49) this.b;
                nm.g((String) this.c);
                v41.b0(i49Var.a.a).k(false).j();
                return;
            case 27:
                ((l69) this.b).A((b9a) this.c);
                return;
            case 28:
                w89 w89Var = (w89) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = w89Var.a;
                uxh uxhVar = new uxh();
                uxhVar.a = 256;
                atomicReference.set(new zg0(new mhg(context, uxhVar)));
                w89Var.a((xkb) w89Var.f);
                return;
            default:
                ((dkb) ((w89) this.b).c).a((u89) this.c);
                return;
        }
    }

    public /* synthetic */ zw8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PrivacyControlActivity;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yr8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yr8(jja jjaVar, fl6 fl6Var, int i, byte b) {
        this.a = b;
        this.b = jjaVar;
        this.c = fl6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x005c, code lost:
    
        r8 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0094, code lost:
    
        if (r4 == null) goto L20;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        byte b;
        v61 v61Var;
        ArrayList arrayList;
        int i;
        String str;
        boolean z2;
        int i2;
        String str2;
        String str3;
        String[] strArr;
        String str4;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        byte b2 = this.a;
        boolean z3 = true;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b2) {
            case 0:
                PrivacyControlActivity privacyControlActivity = (PrivacyControlActivity) obj2;
                boolean[] zArr = (boolean[]) obj;
                privacyControlActivity.getClass();
                zArr[0] = true;
                if (zArr[1]) {
                    privacyControlActivity.B0();
                    return;
                }
                return;
            case 1:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) obj2;
                privacySettingsActivity.d = (TL_account.Password) obj;
                privacySettingsActivity.B0();
                return;
            case 2:
                PrivacySettingsActivity privacySettingsActivity2 = (PrivacySettingsActivity) obj2;
                boolean z4 = !privacySettingsActivity2.W;
                privacySettingsActivity2.W = z4;
                ((bqb) obj).setChecked(z4);
                return;
            case 3:
                ((os8) obj2).getMessagesController().t5(null, ((Long) obj).longValue());
                return;
            case 4:
                tt8 tt8Var = (tt8) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                ArrayList arrayList3 = tt8Var.a;
                int i3 = tt8Var.s;
                int size = arrayList2.size();
                tt8Var.s = size;
                if (i3 != size && tt8Var.Q != null) {
                    tt8Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    qt8 qt8Var = (qt8) arrayList3.get(i4);
                    if (qt8Var.o && !qt8Var.p) {
                        arrayList2.add(qt8Var);
                    } else if (tt8.i(qt8Var.a, arrayList2) == null) {
                        tt8 tt8Var2 = qt8Var.y;
                        float f = tt8Var2.L;
                        RectF rectF = qt8Var.c;
                        RectF rectF2 = qt8Var.f;
                        ae6 ae6Var = qt8Var.r;
                        if (ae6Var != null) {
                            ae6Var.a();
                            qt8Var.t = false;
                            qt8Var.s = false;
                        }
                        qt8Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f;
                        boolean z6 = rectF.right + 1.0f >= ((float) tt8Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        qt8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b3 = qt8Var.a;
                            if (b3 == 3 || b3 == 2) {
                                z = true;
                                if (tt8Var2.F == 1) {
                                    rectF2.left = rectF2.right;
                                    qt8Var.e.e(z, 0.0f);
                                    arrayList2.add(qt8Var);
                                }
                            } else {
                                z = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            qt8Var.e.e(z, 0.0f);
                            arrayList2.add(qt8Var);
                        }
                        z = true;
                        qt8Var.e.e(z, 0.0f);
                        arrayList2.add(qt8Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                tt8Var.invalidate();
                return;
            case 5:
                qt8 qt8Var2 = (qt8) obj;
                st8 st8Var = ((tt8) obj2).y;
                byte b4 = qt8Var2.a;
                RectF rectF3 = qt8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((ut8) st8Var).b;
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.u2(f2, f3, b4);
                return;
            case 6:
                ProfileActivity profileActivity2 = (ProfileActivity) obj2;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) obj;
                RectF rectF5 = ProfileActivity.Z6;
                long j = profileActivity2.B2;
                if (j != 0) {
                    TLRPC.User X1 = profileActivity2.getMessagesController().X1(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, X1);
                    if (profileActivity2.F2 != null && X1 != null && p31.a(profileActivity2)) {
                        p31.D(profileActivity2, X1, profileActivity2.F2.title).j();
                    }
                    if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.Z3(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (gl.P1()) {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, Long.valueOf(-profileActivity2.f1));
                } else {
                    b = 0;
                    profileActivity2.getNotificationCenter().k(4, new Object[0]);
                }
                profileActivity2.getMessagesController().d0(profileActivity2.f1, profileActivity2.getMessagesController().X1(Long.valueOf(profileActivity2.getUserConfig().e())));
                profileActivity2.J1 = b;
                profileActivity2.finishFragment();
                return;
            case 7:
                ProfileActivity profileActivity3 = (ProfileActivity) obj2;
                RectF rectF6 = ProfileActivity.Z6;
                profileActivity3.getClass();
                ((xpb) ((View) obj)).setChecked(profileActivity3.t2.f());
                return;
            case 8:
                RectF rectF7 = ProfileActivity.Z6;
                gl.g("https://" + ((ProfileActivity) obj2).getMessagesController().N2 + "/" + ae2.K((TLRPC.Chat) obj, false));
                return;
            case 9:
                RectF rectF8 = ProfileActivity.Z6;
                h31.e();
                y01.u(((ProfileActivity) obj2).getParentActivity(), ((TL_fragment.TL_collectibleInfo) obj).url);
                return;
            case 10:
                ProfileActivity profileActivity4 = (ProfileActivity) obj2;
                RectF rectF9 = ProfileActivity.Z6;
                c92 c92Var = ((g92) obj).e;
                yk3 yk3Var = profileActivity4.l5;
                View C = (yk3Var == null || yk3Var.getFragmentView() == null) ? profileActivity4.m5.C() : profileActivity4.l5.getFragmentView();
                RectF rectF10 = profileActivity4.l6;
                profileActivity4.k6 = eoc.c(c92Var, C, rectF10) ? rectF10.left : 0.0f;
                profileActivity4.W1();
                return;
            case 11:
                ProfileActivity profileActivity5 = (ProfileActivity) obj2;
                RectF rectF11 = ProfileActivity.Z6;
                profileActivity5.F2 = profileActivity5.getMessagesStorage().P(profileActivity5.f1);
                ((CountDownLatch) obj).countDown();
                return;
            case 12:
                ProfileActivity profileActivity6 = (ProfileActivity) obj2;
                RectF rectF12 = ProfileActivity.Z6;
                profileActivity6.getNotificationCenter().n(profileActivity6, 4);
                profileActivity6.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) ((Object[]) obj)[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity6.presentFragment(new ov1(bundle), true);
                return;
            case 13:
                RectF rectF13 = ProfileActivity.Z6;
                ((ProfileActivity) obj2).H2 = ((TLRPC.TL_channels_channelParticipant) ((TLObject) obj)).participant;
                return;
            case 14:
                ProfileActivity profileActivity7 = (ProfileActivity) obj2;
                RectF rectF14 = ProfileActivity.Z6;
                if (!((boolean[]) obj)[0] && (v61Var = profileActivity7.D5) != null) {
                    v61Var.run();
                }
                profileActivity7.D5 = null;
                return;
            case 15:
                wu8 wu8Var = (wu8) obj2;
                fl6 fl6Var = (fl6) obj;
                ProfileActivity profileActivity8 = wu8Var.Q2.c;
                p31.x(profileActivity8.getParentActivity(), profileActivity8.s5, fl6Var.m(), fl6Var.m() == 1 ? ((TLRPC.Dialog) fl6Var.n(0)).id : 0L, etb.v0(etb.wj, wu8Var.H0), etb.v0(etb.yj, wu8Var.H0)).j();
                return;
            case 16:
                nv8 nv8Var = (nv8) obj2;
                fl6 fl6Var2 = (fl6) obj;
                ProfileActivity profileActivity9 = nv8Var.Q2;
                p31.x(profileActivity9.getParentActivity(), profileActivity9.s5, fl6Var2.m(), fl6Var2.m() == 1 ? ((TLRPC.Dialog) fl6Var2.n(0)).id : 0L, etb.v0(etb.wj, nv8Var.H0), etb.v0(etb.yj, nv8Var.H0)).j();
                return;
            case 17:
                ((pw8) obj2).e.presentFragment(ProfileActivity.Q2(((Long) obj).longValue()));
                return;
            case 18:
                we1 we1Var = new we1(null);
                we1Var.d = (atb) obj;
                ((e) obj2).presentFragment(we1Var);
                return;
            case 19:
                yw8 yw8Var = (yw8) obj2;
                ArrayList arrayList4 = (ArrayList) obj;
                yw8Var.d.addAll(arrayList4);
                int i5 = yw8Var.f;
                fg7.s1(i5).i2 = arrayList4;
                fg7.s1(i5).j2 = yw8Var.F;
                if (yw8Var.x) {
                    return;
                }
                yw8Var.f();
                return;
            case 20:
                yw8 yw8Var2 = (yw8) obj2;
                String str5 = (String) obj;
                ArrayList arrayList5 = yw8Var2.d;
                e eVar = yw8Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str5.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = ue6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    xw8[] xw8VarArr = yw8Var2.c;
                    if (i7 >= xw8VarArr.length) {
                        String str6 = str5;
                        String[] strArr3 = strArr2;
                        if (yw8Var2.F != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                sf7 sf7Var = (sf7) arrayList5.get(i8);
                                String str7 = " " + sf7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i9 = 0;
                                while (true) {
                                    if (i9 < split.length) {
                                        if (split[i9].length() != 0) {
                                            String str8 = split[i9];
                                            int indexOf = str7.indexOf(" " + str8);
                                            arrayList = arrayList5;
                                            if (indexOf < 0 && (str = strArr3[i9]) != null) {
                                                indexOf = str7.indexOf(" ".concat(str));
                                                str8 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = new SpannableStringBuilder(sf7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar.getThemedColor(etb.q6)), indexOf, str8.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(sf7Var);
                                            arrayList8.add(spannableStringBuilder);
                                        }
                                        i9++;
                                        arrayList5 = arrayList;
                                        size3 = i;
                                    } else {
                                        arrayList = arrayList5;
                                    }
                                }
                                i8++;
                                arrayList5 = arrayList;
                                size3 = size3;
                            }
                        }
                        gl.d3(new jt7(yw8Var2, str6, arrayList6, arrayList7, arrayList8));
                        return;
                    }
                    xw8 xw8Var = xw8VarArr[i7];
                    if (xw8Var == null) {
                        i2 = i7;
                        str2 = str5;
                        z2 = z3;
                    } else {
                        String str9 = xw8Var.a;
                        z2 = z3;
                        String str10 = " " + str9.toLowerCase();
                        i2 = i7;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i10 = 0;
                        while (true) {
                            if (i10 < split.length) {
                                if (split[i10].length() != 0) {
                                    String str11 = split[i10];
                                    str2 = str5;
                                    int indexOf2 = str10.indexOf(" " + str11);
                                    if (indexOf2 >= 0 || (str4 = strArr2[i10]) == null) {
                                        str4 = str11;
                                    } else {
                                        indexOf2 = str10.indexOf(" ".concat(str4));
                                    }
                                    if (indexOf2 >= 0) {
                                        if (spannableStringBuilder2 == null) {
                                            spannableStringBuilder2 = new SpannableStringBuilder(str9);
                                        }
                                        String str12 = str4;
                                        str3 = str10;
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar.getThemedColor(etb.q6));
                                        int length = str12.length() + indexOf2;
                                        strArr = strArr2;
                                        spannableStringBuilder2.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    }
                                } else {
                                    str2 = str5;
                                    str3 = str10;
                                    strArr = strArr2;
                                }
                                if (spannableStringBuilder2 != null && i10 == split.length - 1) {
                                    if (xw8Var.f == 502) {
                                        int i11 = 0;
                                        while (true) {
                                            if (i11 >= 4) {
                                                i11 = -1;
                                            } else if (dgc.h(i11).o()) {
                                                i11++;
                                            }
                                        }
                                        if (i11 < 0) {
                                        }
                                    }
                                    arrayList6.add(xw8Var);
                                    arrayList8.add(spannableStringBuilder2);
                                }
                                i10++;
                                str5 = str2;
                                strArr2 = strArr;
                                str10 = str3;
                            } else {
                                str2 = str5;
                            }
                        }
                    }
                    i7 = i2 + 1;
                    z3 = z2;
                    str5 = str2;
                    strArr2 = strArr2;
                }
                break;
            case 21:
                dx8 dx8Var = (dx8) obj2;
                dx8Var.f.add((fx8) obj);
                dx8Var.a();
                return;
            case 22:
                cla claVar = (cla) obj2;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) obj;
                claVar.h(new z55(claVar, tL_starGiftCollection, (byte) 24), tL_starGiftCollection.title);
                return;
            case 23:
                gl.g((String) obj);
                p31.b0(((ty8) obj2).a.a).k(false).j();
                return;
            case 24:
                ((v09) obj2).z((u3a) obj);
                return;
            case 25:
                uc1 uc1Var = (uc1) obj2;
                AtomicReference atomicReference = (AtomicReference) uc1Var.b;
                j2f j2fVar = new j2f();
                j2fVar.a = 256;
                atomicReference.set(new kf0(new vld((Context) obj, j2fVar)));
                uc1Var.a((agb) uc1Var.f);
                return;
            case 26:
                ((gfb) ((uc1) obj2).d).a((f39) obj);
                return;
            case 27:
                w39 w39Var = (w39) obj2;
                File file = (File) obj;
                int i12 = w39Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                } catch (Throwable th) {
                    th = th;
                    rLottieNative = null;
                }
                if (rLottieNative != null) {
                    try {
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap createBitmap = Bitmap.createBitmap(i12, i12, config);
                        rLottieNative.c(0, createBitmap, true);
                        Bitmap createBitmap2 = Bitmap.createBitmap(i12, i12, config);
                        Paint paint = new Paint(2);
                        paint.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                        new Canvas(createBitmap2).drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                        createBitmap.recycle();
                        createBitmap2.setHasMipMap(true);
                        rLottieNative.d();
                        bitmap = createBitmap2;
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            zd4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    gl.d3(new yr8(w39Var, bitmap, (byte) 28));
                    return;
                }
                break;
            case 28:
                w39 w39Var2 = (w39) obj2;
                Bitmap bitmap2 = (Bitmap) obj;
                w39Var2.h = true;
                if (w39Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        w39Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            default:
                d49 d49Var = (d49) obj2;
                jl4 jl4Var = (jl4) obj;
                if (d49Var.W) {
                    return;
                }
                d49Var.e();
                d49Var.a.c((String) jl4Var.b);
                return;
        }
    }

    public /* synthetic */ yr8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

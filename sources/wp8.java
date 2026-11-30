// default package

import android.animation.AnimatorSet;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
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
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.PrivacySettingsActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wp8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wp8(xga xgaVar, ej6 ej6Var, int i, byte b) {
        this.a = b;
        this.b = xgaVar;
        this.c = ej6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e5, code lost:
    
        if (r4 == null) goto L38;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b;
        k61 k61Var;
        ArrayList arrayList;
        int i;
        int i2;
        int i3;
        String str;
        boolean z3;
        int i4;
        String[] strArr;
        String str2;
        String str3;
        String str4;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        switch (this.a) {
            case 0:
                PrivacySettingsActivity privacySettingsActivity = (PrivacySettingsActivity) this.b;
                lnb lnbVar = (lnb) this.c;
                boolean z4 = !privacySettingsActivity.W;
                privacySettingsActivity.W = z4;
                lnbVar.setChecked(z4);
                return;
            case 1:
                ((bq8) this.b).getMessagesController().t5(null, ((Long) this.c).longValue());
                return;
            case 2:
                gr8 gr8Var = (gr8) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = gr8Var.a;
                int i5 = gr8Var.s;
                int size = arrayList2.size();
                gr8Var.s = size;
                if (i5 != size && gr8Var.Q != null) {
                    gr8Var.g();
                }
                int size2 = arrayList3.size();
                for (int i6 = 0; i6 < size2; i6++) {
                    dr8 dr8Var = (dr8) arrayList3.get(i6);
                    if (dr8Var.o && !dr8Var.p) {
                        arrayList2.add(dr8Var);
                    } else if (gr8.i(dr8Var.a, arrayList2) == null) {
                        gr8 gr8Var2 = dr8Var.y;
                        float f = gr8Var2.L;
                        RectF rectF = dr8Var.c;
                        RectF rectF2 = dr8Var.f;
                        zb6 zb6Var = dr8Var.r;
                        if (zb6Var != null) {
                            zb6Var.a();
                            z = false;
                            dr8Var.t = false;
                            dr8Var.s = false;
                        } else {
                            z = false;
                        }
                        dr8Var.o = true;
                        boolean z5 = rectF.left - 1.0f <= f ? true : z;
                        boolean z6 = rectF.right + 1.0f >= ((float) gr8Var2.getMeasuredWidth()) - f;
                        if (z5 && z6) {
                            z6 = false;
                            z5 = false;
                        }
                        dr8Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z5) {
                            rectF2.right = rectF2.left;
                        } else if (z6) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b2 = dr8Var.a;
                            if (b2 == 3 || b2 == 2) {
                                z2 = true;
                                if (gr8Var2.F == 1) {
                                    rectF2.left = rectF2.right;
                                    dr8Var.e.e(z2, 0.0f);
                                    arrayList2.add(dr8Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            dr8Var.e.e(z2, 0.0f);
                            arrayList2.add(dr8Var);
                        }
                        z2 = true;
                        dr8Var.e.e(z2, 0.0f);
                        arrayList2.add(dr8Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                gr8Var.invalidate();
                return;
            case 3:
                gr8 gr8Var3 = (gr8) this.b;
                dr8 dr8Var2 = (dr8) this.c;
                fr8 fr8Var = gr8Var3.y;
                byte b3 = dr8Var2.a;
                RectF rectF3 = dr8Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((hr8) fr8Var).b;
                RectF rectF4 = ProfileActivity.Z6;
                profileActivity.t2(f2, f3, b3);
                return;
            case 4:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.Z6;
                long j = profileActivity2.B2;
                if (j != 0) {
                    TLRPC.User X1 = profileActivity2.getMessagesController().X1(Long.valueOf(j));
                    profileActivity2.getMessagesController().d0(profileActivity2.f1, X1);
                    if (profileActivity2.F2 != null && X1 != null && e31.a(profileActivity2)) {
                        e31.D(profileActivity2, X1, profileActivity2.F2.title).j();
                    }
                    if (profileActivity2.v2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.Y3(true, false);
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
            case 5:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF6 = ProfileActivity.Z6;
                profileActivity3.getClass();
                ((hnb) view).setChecked(profileActivity3.t2.f());
                return;
            case 6:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF7 = ProfileActivity.Z6;
                gl.g("https://" + profileActivity4.getMessagesController().N2 + "/" + fd2.K(chat, false));
                return;
            case 7:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF8 = ProfileActivity.Z6;
                w21.e();
                n01.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 8:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                l82 l82Var = (l82) this.c;
                RectF rectF9 = ProfileActivity.Z6;
                h82 h82Var = l82Var.e;
                dk3 dk3Var = profileActivity6.l5;
                View C = (dk3Var == null || dk3Var.getFragmentView() == null) ? profileActivity6.m5.C() : profileActivity6.l5.getFragmentView();
                RectF rectF10 = profileActivity6.l6;
                profileActivity6.k6 = plc.c(h82Var, C, rectF10) ? rectF10.left : 0.0f;
                profileActivity6.V1();
                return;
            case 9:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF11 = ProfileActivity.Z6;
                profileActivity7.F2 = profileActivity7.getMessagesStorage().P(profileActivity7.f1);
                countDownLatch.countDown();
                return;
            case 10:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF12 = ProfileActivity.Z6;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new cv1(bundle), true);
                return;
            case 11:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF13 = ProfileActivity.Z6;
                profileActivity9.H2 = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                return;
            case 12:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF14 = ProfileActivity.Z6;
                if (!zArr[0] && (k61Var = profileActivity10.D5) != null) {
                    k61Var.run();
                }
                profileActivity10.D5 = null;
                return;
            case 13:
                is8 is8Var = (is8) this.b;
                ej6 ej6Var = (ej6) this.c;
                ProfileActivity profileActivity11 = is8Var.U2.c;
                e31.x(profileActivity11.getParentActivity(), profileActivity11.s5, ej6Var.m(), ej6Var.m() == 1 ? ((TLRPC.Dialog) ej6Var.n(0)).id : 0L, pqb.v0(pqb.wj, is8Var.J0), pqb.v0(pqb.yj, is8Var.J0)).j();
                return;
            case 14:
                at8 at8Var = (at8) this.b;
                ej6 ej6Var2 = (ej6) this.c;
                ProfileActivity profileActivity12 = at8Var.U2;
                e31.x(profileActivity12.getParentActivity(), profileActivity12.s5, ej6Var2.m(), ej6Var2.m() == 1 ? ((TLRPC.Dialog) ej6Var2.n(0)).id : 0L, pqb.v0(pqb.wj, at8Var.J0), pqb.v0(pqb.yj, at8Var.J0)).j();
                return;
            case 15:
                ((cu8) this.b).e.presentFragment(ProfileActivity.P2(((Long) this.c).longValue()));
                return;
            case 16:
                e eVar = (e) this.b;
                kqb kqbVar = (kqb) this.c;
                ke1 ke1Var = new ke1(null);
                ke1Var.d = kqbVar;
                eVar.presentFragment(ke1Var);
                return;
            case 17:
                lu8 lu8Var = (lu8) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                lu8Var.d.addAll(arrayList4);
                int i7 = lu8Var.f;
                ce7.s1(i7).i2 = arrayList4;
                ce7.s1(i7).j2 = lu8Var.F;
                if (lu8Var.x) {
                    return;
                }
                lu8Var.f();
                return;
            case 18:
                lu8 lu8Var2 = (lu8) this.b;
                String str5 = (String) this.c;
                ArrayList arrayList5 = lu8Var2.d;
                e eVar2 = lu8Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str5.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i8 = 0; i8 < split.length; i8++) {
                    String S0 = sc6.D0().S0(split[i8], true, false);
                    strArr2[i8] = S0;
                    if (S0.equals(split[i8])) {
                        strArr2[i8] = null;
                    }
                }
                int i9 = 0;
                while (true) {
                    ku8[] ku8VarArr = lu8Var2.c;
                    if (i9 >= ku8VarArr.length) {
                        String[] strArr3 = strArr2;
                        if (lu8Var2.F != null) {
                            int size3 = arrayList5.size();
                            int i10 = 0;
                            while (i10 < size3) {
                                pd7 pd7Var = (pd7) arrayList5.get(i10);
                                String str6 = " " + pd7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i11 = 0;
                                while (true) {
                                    if (i11 < split.length) {
                                        if (split[i11].length() != 0) {
                                            String str7 = split[i11];
                                            arrayList = arrayList5;
                                            int indexOf = str6.indexOf(" " + str7);
                                            if (indexOf >= 0 || (str = strArr3[i11]) == null) {
                                                i3 = indexOf;
                                            } else {
                                                str7 = str;
                                                i3 = str6.indexOf(" ".concat(str));
                                            }
                                            if (i3 >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    i = size3;
                                                    spannableStringBuilder = new SpannableStringBuilder(pd7Var.a);
                                                } else {
                                                    i = size3;
                                                }
                                                i2 = i10;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(pqb.q6)), i3, str7.length() + i3, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                            i2 = i10;
                                        }
                                        if (spannableStringBuilder != null && i11 == split.length - 1) {
                                            arrayList7.add(pd7Var);
                                            arrayList8.add(spannableStringBuilder);
                                        }
                                        i11++;
                                        arrayList5 = arrayList;
                                        size3 = i;
                                        i10 = i2;
                                    } else {
                                        arrayList = arrayList5;
                                    }
                                }
                                i10++;
                                arrayList5 = arrayList;
                                size3 = size3;
                            }
                        }
                        gl.d3(new xq7(lu8Var2, str5, arrayList6, arrayList7, arrayList8));
                        return;
                    }
                    ku8 ku8Var = ku8VarArr[i9];
                    if (ku8Var == null) {
                        i4 = i9;
                        strArr = strArr2;
                        z3 = r10;
                    } else {
                        String str8 = ku8Var.a;
                        z3 = r10;
                        String str9 = " " + str8.toLowerCase();
                        i4 = i9;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i12 = 0;
                        while (true) {
                            if (i12 < split.length) {
                                if (split[i12].length() != 0) {
                                    String str10 = split[i12];
                                    strArr = strArr2;
                                    int indexOf2 = str9.indexOf(" " + str10);
                                    if (indexOf2 >= 0 || (str4 = strArr[i12]) == null) {
                                        str4 = str10;
                                    } else {
                                        indexOf2 = str9.indexOf(" ".concat(str4));
                                    }
                                    if (indexOf2 >= 0) {
                                        if (spannableStringBuilder2 == null) {
                                            spannableStringBuilder2 = new SpannableStringBuilder(str8);
                                        }
                                        String str11 = str4;
                                        str2 = str9;
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(pqb.q6));
                                        int length = str11.length() + indexOf2;
                                        str3 = str8;
                                        spannableStringBuilder2.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    }
                                } else {
                                    str2 = str9;
                                    strArr = strArr2;
                                    str3 = str8;
                                }
                                if (spannableStringBuilder2 != null && i12 == split.length - 1) {
                                    if (ku8Var.f == 502) {
                                        int i13 = 0;
                                        while (true) {
                                            if (i13 >= 4) {
                                                i13 = -1;
                                            } else if (pdc.h(i13).o()) {
                                                i13++;
                                            }
                                        }
                                        if (i13 < 0) {
                                        }
                                    }
                                    arrayList6.add(ku8Var);
                                    arrayList8.add(spannableStringBuilder2);
                                }
                                i12++;
                                strArr2 = strArr;
                                str8 = str3;
                                str9 = str2;
                            } else {
                                strArr = strArr2;
                            }
                        }
                    }
                    i9 = i4 + 1;
                    r10 = z3;
                    strArr2 = strArr;
                }
                break;
            case 19:
                qu8 qu8Var = (qu8) this.b;
                qu8Var.f.add((su8) this.c);
                qu8Var.a();
                return;
            case 20:
                pia piaVar = (pia) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                piaVar.h(new s45(piaVar, tL_starGiftCollection, (byte) 23), tL_starGiftCollection.title);
                return;
            case 21:
                gw8 gw8Var = (gw8) this.b;
                gl.g((String) this.c);
                e31.b0(gw8Var.a.a).k(false).j();
                return;
            case 22:
                ((iy8) this.b).z((k1a) this.c);
                return;
            case 23:
                v09 v09Var = (v09) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = v09Var.a;
                nze nzeVar = new nze();
                nzeVar.a = 256;
                atomicReference.set(new af0(new zid(context, nzeVar)));
                v09Var.a((odb) v09Var.f);
                return;
            case 24:
                ((vcb) ((v09) this.b).c).a((t09) this.c);
                return;
            case 25:
                l19 l19Var = (l19) this.b;
                File file = (File) this.c;
                int i14 = l19Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                } catch (Throwable th) {
                    th = th;
                    rLottieNative = null;
                }
                if (rLottieNative != null) {
                    try {
                        Bitmap.Config config = Bitmap.Config.ARGB_8888;
                        Bitmap createBitmap = Bitmap.createBitmap(i14, i14, config);
                        rLottieNative.c(0, createBitmap, true);
                        Bitmap createBitmap2 = Bitmap.createBitmap(i14, i14, config);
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
                            yc4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    gl.d3(new wp8(l19Var, bitmap, (byte) 26));
                    return;
                }
                break;
            case 26:
                l19 l19Var2 = (l19) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                l19Var2.h = true;
                if (l19Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        l19Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            case 27:
                q19 q19Var = (q19) this.b;
                vn4 vn4Var = (vn4) this.c;
                if (q19Var.W) {
                    return;
                }
                q19Var.e();
                q19Var.a.d((String) vn4Var.b);
                return;
            case 28:
                uj7 uj7Var = (uj7) this.b;
                vn4 vn4Var2 = (vn4) this.c;
                q19 q19Var2 = (q19) uj7Var.b;
                if (q19Var2.m0 || q19Var2.W || q19Var2.V) {
                    return;
                }
                q19Var2.m0 = true;
                q19Var2.i0 = false;
                q19Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) vn4Var2.c;
                r10 = pointFArr.length >= 3;
                if (r10) {
                    q19Var2.n0 = pointFArr;
                    q19Var2.invalidate();
                }
                gl.e3(new wp8(q19Var2, vn4Var2, (byte) 27), r10 ? 450L : 0L);
                return;
            default:
                ((z19) this.b).Z((AnimatorSet) this.c);
                return;
        }
    }

    public /* synthetic */ wp8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

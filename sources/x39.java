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
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_agent_disconnect;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class x39 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x39(jwa jwaVar, jv6 jv6Var, int i, byte b) {
        this.a = b;
        this.b = jwaVar;
        this.c = jv6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:46:0x00ad, code lost:
    
        r9 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00e5, code lost:
    
        if (r6 == null) goto L38;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        boolean z2;
        byte b;
        k91 k91Var;
        ArrayList arrayList;
        int i;
        String str;
        boolean z3;
        int i2;
        String[] strArr;
        String str2;
        String str3;
        String str4;
        String str5;
        RLottieNative rLottieNative;
        Bitmap bitmap;
        byte b2 = 3;
        switch (this.a) {
            case 0:
                ((a49) this.b).getMessagesController().z5(null, ((Long) this.c).longValue());
                return;
            case 1:
                g59 g59Var = (g59) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                ArrayList arrayList3 = g59Var.a;
                int i3 = g59Var.s;
                int size = arrayList2.size();
                g59Var.s = size;
                if (i3 != size && g59Var.T != null) {
                    g59Var.g();
                }
                int size2 = arrayList3.size();
                for (int i4 = 0; i4 < size2; i4++) {
                    d59 d59Var = (d59) arrayList3.get(i4);
                    if (d59Var.o && !d59Var.p) {
                        arrayList2.add(d59Var);
                    } else if (g59.i(d59Var.a, arrayList2) == null) {
                        g59 g59Var2 = d59Var.y;
                        float f = g59Var2.O;
                        RectF rectF = d59Var.c;
                        RectF rectF2 = d59Var.f;
                        ao6 ao6Var = d59Var.r;
                        if (ao6Var != null) {
                            ao6Var.a();
                            z = false;
                            d59Var.t = false;
                            d59Var.s = false;
                        } else {
                            z = false;
                        }
                        d59Var.o = true;
                        boolean z4 = rectF.left - 1.0f <= f ? true : z;
                        boolean z5 = rectF.right + 1.0f >= ((float) g59Var2.getMeasuredWidth()) - f;
                        if (z4 && z5) {
                            z5 = false;
                            z4 = false;
                        }
                        d59Var.g.set(rectF);
                        rectF2.set(rectF);
                        if (z4) {
                            rectF2.right = rectF2.left;
                        } else if (z5) {
                            rectF2.left = rectF2.right;
                        } else {
                            byte b3 = d59Var.a;
                            if (b3 == 3 || b3 == 2) {
                                z2 = true;
                                if (g59Var2.I == 1) {
                                    rectF2.left = rectF2.right;
                                    d59Var.e.f(z2, 0.0f);
                                    arrayList2.add(d59Var);
                                }
                            } else {
                                z2 = true;
                            }
                            float centerX = rectF2.centerX();
                            rectF2.right = centerX;
                            rectF2.left = centerX;
                            d59Var.e.f(z2, 0.0f);
                            arrayList2.add(d59Var);
                        }
                        z2 = true;
                        d59Var.e.f(z2, 0.0f);
                        arrayList2.add(d59Var);
                    }
                }
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                g59Var.invalidate();
                return;
            case 2:
                g59 g59Var3 = (g59) this.b;
                d59 d59Var2 = (d59) this.c;
                f59 f59Var = g59Var3.y;
                byte b4 = d59Var2.a;
                RectF rectF3 = d59Var2.d;
                float f2 = rectF3.left;
                float f3 = rectF3.top;
                ProfileActivity profileActivity = ((h59) f59Var).b;
                RectF rectF4 = ProfileActivity.o7;
                profileActivity.Q2(f2, f3, b4);
                return;
            case 3:
                ProfileActivity profileActivity2 = (ProfileActivity) this.b;
                TLRPC.ChatParticipant chatParticipant = (TLRPC.ChatParticipant) this.c;
                RectF rectF5 = ProfileActivity.o7;
                long j = profileActivity2.E2;
                if (j != 0) {
                    TLRPC.User b22 = profileActivity2.getMessagesController().b2(Long.valueOf(j));
                    profileActivity2.getMessagesController().e0(profileActivity2.i1, b22);
                    if (profileActivity2.I2 != null && b22 != null && b61.a(profileActivity2)) {
                        b61.D(profileActivity2, b22, profileActivity2.I2.title).j();
                    }
                    if (profileActivity2.y2.participants.participants.remove(chatParticipant)) {
                        profileActivity2.w4(true, false);
                        return;
                    }
                    return;
                }
                profileActivity2.getNotificationCenter().n(profileActivity2, 4);
                if (cn.S1()) {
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
            case 4:
                qc qcVar = (qc) this.b;
                String str6 = (String) this.c;
                RectF rectF6 = ProfileActivity.o7;
                TLMethod_agent_disconnect tLMethod_agent_disconnect = new TLMethod_agent_disconnect();
                tLMethod_agent_disconnect.provider = str6;
                ConnectionsManager.getInstance(qcVar.a).sendRequestTyped(tLMethod_agent_disconnect, new oc((byte) 0), new pc(qcVar, b2));
                return;
            case 5:
                ProfileActivity profileActivity3 = (ProfileActivity) this.b;
                View view = (View) this.c;
                RectF rectF7 = ProfileActivity.o7;
                profileActivity3.getClass();
                ((w3c) view).setChecked(profileActivity3.w2.f());
                return;
            case 6:
                ProfileActivity profileActivity4 = (ProfileActivity) this.b;
                TLRPC.Chat chat = (TLRPC.Chat) this.c;
                RectF rectF8 = ProfileActivity.o7;
                cn.g("https://" + profileActivity4.getMessagesController().S2 + "/" + fh2.K(chat, false));
                return;
            case 7:
                ProfileActivity profileActivity5 = (ProfileActivity) this.b;
                TL_fragment.TL_collectibleInfo tL_collectibleInfo = (TL_fragment.TL_collectibleInfo) this.c;
                RectF rectF9 = ProfileActivity.o7;
                u51.e();
                k31.u(profileActivity5.getParentActivity(), tL_collectibleInfo.url);
                return;
            case 8:
                ProfileActivity profileActivity6 = (ProfileActivity) this.b;
                cc2 cc2Var = (cc2) this.c;
                RectF rectF10 = ProfileActivity.o7;
                yb2 yb2Var = cc2Var.e;
                View A2 = profileActivity6.A2();
                RectF rectF11 = profileActivity6.z6;
                profileActivity6.y6 = r4d.c(yb2Var, A2, rectF11) ? rectF11.left : 0.0f;
                profileActivity6.j2();
                return;
            case 9:
                ProfileActivity profileActivity7 = (ProfileActivity) this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.c;
                RectF rectF12 = ProfileActivity.o7;
                profileActivity7.I2 = profileActivity7.getMessagesStorage().P(profileActivity7.i1);
                countDownLatch.countDown();
                return;
            case 10:
                ProfileActivity profileActivity8 = (ProfileActivity) this.b;
                Object[] objArr = (Object[]) this.c;
                RectF rectF13 = ProfileActivity.o7;
                profileActivity8.getNotificationCenter().n(profileActivity8, 4);
                profileActivity8.getNotificationCenter().k(4, new Object[0]);
                TLRPC.EncryptedChat encryptedChat = (TLRPC.EncryptedChat) objArr[0];
                Bundle bundle = new Bundle();
                bundle.putInt("enc_id", encryptedChat.id);
                profileActivity8.presentFragment(new wx1(bundle), true);
                return;
            case 11:
                ProfileActivity profileActivity9 = (ProfileActivity) this.b;
                TLObject tLObject = (TLObject) this.c;
                RectF rectF14 = ProfileActivity.o7;
                profileActivity9.K2 = ((TLRPC.TL_channels_channelParticipant) tLObject).participant;
                return;
            case 12:
                ProfileActivity profileActivity10 = (ProfileActivity) this.b;
                boolean[] zArr = (boolean[]) this.c;
                RectF rectF15 = ProfileActivity.o7;
                if (!zArr[0] && (k91Var = profileActivity10.M5) != null) {
                    k91Var.run();
                }
                profileActivity10.M5 = null;
                return;
            case 13:
                n69 n69Var = (n69) this.b;
                jv6 jv6Var = (jv6) this.c;
                ProfileActivity profileActivity11 = n69Var.T2.c;
                b61.x(profileActivity11.getParentActivity(), profileActivity11.B5, jv6Var.m(), jv6Var.m() == 1 ? ((TLRPC.Dialog) jv6Var.n(0)).id : 0L, d7c.u0(d7c.oj, n69Var.K0), d7c.u0(d7c.qj, n69Var.K0)).j();
                return;
            case 14:
                f79 f79Var = (f79) this.b;
                jv6 jv6Var2 = (jv6) this.c;
                ProfileActivity profileActivity12 = f79Var.T2;
                b61.x(profileActivity12.getParentActivity(), profileActivity12.B5, jv6Var2.m(), jv6Var2.m() == 1 ? ((TLRPC.Dialog) jv6Var2.n(0)).id : 0L, d7c.u0(d7c.oj, f79Var.K0), d7c.u0(d7c.qj, f79Var.K0)).j();
                return;
            case 15:
                ((h89) this.b).e.presentFragment(ProfileActivity.m3(((Long) this.c).longValue()));
                return;
            case 16:
                e eVar = (e) this.b;
                z6c z6cVar = (z6c) this.c;
                lh1 lh1Var = new lh1(null);
                lh1Var.f = -4;
                lh1Var.e = z6cVar;
                eVar.presentFragment(lh1Var);
                return;
            case 17:
                r89 r89Var = (r89) this.b;
                ArrayList arrayList4 = (ArrayList) this.c;
                r89Var.d.addAll(arrayList4);
                int i5 = r89Var.f;
                cq7.w1(i5).n2 = arrayList4;
                cq7.w1(i5).o2 = r89Var.I;
                if (r89Var.x) {
                    return;
                }
                r89Var.f();
                return;
            case 18:
                r89 r89Var2 = (r89) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList5 = r89Var2.d;
                e eVar2 = r89Var2.e;
                ArrayList arrayList6 = new ArrayList();
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                String[] split = str7.split(" ");
                String[] strArr2 = new String[split.length];
                for (int i6 = 0; i6 < split.length; i6++) {
                    String S0 = uo6.D0().S0(split[i6], true, false);
                    strArr2[i6] = S0;
                    if (S0.equals(split[i6])) {
                        strArr2[i6] = null;
                    }
                }
                int i7 = 0;
                while (true) {
                    q89[] q89VarArr = r89Var2.c;
                    if (i7 >= q89VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str8 = str7;
                        if (r89Var2.I != null) {
                            int size3 = arrayList5.size();
                            int i8 = 0;
                            while (i8 < size3) {
                                pp7 pp7Var = (pp7) arrayList5.get(i8);
                                String str9 = " " + pp7Var.a.toLowerCase();
                                SpannableStringBuilder spannableStringBuilder = null;
                                int i9 = 0;
                                while (true) {
                                    if (i9 < split.length) {
                                        if (split[i9].length() != 0) {
                                            String str10 = split[i9];
                                            int indexOf = str9.indexOf(" " + str10);
                                            arrayList = arrayList5;
                                            if (indexOf < 0 && (str = strArr3[i9]) != null) {
                                                indexOf = str9.indexOf(" ".concat(str));
                                                str10 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (spannableStringBuilder == null) {
                                                    spannableStringBuilder = new SpannableStringBuilder(pp7Var.a);
                                                }
                                                i = size3;
                                                spannableStringBuilder.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(d7c.k6)), indexOf, str10.length() + indexOf, 33);
                                            }
                                        } else {
                                            arrayList = arrayList5;
                                            i = size3;
                                        }
                                        if (spannableStringBuilder != null && i9 == split.length - 1) {
                                            arrayList7.add(pp7Var);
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
                        cn.g3(new fz7((Object) r89Var2, (Object) str8, (Object) arrayList6, (Object) arrayList7, (Object) arrayList8, (byte) 15));
                        return;
                    }
                    q89 q89Var = q89VarArr[i7];
                    if (q89Var == null) {
                        i2 = i7;
                        strArr = strArr2;
                        z3 = r10;
                    } else {
                        short s = q89Var.f;
                        z3 = r10;
                        String str11 = q89Var.a;
                        String str12 = " " + str11.toLowerCase();
                        i2 = i7;
                        strArr = strArr2;
                        SpannableStringBuilder spannableStringBuilder2 = null;
                        int i10 = 0;
                        while (i10 < split.length) {
                            if (split[i10].length() != 0) {
                                String str13 = split[i10];
                                SpannableStringBuilder spannableStringBuilder3 = spannableStringBuilder2;
                                int indexOf2 = str12.indexOf(" " + str13);
                                if (indexOf2 >= 0 || (str5 = strArr[i10]) == null) {
                                    str5 = str13;
                                } else {
                                    indexOf2 = str12.indexOf(" ".concat(str5));
                                }
                                if (indexOf2 >= 0) {
                                    str2 = str12;
                                    SpannableStringBuilder spannableStringBuilder4 = spannableStringBuilder3 == null ? new SpannableStringBuilder(str11) : spannableStringBuilder3;
                                    String str14 = str5;
                                    str3 = str11;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(d7c.k6));
                                    int length = str14.length() + indexOf2;
                                    str4 = str7;
                                    spannableStringBuilder4.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    spannableStringBuilder2 = spannableStringBuilder4;
                                }
                            } else {
                                str2 = str12;
                                str3 = str11;
                                str4 = str7;
                            }
                            if (spannableStringBuilder2 != null && i10 == split.length - 1 && r89.G(r89Var2.f, s)) {
                                if (s == 502) {
                                    int i11 = 0;
                                    while (true) {
                                        if (i11 >= 4) {
                                            i11 = -1;
                                        } else if (yuc.h(i11).o()) {
                                            i11++;
                                        }
                                    }
                                    if (i11 < 0) {
                                    }
                                }
                                arrayList6.add(q89Var);
                                arrayList8.add(spannableStringBuilder2);
                            }
                            i10++;
                            str12 = str2;
                            str7 = str4;
                            str11 = str3;
                        }
                    }
                    i7 = i2 + 1;
                    r10 = z3;
                    strArr2 = strArr;
                    str7 = str7;
                }
                break;
            case 19:
                w89 w89Var = (w89) this.b;
                w89Var.f.add((y89) this.c);
                w89Var.a();
                return;
            case 20:
                dya dyaVar = (dya) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                dyaVar.i(new fe5((Object) dyaVar, (Object) tL_starGiftCollection, (byte) 28), tL_starGiftCollection.title);
                return;
            case 21:
                pa9 pa9Var = (pa9) this.b;
                cn.g((String) this.c);
                b61.b0(pa9Var.a.a).k(false).j();
                return;
            case 22:
                ((uc9) this.b).B((iga) this.c);
                return;
            case 23:
                jf1 jf1Var = (jf1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) jf1Var.b;
                ejf ejfVar = new ejf();
                ejfVar.a = 256;
                atomicReference.set(new vh0(new u2e(context, ejfVar)));
                jf1Var.a((ztb) jf1Var.f);
                return;
            case 24:
                ((ftb) ((jf1) this.b).d).a((gf9) this.c);
                return;
            case 25:
                yf9 yf9Var = (yf9) this.b;
                File file = (File) this.c;
                int i12 = yf9Var.c;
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
                            rk4.g(th, true);
                            break;
                        } finally {
                            if (rLottieNative != null) {
                                rLottieNative.d();
                            }
                        }
                    }
                    cn.g3(new x39(yf9Var, bitmap, (byte) 26));
                    return;
                }
                break;
            case 26:
                yf9 yf9Var2 = (yf9) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                yf9Var2.h = true;
                if (yf9Var2.e) {
                    if (bitmap2 != null) {
                        bitmap2.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap2 != null) {
                        yf9Var2.d.a(bitmap2);
                        return;
                    }
                    return;
                }
            case 27:
                dg9 dg9Var = (dg9) this.b;
                yi4 yi4Var = (yi4) this.c;
                if (dg9Var.c0) {
                    return;
                }
                dg9Var.e();
                dg9Var.a.f((String) yi4Var.b);
                return;
            case 28:
                vj7 vj7Var = (vj7) this.b;
                yi4 yi4Var2 = (yi4) this.c;
                dg9 dg9Var2 = (dg9) vj7Var.b;
                if (dg9Var2.p0 || dg9Var2.c0 || dg9Var2.b0) {
                    return;
                }
                dg9Var2.p0 = true;
                dg9Var2.l0 = false;
                dg9Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) yi4Var2.c;
                r10 = pointFArr.length >= 3;
                if (r10) {
                    dg9Var2.q0 = pointFArr;
                    dg9Var2.invalidate();
                }
                cn.h3(new x39(dg9Var2, yi4Var2, (byte) 27), r10 ? 450L : 0L);
                return;
            default:
                ((ng9) this.b).i0((AnimatorSet) this.c);
                return;
        }
    }

    public /* synthetic */ x39(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xz8(yz8 yz8Var, uo6 uo6Var, int i) {
        this.a = (byte) 0;
        this.b = yz8Var;
        this.c = uo6Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:231:0x0420, code lost:
    
        if (r4 != null) goto L200;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02cd  */
    /* JADX WARN: Type inference failed for: r0v55, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v4, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r2v77 */
    /* JADX WARN: Type inference failed for: r4v25, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.lang.String[]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        ArrayList arrayList;
        int i;
        boolean z;
        String str;
        byte b;
        int i2;
        String[] strArr;
        String str2;
        String str3;
        String str4;
        SQLitePreparedStatement sQLitePreparedStatement;
        String str5;
        RLottieNative rLottieNative;
        v79 v79Var;
        TLRPC.Message message;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b2 = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                yz8 yz8Var = (yz8) this.b;
                uo6 uo6Var = (uo6) this.c;
                ProfileActivity profileActivity = yz8Var.Q2;
                m41.x(profileActivity.getParentActivity(), profileActivity.s5, uo6Var.m(), uo6Var.m() == 1 ? ((TLRPC.Dialog) uo6Var.n(0)).id : 0L, eyb.u0(eyb.oj, yz8Var.H0), eyb.u0(eyb.qj, yz8Var.H0)).j();
                return;
            case 1:
                ((z09) this.b).f.presentFragment(ProfileActivity.b3(((Long) this.c).longValue()));
                return;
            case 2:
                e eVar = (e) this.b;
                ayb aybVar = (ayb) this.c;
                vf1 vf1Var = new vf1(null);
                vf1Var.f = -4;
                vf1Var.e = aybVar;
                eVar.presentFragment(vf1Var);
                return;
            case 3:
                k19 k19Var = (k19) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                k19Var.d.addAll(arrayList2);
                int i3 = k19Var.f;
                mj7.s1(i3).k2 = arrayList2;
                mj7.s1(i3).l2 = k19Var.F;
                if (k19Var.x) {
                    return;
                }
                k19Var.f();
                return;
            case 4:
                k19 k19Var2 = (k19) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList3 = k19Var2.d;
                e eVar2 = k19Var2.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                String[] split = str6.split(" ");
                ?? r8 = new String[split.length];
                int i4 = 0;
                while (i4 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = ii6.D0().S0(split[i4], true, false);
                    r8[i4] = S0;
                    if (S0.equals(split[i4])) {
                        r8[i4] = sQLitePreparedStatement3;
                    }
                    i4++;
                    sQLitePreparedStatement2 = sQLitePreparedStatement3;
                }
                SQLitePreparedStatement sQLitePreparedStatement4 = sQLitePreparedStatement2;
                int i5 = 0;
                String[] strArr2 = r8;
                while (true) {
                    j19[] j19VarArr = k19Var2.c;
                    if (i5 >= j19VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (k19Var2.F != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                yi7 yi7Var = (yi7) arrayList3.get(i6);
                                String str8 = " " + yi7Var.a.toLowerCase();
                                ?? r11 = sQLitePreparedStatement4;
                                int i7 = 0;
                                while (true) {
                                    if (i7 < split.length) {
                                        if (split[i7].length() != 0) {
                                            String str9 = split[i7];
                                            int indexOf = str8.indexOf(" " + str9);
                                            arrayList = arrayList3;
                                            if (indexOf < 0 && (str = strArr3[i7]) != null) {
                                                indexOf = str8.indexOf(" ".concat(str));
                                                str9 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (r11 == 0) {
                                                    r11 = new SpannableStringBuilder(yi7Var.a);
                                                }
                                                i = size;
                                                r11.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(eyb.k6)), indexOf, str9.length() + indexOf, 33);
                                                z = r11;
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                            i = size;
                                            z = r11;
                                        }
                                        if (z && i7 == split.length - 1) {
                                            arrayList5.add(yi7Var);
                                            arrayList6.add(z);
                                        }
                                        i7++;
                                        arrayList3 = arrayList;
                                        size = i;
                                        r11 = z;
                                    } else {
                                        arrayList = arrayList3;
                                    }
                                }
                                i6++;
                                arrayList3 = arrayList;
                                size = size;
                            }
                        }
                        bm.f3(new c98((Object) k19Var2, (Object) str7, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (byte) 13));
                        return;
                    }
                    j19 j19Var = j19VarArr[i5];
                    if (j19Var == null) {
                        i2 = i5;
                        strArr = strArr2;
                        b = b2;
                    } else {
                        short s = j19Var.f;
                        b = b2;
                        String str10 = j19Var.a;
                        String str11 = " " + str10.toLowerCase();
                        i2 = i5;
                        SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                        int i8 = 0;
                        String[] strArr4 = strArr2;
                        while (true) {
                            if (i8 < split.length) {
                                if (split[i8].length() != 0) {
                                    String str12 = split[i8];
                                    strArr = strArr4;
                                    int indexOf2 = str11.indexOf(" " + str12);
                                    if (indexOf2 >= 0 || (str5 = strArr[i8]) == null) {
                                        str5 = str12;
                                    } else {
                                        indexOf2 = str11.indexOf(" ".concat(str5));
                                    }
                                    if (indexOf2 >= 0) {
                                        String str13 = str5;
                                        ?? spannableStringBuilder = sQLitePreparedStatement5 == null ? new SpannableStringBuilder(str10) : sQLitePreparedStatement5;
                                        str2 = str11;
                                        str3 = str10;
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(eyb.k6));
                                        int length = str13.length() + indexOf2;
                                        str4 = str6;
                                        spannableStringBuilder.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                        sQLitePreparedStatement = spannableStringBuilder;
                                    }
                                } else {
                                    str2 = str11;
                                    strArr = strArr4;
                                    str3 = str10;
                                    str4 = str6;
                                    sQLitePreparedStatement = sQLitePreparedStatement5;
                                }
                                if (sQLitePreparedStatement != null && i8 == split.length - 1 && k19.G(k19Var2.f, s)) {
                                    if (s == 502) {
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= 4) {
                                                i9 = -1;
                                            } else if (glc.h(i9).o()) {
                                                i9++;
                                            }
                                        }
                                        if (i9 < 0) {
                                        }
                                    }
                                    arrayList4.add(j19Var);
                                    arrayList6.add(sQLitePreparedStatement);
                                }
                                i8++;
                                sQLitePreparedStatement5 = sQLitePreparedStatement;
                                strArr4 = strArr;
                                str6 = str4;
                                str11 = str2;
                                str10 = str3;
                            } else {
                                strArr = strArr4;
                            }
                        }
                    }
                    i5 = i2 + 1;
                    b2 = b;
                    strArr2 = strArr;
                    str6 = str6;
                }
                break;
            case 5:
                q19 q19Var = (q19) this.b;
                q19Var.f.add((s19) this.c);
                q19Var.a();
                return;
            case 6:
                mpa mpaVar = (mpa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                mpaVar.i(new m85(mpaVar, tL_starGiftCollection, (byte) 26), tL_starGiftCollection.title);
                return;
            case 7:
                g39 g39Var = (g39) this.b;
                bm.g((String) this.c);
                m41.b0(g39Var.a.a).k(false).j();
                return;
            case 8:
                ((i59) this.b).D((y7a) this.c);
                return;
            case 9:
                ud1 ud1Var = (ud1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) ud1Var.a;
                r7f r7fVar = new r7f();
                r7fVar.a = 256;
                atomicReference.set(new jg0(new frd(context, r7fVar)));
                ud1Var.a((clb) ud1Var.f);
                return;
            case 10:
                ((hkb) ((ud1) this.b).c).a((r79) this.c);
                return;
            case 11:
                i89 i89Var = (i89) this.b;
                File file = (File) this.c;
                int i10 = i89Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                    if (rLottieNative != null) {
                        try {
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(i10, i10, config);
                            rLottieNative.c(0, createBitmap, true);
                            ?? createBitmap2 = Bitmap.createBitmap(i10, i10, config);
                            Paint paint = new Paint(2);
                            paint.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
                            new Canvas(createBitmap2).drawBitmap(createBitmap, 0.0f, 0.0f, paint);
                            createBitmap.recycle();
                            createBitmap2.setHasMipMap(true);
                            rLottieNative.d();
                            sQLitePreparedStatement2 = createBitmap2;
                        } catch (Throwable th) {
                            th = th;
                            try {
                                cg4.g(th, true);
                                break;
                            } finally {
                                if (rLottieNative != null) {
                                    rLottieNative.d();
                                }
                            }
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    rLottieNative = null;
                }
                bm.f3(new xz8((Object) i89Var, (Object) sQLitePreparedStatement2, (byte) 12));
                return;
            case 12:
                i89 i89Var2 = (i89) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                i89Var2.h = true;
                if (i89Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        i89Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 13:
                n89 n89Var = (n89) this.b;
                yt4 yt4Var = (yt4) this.c;
                if (n89Var.W) {
                    return;
                }
                n89Var.e();
                n89Var.a.b((String) yt4Var.b);
                return;
            case 14:
                hd7 hd7Var = (hd7) this.b;
                yt4 yt4Var2 = (yt4) this.c;
                n89 n89Var2 = (n89) hd7Var.b;
                if (n89Var2.m0 || n89Var2.W || n89Var2.V) {
                    return;
                }
                n89Var2.m0 = true;
                n89Var2.i0 = false;
                n89Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) yt4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    n89Var2.n0 = pointFArr;
                    n89Var2.invalidate();
                }
                bm.g3(new xz8((Object) n89Var2, (Object) yt4Var2, (byte) 13), z3 ? 450L : 0L);
                return;
            case 15:
                ((w89) this.b).c0((AnimatorSet) this.c);
                return;
            case 16:
                w89 w89Var = (w89) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(bm.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z2 = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    cg4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    bm.f3(new xz8((Object) w89Var, (Object) file2, (byte) 18));
                    return;
                }
                return;
            case 17:
                final w89 w89Var2 = (w89) this.b;
                n89 n89Var3 = (n89) this.c;
                if (n89.d(w89Var2.getParentActivity())) {
                    n89Var3.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b3 = z2 ? (byte) 1 : (byte) 0;
                    zmc zmcVar = new zmc() { // from class: q89
                        @Override // zmc
                        public final void a(Object obj) {
                            byte b4 = b3;
                            w89 w89Var3 = w89Var2;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (w89Var3.getParentActivity() != null) {
                                        v11.u(w89Var3.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    k99 k99Var = w89Var3.d;
                                    if (k99Var != null && !w89Var3.isFinished) {
                                        k99Var.d1(R.drawable.msg_download, ii6.M0(2131746113, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    ng8 ng8Var = new ng8(10, false, false, null);
                    ng8Var.J = (byte) 1;
                    ng8Var.K = false;
                    ng8Var.F = false;
                    ng8Var.Y = new lp3((Object) vbVar, (Object) w89Var2, (Object) zmcVar, (byte) 27);
                    w89Var2.presentFragment(ng8Var);
                    return;
                }
                return;
            case 18:
                final w89 w89Var3 = (w89) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = w89Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new zmc() { // from class: q89
                        @Override // zmc
                        public final void a(Object obj) {
                            byte b4 = b2;
                            w89 w89Var32 = w89Var3;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (w89Var32.getParentActivity() != null) {
                                        v11.u(w89Var32.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    k99 k99Var = w89Var32.d;
                                    if (k99Var != null && !w89Var32.isFinished) {
                                        k99Var.d1(R.drawable.msg_download, ii6.M0(2131746113, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 19:
                k99 k99Var = (k99) this.b;
                v79 v79Var2 = (v79) this.c;
                w79 w79Var = k99Var.t0;
                if (w79Var.q == 2 && w79Var.o < 1.0f) {
                    w79Var.m = v79Var2;
                    k99Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                k99Var.r2 = k99.j(k99Var.p2, 0.03f, 0.005f);
                k99Var.p2 = currentAnimationTimeMillis;
                v79 v79Var3 = w79Var.m;
                if (v79Var3 == null) {
                    w79Var.m = v79Var2;
                    w79Var.n = null;
                    w79Var.o = 1.0f;
                    return;
                }
                int i11 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (w79Var.o < 1.0f && (v79Var = w79Var.n) != null) {
                    v79Var3 = v79Var;
                }
                w79Var.n = v79Var3;
                w79Var.m = v79Var2;
                w79Var.o = 0.0f;
                w79Var.q = i11;
                w79Var.p = System.currentTimeMillis();
                boolean[] zArr = w79Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i12 = w79Var.n.e;
                    if (length2 >= i12 * i12) {
                        Arrays.fill(zArr, false);
                        w79Var.G = i11 == 1;
                        return;
                    }
                }
                int i13 = w79Var.n.e;
                w79Var.s = new boolean[i13 * i13];
                w79Var.G = i11 == 1;
                return;
            case 20:
                ((zmc) this.b).a((v79) this.c);
                return;
            case 21:
                am7 am7Var = (am7) this.b;
                da9 da9Var = (da9) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = am7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, da9Var.a);
                        sQLitePreparedStatement2.bindString(2, da9Var.b);
                        sQLitePreparedStatement2.bindInteger(3, da9Var.c);
                        sQLitePreparedStatement2.bindInteger(4, da9Var.f);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th3) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th3;
                    }
                } catch (Exception e2) {
                    cg4.g(e2, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 22:
                ea9 ea9Var = (ea9) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList7 = ea9Var.b;
                int i14 = ea9Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    mj7.s1(i14).k4(tL_messages_quickReplies.users, false);
                    mj7.s1(i14).d4(tL_messages_quickReplies.chats, false);
                    am7.a0(i14).q1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList8 = new ArrayList();
                    for (int i15 = 0; i15 < tL_messages_quickReplies.quick_replies.size(); i15++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i15);
                        da9 da9Var2 = new da9();
                        da9Var2.a = tL_quickReply.shortcut_id;
                        da9Var2.b = tL_quickReply.shortcut;
                        da9Var2.f = tL_quickReply.count;
                        da9Var2.d = tL_quickReply.top_message;
                        da9Var2.c = i15;
                        int i16 = 0;
                        while (true) {
                            if (i16 < tL_messages_quickReplies.messages.size()) {
                                message = tL_messages_quickReplies.messages.get(i16);
                                if (message.id != tL_quickReply.top_message) {
                                    i16++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            bb7 bb7Var = new bb7(i14, message, false, true);
                            da9Var2.e = bb7Var;
                            bb7Var.r0(false);
                            da9Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList8.add(da9Var2);
                    }
                    sQLitePreparedStatement2 = arrayList8;
                }
                ea9Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList7.clear();
                    arrayList7.addAll(sQLitePreparedStatement2);
                }
                ea9Var.f = true;
                ea9Var.l();
                sv7.f(i14).k(sv7.H1, new Object[0]);
                return;
            case 23:
                ea9 ea9Var2 = (ea9) this.b;
                am7 am7Var2 = (am7) this.c;
                ArrayList arrayList9 = ea9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = am7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                            da9 da9Var3 = (da9) arrayList9.get(i17);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, da9Var3.a);
                            sQLitePreparedStatement2.bindString(2, da9Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, da9Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, da9Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        cg4.g(e3, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th4) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th4;
                }
            case 24:
                ma9 ma9Var = (ma9) this.b;
                ma9Var.b.add((String) this.c);
                ma9Var.invalidate();
                return;
            case 25:
                RLottieNative rLottieNative2 = (RLottieNative) this.b;
                RLottieNative rLottieNative3 = (RLottieNative) this.c;
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                }
                if (rLottieNative3 != null) {
                    rLottieNative3.d();
                    return;
                }
                return;
            case 26:
                ec9 ec9Var = (ec9) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = ec9Var.r;
                ec9Var.n.addAll(arrayList10);
                int size2 = arrayList10.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj = arrayList10.get(i18);
                    i18++;
                    dc9 dc9Var = (dc9) obj;
                    int i19 = 0;
                    while (true) {
                        if (i19 < arrayList11.size()) {
                            TLObject tLObject2 = ((dc9) arrayList11.get(i19)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = dc9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i19++;
                            } else if (dc9Var.c > 0) {
                                ((dc9) arrayList11.get(i19)).c = dc9Var.c;
                            }
                        } else {
                            arrayList11.add(dc9Var);
                        }
                    }
                }
                fw2 fw2Var = ec9Var.x;
                if (fw2Var != null) {
                    fw2Var.accept(arrayList10);
                }
                ec9Var.a();
                return;
            case 27:
                zd9 zd9Var = (zd9) this.b;
                wd9 wd9Var = (wd9) this.c;
                zd9Var.getClass();
                ((zq5) zd9Var.w).c(wd9Var.a, true, 0.0f, 0.0f);
                wd9Var.X.c(false);
                zd9Var.Q = null;
                zd9Var.R = false;
                zd9Var.S = null;
                return;
            case 28:
                pj9 pj9Var = (pj9) this.b;
                Runnable runnable = (Runnable) this.c;
                nj9 nj9Var = pj9Var.d;
                if (nj9Var == null || !nj9Var.f) {
                    return;
                }
                nj9Var.a();
                runnable.run();
                return;
            default:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                ok9 ok9Var = (ok9) viewArr[0];
                ok9Var.b = null;
                ok9Var.c = tL_reportResultChooseOption;
                ok9Var.d = null;
                ok9Var.f.h3.O(false);
                return;
        }
    }

    public /* synthetic */ xz8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

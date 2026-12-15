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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wz8(xz8 xz8Var, to6 to6Var, int i) {
        this.a = (byte) 0;
        this.b = xz8Var;
        this.c = to6Var;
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
        u79 u79Var;
        TLRPC.Message message;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b2 = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                xz8 xz8Var = (xz8) this.b;
                to6 to6Var = (to6) this.c;
                ProfileActivity profileActivity = xz8Var.Q2;
                m41.x(profileActivity.getParentActivity(), profileActivity.s5, to6Var.m(), to6Var.m() == 1 ? ((TLRPC.Dialog) to6Var.n(0)).id : 0L, cyb.u0(cyb.oj, xz8Var.H0), cyb.u0(cyb.qj, xz8Var.H0)).j();
                return;
            case 1:
                ((y09) this.b).f.presentFragment(ProfileActivity.b3(((Long) this.c).longValue()));
                return;
            case 2:
                e eVar = (e) this.b;
                yxb yxbVar = (yxb) this.c;
                vf1 vf1Var = new vf1(null);
                vf1Var.f = -4;
                vf1Var.e = yxbVar;
                eVar.presentFragment(vf1Var);
                return;
            case 3:
                j19 j19Var = (j19) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                j19Var.d.addAll(arrayList2);
                int i3 = j19Var.f;
                lj7.s1(i3).k2 = arrayList2;
                lj7.s1(i3).l2 = j19Var.F;
                if (j19Var.x) {
                    return;
                }
                j19Var.f();
                return;
            case 4:
                j19 j19Var2 = (j19) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList3 = j19Var2.d;
                e eVar2 = j19Var2.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                String[] split = str6.split(" ");
                ?? r8 = new String[split.length];
                int i4 = 0;
                while (i4 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = hi6.D0().S0(split[i4], true, false);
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
                    i19[] i19VarArr = j19Var2.c;
                    if (i5 >= i19VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (j19Var2.F != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                xi7 xi7Var = (xi7) arrayList3.get(i6);
                                String str8 = " " + xi7Var.a.toLowerCase();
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
                                                    r11 = new SpannableStringBuilder(xi7Var.a);
                                                }
                                                i = size;
                                                r11.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(cyb.k6)), indexOf, str9.length() + indexOf, 33);
                                                z = r11;
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                            i = size;
                                            z = r11;
                                        }
                                        if (z && i7 == split.length - 1) {
                                            arrayList5.add(xi7Var);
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
                        bm.f3(new b98((Object) j19Var2, (Object) str7, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (byte) 13));
                        return;
                    }
                    i19 i19Var = i19VarArr[i5];
                    if (i19Var == null) {
                        i2 = i5;
                        strArr = strArr2;
                        b = b2;
                    } else {
                        short s = i19Var.f;
                        b = b2;
                        String str10 = i19Var.a;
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
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(cyb.k6));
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
                                if (sQLitePreparedStatement != null && i8 == split.length - 1 && j19.G(j19Var2.f, s)) {
                                    if (s == 502) {
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= 4) {
                                                i9 = -1;
                                            } else if (dlc.h(i9).o()) {
                                                i9++;
                                            }
                                        }
                                        if (i9 < 0) {
                                        }
                                    }
                                    arrayList4.add(i19Var);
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
                p19 p19Var = (p19) this.b;
                p19Var.f.add((r19) this.c);
                p19Var.a();
                return;
            case 6:
                lpa lpaVar = (lpa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                lpaVar.i(new l85(lpaVar, tL_starGiftCollection, (byte) 26), tL_starGiftCollection.title);
                return;
            case 7:
                f39 f39Var = (f39) this.b;
                bm.g((String) this.c);
                m41.b0(f39Var.a.a).k(false).j();
                return;
            case 8:
                ((h59) this.b).D((x7a) this.c);
                return;
            case 9:
                ud1 ud1Var = (ud1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) ud1Var.a;
                p7f p7fVar = new p7f();
                p7fVar.a = 256;
                atomicReference.set(new jg0(new drd(context, p7fVar)));
                ud1Var.a((zkb) ud1Var.f);
                return;
            case 10:
                ((ekb) ((ud1) this.b).c).a((q79) this.c);
                return;
            case 11:
                h89 h89Var = (h89) this.b;
                File file = (File) this.c;
                int i10 = h89Var.c;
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
                                bg4.g(th, true);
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
                bm.f3(new wz8((Object) h89Var, (Object) sQLitePreparedStatement2, (byte) 12));
                return;
            case 12:
                h89 h89Var2 = (h89) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                h89Var2.h = true;
                if (h89Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        h89Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 13:
                m89 m89Var = (m89) this.b;
                xt4 xt4Var = (xt4) this.c;
                if (m89Var.W) {
                    return;
                }
                m89Var.e();
                m89Var.a.a((String) xt4Var.b);
                return;
            case 14:
                gd7 gd7Var = (gd7) this.b;
                xt4 xt4Var2 = (xt4) this.c;
                m89 m89Var2 = (m89) gd7Var.b;
                if (m89Var2.m0 || m89Var2.W || m89Var2.V) {
                    return;
                }
                m89Var2.m0 = true;
                m89Var2.i0 = false;
                m89Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) xt4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    m89Var2.n0 = pointFArr;
                    m89Var2.invalidate();
                }
                bm.g3(new wz8((Object) m89Var2, (Object) xt4Var2, (byte) 13), z3 ? 450L : 0L);
                return;
            case 15:
                ((v89) this.b).c0((AnimatorSet) this.c);
                return;
            case 16:
                v89 v89Var = (v89) this.b;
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
                    bg4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    bm.f3(new wz8((Object) v89Var, (Object) file2, (byte) 18));
                    return;
                }
                return;
            case 17:
                final v89 v89Var2 = (v89) this.b;
                m89 m89Var3 = (m89) this.c;
                if (m89.d(v89Var2.getParentActivity())) {
                    m89Var3.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b3 = z2 ? (byte) 1 : (byte) 0;
                    xmc xmcVar = new xmc() { // from class: p89
                        @Override // xmc
                        public final void a(Object obj) {
                            byte b4 = b3;
                            v89 v89Var3 = v89Var2;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (v89Var3.getParentActivity() != null) {
                                        v11.u(v89Var3.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    j99 j99Var = v89Var3.d;
                                    if (j99Var != null && !v89Var3.isFinished) {
                                        j99Var.d1(R.drawable.msg_download, hi6.M0(2131746113, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    mg8 mg8Var = new mg8(10, false, false, null);
                    mg8Var.J = (byte) 1;
                    mg8Var.K = false;
                    mg8Var.F = false;
                    mg8Var.Y = new lp3((Object) vbVar, (Object) v89Var2, (Object) xmcVar, (byte) 27);
                    v89Var2.presentFragment(mg8Var);
                    return;
                }
                return;
            case 18:
                final v89 v89Var3 = (v89) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = v89Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new xmc() { // from class: p89
                        @Override // xmc
                        public final void a(Object obj) {
                            byte b4 = b2;
                            v89 v89Var32 = v89Var3;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (v89Var32.getParentActivity() != null) {
                                        v11.u(v89Var32.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    j99 j99Var = v89Var32.d;
                                    if (j99Var != null && !v89Var32.isFinished) {
                                        j99Var.d1(R.drawable.msg_download, hi6.M0(2131746113, null), null);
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
                j99 j99Var = (j99) this.b;
                u79 u79Var2 = (u79) this.c;
                v79 v79Var = j99Var.t0;
                if (v79Var.q == 2 && v79Var.o < 1.0f) {
                    v79Var.m = u79Var2;
                    j99Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                j99Var.r2 = j99.j(j99Var.p2, 0.03f, 0.005f);
                j99Var.p2 = currentAnimationTimeMillis;
                u79 u79Var3 = v79Var.m;
                if (u79Var3 == null) {
                    v79Var.m = u79Var2;
                    v79Var.n = null;
                    v79Var.o = 1.0f;
                    return;
                }
                int i11 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (v79Var.o < 1.0f && (u79Var = v79Var.n) != null) {
                    u79Var3 = u79Var;
                }
                v79Var.n = u79Var3;
                v79Var.m = u79Var2;
                v79Var.o = 0.0f;
                v79Var.q = i11;
                v79Var.p = System.currentTimeMillis();
                boolean[] zArr = v79Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i12 = v79Var.n.e;
                    if (length2 >= i12 * i12) {
                        Arrays.fill(zArr, false);
                        v79Var.G = i11 == 1;
                        return;
                    }
                }
                int i13 = v79Var.n.e;
                v79Var.s = new boolean[i13 * i13];
                v79Var.G = i11 == 1;
                return;
            case 20:
                ((xmc) this.b).a((u79) this.c);
                return;
            case 21:
                zl7 zl7Var = (zl7) this.b;
                ca9 ca9Var = (ca9) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = zl7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, ca9Var.a);
                        sQLitePreparedStatement2.bindString(2, ca9Var.b);
                        sQLitePreparedStatement2.bindInteger(3, ca9Var.c);
                        sQLitePreparedStatement2.bindInteger(4, ca9Var.f);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th3) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th3;
                    }
                } catch (Exception e2) {
                    bg4.g(e2, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 22:
                da9 da9Var = (da9) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList7 = da9Var.b;
                int i14 = da9Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    lj7.s1(i14).k4(tL_messages_quickReplies.users, false);
                    lj7.s1(i14).d4(tL_messages_quickReplies.chats, false);
                    zl7.a0(i14).q1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList8 = new ArrayList();
                    for (int i15 = 0; i15 < tL_messages_quickReplies.quick_replies.size(); i15++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i15);
                        ca9 ca9Var2 = new ca9();
                        ca9Var2.a = tL_quickReply.shortcut_id;
                        ca9Var2.b = tL_quickReply.shortcut;
                        ca9Var2.f = tL_quickReply.count;
                        ca9Var2.d = tL_quickReply.top_message;
                        ca9Var2.c = i15;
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
                            ab7 ab7Var = new ab7(i14, message, false, true);
                            ca9Var2.e = ab7Var;
                            ab7Var.r0(false);
                            ca9Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList8.add(ca9Var2);
                    }
                    sQLitePreparedStatement2 = arrayList8;
                }
                da9Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList7.clear();
                    arrayList7.addAll(sQLitePreparedStatement2);
                }
                da9Var.f = true;
                da9Var.l();
                rv7.f(i14).k(rv7.H1, new Object[0]);
                return;
            case 23:
                da9 da9Var2 = (da9) this.b;
                zl7 zl7Var2 = (zl7) this.c;
                ArrayList arrayList9 = da9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = zl7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                            ca9 ca9Var3 = (ca9) arrayList9.get(i17);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, ca9Var3.a);
                            sQLitePreparedStatement2.bindString(2, ca9Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, ca9Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, ca9Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        bg4.g(e3, true);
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
                la9 la9Var = (la9) this.b;
                la9Var.b.add((String) this.c);
                la9Var.invalidate();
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
                dc9 dc9Var = (dc9) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = dc9Var.r;
                dc9Var.n.addAll(arrayList10);
                int size2 = arrayList10.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj = arrayList10.get(i18);
                    i18++;
                    cc9 cc9Var = (cc9) obj;
                    int i19 = 0;
                    while (true) {
                        if (i19 < arrayList11.size()) {
                            TLObject tLObject2 = ((cc9) arrayList11.get(i19)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = cc9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i19++;
                            } else if (cc9Var.c > 0) {
                                ((cc9) arrayList11.get(i19)).c = cc9Var.c;
                            }
                        } else {
                            arrayList11.add(cc9Var);
                        }
                    }
                }
                fw2 fw2Var = dc9Var.x;
                if (fw2Var != null) {
                    fw2Var.accept(arrayList10);
                }
                dc9Var.a();
                return;
            case 27:
                yd9 yd9Var = (yd9) this.b;
                vd9 vd9Var = (vd9) this.c;
                yd9Var.getClass();
                ((yq5) yd9Var.w).c(vd9Var.a, true, 0.0f, 0.0f);
                vd9Var.X.c(false);
                yd9Var.Q = null;
                yd9Var.R = false;
                yd9Var.S = null;
                return;
            case 28:
                oj9 oj9Var = (oj9) this.b;
                Runnable runnable = (Runnable) this.c;
                mj9 mj9Var = oj9Var.d;
                if (mj9Var == null || !mj9Var.f) {
                    return;
                }
                mj9Var.a();
                runnable.run();
                return;
            default:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                nk9 nk9Var = (nk9) viewArr[0];
                nk9Var.b = null;
                nk9Var.c = tL_reportResultChooseOption;
                nk9Var.d = null;
                nk9Var.f.h3.O(false);
                return;
        }
    }

    public /* synthetic */ wz8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

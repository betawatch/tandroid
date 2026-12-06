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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class zy8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zy8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:239:0x047f, code lost:
    
        if (r4 != null) goto L208;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032e  */
    /* JADX WARN: Type inference failed for: r0v133 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r0v55, types: [android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.lang.String[]] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [android.text.SpannableStringBuilder] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r4v27, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        ArrayList arrayList;
        boolean z;
        String str;
        String str2;
        int i2;
        String str3;
        String[] strArr;
        String str4;
        SQLitePreparedStatement sQLitePreparedStatement;
        String str5;
        String str6;
        RLottieNative rLottieNative;
        t59 t59Var;
        TLRPC.Message message;
        byte b = 9;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b2 = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                gz8 gz8Var = (gz8) this.b;
                String str7 = (String) this.c;
                ArrayList arrayList2 = gz8Var.d;
                e eVar = gz8Var.e;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                String[] split = str7.split(" ");
                ?? r10 = new String[split.length];
                int i3 = 0;
                while (i3 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = fg6.D0().S0(split[i3], true, false);
                    r10[i3] = S0;
                    if (S0.equals(split[i3])) {
                        r10[i3] = sQLitePreparedStatement3;
                    }
                    i3++;
                    sQLitePreparedStatement2 = sQLitePreparedStatement3;
                }
                SQLitePreparedStatement sQLitePreparedStatement4 = sQLitePreparedStatement2;
                int i4 = 0;
                String[] strArr2 = r10;
                while (true) {
                    fz8[] fz8VarArr = gz8Var.c;
                    byte b3 = b2;
                    if (i4 >= fz8VarArr.length) {
                        String str8 = str7;
                        String[] strArr3 = strArr2;
                        if (gz8Var.F != null) {
                            int size = arrayList2.size();
                            int i5 = 0;
                            while (i5 < size) {
                                dh7 dh7Var = (dh7) arrayList2.get(i5);
                                String str9 = " " + dh7Var.a.toLowerCase();
                                ?? r12 = sQLitePreparedStatement4;
                                int i6 = 0;
                                while (true) {
                                    if (i6 < split.length) {
                                        if (split[i6].length() != 0) {
                                            String str10 = split[i6];
                                            int indexOf = str9.indexOf(" " + str10);
                                            i = size;
                                            if (indexOf < 0 && (str = strArr3[i6]) != null) {
                                                indexOf = str9.indexOf(" ".concat(str));
                                                str10 = str;
                                            }
                                            if (indexOf >= 0) {
                                                if (r12 == 0) {
                                                    r12 = new SpannableStringBuilder(dh7Var.a);
                                                }
                                                arrayList = arrayList2;
                                                r12.setSpan(new ForegroundColorSpan(eVar.getThemedColor(svb.q6)), indexOf, str10.length() + indexOf, 33);
                                                z = r12;
                                            }
                                        } else {
                                            i = size;
                                            arrayList = arrayList2;
                                            z = r12;
                                        }
                                        if (z && i6 == split.length - 1) {
                                            arrayList4.add(dh7Var);
                                            arrayList5.add(z);
                                        }
                                        i6++;
                                        size = i;
                                        arrayList2 = arrayList;
                                        r12 = z;
                                    } else {
                                        i = size;
                                    }
                                }
                                i5++;
                                size = i;
                                arrayList2 = arrayList2;
                            }
                        }
                        ul.e3(new rv7(gz8Var, str8, arrayList3, arrayList4, arrayList5));
                        return;
                    }
                    fz8 fz8Var = fz8VarArr[i4];
                    if (fz8Var == null) {
                        str2 = str7;
                    } else {
                        short s = fz8Var.f;
                        String str11 = fz8Var.a;
                        String str12 = " " + str11.toLowerCase();
                        str2 = str7;
                        SQLitePreparedStatement sQLitePreparedStatement5 = sQLitePreparedStatement4;
                        int i7 = 0;
                        strArr2 = strArr2;
                        while (i7 < split.length) {
                            if (split[i7].length() != 0) {
                                String str13 = split[i7];
                                i2 = i4;
                                int indexOf2 = str12.indexOf(" " + str13);
                                if (indexOf2 >= 0 || (str6 = strArr2[i7]) == null) {
                                    str5 = str13;
                                } else {
                                    indexOf2 = str12.indexOf(" ".concat(str6));
                                    str5 = str6;
                                }
                                if (indexOf2 >= 0) {
                                    String str14 = str5;
                                    ?? spannableStringBuilder = sQLitePreparedStatement5 == null ? new SpannableStringBuilder(str11) : sQLitePreparedStatement5;
                                    str3 = str12;
                                    strArr = strArr2;
                                    ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar.getThemedColor(svb.q6));
                                    int length = str14.length() + indexOf2;
                                    str4 = str11;
                                    spannableStringBuilder.setSpan(foregroundColorSpan, indexOf2, length, 33);
                                    sQLitePreparedStatement = spannableStringBuilder;
                                } else {
                                    i4 = i2 + 1;
                                    b2 = b3;
                                    str7 = str2;
                                    strArr2 = strArr2;
                                }
                            } else {
                                i2 = i4;
                                str3 = str12;
                                strArr = strArr2;
                                str4 = str11;
                                sQLitePreparedStatement = sQLitePreparedStatement5;
                            }
                            if (sQLitePreparedStatement != null && i7 == split.length - 1 && gz8.G(gz8Var.f, s)) {
                                if (s == 502) {
                                    int i8 = 0;
                                    while (true) {
                                        if (i8 >= 4) {
                                            i8 = -1;
                                        } else if (uic.h(i8).o()) {
                                            i8++;
                                        }
                                    }
                                    if (i8 < 0) {
                                    }
                                }
                                arrayList3.add(fz8Var);
                                arrayList5.add(sQLitePreparedStatement);
                            }
                            i7++;
                            sQLitePreparedStatement5 = sQLitePreparedStatement;
                            i4 = i2;
                            str11 = str4;
                            str12 = str3;
                            strArr2 = strArr;
                        }
                    }
                    i2 = i4;
                    i4 = i2 + 1;
                    b2 = b3;
                    str7 = str2;
                    strArr2 = strArr2;
                }
                break;
            case 1:
                mz8 mz8Var = (mz8) this.b;
                mz8Var.f.add((oz8) this.c);
                mz8Var.a();
                return;
            case 2:
                mna mnaVar = (mna) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                mnaVar.i(new j75(mnaVar, tL_starGiftCollection, (byte) 24), tL_starGiftCollection.title);
                return;
            case 3:
                b19 b19Var = (b19) this.b;
                ul.g((String) this.c);
                h41.b0(b19Var.a.a).k(false).j();
                return;
            case 4:
                ((c39) this.b).z((c6a) this.c);
                return;
            case 5:
                md1 md1Var = (md1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) md1Var.b;
                b5f b5fVar = new b5f();
                b5fVar.a = 256;
                atomicReference.set(new dg0(new pod(context, b5fVar)));
                md1Var.a((pib) md1Var.f);
                return;
            case 6:
                ((vhb) ((md1) this.b).d).a((p59) this.c);
                return;
            case 7:
                g69 g69Var = (g69) this.b;
                File file = (File) this.c;
                int i9 = g69Var.c;
                try {
                    rLottieNative = RLottieNative.a(file.getAbsolutePath(), null, null, null, 0, null);
                    if (rLottieNative != null) {
                        try {
                            Bitmap.Config config = Bitmap.Config.ARGB_8888;
                            Bitmap createBitmap = Bitmap.createBitmap(i9, i9, config);
                            rLottieNative.c(0, createBitmap, true);
                            ?? createBitmap2 = Bitmap.createBitmap(i9, i9, config);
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
                                if4.g(th, true);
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
                ul.e3(new zy8(g69Var, sQLitePreparedStatement2, (byte) 8));
                return;
            case 8:
                g69 g69Var2 = (g69) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                g69Var2.h = true;
                if (g69Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        g69Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 9:
                m69 m69Var = (m69) this.b;
                et4 et4Var = (et4) this.c;
                if (m69Var.W) {
                    return;
                }
                m69Var.e();
                m69Var.a.c((String) et4Var.b);
                return;
            case 10:
                q97 q97Var = (q97) this.b;
                et4 et4Var2 = (et4) this.c;
                m69 m69Var2 = (m69) q97Var.b;
                if (m69Var2.m0 || m69Var2.W || m69Var2.V) {
                    return;
                }
                m69Var2.m0 = true;
                m69Var2.i0 = false;
                m69Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) et4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    m69Var2.n0 = pointFArr;
                    m69Var2.invalidate();
                }
                ul.f3(new zy8(m69Var2, et4Var2, b), z3 ? 450L : 0L);
                return;
            case 11:
                ((u69) this.b).b0((AnimatorSet) this.c);
                return;
            case 12:
                u69 u69Var = (u69) this.b;
                Bitmap bitmap2 = (Bitmap) this.c;
                File file2 = new File(ul.E0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file2);
                    try {
                        z2 = bitmap2.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    if4.g(e, true);
                }
                bitmap2.recycle();
                if (z2) {
                    ul.e3(new zy8(u69Var, file2, (byte) 14));
                    return;
                }
                return;
            case 13:
                final u69 u69Var2 = (u69) this.b;
                m69 m69Var3 = (m69) this.c;
                if (m69.d(u69Var2.getParentActivity())) {
                    m69Var3.e();
                    ub ubVar = new ub(b);
                    final byte b4 = z2 ? (byte) 1 : (byte) 0;
                    mkc mkcVar = new mkc() { // from class: p69
                        @Override // mkc
                        public final void a(Object obj) {
                            byte b5 = b4;
                            u69 u69Var3 = u69Var2;
                            switch (b5) {
                                case 0:
                                    String str15 = (String) obj;
                                    if (u69Var3.getParentActivity() != null) {
                                        q11.u(u69Var3.getParentActivity(), str15);
                                        break;
                                    }
                                    break;
                                default:
                                    i79 i79Var = u69Var3.d;
                                    if (i79Var != null && !u69Var3.isFinished) {
                                        i79Var.d1(R.drawable.msg_download, fg6.M0(2131746146, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    le8 le8Var = new le8(10, false, false, null);
                    le8Var.J = (byte) 1;
                    le8Var.K = false;
                    le8Var.F = false;
                    le8Var.Y = new uo3((Object) ubVar, (Object) u69Var2, (Object) mkcVar, (byte) 26);
                    u69Var2.presentFragment(le8Var);
                    return;
                }
                return;
            case 14:
                final u69 u69Var3 = (u69) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = u69Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.g0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new mkc() { // from class: p69
                        @Override // mkc
                        public final void a(Object obj) {
                            byte b5 = b2;
                            u69 u69Var32 = u69Var3;
                            switch (b5) {
                                case 0:
                                    String str15 = (String) obj;
                                    if (u69Var32.getParentActivity() != null) {
                                        q11.u(u69Var32.getParentActivity(), str15);
                                        break;
                                    }
                                    break;
                                default:
                                    i79 i79Var = u69Var32.d;
                                    if (i79Var != null && !u69Var32.isFinished) {
                                        i79Var.d1(R.drawable.msg_download, fg6.M0(2131746146, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 15:
                i79 i79Var = (i79) this.b;
                t59 t59Var2 = (t59) this.c;
                u59 u59Var = i79Var.t0;
                if (u59Var.q == 2 && u59Var.o < 1.0f) {
                    u59Var.m = t59Var2;
                    i79Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                i79Var.r2 = i79.j(i79Var.p2, 0.03f, 0.005f);
                i79Var.p2 = currentAnimationTimeMillis;
                t59 t59Var3 = u59Var.m;
                if (t59Var3 == null) {
                    u59Var.m = t59Var2;
                    u59Var.n = null;
                    u59Var.o = 1.0f;
                    return;
                }
                int i10 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (u59Var.o < 1.0f && (t59Var = u59Var.n) != null) {
                    t59Var3 = t59Var;
                }
                u59Var.n = t59Var3;
                u59Var.m = t59Var2;
                u59Var.o = 0.0f;
                u59Var.q = i10;
                u59Var.p = System.currentTimeMillis();
                boolean[] zArr = u59Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i11 = u59Var.n.e;
                    if (length2 >= i11 * i11) {
                        Arrays.fill(zArr, false);
                        u59Var.G = i10 == 1;
                        return;
                    }
                }
                int i12 = u59Var.n.e;
                u59Var.s = new boolean[i12 * i12];
                u59Var.G = i10 == 1;
                return;
            case 16:
                ((mkc) this.b).a((t59) this.c);
                return;
            case 17:
                gk7 gk7Var = (gk7) this.b;
                c89 c89Var = (c89) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = gk7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, c89Var.a);
                        sQLitePreparedStatement2.bindString(2, c89Var.b);
                        sQLitePreparedStatement2.bindInteger(3, c89Var.c);
                        sQLitePreparedStatement2.bindInteger(4, c89Var.f);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th3) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th3;
                    }
                } catch (Exception e2) {
                    if4.g(e2, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 18:
                d89 d89Var = (d89) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList6 = d89Var.b;
                int i13 = d89Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    qh7.s1(i13).k4(tL_messages_quickReplies.users, false);
                    qh7.s1(i13).d4(tL_messages_quickReplies.chats, false);
                    gk7.a0(i13).o1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList7 = new ArrayList();
                    for (int i14 = 0; i14 < tL_messages_quickReplies.quick_replies.size(); i14++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i14);
                        c89 c89Var2 = new c89();
                        c89Var2.a = tL_quickReply.shortcut_id;
                        c89Var2.b = tL_quickReply.shortcut;
                        c89Var2.f = tL_quickReply.count;
                        c89Var2.d = tL_quickReply.top_message;
                        c89Var2.c = i14;
                        int i15 = 0;
                        while (true) {
                            if (i15 < tL_messages_quickReplies.messages.size()) {
                                message = tL_messages_quickReplies.messages.get(i15);
                                if (message.id != tL_quickReply.top_message) {
                                    i15++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            k97 k97Var = new k97(i13, message, false, true);
                            c89Var2.e = k97Var;
                            k97Var.r0(false);
                            c89Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList7.add(c89Var2);
                    }
                    sQLitePreparedStatement2 = arrayList7;
                }
                d89Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList6.clear();
                    arrayList6.addAll(sQLitePreparedStatement2);
                }
                d89Var.f = true;
                d89Var.l();
                yt7.f(i13).k(yt7.H1, new Object[0]);
                return;
            case 19:
                d89 d89Var2 = (d89) this.b;
                gk7 gk7Var2 = (gk7) this.c;
                ArrayList arrayList8 = d89Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = gk7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i16 = 0; i16 < arrayList8.size(); i16++) {
                            c89 c89Var3 = (c89) arrayList8.get(i16);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, c89Var3.a);
                            sQLitePreparedStatement2.bindString(2, c89Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, c89Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, c89Var3.f);
                            sQLitePreparedStatement2.step();
                        }
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    } catch (Exception e3) {
                        if4.g(e3, true);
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
            case 20:
                l89 l89Var = (l89) this.b;
                l89Var.b.add((String) this.c);
                l89Var.invalidate();
                return;
            case 21:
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
            case 22:
                da9 da9Var = (da9) this.b;
                ArrayList arrayList9 = (ArrayList) this.c;
                ArrayList arrayList10 = da9Var.r;
                da9Var.n.addAll(arrayList9);
                int size2 = arrayList9.size();
                int i17 = 0;
                while (i17 < size2) {
                    Object obj = arrayList9.get(i17);
                    i17++;
                    ca9 ca9Var = (ca9) obj;
                    int i18 = 0;
                    while (true) {
                        if (i18 < arrayList10.size()) {
                            TLObject tLObject2 = ((ca9) arrayList10.get(i18)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = ca9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i18++;
                            } else if (ca9Var.c > 0) {
                                ((ca9) arrayList10.get(i18)).c = ca9Var.c;
                            }
                        } else {
                            arrayList10.add(ca9Var);
                        }
                    }
                }
                pv2 pv2Var = da9Var.x;
                if (pv2Var != null) {
                    pv2Var.accept(arrayList9);
                }
                da9Var.a();
                return;
            case 23:
                xb9 xb9Var = (xb9) this.b;
                ub9 ub9Var = (ub9) this.c;
                xb9Var.getClass();
                ((yo5) xb9Var.w).c(ub9Var.a, true, 0.0f, 0.0f);
                ub9Var.X.c(false);
                xb9Var.P = null;
                xb9Var.Q = false;
                xb9Var.R = null;
                return;
            case 24:
                ph9 ph9Var = (ph9) this.b;
                Runnable runnable = (Runnable) this.c;
                nh9 nh9Var = ph9Var.d;
                if (nh9Var == null || !nh9Var.f) {
                    return;
                }
                nh9Var.a();
                runnable.run();
                return;
            case 25:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                ni9 ni9Var = (ni9) viewArr[0];
                ni9Var.b = null;
                ni9Var.c = tL_reportResultChooseOption;
                ni9Var.d = null;
                ni9Var.f.h3.O(false);
                return;
            case 26:
                View[] viewArr2 = (View[]) this.b;
                TLRPC.TL_channels_sponsoredMessageReportResultChooseOption tL_channels_sponsoredMessageReportResultChooseOption = (TLRPC.TL_channels_sponsoredMessageReportResultChooseOption) this.c;
                ni9 ni9Var2 = (ni9) viewArr2[0];
                ni9Var2.b = tL_channels_sponsoredMessageReportResultChooseOption;
                ni9Var2.c = null;
                ni9Var2.d = null;
                ni9Var2.f.h3.O(false);
                return;
            case 27:
                ((ni9) ((View[]) this.b)[0]).b((TLRPC.TL_reportResultAddComment) this.c);
                return;
            case 28:
                Runnable runnable2 = (Runnable) this.b;
                h41 h41Var = (h41) this.c;
                runnable2.run();
                h41Var.c(fg6.M0(2131754481, null)).j();
                return;
            default:
                e eVar2 = (e) this.b;
                si9 si9Var = (si9) this.c;
                h41.b0(eVar2).c(fg6.M0(2131754481, null)).j();
                ul.e3(si9Var);
                return;
        }
    }
}

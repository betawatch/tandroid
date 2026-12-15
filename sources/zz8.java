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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zz8 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zz8(a09 a09Var, wo6 wo6Var, int i) {
        this.a = (byte) 0;
        this.b = a09Var;
        this.c = wo6Var;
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
        x79 x79Var;
        TLRPC.Message message;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        final byte b2 = 1;
        boolean z2 = false;
        z2 = false;
        z2 = false;
        z2 = false;
        switch (this.a) {
            case 0:
                a09 a09Var = (a09) this.b;
                wo6 wo6Var = (wo6) this.c;
                ProfileActivity profileActivity = a09Var.Q2;
                m41.x(profileActivity.getParentActivity(), profileActivity.s5, wo6Var.m(), wo6Var.m() == 1 ? ((TLRPC.Dialog) wo6Var.n(0)).id : 0L, gyb.u0(gyb.oj, a09Var.H0), gyb.u0(gyb.qj, a09Var.H0)).j();
                return;
            case 1:
                ((b19) this.b).f.presentFragment(ProfileActivity.b3(((Long) this.c).longValue()));
                return;
            case 2:
                e eVar = (e) this.b;
                cyb cybVar = (cyb) this.c;
                vf1 vf1Var = new vf1(null);
                vf1Var.f = -4;
                vf1Var.e = cybVar;
                eVar.presentFragment(vf1Var);
                return;
            case 3:
                m19 m19Var = (m19) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                m19Var.d.addAll(arrayList2);
                int i3 = m19Var.f;
                oj7.s1(i3).k2 = arrayList2;
                oj7.s1(i3).l2 = m19Var.F;
                if (m19Var.x) {
                    return;
                }
                m19Var.f();
                return;
            case 4:
                m19 m19Var2 = (m19) this.b;
                String str6 = (String) this.c;
                ArrayList arrayList3 = m19Var2.d;
                e eVar2 = m19Var2.e;
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                ArrayList arrayList6 = new ArrayList();
                String[] split = str6.split(" ");
                ?? r8 = new String[split.length];
                int i4 = 0;
                while (i4 < split.length) {
                    SQLitePreparedStatement sQLitePreparedStatement3 = sQLitePreparedStatement2;
                    String S0 = ki6.D0().S0(split[i4], true, false);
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
                    l19[] l19VarArr = m19Var2.c;
                    if (i5 >= l19VarArr.length) {
                        String[] strArr3 = strArr2;
                        String str7 = str6;
                        if (m19Var2.F != null) {
                            int size = arrayList3.size();
                            int i6 = 0;
                            while (i6 < size) {
                                aj7 aj7Var = (aj7) arrayList3.get(i6);
                                String str8 = " " + aj7Var.a.toLowerCase();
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
                                                    r11 = new SpannableStringBuilder(aj7Var.a);
                                                }
                                                i = size;
                                                r11.setSpan(new ForegroundColorSpan(eVar2.getThemedColor(gyb.k6)), indexOf, str9.length() + indexOf, 33);
                                                z = r11;
                                            }
                                        } else {
                                            arrayList = arrayList3;
                                            i = size;
                                            z = r11;
                                        }
                                        if (z && i7 == split.length - 1) {
                                            arrayList5.add(aj7Var);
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
                        bm.f3(new e98((Object) m19Var2, (Object) str7, (Object) arrayList4, (Object) arrayList5, (Object) arrayList6, (byte) 13));
                        return;
                    }
                    l19 l19Var = l19VarArr[i5];
                    if (l19Var == null) {
                        i2 = i5;
                        strArr = strArr2;
                        b = b2;
                    } else {
                        short s = l19Var.f;
                        b = b2;
                        String str10 = l19Var.a;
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
                                        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(eVar2.getThemedColor(gyb.k6));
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
                                if (sQLitePreparedStatement != null && i8 == split.length - 1 && m19.G(m19Var2.f, s)) {
                                    if (s == 502) {
                                        int i9 = 0;
                                        while (true) {
                                            if (i9 >= 4) {
                                                i9 = -1;
                                            } else if (ilc.h(i9).o()) {
                                                i9++;
                                            }
                                        }
                                        if (i9 < 0) {
                                        }
                                    }
                                    arrayList4.add(l19Var);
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
                s19 s19Var = (s19) this.b;
                s19Var.f.add((u19) this.c);
                s19Var.a();
                return;
            case 6:
                opa opaVar = (opa) this.b;
                TL_stars.TL_starGiftCollection tL_starGiftCollection = (TL_stars.TL_starGiftCollection) this.c;
                opaVar.i(new o85(opaVar, tL_starGiftCollection, (byte) 26), tL_starGiftCollection.title);
                return;
            case 7:
                i39 i39Var = (i39) this.b;
                bm.g((String) this.c);
                m41.b0(i39Var.a.a).k(false).j();
                return;
            case 8:
                ((k59) this.b).D((a8a) this.c);
                return;
            case 9:
                ud1 ud1Var = (ud1) this.b;
                Context context = (Context) this.c;
                AtomicReference atomicReference = (AtomicReference) ud1Var.a;
                t7f t7fVar = new t7f();
                t7fVar.a = 256;
                atomicReference.set(new jg0(new hrd(context, t7fVar)));
                ud1Var.a((elb) ud1Var.f);
                return;
            case 10:
                ((jkb) ((ud1) this.b).c).a((t79) this.c);
                return;
            case 11:
                k89 k89Var = (k89) this.b;
                File file = (File) this.c;
                int i10 = k89Var.c;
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
                bm.f3(new zz8((Object) k89Var, (Object) sQLitePreparedStatement2, (byte) 12));
                return;
            case 12:
                k89 k89Var2 = (k89) this.b;
                Bitmap bitmap = (Bitmap) this.c;
                k89Var2.h = true;
                if (k89Var2.e) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        return;
                    }
                    return;
                } else {
                    if (bitmap != null) {
                        k89Var2.d.a(bitmap);
                        return;
                    }
                    return;
                }
            case 13:
                p89 p89Var = (p89) this.b;
                yt4 yt4Var = (yt4) this.c;
                if (p89Var.W) {
                    return;
                }
                p89Var.e();
                p89Var.a.b((String) yt4Var.b);
                return;
            case 14:
                jd7 jd7Var = (jd7) this.b;
                yt4 yt4Var2 = (yt4) this.c;
                p89 p89Var2 = (p89) jd7Var.b;
                if (p89Var2.m0 || p89Var2.W || p89Var2.V) {
                    return;
                }
                p89Var2.m0 = true;
                p89Var2.i0 = false;
                p89Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) yt4Var2.c;
                boolean z3 = pointFArr.length >= 3;
                if (z3) {
                    p89Var2.n0 = pointFArr;
                    p89Var2.invalidate();
                }
                bm.g3(new zz8((Object) p89Var2, (Object) yt4Var2, (byte) 13), z3 ? 450L : 0L);
                return;
            case 15:
                ((y89) this.b).c0((AnimatorSet) this.c);
                return;
            case 16:
                y89 y89Var = (y89) this.b;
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
                    bm.f3(new zz8((Object) y89Var, (Object) file2, (byte) 18));
                    return;
                }
                return;
            case 17:
                final y89 y89Var2 = (y89) this.b;
                p89 p89Var3 = (p89) this.c;
                if (p89.d(y89Var2.getParentActivity())) {
                    p89Var3.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b3 = z2 ? (byte) 1 : (byte) 0;
                    cnc cncVar = new cnc() { // from class: s89
                        @Override // cnc
                        public final void a(Object obj) {
                            byte b4 = b3;
                            y89 y89Var3 = y89Var2;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (y89Var3.getParentActivity() != null) {
                                        v11.u(y89Var3.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    m99 m99Var = y89Var3.d;
                                    if (m99Var != null && !y89Var3.isFinished) {
                                        m99Var.d1(R.drawable.msg_download, ki6.M0(2131746113, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    pg8 pg8Var = new pg8(10, false, false, null);
                    pg8Var.J = (byte) 1;
                    pg8Var.K = false;
                    pg8Var.F = false;
                    pg8Var.Y = new lp3((Object) vbVar, (Object) y89Var2, (Object) cncVar, (byte) 27);
                    y89Var2.presentFragment(pg8Var);
                    return;
                }
                return;
            case 18:
                final y89 y89Var3 = (y89) this.b;
                File file3 = (File) this.c;
                Activity parentActivity = y89Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file3.getAbsolutePath(), parentActivity, 0, file3.getName(), "image/png", new cnc() { // from class: s89
                        @Override // cnc
                        public final void a(Object obj) {
                            byte b4 = b2;
                            y89 y89Var32 = y89Var3;
                            switch (b4) {
                                case 0:
                                    String str14 = (String) obj;
                                    if (y89Var32.getParentActivity() != null) {
                                        v11.u(y89Var32.getParentActivity(), str14);
                                        break;
                                    }
                                    break;
                                default:
                                    m99 m99Var = y89Var32.d;
                                    if (m99Var != null && !y89Var32.isFinished) {
                                        m99Var.d1(R.drawable.msg_download, ki6.M0(2131746113, null), null);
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
                m99 m99Var = (m99) this.b;
                x79 x79Var2 = (x79) this.c;
                y79 y79Var = m99Var.t0;
                if (y79Var.q == 2 && y79Var.o < 1.0f) {
                    y79Var.m = x79Var2;
                    m99Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                m99Var.r2 = m99.j(m99Var.p2, 0.03f, 0.005f);
                m99Var.p2 = currentAnimationTimeMillis;
                x79 x79Var3 = y79Var.m;
                if (x79Var3 == null) {
                    y79Var.m = x79Var2;
                    y79Var.n = null;
                    y79Var.o = 1.0f;
                    return;
                }
                int i11 = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (y79Var.o < 1.0f && (x79Var = y79Var.n) != null) {
                    x79Var3 = x79Var;
                }
                y79Var.n = x79Var3;
                y79Var.m = x79Var2;
                y79Var.o = 0.0f;
                y79Var.q = i11;
                y79Var.p = System.currentTimeMillis();
                boolean[] zArr = y79Var.s;
                if (zArr != null) {
                    int length2 = zArr.length;
                    int i12 = y79Var.n.e;
                    if (length2 >= i12 * i12) {
                        Arrays.fill(zArr, false);
                        y79Var.G = i11 == 1;
                        return;
                    }
                }
                int i13 = y79Var.n.e;
                y79Var.s = new boolean[i13 * i13];
                y79Var.G = i11 == 1;
                return;
            case 20:
                ((cnc) this.b).a((x79) this.c);
                return;
            case 21:
                cm7 cm7Var = (cm7) this.b;
                fa9 fa9Var = (fa9) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = cm7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement2.requery();
                        sQLitePreparedStatement2.bindInteger(1, fa9Var.a);
                        sQLitePreparedStatement2.bindString(2, fa9Var.b);
                        sQLitePreparedStatement2.bindInteger(3, fa9Var.c);
                        sQLitePreparedStatement2.bindInteger(4, fa9Var.f);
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
                ga9 ga9Var = (ga9) this.b;
                TLObject tLObject = (TLObject) this.c;
                ArrayList arrayList7 = ga9Var.b;
                int i14 = ga9Var.a;
                if (tLObject instanceof TLRPC.TL_messages_quickReplies) {
                    TLRPC.TL_messages_quickReplies tL_messages_quickReplies = (TLRPC.TL_messages_quickReplies) tLObject;
                    oj7.s1(i14).k4(tL_messages_quickReplies.users, false);
                    oj7.s1(i14).d4(tL_messages_quickReplies.chats, false);
                    cm7.a0(i14).q1(tL_messages_quickReplies.users, tL_messages_quickReplies.chats, true, true);
                    ?? arrayList8 = new ArrayList();
                    for (int i15 = 0; i15 < tL_messages_quickReplies.quick_replies.size(); i15++) {
                        TLRPC.TL_quickReply tL_quickReply = tL_messages_quickReplies.quick_replies.get(i15);
                        fa9 fa9Var2 = new fa9();
                        fa9Var2.a = tL_quickReply.shortcut_id;
                        fa9Var2.b = tL_quickReply.shortcut;
                        fa9Var2.f = tL_quickReply.count;
                        fa9Var2.d = tL_quickReply.top_message;
                        fa9Var2.c = i15;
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
                            db7 db7Var = new db7(i14, message, false, true);
                            fa9Var2.e = db7Var;
                            db7Var.r0(false);
                            fa9Var2.e.l(tL_quickReply.shortcut_id, tL_quickReply.shortcut);
                        }
                        arrayList8.add(fa9Var2);
                    }
                    sQLitePreparedStatement2 = arrayList8;
                }
                ga9Var.e = false;
                if (sQLitePreparedStatement2 != null) {
                    arrayList7.clear();
                    arrayList7.addAll(sQLitePreparedStatement2);
                }
                ga9Var.f = true;
                ga9Var.l();
                uv7.f(i14).k(uv7.H1, new Object[0]);
                return;
            case 23:
                ga9 ga9Var2 = (ga9) this.b;
                cm7 cm7Var2 = (cm7) this.c;
                ArrayList arrayList9 = ga9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = cm7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement2 = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i17 = 0; i17 < arrayList9.size(); i17++) {
                            fa9 fa9Var3 = (fa9) arrayList9.get(i17);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindInteger(1, fa9Var3.a);
                            sQLitePreparedStatement2.bindString(2, fa9Var3.b);
                            sQLitePreparedStatement2.bindInteger(3, fa9Var3.c);
                            sQLitePreparedStatement2.bindInteger(4, fa9Var3.f);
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
                oa9 oa9Var = (oa9) this.b;
                oa9Var.b.add((String) this.c);
                oa9Var.invalidate();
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
                gc9 gc9Var = (gc9) this.b;
                ArrayList arrayList10 = (ArrayList) this.c;
                ArrayList arrayList11 = gc9Var.r;
                gc9Var.n.addAll(arrayList10);
                int size2 = arrayList10.size();
                int i18 = 0;
                while (i18 < size2) {
                    Object obj = arrayList10.get(i18);
                    i18++;
                    fc9 fc9Var = (fc9) obj;
                    int i19 = 0;
                    while (true) {
                        if (i19 < arrayList11.size()) {
                            TLObject tLObject2 = ((fc9) arrayList11.get(i19)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = fc9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i19++;
                            } else if (fc9Var.c > 0) {
                                ((fc9) arrayList11.get(i19)).c = fc9Var.c;
                            }
                        } else {
                            arrayList11.add(fc9Var);
                        }
                    }
                }
                fw2 fw2Var = gc9Var.x;
                if (fw2Var != null) {
                    fw2Var.accept(arrayList10);
                }
                gc9Var.a();
                return;
            case 27:
                be9 be9Var = (be9) this.b;
                yd9 yd9Var = (yd9) this.c;
                be9Var.getClass();
                ((br5) be9Var.w).c(yd9Var.a, true, 0.0f, 0.0f);
                yd9Var.X.c(false);
                be9Var.Q = null;
                be9Var.R = false;
                be9Var.S = null;
                return;
            case 28:
                rj9 rj9Var = (rj9) this.b;
                Runnable runnable = (Runnable) this.c;
                pj9 pj9Var = rj9Var.d;
                if (pj9Var == null || !pj9Var.f) {
                    return;
                }
                pj9Var.a();
                runnable.run();
                return;
            default:
                View[] viewArr = (View[]) this.b;
                TLRPC.TL_reportResultChooseOption tL_reportResultChooseOption = (TLRPC.TL_reportResultChooseOption) this.c;
                qk9 qk9Var = (qk9) viewArr[0];
                qk9Var.b = null;
                qk9Var.c = tL_reportResultChooseOption;
                qk9Var.d = null;
                qk9Var.f.h3.O(false);
                return;
        }
    }

    public /* synthetic */ zz8(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }
}

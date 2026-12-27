// default package

import android.animation.AnimatorSet;
import android.app.Activity;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AnimationUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.RLottieNative;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wg9(hh9 hh9Var, zg9 zg9Var) {
        this.a = (byte) 4;
        this.b = hh9Var;
        this.c = zg9Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(19:3|(2:4|5)|6|(1:8)|19|20|21|(3:68|69|(12:71|72|(2:63|64)|25|(1:27)|28|29|30|(1:(1:33))(7:35|36|37|38|39|40|41)|34|10|(1:17)(2:14|15)))|23|(0)|25|(0)|28|29|30|(0)(0)|34|10|(2:12|17)(1:18)) */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x00fb, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x00fc, code lost:
    
        mk4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0030, code lost:
    
        if (r2 == false) goto L13;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v108 */
    /* JADX WARN: Type inference failed for: r0v114, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v123, types: [java.lang.CharSequence, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v126 */
    /* JADX WARN: Type inference failed for: r4v20, types: [java.util.ArrayList] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        fg9 fg9Var;
        TLRPC.Message message;
        String str;
        String str2;
        ?? r0;
        InputStream openInputStream;
        Cursor query;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        boolean z = false;
        z = false;
        z = false;
        z = false;
        switch (this.a) {
            case 0:
                zg9 zg9Var = (zg9) this.c;
                ti4 ti4Var = (ti4) this.b;
                if (zg9Var.c0) {
                    return;
                }
                zg9Var.e();
                zg9Var.a.c((String) ti4Var.b);
                return;
            case 1:
                ak7 ak7Var = (ak7) this.c;
                ti4 ti4Var2 = (ti4) this.b;
                zg9 zg9Var2 = (zg9) ak7Var.b;
                if (zg9Var2.p0 || zg9Var2.c0 || zg9Var2.b0) {
                    return;
                }
                zg9Var2.p0 = true;
                zg9Var2.l0 = false;
                zg9Var2.performHapticFeedback(3, 2);
                PointF[] pointFArr = (PointF[]) ti4Var2.c;
                r10 = pointFArr.length < 3 ? (byte) 0 : (byte) 1;
                if (r10 != 0) {
                    zg9Var2.q0 = pointFArr;
                    zg9Var2.invalidate();
                }
                an.i3(new wg9(zg9Var2, ti4Var2, z ? (byte) 1 : (byte) 0), r10 != 0 ? 450L : 0L);
                return;
            case 2:
                ((hh9) this.c).j0((AnimatorSet) this.b);
                return;
            case 3:
                hh9 hh9Var = (hh9) this.c;
                Bitmap bitmap = (Bitmap) this.b;
                File file = new File(an.F0(), "qr_code_" + System.currentTimeMillis() + ".png");
                try {
                    FileOutputStream fileOutputStream = new FileOutputStream(file);
                    try {
                        z = bitmap.compress(Bitmap.CompressFormat.PNG, 100, fileOutputStream);
                        fileOutputStream.close();
                    } finally {
                    }
                } catch (Exception e) {
                    mk4.g(e, true);
                }
                bitmap.recycle();
                if (z) {
                    an.h3(new wg9(hh9Var, file, (byte) 5));
                    return;
                }
                return;
            case 4:
                final hh9 hh9Var2 = (hh9) this.b;
                zg9 zg9Var3 = (zg9) this.c;
                if (zg9.d(hh9Var2.getParentActivity())) {
                    zg9Var3.e();
                    vb vbVar = new vb((byte) 9);
                    final byte b = z ? (byte) 1 : (byte) 0;
                    qhe qheVar = new qhe() { // from class: ch9
                        @Override // qhe
                        public final void a(Object obj) {
                            byte b2 = b;
                            hh9 hh9Var3 = hh9Var2;
                            switch (b2) {
                                case 0:
                                    String str3 = (String) obj;
                                    if (hh9Var3.getParentActivity() != null) {
                                        g31.u(hh9Var3.getParentActivity(), str3);
                                        break;
                                    }
                                    break;
                                default:
                                    vh9 vh9Var = hh9Var3.d;
                                    if (vh9Var != null && !hh9Var3.isFinished) {
                                        vh9Var.d1(R.drawable.msg_download, qo6.M0(2131746035, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    };
                    no8 no8Var = new no8(10, false, false, null);
                    no8Var.M = (byte) 1;
                    no8Var.N = false;
                    no8Var.I = false;
                    no8Var.b0 = new sh8(vbVar, hh9Var2, qheVar, false, (byte) 2);
                    hh9Var2.presentFragment(no8Var);
                    return;
                }
                return;
            case 5:
                final hh9 hh9Var3 = (hh9) this.c;
                File file2 = (File) this.b;
                Activity parentActivity = hh9Var3.getParentActivity();
                if (parentActivity != null) {
                    MediaController.b0(file2.getAbsolutePath(), parentActivity, 0, file2.getName(), "image/png", new qhe() { // from class: ch9
                        @Override // qhe
                        public final void a(Object obj) {
                            byte b2 = r2;
                            hh9 hh9Var32 = hh9Var3;
                            switch (b2) {
                                case 0:
                                    String str3 = (String) obj;
                                    if (hh9Var32.getParentActivity() != null) {
                                        g31.u(hh9Var32.getParentActivity(), str3);
                                        break;
                                    }
                                    break;
                                default:
                                    vh9 vh9Var = hh9Var32.d;
                                    if (vh9Var != null && !hh9Var32.isFinished) {
                                        vh9Var.d1(R.drawable.msg_download, qo6.M0(2131746035, null), null);
                                        break;
                                    }
                                    break;
                            }
                        }
                    });
                    return;
                }
                return;
            case 6:
                vh9 vh9Var = (vh9) this.c;
                fg9 fg9Var2 = (fg9) this.b;
                gg9 gg9Var = vh9Var.w0;
                if (gg9Var.q == 2 && gg9Var.o < 1.0f) {
                    gg9Var.m = fg9Var2;
                    vh9Var.invalidate();
                    return;
                }
                long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                vh9Var.u2 = vh9.j(vh9Var.s2, 0.03f, 0.005f);
                vh9Var.s2 = currentAnimationTimeMillis;
                fg9 fg9Var3 = gg9Var.m;
                if (fg9Var3 == null) {
                    gg9Var.m = fg9Var2;
                    gg9Var.n = null;
                    gg9Var.o = 1.0f;
                    return;
                }
                int i = (Build.VERSION.SDK_INT >= 29 ? 1 : 0) ^ 1;
                if (gg9Var.o < 1.0f && (fg9Var = gg9Var.n) != null) {
                    fg9Var3 = fg9Var;
                }
                gg9Var.n = fg9Var3;
                gg9Var.m = fg9Var2;
                gg9Var.o = 0.0f;
                gg9Var.q = i;
                gg9Var.p = System.currentTimeMillis();
                boolean[] zArr = gg9Var.s;
                if (zArr != null) {
                    int length = zArr.length;
                    int i2 = gg9Var.n.e;
                    if (length >= i2 * i2) {
                        Arrays.fill(zArr, false);
                        gg9Var.G = i == 1;
                        return;
                    }
                }
                int i3 = gg9Var.n.e;
                gg9Var.s = new boolean[i3 * i3];
                gg9Var.G = i == 1;
                return;
            case 7:
                ((qhe) this.c).a((fg9) this.b);
                return;
            case 8:
                at7 at7Var = (at7) this.c;
                oi9 oi9Var = (oi9) this.b;
                try {
                    try {
                        sQLitePreparedStatement = at7Var.b.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?);");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindInteger(1, oi9Var.a);
                        sQLitePreparedStatement.bindString(2, oi9Var.b);
                        sQLitePreparedStatement.bindInteger(3, oi9Var.c);
                        sQLitePreparedStatement.bindInteger(4, oi9Var.f);
                        sQLitePreparedStatement.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    mk4.g(e2, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 9:
                pi9 pi9Var = (pi9) this.c;
                TLObject tLObject = (TLObject) this.b;
                ArrayList arrayList = pi9Var.b;
                int i4 = pi9Var.a;
                if (tLObject instanceof rmc) {
                    rmc rmcVar = (rmc) tLObject;
                    kq7.w1(i4).q4(rmcVar.users, false);
                    kq7.w1(i4).j4(rmcVar.chats, false);
                    at7.b0(i4).r1(rmcVar.users, rmcVar.chats, true, true);
                    ?? arrayList2 = new ArrayList();
                    for (int i5 = 0; i5 < rmcVar.quick_replies.size(); i5++) {
                        i7c i7cVar = rmcVar.quick_replies.get(i5);
                        oi9 oi9Var2 = new oi9();
                        oi9Var2.a = i7cVar.shortcut_id;
                        oi9Var2.b = i7cVar.shortcut;
                        oi9Var2.f = i7cVar.count;
                        oi9Var2.d = i7cVar.top_message;
                        oi9Var2.c = i5;
                        int i6 = 0;
                        while (true) {
                            if (i6 < rmcVar.messages.size()) {
                                message = rmcVar.messages.get(i6);
                                if (message.id != i7cVar.top_message) {
                                    i6++;
                                }
                            } else {
                                message = null;
                            }
                        }
                        if (message != null) {
                            vh7 vh7Var = new vh7(i4, message, false, true);
                            oi9Var2.e = vh7Var;
                            vh7Var.s0(false);
                            oi9Var2.e.l(i7cVar.shortcut_id, i7cVar.shortcut);
                        }
                        arrayList2.add(oi9Var2);
                    }
                    sQLitePreparedStatement = arrayList2;
                }
                pi9Var.e = false;
                if (sQLitePreparedStatement != null) {
                    arrayList.clear();
                    arrayList.addAll(sQLitePreparedStatement);
                }
                pi9Var.f = true;
                pi9Var.l();
                e38.f(i4).k(e38.H1, new Object[0]);
                return;
            case 10:
                pi9 pi9Var2 = (pi9) this.c;
                at7 at7Var2 = (at7) this.b;
                ArrayList arrayList3 = pi9Var2.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = at7Var2.b;
                        sQLiteDatabase.executeFast("DELETE FROM business_replies").stepThis().dispose();
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("REPLACE INTO business_replies VALUES(?, ?, ?, ?)");
                        for (int i7 = 0; i7 < arrayList3.size(); i7++) {
                            oi9 oi9Var3 = (oi9) arrayList3.get(i7);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindInteger(1, oi9Var3.a);
                            sQLitePreparedStatement.bindString(2, oi9Var3.b);
                            sQLitePreparedStatement.bindInteger(3, oi9Var3.c);
                            sQLitePreparedStatement.bindInteger(4, oi9Var3.f);
                            sQLitePreparedStatement.step();
                        }
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    } catch (Throwable th2) {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th2;
                    }
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                }
                sQLitePreparedStatement.dispose();
                return;
            case 11:
                yi9 yi9Var = (yi9) this.c;
                yi9Var.b.add((String) this.b);
                yi9Var.invalidate();
                return;
            case 12:
                RLottieNative rLottieNative = (RLottieNative) this.c;
                RLottieNative rLottieNative2 = (RLottieNative) this.b;
                if (rLottieNative != null) {
                    rLottieNative.d();
                }
                if (rLottieNative2 != null) {
                    rLottieNative2.d();
                    return;
                }
                return;
            case 13:
                rk9 rk9Var = (rk9) this.c;
                ArrayList arrayList4 = (ArrayList) this.b;
                ArrayList arrayList5 = rk9Var.r;
                rk9Var.n.addAll(arrayList4);
                int size = arrayList4.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList4.get(i8);
                    i8++;
                    qk9 qk9Var = (qk9) obj;
                    int i9 = 0;
                    while (true) {
                        if (i9 < arrayList5.size()) {
                            TLObject tLObject2 = ((qk9) arrayList5.get(i9)).a;
                            long j = tLObject2 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject2).id : tLObject2 instanceof TLRPC.User ? ((TLRPC.User) tLObject2).id : 0L;
                            TLObject tLObject3 = qk9Var.a;
                            if (j != (tLObject3 instanceof TLRPC.Chat ? -((TLRPC.Chat) tLObject3).id : tLObject3 instanceof TLRPC.User ? ((TLRPC.User) tLObject3).id : 0L)) {
                                i9++;
                            } else if (qk9Var.c > 0) {
                                ((qk9) arrayList5.get(i9)).c = qk9Var.c;
                            }
                        } else {
                            arrayList5.add(qk9Var);
                        }
                    }
                }
                gy2 gy2Var = rk9Var.x;
                if (gy2Var != null) {
                    gy2Var.accept(arrayList4);
                }
                rk9Var.a();
                return;
            case 14:
                km9 km9Var = (km9) this.c;
                hm9 hm9Var = (hm9) this.b;
                km9Var.getClass();
                ((rw5) km9Var.w).c(hm9Var.a, true, 0.0f, 0.0f);
                hm9Var.X.c(false);
                km9Var.Q = null;
                km9Var.R = false;
                km9Var.S = null;
                return;
            case 15:
                zr9 zr9Var = (zr9) this.c;
                Runnable runnable = (Runnable) this.b;
                xr9 xr9Var = zr9Var.d;
                if (xr9Var == null || !xr9Var.f) {
                    return;
                }
                xr9Var.a();
                runnable.run();
                return;
            case 16:
                View[] viewArr = (View[]) this.c;
                tic ticVar = (tic) this.b;
                ys9 ys9Var = (ys9) viewArr[0];
                ys9Var.b = ticVar;
                ys9Var.c = null;
                ys9Var.d = null;
                ys9Var.f.j3.O(false);
                return;
            case 17:
                View[] viewArr2 = (View[]) this.c;
                p7c p7cVar = (p7c) this.b;
                ys9 ys9Var2 = (ys9) viewArr2[0];
                ys9Var2.b = null;
                ys9Var2.c = p7cVar;
                ys9Var2.d = null;
                ys9Var2.f.j3.O(false);
                return;
            case 18:
                ((ys9) ((View[]) this.c)[0]).b((o7c) this.b);
                return;
            case 19:
                Runnable runnable2 = (Runnable) this.c;
                x51 x51Var = (x51) this.b;
                runnable2.run();
                x51Var.c(qo6.M0(2131754481, null)).j();
                return;
            case 20:
                e eVar = (e) this.c;
                wy9 wy9Var = (wy9) this.b;
                x51.b0(eVar).c(qo6.M0(2131754481, null)).j();
                an.h3(wy9Var);
                return;
            case 21:
                dt9 dt9Var = (dt9) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    s9e.a().d.a(dt9Var.h.a.b(q39.c), 1);
                } catch (Exception unused) {
                }
                countDownLatch.countDown();
                return;
            case 22:
                d65 d65Var = (d65) this.c;
                Runnable runnable3 = (Runnable) this.b;
                if (d65Var.isShowing()) {
                    runnable3.run();
                    return;
                }
                return;
            case 23:
                uu9 uu9Var = (uu9) this.c;
                if (uu9Var.M == ((wg9) this.b)) {
                    uu9Var.M = null;
                    return;
                }
                return;
            case 24:
                uu9 uu9Var2 = (uu9) this.c;
                uu9Var2.d.w((iu9) this.b);
                uu9Var2.H0();
                return;
            case 25:
                ((f85) this.b).a(nd5.c(((wt9) this.c).a) ? new pxe() : new ild());
                return;
            case 26:
                ((hs) this.c).l((Typeface) this.b);
                return;
            case 27:
                ((a73) this.c).onResult((u45) this.b);
                return;
            case 28:
                cw9 cw9Var = (cw9) this.c;
                TLObject tLObject4 = (TLObject) this.b;
                cw9Var.a2 = false;
                cw9Var.b2 = 0;
                z71 z71Var = cw9Var.Z1;
                z71Var.setLoading(false);
                if (!(tLObject4 instanceof llc)) {
                    an.F3(4.0f, z71Var, null);
                    return;
                }
                r7c r7cVar = ((llc) tLObject4).result;
                if (r7cVar == null) {
                    an.F3(4.0f, z71Var, null);
                    return;
                }
                cw9Var.c2 = r7cVar;
                cw9Var.W1.set(r7cVar);
                z71Var.i(qo6.M0(2131754014, null), true, true);
                cw9Var.U0();
                wde wdeVar = cw9Var.T1;
                if (wdeVar != null) {
                    wdeVar.O(true);
                    return;
                }
                return;
            default:
                uz9 uz9Var = (uz9) this.c;
                Uri uri = (Uri) this.b;
                try {
                    str = an.V0(uri);
                } catch (Exception e4) {
                    mk4.g(e4, true);
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    boolean t = xr1.t(str);
                    r0 = str;
                    break;
                }
                try {
                    query = uz9Var.getContext().getContentResolver().query(uri, new String[]{"_display_name"}, null, null, null);
                } catch (Exception e5) {
                    e = e5;
                    str2 = null;
                }
                if (query != null) {
                    try {
                        if (query.moveToFirst()) {
                            str2 = query.getString(0);
                            if (query != null) {
                                try {
                                    query.close();
                                } catch (Exception e6) {
                                    e = e6;
                                    mk4.g(e, true);
                                    if (TextUtils.isEmpty(str2)) {
                                    }
                                    String replace = str2.replace('/', '_').replace('\\', '_');
                                    openInputStream = uz9Var.getContext().getContentResolver().openInputStream(uri);
                                    if (openInputStream != null) {
                                    }
                                    r0 = sQLitePreparedStatement;
                                    if (TextUtils.isEmpty(r0)) {
                                    }
                                }
                            }
                            if (TextUtils.isEmpty(str2)) {
                                str2 = "document_" + pxa.p();
                            }
                            String replace2 = str2.replace('/', '_').replace('\\', '_');
                            openInputStream = uz9Var.getContext().getContentResolver().openInputStream(uri);
                            if (openInputStream != null) {
                                try {
                                    File file3 = new File(hk4.B(4), "rich_document_" + Math.abs(uri.hashCode()) + "_" + replace2);
                                    FileOutputStream fileOutputStream2 = new FileOutputStream(file3);
                                    try {
                                        an.D(openInputStream, fileOutputStream2);
                                        fileOutputStream2.close();
                                        ?? absolutePath = file3.getAbsolutePath();
                                        openInputStream.close();
                                        sQLitePreparedStatement = absolutePath;
                                    } finally {
                                    }
                                } finally {
                                }
                            } else if (openInputStream != null) {
                                openInputStream.close();
                            }
                            r0 = sQLitePreparedStatement;
                            if (TextUtils.isEmpty(r0) || !xr1.t(r0)) {
                                return;
                            }
                            an.h3(new wy9(uz9Var, r0, z ? (byte) 1 : (byte) 0));
                            return;
                        }
                    } finally {
                    }
                }
                str2 = null;
                if (query != null) {
                }
                if (TextUtils.isEmpty(str2)) {
                }
                String replace22 = str2.replace('/', '_').replace('\\', '_');
                openInputStream = uz9Var.getContext().getContentResolver().openInputStream(uri);
                if (openInputStream != null) {
                }
                r0 = sQLitePreparedStatement;
                if (TextUtils.isEmpty(r0)) {
                    return;
                } else {
                    return;
                }
        }
    }

    public /* synthetic */ wg9(Object obj, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = obj2;
    }
}

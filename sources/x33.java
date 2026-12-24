// default package

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.messaging.FirebaseMessagingService;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ThreadPoolExecutor;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.ExternalActionActivity;
import org.webrtc.EglRenderer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x33 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x33(xi4 xi4Var, ar7 ar7Var, String str) {
        this.a = (byte) 23;
        this.b = xi4Var;
        this.d = ar7Var;
        this.c = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:277:0x05e8  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        TLRPC.User user;
        SQLiteCursor sQLiteCursor2;
        int i;
        SQLiteDatabase sQLiteDatabase;
        long j = 0;
        byte b = 4;
        byte b2 = 3;
        b2 = 3;
        int i2 = 0;
        SQLiteCursor sQLiteCursor3 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = null;
        SQLiteCursor sQLiteCursor4 = null;
        switch (this.a) {
            case 0:
                eg1 eg1Var = (eg1) this.b;
                String str2 = (String) this.c;
                String str3 = (String) this.d;
                v33 v33Var = (v33) eg1Var.f;
                v33Var.getClass();
                try {
                    ((vq4) v33Var.d.d).E(str2, str3);
                    return;
                } catch (IllegalArgumentException e) {
                    Context context = v33Var.a;
                    if (context != null && (context.getApplicationInfo().flags & 2) != 0) {
                        throw e;
                    }
                    Log.e("FirebaseCrashlytics", "Attempting to set custom attribute with null key, ignoring.", null);
                    return;
                }
            case 1:
                s5c s5cVar = (s5c) this.b;
                CharSequence charSequence = (CharSequence) this.c;
                h8c h8cVar = (h8c) this.d;
                s5cVar.setText(charSequence);
                n9c.X(s5cVar.getTextView(), l8c.v6, h8cVar);
                return;
            case 2:
                gq3 gq3Var = (gq3) this.b;
                ll1 ll1Var = (ll1) this.c;
                e eVar = (e) this.d;
                gq3Var.removeSelfFromStack();
                ll1Var.removeSelfFromStack();
                eVar.finishFragment();
                return;
            case 3:
                gq3 gq3Var2 = (gq3) this.b;
                fq3 fq3Var = (fq3) this.c;
                int length = ((Object[]) this.d).length;
                gq3Var2.W4(fq3Var);
                up3 up3Var = gq3Var2.D0;
                if (up3Var == null || up3Var.getVisibility() != 0) {
                    return;
                }
                gq3Var2.D0.d();
                return;
            case 4:
                xp3 xp3Var = (xp3) this.b;
                boolean[] zArr = (boolean[]) this.c;
                vp7 vp7Var = (vp7) this.d;
                boolean z = zArr[0];
                gq3 gq3Var3 = xp3Var.b;
                if (z) {
                    gq3Var3.presentFragment(new dn4(vp7Var, null));
                    return;
                } else {
                    un4.W0(gq3Var3, vp7Var, null);
                    return;
                }
            case 5:
                xq3 xq3Var = (xq3) this.b;
                et7 et7Var = (et7) this.c;
                wq3 wq3Var = (wq3) this.d;
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                try {
                    SQLiteCursor queryFinalized = et7Var.b.queryFinalized("SELECT uid, time, offset FROM popular_bots ORDER BY pos", new Object[0]);
                    str = null;
                    while (queryFinalized.next()) {
                        try {
                            arrayList4.add(Long.valueOf(queryFinalized.longValue(0)));
                            j = Math.max(j, queryFinalized.longValue(1));
                            str = queryFinalized.stringValue(2);
                        } catch (Exception e2) {
                            e = e2;
                            sQLiteCursor = queryFinalized;
                            try {
                                tk4.g(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                cn.g3(new sn7((Object) xq3Var, (Object) arrayList3, j, (Object) str, (Object) wq3Var, (byte) 6));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = queryFinalized;
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList k0 = et7Var.k0(arrayList4);
                    int size = arrayList4.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList4.get(i3);
                        i3++;
                        long longValue = ((Long) obj).longValue();
                        int size2 = k0.size();
                        int i4 = i2;
                        while (true) {
                            if (i2 < size2) {
                                Object obj2 = k0.get(i2);
                                i2++;
                                user = (TLRPC.User) obj2;
                                if (user != null) {
                                    arrayList = arrayList4;
                                    arrayList2 = k0;
                                    if (user.id == longValue) {
                                    }
                                } else {
                                    arrayList = arrayList4;
                                    arrayList2 = k0;
                                }
                                arrayList4 = arrayList;
                                k0 = arrayList2;
                            } else {
                                arrayList = arrayList4;
                                arrayList2 = k0;
                                user = null;
                            }
                        }
                        if (user != null) {
                            arrayList3.add(user);
                        }
                        arrayList4 = arrayList;
                        i2 = i4;
                        k0 = arrayList2;
                    }
                    queryFinalized.dispose();
                } catch (Exception e3) {
                    e = e3;
                    str = null;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                cn.g3(new sn7((Object) xq3Var, (Object) arrayList3, j, (Object) str, (Object) wq3Var, (byte) 6));
                return;
            case 6:
                es3 es3Var = (es3) this.b;
                HashSet hashSet = (HashSet) this.c;
                ur3 ur3Var = (ur3) this.d;
                int i5 = es3Var.w0;
                pq7 v1 = pq7.v1(i5);
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    Pair pair = (Pair) it.next();
                    boolean booleanValue = ((Boolean) pair.first).booleanValue();
                    Long l = (Long) pair.second;
                    long longValue2 = l.longValue();
                    ConcurrentHashMap concurrentHashMap = booleanValue ? v1.V : v1.U;
                    et7 a0 = et7.a0(i5);
                    try {
                        sQLiteDatabase = a0.b;
                    } catch (Exception e4) {
                        e = e4;
                        sQLiteCursor2 = null;
                    } catch (Throwable th4) {
                        th = th4;
                    }
                    if (booleanValue) {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT outbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        try {
                            try {
                            } catch (Exception e5) {
                                e = e5;
                                a0.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                i = 0;
                                concurrentHashMap.put(l, Integer.valueOf(i));
                            }
                            if (sQLiteCursor2.next()) {
                                i = sQLiteCursor2.intValue(0);
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i));
                            }
                            i = 0;
                            sQLiteCursor2.dispose();
                            concurrentHashMap.put(l, Integer.valueOf(i));
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteCursor3 = sQLiteCursor2;
                            if (sQLiteCursor3 != null) {
                                sQLiteCursor3.dispose();
                            }
                            throw th;
                        }
                    } else {
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT last_mid, inbox_max FROM dialogs WHERE did = " + longValue2, new Object[0]);
                        if (sQLiteCursor2.next()) {
                            int intValue = sQLiteCursor2.intValue(0);
                            int intValue2 = sQLiteCursor2.intValue(1);
                            if (intValue2 <= intValue) {
                                i = intValue2;
                                sQLiteCursor2.dispose();
                                concurrentHashMap.put(l, Integer.valueOf(i));
                            }
                        }
                        i = 0;
                        sQLiteCursor2.dispose();
                        concurrentHashMap.put(l, Integer.valueOf(i));
                    }
                }
                cn.g3(ur3Var);
                return;
            case 7:
                ((cs3) this.b).a((mv6) this.d, (ArrayList) this.c);
                return;
            case 8:
                os3 os3Var = (os3) this.b;
                boolean[] zArr2 = (boolean[]) this.c;
                ms3 ms3Var = (ms3) this.d;
                os3Var.getClass();
                if (zArr2[0]) {
                    return;
                }
                zArr2[0] = true;
                os3Var.b();
                ms3Var.d(null, null);
                return;
            case 9:
                ut3 ut3Var = (ut3) this.b;
                String str4 = (String) this.c;
                String str5 = (String) this.d;
                ut3Var.getClass();
                DictationAsr.F0(str4, str5);
                ut3Var.D(str4);
                return;
            case 10:
                ut3 ut3Var2 = (ut3) this.b;
                String str6 = (String) this.c;
                ns3 ns3Var = (ns3) this.d;
                if (ut3Var2.r == 4) {
                    ut3Var2.J(3);
                    ut3Var2.y(str6);
                    ut3Var2.w.e(ns3Var.a(), false);
                    ut3Var2.w.setRevert(true);
                    return;
                }
                return;
            case 11:
                rv3 rv3Var = (rv3) this.b;
                Runnable runnable = (Runnable) this.c;
                qv3 qv3Var = (qv3) this.d;
                rv3Var.getClass();
                runnable.run();
                Utilities.e.b(new dk3(rv3Var, qv3Var, (byte) 23));
                return;
            case 12:
                ix3 ix3Var = (ix3) this.b;
                ArrayList arrayList5 = (ArrayList) this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ArrayList arrayList7 = ix3Var.K;
                arrayList7.clear();
                arrayList7.addAll(arrayList5);
                ArrayList arrayList8 = ix3Var.L;
                arrayList8.clear();
                arrayList8.addAll(arrayList6);
                return;
            case 13:
                iy3 iy3Var = (iy3) this.b;
                ((jy3) this.c).a(iy3Var.a, iy3Var.b, (Exception) this.d);
                return;
            case 14:
                iy3 iy3Var2 = (iy3) this.b;
                ((jy3) this.c).m(iy3Var2.a, iy3Var2.b, (o7g) this.d);
                return;
            case 15:
                ((EglRenderer) this.b).lambda$removeFrameListener$2((CountDownLatch) this.c, (EglRenderer.FrameListener) this.d);
                return;
            case 16:
                ((EglRenderer) this.b).lambda$removeRenderListener$3((CountDownLatch) this.c, (EglRenderer.RenderListener) this.d);
                return;
            case 17:
                ((y24) this.b).o((TLRPC.TL_messages_stickerSet) ((TLObject) this.c), (fi7) this.d);
                return;
            case 18:
                r34 r34Var = (r34) this.b;
                String str7 = (String) this.c;
                TLObject tLObject = (TLObject) this.d;
                ArrayList arrayList9 = r34Var.w;
                s34 s34Var = r34Var.R;
                ArrayList arrayList10 = r34Var.s;
                if (TextUtils.equals(str7, r34Var.L)) {
                    r34Var.y = 0;
                    arrayList10.clear();
                    arrayList9.clear();
                    r34Var.H.clear();
                    r34Var.n.clear();
                    r34Var.y++;
                    arrayList10.add(null);
                    arrayList9.add(0L);
                    if (tLObject instanceof TLRPC.TL_messages_stickers) {
                        TLRPC.TL_messages_stickers tL_messages_stickers = (TLRPC.TL_messages_stickers) tLObject;
                        arrayList10.addAll(tL_messages_stickers.stickers);
                        r34Var.y = tL_messages_stickers.stickers.size() + r34Var.y;
                    }
                    r34Var.M = r34Var.L;
                    r34Var.f();
                    h34 h34Var = s34Var.b;
                    int i6 = h34.r3;
                    h34Var.H1(0, 0);
                    s34Var.f.c(false);
                    s34Var.e.n(false);
                    return;
                }
                return;
            case 19:
                j73 j73Var = (j73) this.b;
                n8f n8fVar = (n8f) this.c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.d;
                try {
                    uw4 a = s6f.a(j73Var.a);
                    if (a == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    tw4 tw4Var = (tw4) a.a;
                    synchronized (tw4Var.c) {
                        try {
                            tw4Var.e = threadPoolExecutor;
                        } finally {
                        }
                    }
                    a.a.a(new m44(n8fVar, threadPoolExecutor));
                    return;
                } catch (Throwable th6) {
                    n8fVar.a(th6);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 20:
                FirebaseMessagingService firebaseMessagingService = (FirebaseMessagingService) this.b;
                Intent intent = (Intent) this.c;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) this.d;
                try {
                    firebaseMessagingService.b(intent);
                    return;
                } finally {
                    taskCompletionSource.setResult(null);
                }
            case 21:
                ExternalActionActivity externalActionActivity = (ExternalActionActivity) this.b;
                ef efVar = (ef) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                ArrayList arrayList11 = ExternalActionActivity.y;
                try {
                    efVar.dismiss();
                    if ("APP_VERSION_OUTDATED".equals(tL_error.text)) {
                        ef u0 = el.u0(externalActionActivity, xo6.M0(2131743266, null), true);
                        if (u0 != null) {
                            u0.setOnDismissListener(new ch(externalActionActivity, tL_error, (byte) 9));
                        } else {
                            externalActionActivity.setResult(1, new Intent().putExtra("error", tL_error.text));
                            externalActionActivity.finish();
                        }
                    } else if ("BOT_INVALID".equals(tL_error.text) || "PUBLIC_KEY_REQUIRED".equals(tL_error.text) || "PUBLIC_KEY_INVALID".equals(tL_error.text) || "SCOPE_EMPTY".equals(tL_error.text) || "PAYLOAD_EMPTY".equals(tL_error.text)) {
                        externalActionActivity.setResult(1, new Intent().putExtra("error", tL_error.text));
                        externalActionActivity.finish();
                    } else {
                        externalActionActivity.setResult(0);
                        externalActionActivity.finish();
                    }
                    return;
                } catch (Exception e6) {
                    tk4.g(e6, true);
                    return;
                }
            case 22:
                et7 et7Var2 = (et7) this.b;
                ArrayList arrayList12 = (ArrayList) this.c;
                xpc xpcVar = (xpc) this.d;
                ArrayList arrayList13 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = et7Var2.b;
                        ArrayList arrayList14 = new ArrayList();
                        int size3 = arrayList12.size();
                        int i7 = 0;
                        while (i7 < size3) {
                            Object obj3 = arrayList12.get(i7);
                            i7++;
                            arrayList14.add(Long.valueOf(((eg4) obj3).b));
                            arrayList13.add(null);
                        }
                        sQLiteCursor4 = sQLiteDatabase2.queryFinalized("SELECT data FROM fact_checks WHERE hash IN (" + TextUtils.join(", ", arrayList14) + ")", new Object[0]);
                        while (true) {
                            if (sQLiteCursor4.next()) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor4.byteBufferValue(0);
                                TLRPC.TL_factCheck TLdeserialize = TLRPC.TL_factCheck.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                if (TLdeserialize != null) {
                                    int i8 = -1;
                                    while (i2 < arrayList12.size()) {
                                        if (TLdeserialize.hash == ((eg4) arrayList12.get(i2)).b) {
                                            i8 = i2;
                                        }
                                        i2++;
                                    }
                                    if (i8 >= 0 && i8 < arrayList13.size()) {
                                        arrayList13.set(i8, TLdeserialize);
                                    }
                                }
                            }
                        }
                        sQLiteCursor4.dispose();
                    } catch (Exception e7) {
                        tk4.g(e7, true);
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                    }
                    cn.g3(new j34(xpcVar, arrayList13, (byte) 12));
                    return;
                } catch (Throwable th7) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th7;
                }
            case 23:
                xi4 xi4Var = (xi4) this.b;
                ar7 ar7Var = (ar7) this.d;
                String str8 = (String) this.c;
                ui4.g.put(Long.valueOf(xi4Var.c), ar7Var);
                ui4.h(str8).b(xi4Var);
                return;
            case 24:
                xj4 xj4Var = (xj4) this.b;
                int[] iArr = (int[]) this.c;
                oj4 oj4Var = (oj4) this.d;
                xj4Var.l = null;
                xj4Var.k = true;
                int i9 = iArr[0] - 1;
                iArr[0] = i9;
                if (i9 == 0) {
                    oj4Var.run();
                    return;
                }
                return;
            case 25:
                yj4 yj4Var = (yj4) this.b;
                File[] fileArr = (File[]) this.c;
                CountDownLatch countDownLatch = (CountDownLatch) this.d;
                if (yj4Var.Z != 3 || yj4Var.A) {
                    fileArr[0] = yj4Var.K0;
                } else {
                    fileArr[0] = yj4Var.M0;
                }
                countDownLatch.countDown();
                return;
            case 26:
                ok4 ok4Var = (ok4) this.b;
                TLRPC.Document document = (TLRPC.Document) this.c;
                Object obj4 = this.d;
                if (document == null) {
                    ConcurrentHashMap concurrentHashMap2 = bm4.L;
                } else {
                    Integer num = (Integer) bm4.M.get(Long.valueOf(document.id));
                    if (num != null) {
                        b2 = num.intValue();
                    }
                }
                ok4Var.b0(document, null, null, null, null, obj4, null, 0L, b2, ok4.Q, 0L, false, 0);
                return;
            case 27:
                ok4 ok4Var2 = (ok4) this.b;
                qk4 qk4Var = (qk4) this.c;
                yj4 yj4Var2 = (yj4) this.d;
                if (((ArrayList) qk4Var.d).remove(yj4Var2)) {
                    ok4Var2.w.remove(yj4Var2.s);
                    qk4Var.b(yj4Var2.j);
                    return;
                }
                return;
            case 28:
                bl4 bl4Var = (bl4) this.b;
                File file = (File) this.c;
                al4 al4Var = (al4) this.d;
                bl4Var.c();
                try {
                    try {
                        sQLitePreparedStatement = bl4Var.c.executeFast("REPLACE INTO paths_by_dialog_id VALUES(?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, file.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.bindLong(2, al4Var.a);
                        sQLitePreparedStatement.bindInteger(3, al4Var.b);
                        sQLitePreparedStatement.bindInteger(4, al4Var.c);
                        sQLitePreparedStatement.step();
                    } catch (Exception e8) {
                        tk4.g(e8, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement.dispose();
                    return;
                } catch (Throwable th8) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th8;
                }
            default:
                go4 go4Var = (go4) this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                go4Var.getClass();
                go4.F0(tL_error2, go4Var, d61.b0(go4Var));
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedChatlistInvite) {
                    pq7.f1().edit().putBoolean("n_0", true).apply();
                    go4Var.getMessagesController().o3(true, null);
                    TL_chatlists.TL_chatlists_exportedChatlistInvite tL_chatlists_exportedChatlistInvite = (TL_chatlists.TL_chatlists_exportedChatlistInvite) tLObject2;
                    dn4 dn4Var = new dn4(go4Var.r, tL_chatlists_exportedChatlistInvite.invite);
                    dn4Var.y = new hn4(go4Var, b2);
                    dn4Var.x = new hn4(go4Var, b);
                    go4Var.presentFragment(dn4Var);
                    cn.h3(new ln4(go4Var, tL_chatlists_exportedChatlistInvite, b), 200L);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ x33(Object obj, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }
}

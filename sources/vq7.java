// default package

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.text.SpannableStringBuilder;
import android.util.Pair;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        y08 y08Var = (y08) this.b;
        ns5 ns5Var = (ns5) this.c;
        y08Var.getClass();
        an.F2(ns5Var);
        if (y08Var.F0 == ns5Var) {
            y08Var.F0 = null;
        }
    }

    private final void b() {
        WeakReference weakReference = (WeakReference) this.b;
        int[] iArr = (int[]) this.c;
        y08 y08Var = (y08) weakReference.get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || y08Var == null) {
            return;
        }
        u08 u08Var = y08Var.b[0];
        if (y08Var.h) {
            return;
        }
        boolean z = u08Var.E;
        ArrayList arrayList = u08Var.a;
        if (z) {
            boolean z2 = u08Var.t;
            if (z2 && u08Var.y) {
                u08Var.A = true;
                u08Var.x = true;
                return;
            }
            if (!u08Var.u) {
                u08Var.B = z2;
                return;
            }
            y08Var.B1();
            int size = arrayList.size() - 1;
            while (size >= 0 && (!(arrayList.get(size) instanceof vh7) || !u08Var.g.contains(y08.M1(((vh7) arrayList.get(size)).k)))) {
                size--;
            }
            HashSet hashSet = new HashSet();
            for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                if (arrayList.get(size2) instanceof vh7) {
                    hashSet.add(y08.N1(u08Var, size2));
                } else {
                    arrayList.remove(size2);
                }
            }
            a18 o0 = y08Var.o0(0);
            if (o0 != null) {
                ArrayList arrayList2 = o0.d;
                int i2 = 0;
                int i3 = 0;
                while (i2 < arrayList2.size()) {
                    z08 z08Var = (z08) arrayList2.get(i2);
                    if (hashSet.contains(z08Var.i)) {
                        int i4 = i2 - 1;
                        arrayList2.remove(i2);
                        z08Var.i = null;
                        if (z08Var.k || z08Var.j) {
                            i2 = i4;
                        } else {
                            o0.c.add(i3, z08Var);
                            i2 = i4;
                            i3++;
                        }
                    }
                    i2++;
                }
            }
            u08Var.v = false;
            u08Var.w = false;
            u08Var.A = false;
            y08Var.z0(0);
            y08Var.h2(true);
            y08Var.Q1(0);
            if (!u08Var.t) {
                y08Var.y1(0, false);
            } else {
                u08Var.B = true;
                y08Var.g2(u08Var);
            }
        }
    }

    private final void c() {
        ((y08) this.b).g1((t08) this.c);
    }

    private final void d() {
        e eVar = (e) this.b;
        x51.b0(eVar).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void e() {
        ((m18) this.b).a.presentFragment(rx1.ra(((TLRPC.User) this.c).id));
    }

    private final void f() {
        ((m18) this.b).a.presentFragment(ProfileActivity.m3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void g() {
        g31.r(((m18) this.b).a.getParentActivity(), Uri.parse(((o1c) this.c).url), true, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0585  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x058a  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x05a6  */
    /* JADX WARN: Type inference failed for: r20v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v23 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r9v33 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        int i2;
        int i3;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        int i4 = 7;
        ?? r7 = 0;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r7 = null;
        r7 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r7 = null;
        r7 = null;
        r7 = null;
        SQLiteCursor sQLiteCursor2 = null;
        int i5 = 2;
        int i6 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                ((ko7) this.b).a(((int[]) this.c)[0]);
                return;
            case 1:
                at7 at7Var = (at7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = at7Var.j();
                        synchronized (at7Var.Y) {
                            if (at7Var.Z != sQLiteDatabase3) {
                                return;
                            }
                            if (!j) {
                                try {
                                    sQLiteDatabase3.interrupt();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
            case 2:
                ((yi2) this.b).a((ArrayList) this.c);
                return;
            case 3:
                at7 at7Var2 = (at7) this.b;
                va vaVar = (va) this.c;
                try {
                    try {
                        at7Var2.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i7 = 0;
                        i = 0;
                        while (i7 < i5) {
                            try {
                                String str = strArr[i7];
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                SQLiteCursor queryFinalized2 = at7Var2.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i6]);
                                int i8 = i6;
                                while (queryFinalized2.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i5);
                                        if (byteBufferValue2 != null) {
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            tg7.b(tL_message, byteBufferValue2);
                                            byteBufferValue2.reuse();
                                            boolean z2 = tL_message.voiceTranscriptionLocal;
                                            if (!z2) {
                                                try {
                                                    if (tL_message.videoSpeechLanguage == null) {
                                                    }
                                                } catch (Exception e) {
                                                    e = e;
                                                    sQLitePreparedStatement = r7;
                                                    z = true;
                                                    sQLiteCursor = queryFinalized2;
                                                    try {
                                                        at7Var2.p(e, z);
                                                        sQLiteDatabase2 = at7Var2.b;
                                                        if (sQLiteDatabase2 != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        an.h3(new xr7((Object) vaVar, i, (byte) 0));
                                                        return;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        sQLiteDatabase = at7Var2.b;
                                                        if (sQLiteDatabase != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    sQLitePreparedStatement = r7;
                                                    sQLiteCursor = queryFinalized2;
                                                    sQLiteDatabase = at7Var2.b;
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (tL_message.videoSpeechLanguage != null) {
                                                tL_message.videoSpeechLanguage = r7;
                                                if (!z2) {
                                                    int i9 = i6;
                                                    long intValue = queryFinalized2.intValue(i6);
                                                    i3 = i9;
                                                    long longValue = queryFinalized2.longValue(1);
                                                    long[] jArr = new long[2];
                                                    jArr[i3] = intValue;
                                                    jArr[1] = longValue;
                                                    arrayList.add(jArr);
                                                    arrayList2.add(tL_message);
                                                    r7 = 0;
                                                    i5 = 2;
                                                    i6 = i3;
                                                }
                                            }
                                            ?? r20 = i6;
                                            i8++;
                                            tL_message.voiceTranscription = null;
                                            tL_message.voiceTranscriptionWords = null;
                                            tL_message.voiceTranscriptionLocal = r20;
                                            tL_message.voiceTranscriptionOpen = r20;
                                            tL_message.voiceTranscriptionFinal = r20;
                                            tL_message.voiceTranscriptionId = 0L;
                                            long intValue2 = queryFinalized2.intValue(r20 == true ? 1 : 0);
                                            long longValue2 = queryFinalized2.longValue(1);
                                            long[] jArr2 = new long[2];
                                            jArr2[r20 == true ? 1 : 0] = intValue2;
                                            jArr2[1] = longValue2;
                                            arrayList.add(jArr2);
                                            arrayList2.add(tL_message);
                                            r7 = 0;
                                            i5 = 2;
                                            i6 = 0;
                                        }
                                        i3 = i6;
                                        r7 = 0;
                                        i5 = 2;
                                        i6 = i3;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor = queryFinalized2;
                                        z = true;
                                        sQLitePreparedStatement = null;
                                        at7Var2.p(e, z);
                                        sQLiteDatabase2 = at7Var2.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        an.h3(new xr7((Object) vaVar, i, (byte) 0));
                                        return;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteCursor = queryFinalized2;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = at7Var2.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized2.dispose();
                                SQLitePreparedStatement executeFast = at7Var2.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i10 = 0;
                                while (i10 < arrayList.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            NativeByteBuffer c = tg7.c((TLRPC.Message) arrayList2.get(i10));
                                            if (c != null) {
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    sQLitePreparedStatement = executeFast;
                                                    z = true;
                                                    sQLiteCursor = null;
                                                    at7Var2.p(e, z);
                                                    sQLiteDatabase2 = at7Var2.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    an.h3(new xr7((Object) vaVar, i, (byte) 0));
                                                    return;
                                                }
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            String[] strArr2 = strArr;
                                            int i11 = i7;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i10))[0]);
                                            int i12 = i;
                                            try {
                                                executeFast.bindLong(3, ((long[]) arrayList.get(i10))[1]);
                                                executeFast.step();
                                                if (c != null) {
                                                    c.reuse();
                                                }
                                                i10++;
                                                strArr = strArr2;
                                                i7 = i11;
                                                i = i12;
                                            } catch (Exception e4) {
                                                e = e4;
                                                sQLitePreparedStatement = executeFast;
                                                i = i12;
                                                z = true;
                                                sQLiteCursor = null;
                                                at7Var2.p(e, z);
                                                sQLiteDatabase2 = at7Var2.b;
                                                if (sQLiteDatabase2 != null) {
                                                }
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                an.h3(new xr7((Object) vaVar, i, (byte) 0));
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                            sQLiteDatabase = at7Var2.b;
                                            if (sQLiteDatabase != null) {
                                                sQLiteDatabase.commitTransaction();
                                            }
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        sQLitePreparedStatement = executeFast;
                                    }
                                }
                                String[] strArr3 = strArr;
                                int i13 = i7;
                                i2 = i;
                                executeFast.dispose();
                                try {
                                    i = str.equals("messages_v2") ? i8 : i2;
                                    i7 = i13 + 1;
                                    r7 = 0;
                                    i5 = 2;
                                    i6 = 0;
                                    strArr = strArr3;
                                } catch (Exception e6) {
                                    e = e6;
                                    i = i2;
                                    z = true;
                                    sQLiteCursor = null;
                                    sQLitePreparedStatement = null;
                                    at7Var2.p(e, z);
                                    sQLiteDatabase2 = at7Var2.b;
                                    if (sQLiteDatabase2 != null) {
                                        sQLiteDatabase2.commitTransaction();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    an.h3(new xr7((Object) vaVar, i, (byte) 0));
                                    return;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                z = true;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                at7Var2.p(e, z);
                                sQLiteDatabase2 = at7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                an.h3(new xr7((Object) vaVar, i, (byte) 0));
                                return;
                            }
                        }
                        i2 = i;
                        at7Var2.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = at7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                        i = i2;
                    } catch (Exception e8) {
                        e = e8;
                        z = true;
                        i = 0;
                    }
                    an.h3(new xr7((Object) vaVar, i, (byte) 0));
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = null;
                }
            case 4:
                at7 at7Var3 = (at7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = at7Var3.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e9) {
                    e = e9;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_chatFull = 0;
                    } else {
                        TLRPC.ChatFull TLdeserialize = TLRPC.ChatFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                        TLdeserialize.online_count = queryFinalized.intValue(2);
                        TLdeserialize.inviterId = queryFinalized.longValue(3);
                        tL_chatFull = TLdeserialize;
                    }
                    queryFinalized.dispose();
                    if (tL_chatFull instanceof TLRPC.TL_chatFull) {
                        tL_chatFull.participants = chatParticipants;
                        an.h3(new vr7(at7Var3, tL_chatFull, b));
                        SQLitePreparedStatement executeFast2 = at7Var3.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_chatFull.getObjectSize());
                        tL_chatFull.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, tL_chatFull.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, tL_chatFull.pinned_msg_id);
                        executeFast2.bindInteger(4, tL_chatFull.online_count);
                        executeFast2.bindLong(5, tL_chatFull.inviterId);
                        executeFast2.bindInteger(6, tL_chatFull.invitesCount);
                        executeFast2.bindInteger(7, tL_chatFull.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                    }
                } catch (Exception e10) {
                    e = e10;
                    sQLiteCursor2 = queryFinalized;
                    at7Var3.p(e, true);
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor2 = queryFinalized;
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                    throw th;
                }
                return;
            case 5:
                ((at7) this.b).getMessagesController().f4((TLRPC.TL_updates) this.c, false);
                return;
            case 6:
                ((z8e) this.b).a((ArrayList) this.c);
                return;
            case 7:
                twd twdVar = (twd) this.b;
                cs7 cs7Var = (cs7) this.c;
                uwd.a(twdVar);
                cs7Var.run();
                return;
            case 8:
                ((at7) this.b).E((qp7) this.c);
                return;
            case 9:
                at7 at7Var4 = (at7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement3 = at7Var4.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                        for (TLRPC.ChatTheme chatTheme : list) {
                            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                                TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindString(1, tL_chatThemeUniqueGift.gift.slug);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_chatThemeUniqueGift.getObjectSize());
                                tL_chatThemeUniqueGift.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement3.bindByteBuffer(2, nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                sQLitePreparedStatement3.step();
                            }
                        }
                        sQLitePreparedStatement3.dispose();
                        return;
                    } catch (Throwable th8) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th8;
                    }
                } catch (SQLiteException e11) {
                    at7Var4.p(e11, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e12) {
                    mk4.g(e12, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 10:
                ((nw1) this.b).a(((int[]) this.c)[0]);
                return;
            case 11:
                ((f91) this.b).a((vs7) this.c);
                return;
            case 12:
                at7 at7Var5 = (at7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = at7Var5.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e13) {
                        at7Var5.p(e13, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th9) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th9;
                }
            case 13:
                at7 at7Var6 = (at7) this.b;
                b58 b58Var = (b58) this.c;
                long j2 = b58Var.a;
                try {
                    at7Var6.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = at7Var6.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : b58Var.c.entrySet()) {
                        int intValue3 = ((Integer) entry.getKey()).intValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue4 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j2);
                        executeFast3.bindInteger(2, intValue3);
                        executeFast3.bindLong(3, longValue3);
                        String str3 = b58Var.b;
                        if (str3 == null) {
                            str3 = "";
                            b58Var.b = "";
                        }
                        executeFast3.bindString(4, str3);
                        executeFast3.bindInteger(5, b58Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue4);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e14) {
                    at7Var6.p(e14, true);
                    return;
                }
            case 14:
                at7 at7Var7 = (at7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (zs7 zs7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(zs7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase5 = at7Var7.b;
                        Locale locale = Locale.US;
                        long j3 = zs7Var.a;
                        long j4 = zs7Var.b;
                        sQLiteDatabase5.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e15) {
                        at7Var7.p(e15, true);
                    }
                }
                return;
            case 15:
                ((bx7) this.b).d.c((ake) this.c);
                return;
            case 16:
                o03 o03Var = (o03) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new tl(o03Var, (byte) 10), intentFilter);
                return;
            case 17:
                tl tlVar = (tl) this.b;
                Context context2 = (Context) this.c;
                o03 o03Var2 = (o03) tlVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            if (type != 9) {
                                                i4 = 8;
                                            }
                                        }
                                        i4 = 5;
                                    }
                                }
                                i4 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i4 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i4 = 4;
                                    break;
                                case 13:
                                    i4 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i4 = 6;
                                    break;
                                case 18:
                                    i4 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i4 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i4 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i4 != 5) {
                        o03Var2.i(i4);
                        return;
                    } else {
                        k00.i(context2, o03Var2);
                        return;
                    }
                }
                i4 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                o03Var2.i(i4);
                return;
            case 18:
                rz7 rz7Var = (rz7) this.b;
                String str4 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str4));
                intent.putExtra("sms_body", qo6.a0(null, null, 2131748758, "https://telegram.org/dl"));
                rz7Var.getContext().startActivity(intent);
                return;
            case 19:
                rz7 rz7Var2 = (rz7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                rz7Var2.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(user.id));
                    return;
                }
                return;
            case 20:
                ((ee5) this.b).a((TLRPC.User) this.c);
                return;
            case 21:
                a();
                return;
            case 22:
                ((y08) this.b).m1((TLObject) this.c);
                return;
            case 23:
                b();
                return;
            case 24:
                c();
                return;
            case 25:
                d();
                return;
            case 26:
                e();
                return;
            case 27:
                f();
                return;
            case 28:
                g();
                return;
            default:
                ((lg5) this.b).a((TLRPC.User) this.c);
                return;
        }
    }
}

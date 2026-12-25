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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class wq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ wq7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        WeakReference weakReference = (WeakReference) this.b;
        int[] iArr = (int[]) this.c;
        o08 o08Var = (o08) weakReference.get();
        int i = iArr[0] - 1;
        iArr[0] = i;
        if (i != 0 || o08Var == null) {
            return;
        }
        k08 k08Var = o08Var.b[0];
        if (o08Var.h) {
            return;
        }
        boolean z = k08Var.E;
        ArrayList arrayList = k08Var.a;
        if (z) {
            boolean z2 = k08Var.t;
            if (z2 && k08Var.y) {
                k08Var.A = true;
                k08Var.x = true;
                return;
            }
            if (!k08Var.u) {
                k08Var.B = z2;
                return;
            }
            o08Var.B1();
            int size = arrayList.size() - 1;
            while (size >= 0 && (!(arrayList.get(size) instanceof qh7) || !k08Var.g.contains(o08.M1(((qh7) arrayList.get(size)).k)))) {
                size--;
            }
            HashSet hashSet = new HashSet();
            for (int size2 = arrayList.size() - 1; size2 > size; size2--) {
                if (arrayList.get(size2) instanceof qh7) {
                    hashSet.add(o08.N1(k08Var, size2));
                } else {
                    arrayList.remove(size2);
                }
            }
            q08 n0 = o08Var.n0(0);
            if (n0 != null) {
                ArrayList arrayList2 = n0.d;
                int i2 = 0;
                int i3 = 0;
                while (i2 < arrayList2.size()) {
                    p08 p08Var = (p08) arrayList2.get(i2);
                    if (hashSet.contains(p08Var.i)) {
                        int i4 = i2 - 1;
                        arrayList2.remove(i2);
                        p08Var.i = null;
                        if (p08Var.k || p08Var.j) {
                            i2 = i4;
                        } else {
                            n0.c.add(i3, p08Var);
                            i2 = i4;
                            i3++;
                        }
                    }
                    i2++;
                }
            }
            k08Var.v = false;
            k08Var.w = false;
            k08Var.A = false;
            o08Var.z0(0);
            o08Var.h2(true);
            o08Var.Q1(0);
            if (!k08Var.t) {
                o08Var.y1(0, false);
            } else {
                k08Var.B = true;
                o08Var.g2(k08Var);
            }
        }
    }

    private final void b() {
        ((o08) this.b).g1((j08) this.c);
    }

    private final void c() {
        e eVar = (e) this.b;
        b61.b0(eVar).Q(R.raw.news_thumb_up, 36, (SpannableStringBuilder) this.c).j();
    }

    private final void d() {
        ((d18) this.b).a.presentFragment(wx1.oa(((TLRPC.User) this.c).id));
    }

    private final void e() {
        ((d18) this.b).a.presentFragment(ProfileActivity.m3(((TLRPC.User[]) this.c)[0].id));
    }

    private final void f() {
        k31.r(((d18) this.b).a.getParentActivity(), Uri.parse(((TLRPC.TL_bankCardOpenUrl) this.c).url), true, false);
    }

    private final void g() {
        ((pg5) this.b).a((TLRPC.User) this.c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:239:0x05a1  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x05a6  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x05bd  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:254:0x05c7  */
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
        String str;
        int i3;
        String[] strArr;
        int i4;
        int i5;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        int i6 = 7;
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
        int i7 = 2;
        int i8 = 0;
        byte b = 1;
        switch (this.a) {
            case 0:
                qs7 qs7Var = (qs7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = qs7Var.j();
                        synchronized (qs7Var.Y) {
                            if (qs7Var.Z != sQLiteDatabase3) {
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
            case 1:
                qs7 qs7Var2 = (qs7) this.b;
                va vaVar = (va) this.c;
                try {
                    try {
                        qs7Var2.b.beginTransaction();
                        String[] strArr2 = {"messages_v2", "messages_topics"};
                        int i9 = 0;
                        i = 0;
                        while (i9 < i7) {
                            try {
                                str = strArr2[i9];
                                ArrayList arrayList = new ArrayList();
                                ArrayList arrayList2 = new ArrayList();
                                SQLiteCursor queryFinalized2 = qs7Var2.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i8]);
                                i3 = i8;
                                while (queryFinalized2.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i7);
                                        if (byteBufferValue2 != null) {
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            og7.b(tL_message, byteBufferValue2);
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
                                                        qs7Var2.p(e, z);
                                                        sQLiteDatabase2 = qs7Var2.b;
                                                        if (sQLiteDatabase2 != null) {
                                                        }
                                                        if (sQLiteCursor != null) {
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                        }
                                                        cn.g3(new pr7((Object) vaVar, i, (byte) 0));
                                                        return;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        sQLiteDatabase = qs7Var2.b;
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
                                                    sQLiteDatabase = qs7Var2.b;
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
                                                    int i10 = i8;
                                                    long intValue = queryFinalized2.intValue(i8);
                                                    i5 = i10;
                                                    long longValue = queryFinalized2.longValue(1);
                                                    long[] jArr = new long[2];
                                                    jArr[i5] = intValue;
                                                    jArr[1] = longValue;
                                                    arrayList.add(jArr);
                                                    arrayList2.add(tL_message);
                                                    r7 = 0;
                                                    i7 = 2;
                                                    i8 = i5;
                                                }
                                            }
                                            ?? r20 = i8;
                                            i3++;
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
                                            i7 = 2;
                                            i8 = 0;
                                        }
                                        i5 = i8;
                                        r7 = 0;
                                        i7 = 2;
                                        i8 = i5;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor = queryFinalized2;
                                        z = true;
                                        sQLitePreparedStatement = null;
                                        qs7Var2.p(e, z);
                                        sQLiteDatabase2 = qs7Var2.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        cn.g3(new pr7((Object) vaVar, i, (byte) 0));
                                        return;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteCursor = queryFinalized2;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = qs7Var2.b;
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
                                SQLitePreparedStatement executeFast = qs7Var2.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i11 = 0;
                                while (i11 < arrayList.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            NativeByteBuffer c = og7.c((TLRPC.Message) arrayList2.get(i11));
                                            if (c != null) {
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    sQLitePreparedStatement = executeFast;
                                                    z = true;
                                                    sQLiteCursor = null;
                                                    qs7Var2.p(e, z);
                                                    sQLiteDatabase2 = qs7Var2.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    cn.g3(new pr7((Object) vaVar, i, (byte) 0));
                                                    return;
                                                }
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            String[] strArr3 = strArr2;
                                            int i12 = i9;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i11))[0]);
                                            int i13 = i;
                                            try {
                                                executeFast.bindLong(3, ((long[]) arrayList.get(i11))[1]);
                                                executeFast.step();
                                                if (c != null) {
                                                    c.reuse();
                                                }
                                                i11++;
                                                strArr2 = strArr3;
                                                i9 = i12;
                                                i = i13;
                                            } catch (Exception e4) {
                                                e = e4;
                                                sQLitePreparedStatement = executeFast;
                                                i = i13;
                                                z = true;
                                                sQLiteCursor = null;
                                                qs7Var2.p(e, z);
                                                sQLiteDatabase2 = qs7Var2.b;
                                                if (sQLiteDatabase2 != null) {
                                                }
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                cn.g3(new pr7((Object) vaVar, i, (byte) 0));
                                                return;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                            sQLiteDatabase = qs7Var2.b;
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
                                strArr = strArr2;
                                i4 = i9;
                                i2 = i;
                                executeFast.dispose();
                            } catch (Exception e6) {
                                e = e6;
                                z = true;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                qs7Var2.p(e, z);
                                sQLiteDatabase2 = qs7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                cn.g3(new pr7((Object) vaVar, i, (byte) 0));
                                return;
                            }
                            try {
                                i = str.equals("messages_v2") ? i3 : i2;
                                i9 = i4 + 1;
                                r7 = 0;
                                i7 = 2;
                                i8 = 0;
                                strArr2 = strArr;
                            } catch (Exception e7) {
                                e = e7;
                                i = i2;
                                z = true;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                qs7Var2.p(e, z);
                                sQLiteDatabase2 = qs7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                cn.g3(new pr7((Object) vaVar, i, (byte) 0));
                                return;
                            }
                        }
                        i2 = i;
                        qs7Var2.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = qs7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                        i = i2;
                    } catch (Exception e8) {
                        e = e8;
                        z = true;
                        i = 0;
                    }
                    cn.g3(new pr7((Object) vaVar, i, (byte) 0));
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLiteCursor = null;
                }
            case 2:
                qs7 qs7Var3 = (qs7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = qs7Var3.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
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
                        cn.g3(new nr7(qs7Var3, tL_chatFull, b));
                        SQLitePreparedStatement executeFast2 = qs7Var3.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                    qs7Var3.p(e, true);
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
            case 3:
                ((fj2) this.b).a((ArrayList) this.c);
                return;
            case 4:
                ((qs7) this.b).getMessagesController().e4((TLRPC.TL_updates) this.c, false);
                return;
            case 5:
                ((moc) this.b).a((ArrayList) this.c);
                return;
            case 6:
                fcc fccVar = (fcc) this.b;
                ur7 ur7Var = (ur7) this.c;
                gcc.a(fccVar);
                ur7Var.run();
                return;
            case 7:
                ((qs7) this.b).D((ip7) this.c);
                return;
            case 8:
                qs7 qs7Var4 = (qs7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement3 = qs7Var4.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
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
                    qs7Var4.p(e11, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e12) {
                    rk4.g(e12, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 9:
                ((sw1) this.b).a(((int[]) this.c)[0]);
                return;
            case 10:
                ((j91) this.b).a((ls7) this.c);
                return;
            case 11:
                qs7 qs7Var5 = (qs7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = qs7Var5.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e13) {
                        qs7Var5.p(e13, true);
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
            case 12:
                qs7 qs7Var6 = (qs7) this.b;
                s48 s48Var = (s48) this.c;
                long j2 = s48Var.a;
                try {
                    qs7Var6.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = qs7Var6.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : s48Var.c.entrySet()) {
                        int intValue3 = ((Integer) entry.getKey()).intValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue4 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j2);
                        executeFast3.bindInteger(2, intValue3);
                        executeFast3.bindLong(3, longValue3);
                        String str3 = s48Var.b;
                        if (str3 == null) {
                            str3 = "";
                            s48Var.b = "";
                        }
                        executeFast3.bindString(4, str3);
                        executeFast3.bindInteger(5, s48Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue4);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e14) {
                    qs7Var6.p(e14, true);
                    return;
                }
            case 13:
                qs7 qs7Var7 = (qs7) this.b;
                HashMap hashMap = (HashMap) this.c;
                for (ps7 ps7Var : hashMap.keySet()) {
                    Integer num = (Integer) hashMap.get(ps7Var);
                    num.getClass();
                    try {
                        SQLiteDatabase sQLiteDatabase5 = qs7Var7.b;
                        Locale locale = Locale.US;
                        long j3 = ps7Var.a;
                        long j4 = ps7Var.b;
                        sQLiteDatabase5.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j3 + " AND topic_id = " + j4 + "), " + num + ") WHERE did = " + j3 + " AND topic_id = " + j4).stepThis().dispose();
                    } catch (SQLiteException e15) {
                        qs7Var7.p(e15, true);
                    }
                }
                return;
            case 14:
                ((rw7) this.b).d.c((jzc) this.c);
                return;
            case 15:
                u03 u03Var = (u03) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new vl(u03Var, (byte) 10), intentFilter);
                return;
            case 16:
                vl vlVar = (vl) this.b;
                Context context2 = (Context) this.c;
                u03 u03Var2 = (u03) vlVar.b;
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
                                                i6 = 8;
                                            }
                                        }
                                        i6 = 5;
                                    }
                                }
                                i6 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i6 = 3;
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
                                    i6 = 4;
                                    break;
                                case 13:
                                    i6 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i6 = 6;
                                    break;
                                case 18:
                                    i6 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i6 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i6 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i6 != 5) {
                        u03Var2.i(i6);
                        return;
                    } else {
                        m00.i(context2, u03Var2);
                        return;
                    }
                }
                i6 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                u03Var2.i(i6);
                return;
            case 17:
                hz7 hz7Var = (hz7) this.b;
                String str4 = (String) this.c;
                Intent intent = new Intent("android.intent.action.VIEW");
                intent.setData(Uri.parse("sms:+" + str4));
                intent.putExtra("sms_body", uo6.a0(null, null, 2131748758, "https://telegram.org/dl"));
                hz7Var.getContext().startActivity(intent);
                return;
            case 18:
                hz7 hz7Var2 = (hz7) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                hz7Var2.dismiss();
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(ProfileActivity.m3(user.id));
                    return;
                }
                return;
            case 19:
                ((fe5) this.b).a((TLRPC.User) this.c);
                return;
            case 20:
                o08 o08Var = (o08) this.b;
                ss5 ss5Var = (ss5) this.c;
                o08Var.getClass();
                cn.F2(ss5Var);
                if (o08Var.E0 == ss5Var) {
                    o08Var.E0 = null;
                    return;
                }
                return;
            case 21:
                ((o08) this.b).m1((TLObject) this.c);
                return;
            case 22:
                a();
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
                ((fx0) this.b).a((String) this.c);
                return;
        }
    }
}

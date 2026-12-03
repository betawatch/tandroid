// default package

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class vc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vc7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        oj7 oj7Var = (oj7) this.b;
        du7 du7Var = (du7) this.c;
        long j = du7Var.a;
        try {
            oj7Var.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
            SQLitePreparedStatement executeFast = oj7Var.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
            for (Map.Entry entry : du7Var.c.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindInteger(2, intValue);
                executeFast.bindLong(3, longValue);
                String str = du7Var.b;
                if (str == null) {
                    str = "";
                    du7Var.b = "";
                }
                executeFast.bindString(4, str);
                executeFast.bindInteger(5, du7Var.d ? 1 : 0);
                executeFast.bindLong(6, longValue2);
                executeFast.step();
            }
            executeFast.dispose();
        } catch (Exception e) {
            oj7Var.p(e, true);
        }
    }

    private final void b() {
        oj7 oj7Var = (oj7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (nj7 nj7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(nj7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                Locale locale = Locale.US;
                long j = nj7Var.a;
                long j2 = nj7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                oj7Var.p(e, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:288:0x042f, code lost:
    
        if (r8 == null) goto L241;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0375  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0397  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [int] */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r11v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v20 */
    /* JADX WARN: Type inference failed for: r11v3 */
    /* JADX WARN: Type inference failed for: r3v10, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r4v8, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v56 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        byte b;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        int i2 = 7;
        SQLiteCursor sQLiteCursor2 = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r8 = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r8 = null;
        r8 = null;
        r8 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r8 = 0;
        int i3 = 2;
        byte b2 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                yg7 yg7Var = (yg7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                yg7Var.i4(updates_channeldifference.users, false);
                yg7Var.b4(updates_channeldifference.chats, false);
                return;
            case 1:
                yg7 yg7Var2 = (yg7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                yg7Var2.getClass();
                yg7Var2.J0(tL_updateChannel.channel_id, 1, 0L, null);
                return;
            case 2:
                yg7 yg7Var3 = (yg7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                yg7Var3.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 3:
                yg7 yg7Var4 = (yg7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                yg7Var4.i4(tL_channels_sendAsPeers.users, false);
                yg7Var4.b4(tL_channels_sendAsPeers.chats, false);
                return;
            case 4:
                yg7 yg7Var5 = (yg7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                yg7Var5.getClass();
                yg7Var5.i4(messages_sponsoredmessages.users, false);
                yg7Var5.b4(messages_sponsoredmessages.chats, false);
                return;
            case 5:
                yg7 yg7Var6 = (yg7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                yg7Var6.i4(updates.users, false);
                yg7Var6.b4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList3 = updates.chats;
                if (arrayList3 == null || arrayList3.isEmpty()) {
                    yg7Var6.getNotificationCenter().k(30, new Object[0]);
                    return;
                } else {
                    yg7Var6.getNotificationCenter().k(29, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 6:
                pic picVar = (pic) this.b;
                Runnable runnable = (Runnable) this.c;
                if (picVar != null) {
                    picVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                yg7 yg7Var7 = (yg7) this.b;
                ((km7) this.c).a(yg7Var7.N4);
                yg7Var7.M4 = false;
                return;
            case 8:
                aa2 aa2Var = (aa2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (aa2Var != null) {
                    aa2Var.a(tL_error);
                    return;
                }
                return;
            case 9:
                ((eq2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 10:
                lv2 lv2Var = (lv2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (lv2Var != null) {
                    lv2Var.accept(user);
                    return;
                }
                return;
            case 11:
                yg7 yg7Var8 = (yg7) this.b;
                s87 s87Var = (s87) this.c;
                long B0 = s87.B0(s87Var.k);
                int e1 = s87Var.e1();
                zl6 zl6Var = yg7Var8.A0;
                ArrayList arrayList4 = (ArrayList) zl6Var.f(B0);
                if (arrayList4 == null) {
                    arrayList4 = ig4.s(zl6Var, B0);
                }
                if (arrayList4.contains(Integer.valueOf(e1))) {
                    return;
                }
                arrayList4.add(Integer.valueOf(e1));
                return;
            case 12:
                sg7 sg7Var = (sg7) this.b;
                TLObject tLObject = (TLObject) this.c;
                sg7Var.c = false;
                sg7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    sg7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                ds7.f(sg7Var.a).k(ds7.W3, new Object[0]);
                return;
            case 13:
                oj7 oj7Var = (oj7) this.b;
                jg2 jg2Var = (jg2) this.c;
                try {
                    try {
                        ArrayList arrayList5 = new ArrayList();
                        ?? r5 = 0;
                        ?? queryFinalized2 = oj7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized2.next()) {
                            try {
                                ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r5);
                                if (byteBufferValue2 != 0) {
                                    TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r5), r5);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                        arrayList5.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                    }
                                }
                                r5 = 0;
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor2 = queryFinalized2;
                                oj7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor2 = queryFinalized2;
                                ue4.g(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                ol.d3(new nf7(jg2Var, (byte) 2));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor2 = queryFinalized2;
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized2.dispose();
                        ol.d3(new vc7(jg2Var, arrayList5, (byte) 14));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    sQLiteCursor2 = null;
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor2 = null;
                }
            case 14:
                ((jg2) this.b).a((ArrayList) this.c);
                return;
            case 15:
                oj7 oj7Var2 = (oj7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = oj7Var2.j();
                        synchronized (oj7Var2.V) {
                            if (oj7Var2.W != sQLiteDatabase3) {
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
            case 16:
                oj7 oj7Var3 = (oj7) this.b;
                sa saVar = (sa) this.c;
                try {
                    try {
                        oj7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i5 = 0;
                        i = 0;
                        while (i5 < i3) {
                            try {
                                str = strArr[i5];
                                arrayList = new ArrayList();
                                arrayList2 = new ArrayList();
                                SQLiteCursor queryFinalized3 = oj7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i4]);
                                while (queryFinalized3.next()) {
                                    try {
                                        try {
                                            NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i3);
                                            if (byteBufferValue3 != null) {
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                p77.b(tL_message, byteBufferValue3);
                                                byteBufferValue3.reuse();
                                                if (tL_message.voiceTranscriptionLocal) {
                                                    tL_message.voiceTranscription = r8;
                                                    tL_message.voiceTranscriptionWords = r8;
                                                    tL_message.voiceTranscriptionLocal = i4;
                                                    tL_message.voiceTranscriptionOpen = i4;
                                                    tL_message.voiceTranscriptionFinal = i4;
                                                    tL_message.voiceTranscriptionId = 0L;
                                                    long intValue = queryFinalized3.intValue(i4 == true ? 1 : 0);
                                                    long longValue = queryFinalized3.longValue(1);
                                                    b = i4 == true ? 1 : 0;
                                                    try {
                                                        long[] jArr = new long[2];
                                                        jArr[b] = intValue;
                                                        jArr[1] = longValue;
                                                        arrayList.add(jArr);
                                                        arrayList2.add(tL_message);
                                                        i4 = b;
                                                        r8 = 0;
                                                        i3 = 2;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        sQLiteCursor = queryFinalized3;
                                                        sQLitePreparedStatement = null;
                                                        try {
                                                            oj7Var3.p(e, true);
                                                            sQLiteDatabase2 = oj7Var3.b;
                                                            if (sQLiteDatabase2 != null) {
                                                                sQLiteDatabase2.commitTransaction();
                                                            }
                                                            if (sQLiteCursor != null) {
                                                                sQLiteCursor.dispose();
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                                sQLitePreparedStatement.dispose();
                                                            }
                                                            ol.d3(new mi7(saVar, i, b));
                                                            return;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            sQLiteDatabase = oj7Var3.b;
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
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            b = i4 == true ? 1 : 0;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        sQLiteCursor = queryFinalized3;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = oj7Var3.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                b = i4 == true ? 1 : 0;
                                queryFinalized3.dispose();
                            } catch (Exception e7) {
                                e = e7;
                                b = i4;
                            }
                            try {
                                SQLitePreparedStatement executeFast = oj7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                for (int i6 = b; i6 < arrayList.size(); i6++) {
                                    try {
                                        executeFast.requery();
                                        NativeByteBuffer c = p77.c((TLRPC.Message) arrayList2.get(i6));
                                        if (c != null) {
                                            executeFast.bindByteBuffer(1, c);
                                        } else {
                                            executeFast.bindNull(1);
                                        }
                                        executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i6))[b]);
                                        executeFast.bindLong(3, ((long[]) arrayList.get(i6))[1]);
                                        executeFast.step();
                                        if (c != null) {
                                            c.reuse();
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        oj7Var3.p(e, true);
                                        sQLiteDatabase2 = oj7Var3.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        ol.d3(new mi7(saVar, i, b));
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = oj7Var3.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                executeFast.dispose();
                                if (str.equals("messages_v2")) {
                                    i = arrayList.size();
                                }
                                i5++;
                                i4 = b;
                                r8 = 0;
                                i3 = 2;
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                oj7Var3.p(e, true);
                                sQLiteDatabase2 = oj7Var3.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                ol.d3(new mi7(saVar, i, b));
                                return;
                            }
                        }
                        b = i4;
                        SQLiteDatabase sQLiteDatabase4 = oj7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        b = 0;
                        i = 0;
                    }
                    ol.d3(new mi7(saVar, i, b));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = null;
                }
            case 17:
                oj7 oj7Var4 = (oj7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = oj7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e11) {
                    e = e11;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_chatFull = 0;
                    } else {
                        TLRPC.ChatFull TLdeserialize2 = TLRPC.ChatFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        TLdeserialize2.pinned_msg_id = queryFinalized.intValue(1);
                        TLdeserialize2.online_count = queryFinalized.intValue(2);
                        TLdeserialize2.inviterId = queryFinalized.longValue(3);
                        tL_chatFull = TLdeserialize2;
                    }
                    queryFinalized.dispose();
                    if (tL_chatFull instanceof TLRPC.TL_chatFull) {
                        tL_chatFull.participants = chatParticipants;
                        ol.d3(new ph7(oj7Var4, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = oj7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                } catch (Exception e12) {
                    e = e12;
                    sQLiteCursor3 = queryFinalized;
                    oj7Var4.p(e, true);
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
                    }
                    return;
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteCursor3 = queryFinalized;
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
                    }
                    throw th;
                }
                return;
            case 18:
                ((oj7) this.b).getMessagesController().X3((TLRPC.TL_updates) this.c, false);
                return;
            case 19:
                myb mybVar = (myb) this.b;
                ri7 ri7Var = (ri7) this.c;
                nyb.a(mybVar);
                ri7Var.run();
                return;
            case 20:
                ((oj7) this.b).D((eg7) this.c);
                return;
            case 21:
                oj7 oj7Var5 = (oj7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement3 = oj7Var5.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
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
                    } catch (Throwable th10) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th10;
                    }
                } catch (SQLiteException e13) {
                    oj7Var5.p(e13, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e14) {
                    ue4.g(e14, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 22:
                ((yu1) this.b).a(((int[]) this.c)[0]);
                return;
            case 23:
                ((g71) this.b).a((jj7) this.c);
                return;
            case 24:
                oj7 oj7Var6 = (oj7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = oj7Var6.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th11) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th11;
                    }
                } catch (Exception e15) {
                    oj7Var6.p(e15, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 25:
                a();
                return;
            case 26:
                ((af7) this.b).a(((int[]) this.c)[0]);
                return;
            case 27:
                b();
                return;
            case 28:
                vx2 vx2Var = (vx2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new hk(vx2Var, (byte) 10), intentFilter);
                return;
            default:
                hk hkVar = (hk) this.b;
                Context context2 = (Context) this.c;
                vx2 vx2Var2 = (vx2) hkVar.b;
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
                                                i2 = 8;
                                            }
                                        }
                                        i2 = 5;
                                    }
                                }
                                i2 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i2 = 3;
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
                                    i2 = 4;
                                    break;
                                case 13:
                                    i2 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i2 = 6;
                                    break;
                                case 18:
                                    i2 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i2 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i2 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i2 != 5) {
                        vx2Var2.i(i2);
                        return;
                    } else {
                        uy.i(context2, vx2Var2);
                        return;
                    }
                }
                i2 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                vx2Var2.i(i2);
                return;
        }
    }
}

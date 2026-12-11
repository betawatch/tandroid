// default package

import java.util.ArrayList;
import java.util.List;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zd7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x0369, code lost:
    
        if (r5 == null) goto L185;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a2  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02be  */
    /* JADX WARN: Type inference failed for: r4v6, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v17, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v25 */
    /* JADX WARN: Type inference failed for: r5v26, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v37 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v52 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r8v11, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r8v27 */
    /* JADX WARN: Type inference failed for: r8v31 */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        int i;
        SQLiteDatabase sQLiteDatabase2;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        byte b = 5;
        SQLiteCursor sQLiteCursor2 = null;
        r5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r5 = 0;
        int i2 = 2;
        byte b2 = 1;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                li7 li7Var = (li7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                li7Var.k4(tL_channels_channelParticipant.users, false);
                li7Var.d4(tL_channels_channelParticipant.chats, false);
                return;
            case 1:
                li7 li7Var2 = (li7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                li7Var2.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 2:
                li7 li7Var3 = (li7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                li7Var3.getClass();
                li7Var3.J0(tL_updateChannel.channel_id, 1, 0L, null);
                return;
            case 3:
                li7 li7Var4 = (li7) this.b;
                cb5 cb5Var = (cb5) this.c;
                if (cb5Var != null) {
                    cb5Var.run();
                }
                li7Var4.getNotificationCenter().k(2, 2);
                li7Var4.getNotificationCenter().k(42, new Object[0]);
                return;
            case 4:
                li7 li7Var5 = (li7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                li7Var5.k4(updates_channeldifference.users, false);
                li7Var5.d4(updates_channeldifference.chats, false);
                return;
            case 5:
                ((li7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
            case 6:
                ((li7) this.b).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 7:
                li7 li7Var6 = (li7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                li7Var6.k4(tL_channels_sendAsPeers.users, false);
                li7Var6.d4(tL_channels_sendAsPeers.chats, false);
                return;
            case 8:
                li7 li7Var7 = (li7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                li7Var7.k4(updates.users, false);
                li7Var7.d4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    li7Var7.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    li7Var7.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 9:
                li7 li7Var8 = (li7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                li7Var8.getClass();
                li7Var8.k4(messages_sponsoredmessages.users, false);
                li7Var8.d4(messages_sponsoredmessages.chats, false);
                return;
            case 10:
                xkc xkcVar = (xkc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (xkcVar != null) {
                    xkcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 11:
                ha2 ha2Var = (ha2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ha2Var != null) {
                    ha2Var.a(tL_error);
                    return;
                }
                return;
            case 12:
                ((nq2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 13:
                li7 li7Var9 = (li7) this.b;
                ((vn7) this.c).a(li7Var9.R4);
                li7Var9.Q4 = false;
                return;
            case 14:
                tv2 tv2Var = (tv2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (tv2Var != null) {
                    tv2Var.accept(user);
                    return;
                }
                return;
            case 15:
                ConnectionsManager connectionsManager = (ConnectionsManager) this.b;
                connectionsManager.sendRequest((TLRPC.TL_auth_logOut) this.c, new z65(connectionsManager, (byte) 11));
                return;
            case 16:
                li7 li7Var10 = (li7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                li7Var10.k1.clear();
                li7Var10.r1.clear();
                li7Var10.k4(updates_difference.users, false);
                li7Var10.d4(updates_difference.chats, false);
                return;
            case 17:
                li7 li7Var11 = (li7) this.b;
                ca7 ca7Var = (ca7) this.c;
                long B0 = ca7.B0(ca7Var.k);
                int f1 = ca7Var.f1();
                vn6 vn6Var = li7Var11.C0;
                ArrayList arrayList2 = (ArrayList) vn6Var.f(B0);
                if (arrayList2 == null) {
                    arrayList2 = ah4.s(vn6Var, B0);
                }
                if (arrayList2.contains(Integer.valueOf(f1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(f1));
                return;
            case 18:
                ei7 ei7Var = (ei7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ei7Var.c = false;
                ei7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    ei7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                ru7.f(ei7Var.a).k(ru7.Y3, new Object[0]);
                return;
            case 19:
                zk7 zk7Var = (zk7) this.b;
                rg2 rg2Var = (rg2) this.c;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        ?? r6 = 0;
                        ?? queryFinalized2 = zk7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized2.next()) {
                            try {
                                ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r6);
                                if (byteBufferValue2 != 0) {
                                    TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r6), r6);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                        arrayList3.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                    }
                                }
                                r6 = 0;
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor2 = queryFinalized2;
                                zk7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor2 = queryFinalized2;
                                lf4.g(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                am.f3(new qa7(rg2Var, b));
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
                        am.f3(new zd7(rg2Var, arrayList3, (byte) 22));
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
            case 20:
                ((lg7) this.b).a(((int[]) this.c)[0]);
                return;
            case 21:
                zk7 zk7Var2 = (zk7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = zk7Var2.j();
                        synchronized (zk7Var2.V) {
                            if (zk7Var2.W != sQLiteDatabase3) {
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
            case 22:
                ((rg2) this.b).a((ArrayList) this.c);
                return;
            case 23:
                zk7 zk7Var3 = (zk7) this.b;
                ua uaVar = (ua) this.c;
                try {
                    try {
                        zk7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i5 = 0;
                        i = 0;
                        while (i5 < i2) {
                            try {
                                String str = strArr[i5];
                                ArrayList arrayList4 = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                SQLiteCursor queryFinalized3 = zk7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i4]);
                                while (queryFinalized3.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i2);
                                        if (byteBufferValue3 != null) {
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            z87.b(tL_message, byteBufferValue3);
                                            byteBufferValue3.reuse();
                                            if (tL_message.voiceTranscriptionLocal) {
                                                tL_message.voiceTranscription = r5;
                                                tL_message.voiceTranscriptionWords = r5;
                                                tL_message.voiceTranscriptionLocal = i4;
                                                tL_message.voiceTranscriptionOpen = i4;
                                                tL_message.voiceTranscriptionFinal = i4;
                                                tL_message.voiceTranscriptionId = 0L;
                                                long intValue = queryFinalized3.intValue(i4 == true ? 1 : 0);
                                                long longValue = queryFinalized3.longValue(1);
                                                boolean z = i4 == true ? 1 : 0;
                                                long[] jArr = new long[2];
                                                jArr[z ? 1 : 0] = intValue;
                                                jArr[1] = longValue;
                                                arrayList4.add(jArr);
                                                arrayList5.add(tL_message);
                                                i4 = z ? 1 : 0;
                                                r5 = 0;
                                                i2 = 2;
                                            }
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        sQLiteCursor = queryFinalized3;
                                        i3 = i;
                                        sQLitePreparedStatement = null;
                                        try {
                                            zk7Var3.p(e, true);
                                            sQLiteDatabase2 = zk7Var3.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            i = i3;
                                            am.f3(new jh7(uaVar, i, b2));
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sQLiteDatabase = zk7Var3.b;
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
                                    } catch (Throwable th5) {
                                        th = th5;
                                        sQLiteCursor = queryFinalized3;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = zk7Var3.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                int i6 = i4 == true ? 1 : 0;
                                queryFinalized3.dispose();
                                SQLitePreparedStatement executeFast = zk7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                for (int i7 = i6; i7 < arrayList4.size(); i7++) {
                                    try {
                                        executeFast.requery();
                                        NativeByteBuffer c = z87.c((TLRPC.Message) arrayList5.get(i7));
                                        if (c != null) {
                                            executeFast.bindByteBuffer(1, c);
                                        } else {
                                            executeFast.bindNull(1);
                                        }
                                        executeFast.bindInteger(2, (int) ((long[]) arrayList4.get(i7))[i6]);
                                        executeFast.bindLong(3, ((long[]) arrayList4.get(i7))[1]);
                                        executeFast.step();
                                        if (c != null) {
                                            c.reuse();
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        sQLitePreparedStatement = executeFast;
                                        i3 = i;
                                        sQLiteCursor = null;
                                        zk7Var3.p(e, true);
                                        sQLiteDatabase2 = zk7Var3.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        i = i3;
                                        am.f3(new jh7(uaVar, i, b2));
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = zk7Var3.b;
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
                                    i = arrayList4.size();
                                }
                                i5++;
                                i4 = i6;
                                r5 = 0;
                                i2 = 2;
                            } catch (Exception e7) {
                                e = e7;
                                i3 = i;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                zk7Var3.p(e, true);
                                sQLiteDatabase2 = zk7Var3.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                i = i3;
                                am.f3(new jh7(uaVar, i, b2));
                                return;
                            }
                        }
                        SQLiteDatabase sQLiteDatabase4 = zk7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Exception e8) {
                        e = e8;
                    }
                    am.f3(new jh7(uaVar, i, b2));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = null;
                }
            case 24:
                zk7 zk7Var4 = (zk7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = zk7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Exception e9) {
                        e = e9;
                    }
                } catch (Throwable th8) {
                    th = th8;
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
                        am.f3(new cj7(zk7Var4, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = zk7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                        return;
                    }
                    return;
                } catch (Exception e10) {
                    e = e10;
                    sQLiteCursor3 = queryFinalized;
                    zk7Var4.p(e, true);
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
                        return;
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
            case 25:
                ((zk7) this.b).getMessagesController().Z3((TLRPC.TL_updates) this.c, false);
                return;
            case 26:
                y0c y0cVar = (y0c) this.b;
                ck7 ck7Var = (ck7) this.c;
                z0c.a(y0cVar);
                ck7Var.run();
                return;
            case 27:
                ((zk7) this.b).D((qh7) this.c);
                return;
            case 28:
                ((sr0) this.b).a((uk7) this.c);
                return;
            default:
                zk7 zk7Var5 = (zk7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        try {
                            sQLitePreparedStatement2 = zk7Var5.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                            for (TLRPC.ChatTheme chatTheme : list) {
                                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                                    TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
                                    sQLitePreparedStatement2.requery();
                                    sQLitePreparedStatement2.bindString(1, tL_chatThemeUniqueGift.gift.slug);
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_chatThemeUniqueGift.getObjectSize());
                                    tL_chatThemeUniqueGift.serializeToStream(nativeByteBuffer2);
                                    sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer2);
                                    nativeByteBuffer2.reuse();
                                    sQLitePreparedStatement2.step();
                                }
                            }
                            sQLitePreparedStatement2.dispose();
                            return;
                        } catch (Throwable th10) {
                            if (sQLitePreparedStatement2 != null) {
                                sQLitePreparedStatement2.dispose();
                            }
                            throw th10;
                        }
                    } catch (Exception e11) {
                        lf4.g(e11, true);
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                            return;
                        }
                        return;
                    }
                } catch (SQLiteException e12) {
                    zk7Var5.p(e12, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                }
        }
    }
}

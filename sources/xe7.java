// default package

import java.util.ArrayList;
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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class xe7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xe7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:206:0x033d, code lost:
    
        if (r6 == null) goto L177;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:114:0x026c  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0292  */
    /* JADX WARN: Type inference failed for: r4v6, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v5, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v35, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v47 */
    /* JADX WARN: Type inference failed for: r6v48 */
    /* JADX WARN: Type inference failed for: r6v59 */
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
        byte b = 6;
        int i2 = 2;
        SQLiteCursor sQLiteCursor2 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r6 = 0;
        byte b2 = 1;
        int i3 = 0;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ij7 ij7Var = (ij7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                ij7Var.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 1:
                ij7 ij7Var2 = (ij7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                ij7Var2.getClass();
                ij7Var2.J0(tL_updateChannel.channel_id, 1, 0L, null);
                return;
            case 2:
                ij7 ij7Var3 = (ij7) this.b;
                ub5 ub5Var = (ub5) this.c;
                if (ub5Var != null) {
                    ub5Var.run();
                }
                ij7Var3.getNotificationCenter().k(2, 2);
                ij7Var3.getNotificationCenter().k(42, new Object[0]);
                return;
            case 3:
                ij7 ij7Var4 = (ij7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                ij7Var4.k4(updates_channeldifference.users, false);
                ij7Var4.d4(updates_channeldifference.chats, false);
                return;
            case 4:
                ((ij7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
            case 5:
                ((ij7) this.b).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 6:
                ij7 ij7Var5 = (ij7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                ij7Var5.k4(tL_channels_sendAsPeers.users, false);
                ij7Var5.d4(tL_channels_sendAsPeers.chats, false);
                return;
            case 7:
                ij7 ij7Var6 = (ij7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                ij7Var6.k4(updates.users, false);
                ij7Var6.d4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    ij7Var6.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    ij7Var6.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 8:
                ij7 ij7Var7 = (ij7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                ij7Var7.getClass();
                ij7Var7.k4(messages_sponsoredmessages.users, false);
                ij7Var7.d4(messages_sponsoredmessages.chats, false);
                return;
            case 9:
                qmc qmcVar = (qmc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (qmcVar != null) {
                    qmcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 10:
                ka2 ka2Var = (ka2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ka2Var != null) {
                    ka2Var.a(tL_error);
                    return;
                }
                return;
            case 11:
                ((zq2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 12:
                ij7 ij7Var8 = (ij7) this.b;
                ((lc7) this.c).a(ij7Var8.R4);
                ij7Var8.Q4 = false;
                return;
            case 13:
                fw2 fw2Var = (fw2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (fw2Var != null) {
                    fw2Var.accept(user);
                    return;
                }
                return;
            case 14:
                ConnectionsManager connectionsManager = (ConnectionsManager) this.b;
                connectionsManager.sendRequest((TLRPC.TL_auth_logOut) this.c, new p75(connectionsManager, (byte) 11));
                return;
            case 15:
                ij7 ij7Var9 = (ij7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                ij7Var9.k1.clear();
                ij7Var9.r1.clear();
                ij7Var9.k4(updates_difference.users, false);
                ij7Var9.d4(updates_difference.chats, false);
                return;
            case 16:
                ij7 ij7Var10 = (ij7) this.b;
                xa7 xa7Var = (xa7) this.c;
                long B0 = xa7.B0(xa7Var.k);
                int f1 = xa7Var.f1();
                ro6 ro6Var = ij7Var10.C0;
                ArrayList arrayList2 = (ArrayList) ro6Var.f(B0);
                if (arrayList2 == null) {
                    arrayList2 = go4.s(ro6Var, B0);
                }
                if (arrayList2.contains(Integer.valueOf(f1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(f1));
                return;
            case 17:
                bj7 bj7Var = (bj7) this.b;
                TLObject tLObject = (TLObject) this.c;
                bj7Var.c = false;
                bj7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    bj7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                ov7.f(bj7Var.a).k(ov7.Y3, new Object[0]);
                return;
            case 18:
                wl7 wl7Var = (wl7) this.b;
                ah2 ah2Var = (ah2) this.c;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        ?? r62 = 0;
                        ?? queryFinalized2 = wl7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized2.next()) {
                            try {
                                ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r62);
                                if (byteBufferValue2 != 0) {
                                    TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r62), r62);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                        arrayList3.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                    }
                                }
                                r62 = 0;
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor2 = queryFinalized2;
                                wl7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor2 = queryFinalized2;
                                zf4.g(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                bm.f3(new z97(ah2Var, b));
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
                        bm.f3(new xe7(ah2Var, arrayList3, (byte) 21));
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
            case 19:
                ((ih7) this.b).a(((int[]) this.c)[0]);
                return;
            case 20:
                wl7 wl7Var2 = (wl7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = wl7Var2.j();
                        synchronized (wl7Var2.V) {
                            if (wl7Var2.W != sQLiteDatabase3) {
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
            case 21:
                ((ah2) this.b).a((ArrayList) this.c);
                return;
            case 22:
                wl7 wl7Var3 = (wl7) this.b;
                va vaVar = (va) this.c;
                try {
                    try {
                        wl7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i5 = 0;
                        i = 0;
                        while (i5 < i2) {
                            try {
                                String str = strArr[i5];
                                ArrayList arrayList4 = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                SQLiteCursor queryFinalized3 = wl7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i4]);
                                while (queryFinalized3.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i2);
                                        if (byteBufferValue3 != null) {
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            u97.b(tL_message, byteBufferValue3);
                                            byteBufferValue3.reuse();
                                            if (tL_message.voiceTranscriptionLocal) {
                                                tL_message.voiceTranscription = r6;
                                                tL_message.voiceTranscriptionWords = r6;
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
                                                i2 = 2;
                                                r6 = 0;
                                            }
                                        }
                                    } catch (Exception e5) {
                                        e = e5;
                                        sQLiteCursor = queryFinalized3;
                                        i3 = i;
                                        sQLitePreparedStatement = null;
                                        try {
                                            wl7Var3.p(e, true);
                                            sQLiteDatabase2 = wl7Var3.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            i = i3;
                                            bm.f3(new gi7(vaVar, i, b2));
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sQLiteDatabase = wl7Var3.b;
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
                                        sQLiteDatabase = wl7Var3.b;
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
                                SQLitePreparedStatement executeFast = wl7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                for (int i7 = i6; i7 < arrayList4.size(); i7++) {
                                    try {
                                        executeFast.requery();
                                        NativeByteBuffer c = u97.c((TLRPC.Message) arrayList5.get(i7));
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
                                        wl7Var3.p(e, true);
                                        sQLiteDatabase2 = wl7Var3.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        i = i3;
                                        bm.f3(new gi7(vaVar, i, b2));
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = wl7Var3.b;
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
                                i2 = 2;
                                r6 = 0;
                            } catch (Exception e7) {
                                e = e7;
                                i3 = i;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                wl7Var3.p(e, true);
                                sQLiteDatabase2 = wl7Var3.b;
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
                                bm.f3(new gi7(vaVar, i, b2));
                                return;
                            }
                        }
                        SQLiteDatabase sQLiteDatabase4 = wl7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Exception e8) {
                        e = e8;
                    }
                    bm.f3(new gi7(vaVar, i, b2));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = null;
                }
            case 23:
                wl7 wl7Var4 = (wl7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = wl7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e9) {
                    e = e9;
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
                        bm.f3(new yj7(wl7Var4, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = wl7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                    sQLiteCursor3 = queryFinalized;
                    wl7Var4.p(e, true);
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
            case 24:
                ((wl7) this.b).getMessagesController().Z3((TLRPC.TL_updates) this.c, false);
                return;
            case 25:
                p2c p2cVar = (p2c) this.b;
                zk7 zk7Var = (zk7) this.c;
                q2c.a(p2cVar);
                zk7Var.run();
                return;
            case 26:
                ((wl7) this.b).D((ni7) this.c);
                return;
            case 27:
                ((sr0) this.b).a((rl7) this.c);
                return;
            case 28:
                ((dv1) this.b).a(((int[]) this.c)[0]);
                return;
            default:
                wl7 wl7Var5 = (wl7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = wl7Var5.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e11) {
                        wl7Var5.p(e11, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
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
        }
    }
}

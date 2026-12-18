// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class xn6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xn6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r6 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        sr7 sr7Var = (sr7) this.c;
        long j = this.b;
        en7 en7Var = (en7) this.d;
        int[] iArr = new int[1];
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = sr7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                sr7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            cm.f3(new kg7(en7Var, iArr, (byte) 28));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r5 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        sr7 sr7Var = (sr7) this.c;
        long j = this.b;
        wv1 wv1Var = (wv1) this.d;
        int[] iArr = new int[1];
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = sr7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(sr7Var.getUserConfig().e()), Long.valueOf(j));
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                sr7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            cm.f3(new dq7(wv1Var, iArr, (byte) 9));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        if (r6 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        sr7 sr7Var = (sr7) this.c;
        long j = this.b;
        hn7 hn7Var = (hn7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                sr7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            cm.f3(hn7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void d() {
        xx8 xx8Var = (xx8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        xx8Var.b(false);
    }

    private final void e() {
        w3a w3aVar = (w3a) this.c;
        ug7 ug7Var = (ug7) this.d;
        long j = this.b;
        z5a R1 = ug7Var.R1(y5a.a(j));
        long[] jArr = (long[]) y5a.a.get(Long.valueOf(j));
        long j2 = jArr != null ? jArr[1] : 0L;
        if (R1 != null) {
            w3aVar.a = R1;
        }
        if (j2 <= 0 || w3aVar.b <= 0) {
            return;
        }
        w3aVar.b = j2;
    }

    private final void f() {
        g4a g4aVar = (g4a) this.c;
        Runnable runnable = (Runnable) this.d;
        g4aVar.G1 = this.b;
        runnable.run();
        g4aVar.G1 = 0L;
    }

    private final void g() {
        pf9 pf9Var = (pf9) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        r5a r5aVar = (r5a) pf9Var.b;
        ArrayList arrayList = r5aVar.P;
        ArrayList arrayList2 = r5aVar.Q;
        int size = arrayList2.size() - 1;
        if (!r5aVar.K && !r5aVar.q()) {
            long j = this.b;
            if (size < 0 || j >= ((Long) arrayList2.get(size)).longValue() + r5aVar.R) {
                arrayList.add(bitmap);
                arrayList2.add(Long.valueOf(j));
                if (arrayList.size() > 48) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        if (size2 % 2 == 1) {
                            ((Bitmap) arrayList.remove(size2)).recycle();
                            arrayList2.remove(size2);
                        }
                    }
                    long j2 = r5aVar.R;
                    r5aVar.R = j2 == 0 ? 500000L : j2 << 1;
                    return;
                }
                return;
            }
        }
        bitmap.recycle();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:90|91|(3:96|(8:98|99|100|101|102|(1:104)(1:107)|105|106)(1:116)|92)|118|100|101|102|(0)(0)|105|106) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01d4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01e3, code lost:
    
        pj4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0227, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0228, code lost:
    
        sr7.w0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x022d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0196, code lost:
    
        if (r5 == null) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f7  */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Chat chat;
        TLRPC.InputChannel inputChannel;
        SQLiteCursor sQLiteCursor;
        TLRPC.UserFull userFull;
        boolean z;
        FileInputStream fileInputStream;
        TLRPC.Chat chat2 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement6 = null;
        byte b = 2;
        byte b2 = 0;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                vo6 vo6Var = (vo6) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j = this.b;
                if (vo6Var.I != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    int i3 = 0;
                    while (i3 < messages_messages.messages.size()) {
                        if (!(messages_messages.messages.get(i3).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                            messages_messages.messages.remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                    vo6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                    vo6Var.getMessagesController().k4(messages_messages.users, false);
                    vo6Var.getMessagesController().d4(messages_messages.chats, false);
                    vo6Var.getLocationController().c.k(j, messages_messages.messages);
                    vo6Var.getNotificationCenter().k(v18.K4, Long.valueOf(j));
                    vo6Var.r0(messages_messages.messages);
                    vo6Var.getLocationController().j(vo6Var.p0);
                    if (vo6Var.T0 == null) {
                        eo6 eo6Var = new eo6(vo6Var, b2);
                        vo6Var.T0 = eo6Var;
                        cm.g3(eo6Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                l47 l47Var = (l47) this.c;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.d;
                long j2 = this.b;
                l47Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = l47Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(botInfo.getObjectSize());
                    botInfo.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, botInfo.user_id);
                    executeFast.bindLong(2, j2);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 2:
                l47 l47Var2 = (l47) this.c;
                TL_update.TL_updateBotCommands tL_updateBotCommands = (TL_update.TL_updateBotCommands) this.d;
                long j3 = this.b;
                l47Var2.getClass();
                try {
                    TL_bots.BotInfo K0 = l47Var2.K0(tL_updateBotCommands.bot_id, j3);
                    if (K0 != null) {
                        K0.commands = tL_updateBotCommands.commands;
                    }
                    SQLitePreparedStatement executeFast2 = l47Var2.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(K0.getObjectSize());
                    K0.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindLong(1, K0.user_id);
                    executeFast2.bindLong(2, j3);
                    executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                    return;
                }
            case 3:
                l47 l47Var3 = (l47) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                long j4 = this.b;
                try {
                    l47Var3.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast3 = l47Var3.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (b2 < size) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(b2);
                        ug7.x5(message);
                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer3);
                        executeFast3.requery();
                        executeFast3.bindLong(1, j4);
                        executeFast3.bindInteger(2, message.id);
                        executeFast3.bindByteBuffer(3, nativeByteBuffer3);
                        executeFast3.step();
                        nativeByteBuffer3.reuse();
                        b2++;
                    }
                    executeFast3.dispose();
                    l47Var3.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
            case 4:
                ((ep7) this.c).getNotificationCenter().k(48, Long.valueOf(this.b), (SparseArray) this.d);
                return;
            case 5:
                ep7 ep7Var = (ep7) this.c;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.d;
                long j5 = this.b;
                cu6 cu6Var = ep7Var.X4;
                if (cu6Var == null) {
                    cu6Var = new cu6();
                    ep7Var.X4 = cu6Var;
                }
                boolean z2 = messages_savedreactiontags instanceof TLRPC.TL_messages_savedReactionsTags;
                if (z2) {
                    cu6Var.k(j5, (TLRPC.TL_messages_savedReactionsTags) messages_savedreactiontags);
                    ep7Var.getNotificationCenter().k(v18.k3, Long.valueOf(j5));
                }
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = new TLRPC.TL_messages_getSavedReactionTags();
                if (z2) {
                    tL_messages_getSavedReactionTags.hash = messages_savedreactiontags.hash;
                }
                if (j5 != 0) {
                    tL_messages_getSavedReactionTags.flags |= 1;
                    tL_messages_getSavedReactionTags.peer = ep7Var.j1(j5);
                }
                ep7Var.getConnectionsManager().sendRequest(tL_messages_getSavedReactionTags, new cv0((Object) ep7Var, j5, (Object) messages_savedreactiontags, (Object) tL_messages_getSavedReactionTags, (byte) 4));
                return;
            case 6:
                ep7 ep7Var2 = (ep7) this.c;
                mb2 mb2Var = (mb2) this.d;
                long j6 = this.b;
                if (mb2Var != null) {
                    ep7Var2.getClass();
                    mb2Var.run();
                }
                ep7Var2.getNotificationCenter().k(v18.c5, Long.valueOf(j6), 0L);
                return;
            case 7:
                mr7 mr7Var = (mr7) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                long j7 = this.b;
                int i4 = 0;
                while (true) {
                    if (i4 < updates.chats.size()) {
                        chat = updates.chats.get(i4);
                        if (j7 != chat.id) {
                            i4++;
                        }
                    } else {
                        chat = null;
                    }
                }
                if (chat == null || (inputChannel = chat.migrated_to) == null) {
                    return;
                }
                long j8 = inputChannel.channel_id;
                while (true) {
                    if (i2 < updates.chats.size()) {
                        TLRPC.Chat chat3 = updates.chats.get(i2);
                        if (j8 == chat3.id) {
                            chat2 = chat3;
                        } else {
                            i2++;
                        }
                    }
                }
                if (chat2 != null) {
                    mr7Var.run(j8);
                    return;
                }
                return;
            case 8:
                ep7 ep7Var3 = (ep7) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.d;
                SQLiteDatabase sQLiteDatabase = ep7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j9).stepThis().dispose();
                        sQLitePreparedStatement6 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement6.requery();
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(tL_messages_savedReactionsTags.getObjectSize());
                        tL_messages_savedReactionsTags.serializeToStream(nativeByteBuffer4);
                        sQLitePreparedStatement6.bindLong(1, j9);
                        sQLitePreparedStatement6.bindByteBuffer(2, nativeByteBuffer4);
                        sQLitePreparedStatement6.step();
                    } catch (Exception e4) {
                        pj4.g(e4, true);
                        if (sQLitePreparedStatement6 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement6.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement6 != null) {
                        sQLitePreparedStatement6.dispose();
                    }
                    throw th;
                }
            case 9:
                ((ep7) this.c).getNotificationCenter().k(98, Long.valueOf(this.b), Integer.valueOf(((TLRPC.TL_chatOnlines) this.d).onlines));
                return;
            case 10:
                sr7 sr7Var = (sr7) this.c;
                long j10 = this.b;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.d;
                SQLiteCursor sQLiteCursor3 = "SELECT uid, info, pinned FROM user_settings WHERE uid = ";
                try {
                    try {
                        sQLiteCursor = sr7Var.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j10, new Object[0]);
                        try {
                            boolean next = sQLiteCursor.next();
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                                userFull = TLRPC.UserFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                                if (userFull != null) {
                                    userFull.pinned_msg_id = sQLiteCursor.intValue(2);
                                }
                                byteBufferValue.reuse();
                            } else {
                                userFull = null;
                            }
                            sQLiteCursor.dispose();
                            if (next && userFull != null && muc.a(userFull, requirementToContact)) {
                                SQLitePreparedStatement executeFast4 = sr7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                                try {
                                    NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(userFull.getObjectSize());
                                    userFull.serializeToStream(nativeByteBuffer5);
                                    executeFast4.bindLong(1, j10);
                                    executeFast4.bindByteBuffer(2, nativeByteBuffer5);
                                    executeFast4.bindInteger(3, userFull.pinned_msg_id);
                                    executeFast4.step();
                                    executeFast4.dispose();
                                    nativeByteBuffer5.reuse();
                                    return;
                                } catch (Exception e5) {
                                    e = e5;
                                    sQLitePreparedStatement4 = executeFast4;
                                    sQLiteCursor = null;
                                    sr7Var.p(e, true);
                                    if (sQLitePreparedStatement4 != null) {
                                        sQLitePreparedStatement4.dispose();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLitePreparedStatement5 = executeFast4;
                                    sQLiteCursor3 = 0;
                                    if (sQLitePreparedStatement5 != null) {
                                        sQLitePreparedStatement5.dispose();
                                    }
                                    if (sQLiteCursor3 != 0) {
                                        sQLiteCursor3.dispose();
                                    }
                                    throw th;
                                }
                            }
                            return;
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor3 = 0;
                }
                break;
            case 11:
                ((sr7) this.c).getMessagesController().m4.q(this.b, (TLRPC.TL_forumTopic) this.d, false);
                return;
            case 12:
                sr7 sr7Var2 = (sr7) this.c;
                long j11 = this.b;
                cu6 cu6Var2 = (cu6) this.d;
                try {
                    try {
                        sr7Var2.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j11).stepThis().dispose();
                        sr7Var2.b.beginTransaction();
                        SQLitePreparedStatement executeFast5 = sr7Var2.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        for (int i5 = 0; i5 < cu6Var2.m(); i5++) {
                            try {
                                executeFast5.requery();
                                executeFast5.bindLong(1, j11);
                                executeFast5.bindLong(2, cu6Var2.j(i5));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) cu6Var2.n(i5);
                                NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer6);
                                executeFast5.bindByteBuffer(3, nativeByteBuffer6);
                                executeFast5.step();
                                nativeByteBuffer6.reuse();
                            } catch (Exception e8) {
                                e = e8;
                                sQLitePreparedStatement3 = executeFast5;
                                sr7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = sr7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                                sQLitePreparedStatement3 = executeFast5;
                                SQLiteDatabase sQLiteDatabase3 = sr7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                throw th;
                            }
                        }
                        executeFast5.dispose();
                        sr7Var2.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = sr7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e9) {
                    e = e9;
                }
                return;
            case 13:
                sr7 sr7Var3 = (sr7) this.c;
                long j12 = this.b;
                NativeByteBuffer nativeByteBuffer7 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast6 = sr7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast6.bindLong(1, j12);
                        executeFast6.bindByteBuffer(2, nativeByteBuffer7);
                        executeFast6.step();
                        executeFast6.dispose();
                    } finally {
                        nativeByteBuffer7.reuse();
                    }
                } catch (Exception e10) {
                    sr7Var3.p(e10, true);
                }
                return;
            case 14:
                ((sr7) this.c).getMessagesController().m3(this.b, (TLRPC.Chat) this.d);
                return;
            case 15:
                sr7 sr7Var4 = (sr7) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                long j13 = this.b;
                try {
                    try {
                        sr7Var4.b.beginTransaction();
                        TLRPC.TL_message e0 = sr7Var4.e0(message2.id, j13);
                        qf7.a(message2, e0);
                        while (true) {
                            SQLiteDatabase sQLiteDatabase5 = sr7Var4.b;
                            if (i >= 2) {
                                sQLiteDatabase5.commitTransaction();
                                SQLiteDatabase sQLiteDatabase6 = sr7Var4.b;
                                if (sQLiteDatabase6 != null) {
                                    sQLiteDatabase6.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast7 = i == 0 ? sQLiteDatabase5.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase5.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast7.requery();
                                NativeByteBuffer c = qf7.c(e0);
                                if (c != null) {
                                    executeFast7.bindByteBuffer(1, c);
                                } else {
                                    executeFast7.bindNull(1);
                                }
                                executeFast7.bindInteger(2, message2.id);
                                executeFast7.bindLong(3, j13);
                                executeFast7.step();
                                executeFast7.dispose();
                                if (c != null) {
                                    c.reuse();
                                }
                                i++;
                            } catch (Exception e11) {
                                e = e11;
                                sQLitePreparedStatement2 = executeFast7;
                                sr7Var4.p(e, true);
                                SQLiteDatabase sQLiteDatabase7 = sr7Var4.b;
                                if (sQLiteDatabase7 != null) {
                                    sQLiteDatabase7.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                sQLitePreparedStatement = executeFast7;
                                SQLiteDatabase sQLiteDatabase8 = sr7Var4.b;
                                if (sQLiteDatabase8 != null) {
                                    sQLiteDatabase8.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            case 16:
                sr7 sr7Var5 = (sr7) this.c;
                File file = (File) this.d;
                long j14 = this.b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th9) {
                    th = th9;
                    z = false;
                    break;
                }
                try {
                    byte[] bArr = new byte[TLObject.FLAG_20];
                    while (a.x && VoIPService.getSharedInstance() == null) {
                        if (fileInputStream.read(bArr) < 0) {
                            z = true;
                            fileInputStream.close();
                            sr7.w0.set(false);
                            StringBuilder sb = new StringBuilder("deferred index prewarm ");
                            sb.append(z ? "read " : "stopped, ");
                            sb.append((j14 / 1024) / 1024);
                            sb.append("MB in ");
                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                            sb.append("ms");
                            pj4.b(sb.toString());
                            sr7Var5.a.b(new tq7(sr7Var5, z, b));
                            return;
                        }
                    }
                    z = false;
                    fileInputStream.close();
                    sr7.w0.set(false);
                    StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                    sb2.append(z ? "read " : "stopped, ");
                    sb2.append((j14 / 1024) / 1024);
                    sb2.append("MB in ");
                    sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb2.append("ms");
                    pj4.b(sb2.toString());
                    sr7Var5.a.b(new tq7(sr7Var5, z, b));
                    return;
                } finally {
                }
            case 17:
                sr7 sr7Var6 = (sr7) this.c;
                long j15 = this.b;
                l59 l59Var = (l59) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase9 = sr7Var6.b;
                        Locale locale = Locale.US;
                        sQLiteCursor2 = sQLiteDatabase9.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j15 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor2.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                TL_stories.TL_storyAlbum TLdeserialize = TL_stories.TL_storyAlbum.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (TLdeserialize != null) {
                                    arrayList2.add(pnb.a(TLdeserialize));
                                }
                            }
                        }
                    } catch (Exception e13) {
                        sr7Var6.p(e13, true);
                        break;
                    }
                    sQLiteCursor2.dispose();
                    l59Var.x(arrayList2);
                    return;
                } catch (Throwable th10) {
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                    throw th10;
                }
            case 18:
                a();
                return;
            case 19:
                b();
                return;
            case 20:
                ((sr7) this.c).getNotificationCenter().k(44, Long.valueOf(this.b), Boolean.TRUE, (TLRPC.TL_updates_channelDifferenceTooLong) this.d);
                return;
            case 21:
                c();
                return;
            case 22:
                sr7 sr7Var7 = (sr7) this.c;
                SparseArray sparseArray = (SparseArray) this.d;
                long j16 = this.b;
                sr7Var7.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i6 = 0; i6 < min; i6++) {
                        sr7Var7.getNotificationCenter().k(v18.q1, Long.valueOf(j16), Integer.valueOf(sparseArray.keyAt(i6)), (TLRPC.TL_messageReactions) sparseArray.valueAt(i6));
                    }
                    return;
                }
                return;
            case 23:
                ((NativeInstance) this.c).lambda$onParticipantDescriptionsRequired$2(this.b, (int[]) this.d);
                return;
            case 24:
                ((t38) this.c).E(this.b, (String) this.d);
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
                caa caaVar = (caa) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                long j17 = this.b;
                cu6 cu6Var3 = caaVar.p;
                int i7 = caaVar.a;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                    int size2 = messages_messages2.messages.size();
                    if (messages_messages2 instanceof TLRPC.TL_messages_messagesSlice) {
                        size2 = ((TLRPC.TL_messages_messagesSlice) messages_messages2).count;
                    }
                    ep7.s1(i7).k4(messages_messages2.users, false);
                    ep7.s1(i7).d4(messages_messages2.chats, false);
                    sr7.a0(i7).q1(messages_messages2.users, messages_messages2.chats, true, true);
                    boolean z3 = size2 > 0;
                    if (size2 > 0) {
                        if (caaVar.q(size2, j17, true)) {
                            caaVar.k();
                        } else if (!messages_messages2.messages.isEmpty()) {
                            baa a = baa.a(i7, messages_messages2.messages.get(0));
                            a.e = size2;
                            a.i = true;
                            caaVar.c.add(a);
                            caaVar.k();
                        }
                    }
                    ArrayList arrayList3 = (ArrayList) cu6Var3.f(j17);
                    cu6Var3.l(j17);
                    if (arrayList3 != null) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            ((yvc) arrayList3.get(i8)).a(Boolean.valueOf(z3));
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ xn6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}

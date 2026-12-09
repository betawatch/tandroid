// default package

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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class vv6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vv6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        if (r6 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        ml7 ml7Var = (ml7) this.b;
        long j = this.c;
        bh7 bh7Var = (bh7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                ml7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            bm.f3(bh7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        kq8 kq8Var = (kq8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        kq8Var.b(false);
    }

    private final void c() {
        k1a k1aVar = (k1a) this.b;
        TLObject tLObject = (TLObject) this.d;
        wn6 wn6Var = k1aVar.p;
        int i = k1aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            xi7.s1(i).k4(messages_messages.users, false);
            xi7.s1(i).d4(messages_messages.chats, false);
            ml7.a0(i).o1(messages_messages.users, messages_messages.chats, true, true);
            boolean z = size > 0;
            long j = this.c;
            if (size > 0) {
                if (k1aVar.q(size, j, true)) {
                    k1aVar.k();
                } else if (!messages_messages.messages.isEmpty()) {
                    j1a a = j1a.a(i, messages_messages.messages.get(0));
                    a.e = size;
                    a.i = true;
                    k1aVar.c.add(a);
                    k1aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) wn6Var.f(j);
            wn6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((glc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        h3b h3bVar = (h3b) this.b;
        Runnable runnable = (Runnable) this.d;
        h3bVar.r2((int) this.c, h3bVar.getContext(), true);
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void e() {
        vy0[] vy0VarArr = (vy0[]) this.b;
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        vy0 vy0Var = vy0VarArr[0];
        if (vy0Var != null) {
            vy0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(kw1.fa(boost.giveaway_msg_id, this.c));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:107|108|(3:113|(8:115|116|117|118|119|(1:121)(1:124)|122|123)(1:134)|109)|136|117|118|119|(0)(0)|122|123) */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0211, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x0212, code lost:
    
        r15 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x0223, code lost:
    
        mf4.g(r15, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0267, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x0268, code lost:
    
        ml7.t0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x026e, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x011d, code lost:
    
        if (r4 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0167, code lost:
    
        if (r4 == null) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x01d1, code lost:
    
        if (r4 == null) goto L78;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0234  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0480  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0485  */
    /* JADX WARN: Removed duplicated region for block: B:300:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Chat chat;
        TLRPC.InputChannel inputChannel;
        Throwable th;
        SQLiteCursor sQLiteCursor;
        Exception exc;
        TLRPC.UserFull userFull;
        Throwable th2;
        Exception exc2;
        Exception exc3;
        Throwable th3;
        boolean z;
        FileInputStream fileInputStream;
        TLRPC.Chat chat2 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor2 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor3 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor4 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r4 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        r4 = null;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        byte b = 2;
        byte b2 = 0;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                dy6 dy6Var = (dy6) this.b;
                TL_update.TL_updateBotCommands tL_updateBotCommands = (TL_update.TL_updateBotCommands) this.d;
                long j = this.c;
                dy6Var.getClass();
                try {
                    TL_bots.BotInfo K0 = dy6Var.K0(tL_updateBotCommands.bot_id, j);
                    if (K0 != null) {
                        K0.commands = tL_updateBotCommands.commands;
                    }
                    SQLitePreparedStatement executeFast = dy6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(K0.getObjectSize());
                    K0.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, K0.user_id);
                    executeFast.bindLong(2, j);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                dy6 dy6Var2 = (dy6) this.b;
                ArrayList arrayList = (ArrayList) this.d;
                long j2 = this.c;
                try {
                    dy6Var2.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = dy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (b2 < size) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(b2);
                        pa7.r5(message);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer2);
                        executeFast2.requery();
                        executeFast2.bindLong(1, j2);
                        executeFast2.bindInteger(2, message.id);
                        executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast2.step();
                        nativeByteBuffer2.reuse();
                        b2++;
                    }
                    executeFast2.dispose();
                    dy6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                    return;
                }
            case 2:
                ((xi7) this.b).getNotificationCenter().k(48, Long.valueOf(this.c), (SparseArray) this.d);
                return;
            case 3:
                xi7 xi7Var = (xi7) this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.d;
                long j3 = this.c;
                wn6 wn6Var = xi7Var.U4;
                if (wn6Var == null) {
                    wn6Var = new wn6();
                    xi7Var.U4 = wn6Var;
                }
                boolean z2 = messages_savedreactiontags instanceof TLRPC.TL_messages_savedReactionsTags;
                if (z2) {
                    wn6Var.k(j3, (TLRPC.TL_messages_savedReactionsTags) messages_savedreactiontags);
                    xi7Var.getNotificationCenter().k(dv7.k3, Long.valueOf(j3));
                }
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = new TLRPC.TL_messages_getSavedReactionTags();
                if (z2) {
                    tL_messages_getSavedReactionTags.hash = messages_savedreactiontags.hash;
                }
                if (j3 != 0) {
                    tL_messages_getSavedReactionTags.flags |= 1;
                    tL_messages_getSavedReactionTags.peer = xi7Var.j1(j3);
                }
                xi7Var.getConnectionsManager().sendRequest(tL_messages_getSavedReactionTags, new ou0(xi7Var, j3, (Object) messages_savedreactiontags, (TLObject) tL_messages_getSavedReactionTags, (byte) 3));
                return;
            case 4:
                xi7 xi7Var2 = (xi7) this.b;
                ia2 ia2Var = (ia2) this.d;
                long j4 = this.c;
                if (ia2Var != null) {
                    xi7Var2.getClass();
                    ia2Var.run();
                }
                xi7Var2.getNotificationCenter().k(dv7.c5, Long.valueOf(j4), 0L);
                return;
            case 5:
                gl7 gl7Var = (gl7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                long j5 = this.c;
                int i3 = 0;
                while (true) {
                    if (i3 < updates.chats.size()) {
                        chat = updates.chats.get(i3);
                        if (j5 != chat.id) {
                            i3++;
                        }
                    } else {
                        chat = null;
                    }
                }
                if (chat == null || (inputChannel = chat.migrated_to) == null) {
                    return;
                }
                long j6 = inputChannel.channel_id;
                while (true) {
                    if (i2 < updates.chats.size()) {
                        TLRPC.Chat chat3 = updates.chats.get(i2);
                        if (j6 == chat3.id) {
                            chat2 = chat3;
                        } else {
                            i2++;
                        }
                    }
                }
                if (chat2 != null) {
                    gl7Var.run(j6);
                    return;
                }
                return;
            case 6:
                xi7 xi7Var3 = (xi7) this.b;
                long j7 = this.c;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.d;
                SQLiteDatabase sQLiteDatabase = xi7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j7).stepThis().dispose();
                        sQLitePreparedStatement5 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement5.requery();
                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(tL_messages_savedReactionsTags.getObjectSize());
                        tL_messages_savedReactionsTags.serializeToStream(nativeByteBuffer3);
                        sQLitePreparedStatement5.bindLong(1, j7);
                        sQLitePreparedStatement5.bindByteBuffer(2, nativeByteBuffer3);
                        sQLitePreparedStatement5.step();
                    } catch (Exception e3) {
                        mf4.g(e3, true);
                        if (sQLitePreparedStatement5 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement5.dispose();
                    return;
                } finally {
                }
            case 7:
                ((xi7) this.b).getNotificationCenter().k(98, Long.valueOf(this.c), Integer.valueOf(((TLRPC.TL_chatOnlines) this.d).onlines));
                return;
            case 8:
                ml7 ml7Var = (ml7) this.b;
                long j8 = this.c;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.d;
                try {
                    sQLiteCursor = ml7Var.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j8, new Object[0]);
                    try {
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
                            if (!next || userFull == null || !bkc.a(userFull, requirementToContact)) {
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = ml7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                            try {
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(userFull.getObjectSize());
                                userFull.serializeToStream(nativeByteBuffer4);
                                executeFast3.bindLong(1, j8);
                                executeFast3.bindByteBuffer(2, nativeByteBuffer4);
                                executeFast3.bindInteger(3, userFull.pinned_msg_id);
                                executeFast3.step();
                                executeFast3.dispose();
                                nativeByteBuffer4.reuse();
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement4 = executeFast3;
                                exc = e;
                                ml7Var.p(exc, true);
                                if (sQLitePreparedStatement4 != null) {
                                    sQLitePreparedStatement4.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement4 = executeFast3;
                                th = th;
                                if (sQLitePreparedStatement4 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e6) {
                    exc = e6;
                    sQLiteCursor = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = null;
                    if (sQLitePreparedStatement4 != null) {
                        sQLitePreparedStatement4.dispose();
                    }
                    if (sQLiteCursor != null) {
                        throw th;
                    }
                    sQLiteCursor.dispose();
                    throw th;
                }
                break;
            case 9:
                ((ml7) this.b).getMessagesController().j4.q(this.c, (TLRPC.TL_forumTopic) this.d, false);
                return;
            case 10:
                ml7 ml7Var2 = (ml7) this.b;
                long j9 = this.c;
                wn6 wn6Var2 = (wn6) this.d;
                try {
                    try {
                        ml7Var2.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j9).stepThis().dispose();
                        ml7Var2.b.beginTransaction();
                        SQLitePreparedStatement executeFast4 = ml7Var2.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        for (int i4 = 0; i4 < wn6Var2.m(); i4++) {
                            try {
                                executeFast4.requery();
                                executeFast4.bindLong(1, j9);
                                executeFast4.bindLong(2, wn6Var2.j(i4));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) wn6Var2.n(i4);
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer5);
                                executeFast4.bindByteBuffer(3, nativeByteBuffer5);
                                executeFast4.step();
                                nativeByteBuffer5.reuse();
                            } catch (Exception e7) {
                                exc2 = e7;
                                sQLitePreparedStatement3 = executeFast4;
                                ml7Var2.p(exc2, true);
                                SQLiteDatabase sQLiteDatabase2 = ml7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th7) {
                                th2 = th7;
                                sQLitePreparedStatement3 = executeFast4;
                                SQLiteDatabase sQLiteDatabase3 = ml7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 == null) {
                                    throw th2;
                                }
                                sQLitePreparedStatement3.dispose();
                                throw th2;
                            }
                        }
                        executeFast4.dispose();
                        ml7Var2.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = ml7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                            return;
                        }
                        return;
                    } catch (Exception e8) {
                        exc2 = e8;
                    }
                } catch (Throwable th8) {
                    th2 = th8;
                }
            case 11:
                ((ml7) this.b).getMessagesController().m3(this.c, (TLRPC.Chat) this.d);
                return;
            case 12:
                ml7 ml7Var3 = (ml7) this.b;
                long j10 = this.c;
                NativeByteBuffer nativeByteBuffer6 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast5 = ml7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast5.bindLong(1, j10);
                        executeFast5.bindByteBuffer(2, nativeByteBuffer6);
                        executeFast5.step();
                        executeFast5.dispose();
                    } catch (Exception e9) {
                        ml7Var3.p(e9, true);
                    }
                    return;
                } finally {
                    nativeByteBuffer6.reuse();
                }
            case 13:
                ml7 ml7Var4 = (ml7) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                long j11 = this.c;
                try {
                    try {
                        ml7Var4.b.beginTransaction();
                        TLRPC.TL_message e0 = ml7Var4.e0(message2.id, j11);
                        l97.a(message2, e0);
                        while (true) {
                            SQLiteDatabase sQLiteDatabase5 = ml7Var4.b;
                            if (i >= 2) {
                                sQLiteDatabase5.commitTransaction();
                                SQLiteDatabase sQLiteDatabase6 = ml7Var4.b;
                                if (sQLiteDatabase6 != null) {
                                    sQLiteDatabase6.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast6 = i == 0 ? sQLiteDatabase5.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase5.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast6.requery();
                                NativeByteBuffer c = l97.c(e0);
                                if (c != null) {
                                    executeFast6.bindByteBuffer(1, c);
                                } else {
                                    executeFast6.bindNull(1);
                                }
                                executeFast6.bindInteger(2, message2.id);
                                executeFast6.bindLong(3, j11);
                                executeFast6.step();
                                executeFast6.dispose();
                                if (c != null) {
                                    c.reuse();
                                }
                                i++;
                            } catch (Exception e10) {
                                exc3 = e10;
                                sQLitePreparedStatement2 = executeFast6;
                                ml7Var4.p(exc3, true);
                                SQLiteDatabase sQLiteDatabase7 = ml7Var4.b;
                                if (sQLiteDatabase7 != null) {
                                    sQLiteDatabase7.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th9) {
                                th3 = th9;
                                sQLitePreparedStatement = executeFast6;
                                SQLiteDatabase sQLiteDatabase8 = ml7Var4.b;
                                if (sQLiteDatabase8 != null) {
                                    sQLiteDatabase8.commitTransaction();
                                }
                                if (sQLitePreparedStatement == null) {
                                    throw th3;
                                }
                                sQLitePreparedStatement.dispose();
                                throw th3;
                            }
                        }
                    } catch (Throwable th10) {
                        th3 = th10;
                    }
                } catch (Exception e11) {
                    exc3 = e11;
                }
            case 14:
                ml7 ml7Var5 = (ml7) this.b;
                File file = (File) this.d;
                long j12 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th11) {
                    Throwable th12 = th11;
                    z = false;
                    break;
                }
                try {
                    byte[] bArr = new byte[TLObject.FLAG_20];
                    while (a.x && VoIPService.getSharedInstance() == null) {
                        if (fileInputStream.read(bArr) < 0) {
                            z = true;
                            fileInputStream.close();
                            ml7.t0.set(false);
                            StringBuilder sb = new StringBuilder("deferred index prewarm ");
                            sb.append(z ? "read " : "stopped, ");
                            sb.append((j12 / 1024) / 1024);
                            sb.append("MB in ");
                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                            sb.append("ms");
                            mf4.b(sb.toString());
                            ml7Var5.a.b(new lk7(ml7Var5, z, b));
                            return;
                        }
                    }
                    z = false;
                    fileInputStream.close();
                    ml7.t0.set(false);
                    StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                    sb2.append(z ? "read " : "stopped, ");
                    sb2.append((j12 / 1024) / 1024);
                    sb2.append("MB in ");
                    sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb2.append("ms");
                    mf4.b(sb2.toString());
                    ml7Var5.a.b(new lk7(ml7Var5, z, b));
                    return;
                } finally {
                }
            case 15:
                ml7 ml7Var6 = (ml7) this.b;
                long j13 = this.c;
                ux8 ux8Var = (ux8) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase9 = ml7Var6.b;
                        Locale locale = Locale.US;
                        sQLiteCursor4 = sQLiteDatabase9.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j13 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor4.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor4.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                TL_stories.TL_storyAlbum TLdeserialize = TL_stories.TL_storyAlbum.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (TLdeserialize != null) {
                                    arrayList2.add(leb.a(TLdeserialize));
                                }
                            }
                        }
                    } catch (Exception e12) {
                        ml7Var6.p(e12, true);
                        break;
                    }
                    sQLiteCursor4.dispose();
                    ux8Var.x(arrayList2);
                    return;
                } catch (Throwable th13) {
                    if (sQLiteCursor4 == null) {
                        throw th13;
                    }
                    sQLiteCursor4.dispose();
                    throw th13;
                }
            case 16:
                ml7 ml7Var7 = (ml7) this.b;
                long j14 = this.c;
                yg7 yg7Var = (yg7) this.d;
                int[] iArr = new int[1];
                try {
                    try {
                        sQLiteCursor3 = ml7Var7.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j14, new Object[0]);
                        if (sQLiteCursor3.next()) {
                            iArr[0] = sQLiteCursor3.intValue(0);
                        }
                    } catch (Throwable th14) {
                        if (sQLiteCursor3 == null) {
                            throw th14;
                        }
                        sQLiteCursor3.dispose();
                        throw th14;
                    }
                } catch (Exception e13) {
                    ml7Var7.p(e13, true);
                    break;
                }
                sQLiteCursor3.dispose();
                bm.f3(new le7(yg7Var, iArr, (byte) 20));
                return;
            case 17:
                ml7 ml7Var8 = (ml7) this.b;
                long j15 = this.c;
                hv1 hv1Var = (hv1) this.d;
                int[] iArr2 = new int[1];
                try {
                    try {
                        sQLiteCursor2 = ml7Var8.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(ml7Var8.getUserConfig().e()), Long.valueOf(j15));
                        if (sQLiteCursor2.next()) {
                            iArr2[0] = sQLiteCursor2.intValue(0);
                        }
                    } catch (Throwable th15) {
                        if (sQLiteCursor2 == null) {
                            throw th15;
                        }
                        sQLiteCursor2.dispose();
                        throw th15;
                    }
                } catch (Exception e14) {
                    ml7Var8.p(e14, true);
                    break;
                }
                sQLiteCursor2.dispose();
                bm.f3(new sk7(hv1Var, iArr2, b2));
                return;
            case 18:
                ((ml7) this.b).getNotificationCenter().k(44, Long.valueOf(this.c), Boolean.TRUE, (TLRPC.TL_updates_channelDifferenceTooLong) this.d);
                return;
            case 19:
                a();
                return;
            case 20:
                ml7 ml7Var9 = (ml7) this.b;
                SparseArray sparseArray = (SparseArray) this.d;
                long j16 = this.c;
                ml7Var9.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i5 = 0; i5 < min; i5++) {
                        ml7Var9.getNotificationCenter().k(dv7.q1, Long.valueOf(j16), Integer.valueOf(sparseArray.keyAt(i5)), (TLRPC.TL_messageReactions) sparseArray.valueAt(i5));
                    }
                    return;
                }
                return;
            case 21:
                ((NativeInstance) this.b).lambda$onParticipantDescriptionsRequired$2(this.c, (int[]) this.d);
                return;
            case 22:
                ((cx7) this.b).E(this.c, (String) this.d);
                return;
            case 23:
                b();
                return;
            case 24:
                c();
                return;
            case 25:
                ((kra) this.b).y1.presentFragment(kw1.fa(((pa7) this.d).f1(), this.c));
                return;
            case 26:
                h3b h3bVar = (h3b) this.b;
                u11 u11Var = (u11) this.d;
                long j17 = this.c;
                u11Var.c(false);
                h3bVar.r2((int) j17, h3bVar.getContext(), true);
                return;
            case 27:
                d();
                return;
            case 28:
                e();
                return;
            default:
                ((ebb) this.b).J1((TLRPC.TL_messages_emojiGroups) this.d, this.c);
                return;
        }
    }

    public /* synthetic */ vv6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}

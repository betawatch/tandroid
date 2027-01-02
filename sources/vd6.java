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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class vd6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vd6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        if (r6 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        hg7 hg7Var = (hg7) this.c;
        long j = this.b;
        bc7 bc7Var = (bc7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                hg7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            pm.h3(bc7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        SQLiteDatabase sQLiteDatabase;
        hg7 hg7Var = (hg7) this.c;
        a9c a9cVar = (a9c) this.d;
        long j = this.b;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                hg7Var.b.beginTransaction();
                lgc g0 = hg7Var.g0(a9cVar.id, j);
                d4i.a(a9cVar, g0);
                int i = 0;
                while (true) {
                    sQLiteDatabase = hg7Var.b;
                    if (i >= 2) {
                        break;
                    }
                    SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                    try {
                        executeFast.requery();
                        NativeByteBuffer c = d4i.c(g0);
                        if (c != null) {
                            executeFast.bindByteBuffer(1, c);
                        } else {
                            executeFast.bindNull(1);
                        }
                        executeFast.bindInteger(2, a9cVar.id);
                        executeFast.bindLong(3, j);
                        executeFast.step();
                        executeFast.dispose();
                        if (c != null) {
                            c.reuse();
                        }
                        i++;
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = executeFast;
                        hg7Var.p(e, true);
                        SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = executeFast;
                        SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                }
                sQLiteDatabase.commitTransaction();
                SQLiteDatabase sQLiteDatabase4 = hg7Var.b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.commitTransaction();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private final void c() {
        tk8 tk8Var = (tk8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        tk8Var.b(false);
    }

    private final void d() {
        pd9 pd9Var = (pd9) this.c;
        TLObject tLObject = (TLObject) this.d;
        long j = pd9Var.l;
        long j2 = this.b;
        if (j == j2) {
            pd9Var.l = 0L;
        }
        if (tLObject instanceof wqd) {
            wqd wqdVar = (wqd) tLObject;
            if (wqdVar.attributes.isEmpty()) {
                return;
            }
            int i = pd9Var.a;
            ArrayList<ewc> arrayList = wqdVar.attributes;
            long j3 = wqdVar.attributes_hash;
            pd9.l(i).put(Long.valueOf(j2), new nd9(arrayList, j3));
            hg7 c0 = hg7.c0(i);
            c0.a.b(new j50((Object) arrayList, (Object) c0, j2, j3, (byte) 13));
            if (pd9Var.m() == j2) {
                pd9Var.z();
                xjf xjfVar = pd9Var.d;
                if (xjfVar != null) {
                    xjfVar.a(Boolean.FALSE);
                }
            }
        }
    }

    private final void e() {
        jn9 jn9Var = (jn9) this.c;
        n57 n57Var = (n57) this.d;
        long j = this.b;
        jp9 W1 = n57Var.W1(ip9.a(j));
        long[] jArr = (long[]) ip9.a.get(Long.valueOf(j));
        long j2 = jArr != null ? jArr[1] : 0L;
        if (W1 != null) {
            jn9Var.a = W1;
        }
        if (j2 <= 0 || jn9Var.b <= 0) {
            return;
        }
        jn9Var.b = j2;
    }

    private final void f() {
        rn9 rn9Var = (rn9) this.c;
        Runnable runnable = (Runnable) this.d;
        rn9Var.H1 = this.b;
        runnable.run();
        rn9Var.H1 = 0L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:120|(5:121|122|123|124|125)|(3:130|(8:132|133|134|135|136|(1:138)(1:141)|139|140)(1:150)|126)|152|134|135|136|(0)(0)|139|140) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x020d, code lost:
    
        if (r6 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x024b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x025a, code lost:
    
        xc4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x029f, code lost:
    
        hg7.w0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015b, code lost:
    
        if (r6 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a6, code lost:
    
        if (r6 == null) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        jlb jlbVar;
        hyb hybVar;
        SQLiteCursor sQLiteCursor;
        x8d x8dVar;
        boolean z;
        FileInputStream fileInputStream;
        byte[] bArr;
        jlb jlbVar2 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor2 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor3 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor4 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r6 = null;
        r6 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        byte b = 2;
        byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                qe6 qe6Var = (qe6) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j = this.b;
                if (qe6Var.I != null) {
                    und undVar = (und) tLObject;
                    int i2 = 0;
                    while (i2 < undVar.messages.size()) {
                        if (!(undVar.messages.get(i2).media instanceof qec)) {
                            undVar.messages.remove(i2);
                            i2--;
                        }
                        i2++;
                    }
                    qe6Var.getMessagesStorage().s1(undVar.users, undVar.chats, true, true);
                    qe6Var.getMessagesController().o4(undVar.users, false);
                    qe6Var.getMessagesController().h4(undVar.chats, false);
                    qe6Var.getLocationController().c.k(j, undVar.messages);
                    qe6Var.getNotificationCenter().k(jq7.O4, Long.valueOf(j));
                    qe6Var.s0(undVar.messages);
                    qe6Var.getLocationController().j(qe6Var.p0);
                    if (qe6Var.T0 == null) {
                        ce6 ce6Var = new ce6(qe6Var, b2);
                        qe6Var.T0 = ce6Var;
                        pm.i3(ce6Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ut6 ut6Var = (ut6) this.c;
                igb igbVar = (igb) this.d;
                long j2 = this.b;
                ut6Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(igbVar.getObjectSize());
                    igbVar.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, igbVar.user_id);
                    executeFast.bindLong(2, j2);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 2:
                ut6 ut6Var2 = (ut6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                long j3 = this.b;
                try {
                    ut6Var2.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = ut6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (b2 < size) {
                        a9c a9cVar = (a9c) arrayList.get(b2);
                        n57.G5(a9cVar);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(a9cVar.getObjectSize());
                        a9cVar.serializeToStream(nativeByteBuffer2);
                        executeFast2.requery();
                        executeFast2.bindLong(1, j3);
                        executeFast2.bindInteger(2, a9cVar.id);
                        executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast2.step();
                        nativeByteBuffer2.reuse();
                        b2++;
                    }
                    executeFast2.dispose();
                    ut6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
            case 3:
                ut6 ut6Var3 = (ut6) this.c;
                i2d i2dVar = (i2d) this.d;
                long j4 = this.b;
                ut6Var3.getClass();
                try {
                    igb L0 = ut6Var3.L0(i2dVar.bot_id, j4);
                    if (L0 != null) {
                        L0.commands = i2dVar.commands;
                    }
                    SQLitePreparedStatement executeFast3 = ut6Var3.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast3.requery();
                    NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(L0.getObjectSize());
                    L0.serializeToStream(nativeByteBuffer3);
                    executeFast3.bindLong(1, L0.user_id);
                    executeFast3.bindLong(2, j4);
                    executeFast3.bindByteBuffer(3, nativeByteBuffer3);
                    executeFast3.step();
                    nativeByteBuffer3.reuse();
                    executeFast3.dispose();
                    return;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
            case 4:
                ((rd7) this.c).getNotificationCenter().k(48, Long.valueOf(this.b), (SparseArray) this.d);
                return;
            case 5:
                rd7 rd7Var = (rd7) this.c;
                wod wodVar = (wod) this.d;
                long j5 = this.b;
                xj6 xj6Var = rd7Var.Y4;
                if (xj6Var == null) {
                    xj6Var = new xj6();
                    rd7Var.Y4 = xj6Var;
                }
                boolean z2 = wodVar instanceof xod;
                if (z2) {
                    xj6Var.k(j5, (xod) wodVar);
                    rd7Var.getNotificationCenter().k(jq7.n3, Long.valueOf(j5));
                }
                cce cceVar = new cce();
                if (z2) {
                    cceVar.hash = ((xod) wodVar).hash;
                }
                if (j5 != 0) {
                    cceVar.peer = rd7Var.n1(j5);
                }
                rd7Var.getConnectionsManager().sendRequest(cceVar, new iu0((Object) rd7Var, j5, (Object) wodVar, (Object) cceVar, (byte) 4));
                return;
            case 6:
                bg7 bg7Var = (bg7) this.c;
                k8d k8dVar = (k8d) this.d;
                long j6 = this.b;
                int i3 = 0;
                while (true) {
                    if (i3 < k8dVar.chats.size()) {
                        jlbVar = k8dVar.chats.get(i3);
                        if (j6 != jlbVar.id) {
                            i3++;
                        }
                    } else {
                        jlbVar = null;
                    }
                }
                if (jlbVar == null || (hybVar = jlbVar.migrated_to) == null) {
                    return;
                }
                long j7 = hybVar.channel_id;
                while (true) {
                    if (i < k8dVar.chats.size()) {
                        jlb jlbVar3 = k8dVar.chats.get(i);
                        if (j7 == jlbVar3.id) {
                            jlbVar2 = jlbVar3;
                        } else {
                            i++;
                        }
                    }
                }
                if (jlbVar2 != null) {
                    bg7Var.run(j7);
                    return;
                }
                return;
            case 7:
                rd7 rd7Var2 = (rd7) this.c;
                g82 g82Var = (g82) this.d;
                long j8 = this.b;
                if (g82Var != null) {
                    rd7Var2.getClass();
                    g82Var.run();
                }
                rd7Var2.getNotificationCenter().k(jq7.g5, Long.valueOf(j8), 0L);
                return;
            case 8:
                rd7 rd7Var3 = (rd7) this.c;
                long j9 = this.b;
                xod xodVar = (xod) this.d;
                SQLiteDatabase sQLiteDatabase = rd7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j9).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement3.requery();
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(xodVar.getObjectSize());
                        xodVar.serializeToStream(nativeByteBuffer4);
                        sQLitePreparedStatement3.bindLong(1, j9);
                        sQLitePreparedStatement3.bindByteBuffer(2, nativeByteBuffer4);
                        sQLitePreparedStatement3.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    xc4.g(e4, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement3.dispose();
                return;
            case 9:
                ((rd7) this.c).getNotificationCenter().k(98, Long.valueOf(this.b), Integer.valueOf(((pnb) this.d).onlines));
                return;
            case 10:
                hg7 hg7Var = (hg7) this.c;
                long j10 = this.b;
                xj6 xj6Var2 = (xj6) this.d;
                try {
                    try {
                        hg7Var.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j10).stepThis().dispose();
                        hg7Var.b.beginTransaction();
                        SQLitePreparedStatement executeFast4 = hg7Var.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        for (int i4 = 0; i4 < xj6Var2.m(); i4++) {
                            try {
                                executeFast4.requery();
                                executeFast4.bindLong(1, j10);
                                executeFast4.bindLong(2, xj6Var2.j(i4));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) xj6Var2.n(i4);
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer5);
                                executeFast4.bindByteBuffer(3, nativeByteBuffer5);
                                executeFast4.step();
                                nativeByteBuffer5.reuse();
                            } catch (Exception e5) {
                                e = e5;
                                sQLitePreparedStatement2 = executeFast4;
                                hg7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement2 = executeFast4;
                                SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                throw th;
                            }
                        }
                        executeFast4.dispose();
                        hg7Var.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = hg7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
                return;
            case 11:
                ((hg7) this.c).getMessagesController().m4.r(this.b, (yvb) this.d, false);
                return;
            case 12:
                hg7 hg7Var2 = (hg7) this.c;
                long j11 = this.b;
                jrc jrcVar = (jrc) this.d;
                try {
                    sQLiteCursor = hg7Var2.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j11, new Object[0]);
                    try {
                        try {
                            boolean next = sQLiteCursor.next();
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                                x8dVar = x8d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                                if (x8dVar != null) {
                                    x8dVar.pinned_msg_id = sQLiteCursor.intValue(2);
                                }
                                byteBufferValue.reuse();
                            } else {
                                x8dVar = null;
                            }
                            sQLiteCursor.dispose();
                            if (next && x8dVar != null && hif.a(x8dVar, jrcVar)) {
                                SQLitePreparedStatement executeFast5 = hg7Var2.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                                try {
                                    NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(x8dVar.getObjectSize());
                                    x8dVar.serializeToStream(nativeByteBuffer6);
                                    executeFast5.bindLong(1, j11);
                                    executeFast5.bindByteBuffer(2, nativeByteBuffer6);
                                    executeFast5.bindInteger(3, x8dVar.pinned_msg_id);
                                    executeFast5.step();
                                    executeFast5.dispose();
                                    nativeByteBuffer6.reuse();
                                    return;
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLitePreparedStatement = executeFast5;
                                    sQLiteCursor = null;
                                    hg7Var2.p(e, true);
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast5;
                                    sQLiteCursor = null;
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    throw th;
                                }
                            }
                            return;
                        } catch (Exception e8) {
                            e = e8;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e9) {
                    e = e9;
                    sQLiteCursor = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = null;
                }
                break;
            case 13:
                hg7 hg7Var3 = (hg7) this.c;
                long j12 = this.b;
                NativeByteBuffer nativeByteBuffer7 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast6 = hg7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast6.bindLong(1, j12);
                        executeFast6.bindByteBuffer(2, nativeByteBuffer7);
                        executeFast6.step();
                        executeFast6.dispose();
                    } catch (Exception e10) {
                        hg7Var3.p(e10, true);
                    }
                    return;
                } finally {
                    nativeByteBuffer7.reuse();
                }
            case 14:
                ((hg7) this.c).getMessagesController().p3(this.b, (jlb) this.d);
                return;
            case 15:
                hg7 hg7Var4 = (hg7) this.c;
                File file = (File) this.d;
                long j13 = this.b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        bArr = new byte[TLObject.FLAG_20];
                    } catch (Throwable th7) {
                        try {
                            fileInputStream.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    z = false;
                    break;
                }
                while (a.x && VoIPService.getSharedInstance() == null) {
                    if (fileInputStream.read(bArr) < 0) {
                        z = true;
                        fileInputStream.close();
                        hg7.w0.set(false);
                        StringBuilder sb = new StringBuilder("deferred index prewarm ");
                        sb.append(z ? "read " : "stopped, ");
                        sb.append((j13 / 1024) / 1024);
                        sb.append("MB in ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append("ms");
                        xc4.b(sb.toString());
                        hg7Var4.a.b(new hf7(hg7Var4, z, b));
                        return;
                    }
                }
                z = false;
                fileInputStream.close();
                hg7.w0.set(false);
                StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                sb2.append(z ? "read " : "stopped, ");
                sb2.append((j13 / 1024) / 1024);
                sb2.append("MB in ");
                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                sb2.append("ms");
                xc4.b(sb2.toString());
                hg7Var4.a.b(new hf7(hg7Var4, z, b));
                return;
            case 16:
                hg7 hg7Var5 = (hg7) this.c;
                long j14 = this.b;
                ur8 ur8Var = (ur8) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase5 = hg7Var5.b;
                        Locale locale = Locale.US;
                        sQLiteCursor4 = sQLiteDatabase5.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j14 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor4.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor4.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                g0d a = g0d.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (a != null) {
                                    arrayList2.add(h3b.a(a));
                                }
                            }
                        }
                    } catch (Exception e11) {
                        hg7Var5.p(e11, true);
                        break;
                    }
                    sQLiteCursor4.dispose();
                    ur8Var.x(arrayList2);
                    return;
                } catch (Throwable th10) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th10;
                }
            case 17:
                hg7 hg7Var6 = (hg7) this.c;
                long j15 = this.b;
                bb7 bb7Var = (bb7) this.d;
                int[] iArr = new int[1];
                try {
                    try {
                        sQLiteCursor3 = hg7Var6.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j15, new Object[0]);
                        if (sQLiteCursor3.next()) {
                            iArr[0] = sQLiteCursor3.intValue(0);
                        }
                    } catch (Throwable th11) {
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th11;
                    }
                } catch (Exception e12) {
                    hg7Var6.p(e12, true);
                    break;
                }
                sQLiteCursor3.dispose();
                pm.h3(new kd7(bb7Var, iArr, b));
                return;
            case 18:
                hg7 hg7Var7 = (hg7) this.c;
                long j16 = this.b;
                rt1 rt1Var = (rt1) this.d;
                int[] iArr2 = new int[1];
                try {
                    try {
                        sQLiteCursor2 = hg7Var7.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(hg7Var7.getUserConfig().e()), Long.valueOf(j16));
                        if (sQLiteCursor2.next()) {
                            iArr2[0] = sQLiteCursor2.intValue(0);
                        }
                    } catch (Throwable th12) {
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th12;
                    }
                } catch (Exception e13) {
                    hg7Var7.p(e13, true);
                    break;
                }
                sQLiteCursor2.dispose();
                pm.h3(new kd7(rt1Var, iArr2, (byte) 12));
                return;
            case 19:
                ((hg7) this.c).getNotificationCenter().k(44, Long.valueOf(this.b), Boolean.TRUE, (ytd) this.d);
                return;
            case 20:
                a();
                return;
            case 21:
                hg7 hg7Var8 = (hg7) this.c;
                SparseArray sparseArray = (SparseArray) this.d;
                long j17 = this.b;
                hg7Var8.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i5 = 0; i5 < min; i5++) {
                        hg7Var8.getNotificationCenter().k(jq7.q1, Long.valueOf(j17), Integer.valueOf(sparseArray.keyAt(i5)), (sfc) sparseArray.valueAt(i5));
                    }
                    return;
                }
                return;
            case 22:
                b();
                return;
            case 23:
                ((NativeInstance) this.c).lambda$onParticipantDescriptionsRequired$2(this.b, (int[]) this.d);
                return;
            case 24:
                ((is7) this.c).H(this.b, (String) this.d);
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                dk8 dk8Var = (dk8) this.c;
                long j18 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                bp9 bp9Var = (bp9) dk8Var.b;
                ArrayList arrayList3 = bp9Var.P;
                ArrayList arrayList4 = bp9Var.Q;
                int size2 = arrayList4.size() - 1;
                if (bp9Var.K || bp9Var.r() || (size2 >= 0 && j18 < ((Long) arrayList4.get(size2)).longValue() + bp9Var.R)) {
                    bitmap.recycle();
                    return;
                }
                arrayList3.add(bitmap);
                arrayList4.add(Long.valueOf(j18));
                if (arrayList3.size() > 48) {
                    for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                        if (size3 % 2 == 1) {
                            ((Bitmap) arrayList3.remove(size3)).recycle();
                            arrayList4.remove(size3);
                        }
                    }
                    long j19 = bp9Var.R;
                    bp9Var.R = j19 == 0 ? 500000L : j19 << 1;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vd6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}

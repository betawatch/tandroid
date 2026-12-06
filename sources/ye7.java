// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ye7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ye7(s75 s75Var, b75 b75Var, mkc mkcVar, long j) {
        this.a = (byte) 10;
        this.b = s75Var;
        this.e = b75Var;
        this.d = mkcVar;
        this.c = j;
    }

    private final void a() {
        qh7 qh7Var = (qh7) this.b;
        TLObject tLObject = (TLObject) this.d;
        f66 f66Var = (f66) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            qh7Var.k4(groupcall.users, false);
            qh7Var.d4(groupcall.chats, false);
            qe2 qe2Var = new qe2();
            qe2Var.v(qh7Var.getAccountInstance(), j, groupcall);
            qh7Var.f1.k(groupcall.call.id, qe2Var);
            qh7Var.g1.k(j, qe2Var);
            qh7Var.getNotificationCenter().k(yt7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (f66Var != null) {
                f66Var.run();
            }
        }
        qh7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        qh7 qh7Var = (qh7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = qh7Var.M0(Long.valueOf(this.c));
        if (M0.usernames != null) {
            for (int i = 0; i < M0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = M0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = M0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (M0.usernames == null) {
                M0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            M0.usernames.add(0, tL_username2);
        } else {
            M0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(M0);
        qh7Var.getMessagesStorage().o1(null, arrayList2, true, true);
        qh7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void c() {
        qh7 qh7Var = (qh7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = qh7Var.X;
        qm6 qm6Var = qh7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) qm6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                qm6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) qh7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                k97 k97Var = (k97) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        k97 k97Var2 = (k97) arrayList2.get(i2);
                        if (k97Var.f1() == k97Var2.f1()) {
                            arrayList4.set(i, k97Var2);
                            if (k97Var2.k.peer_id.channel_id == 0) {
                                k97 k97Var3 = (k97) sparseArray.get(k97Var2.f1());
                                sparseArray.remove(k97Var2.f1());
                                if (k97Var3 != null) {
                                    sparseArray.put(k97Var3.f1(), k97Var3);
                                }
                            }
                            qh7Var.getNotificationCenter().k(yt7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        qh7Var.getNotificationCenter().k(yt7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        gk7 gk7Var = (gk7) this.b;
        gk7Var.getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, this.c);
    }

    private final void e() {
        long j;
        gk7 gk7Var = (gk7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        qm6 qm6Var = new qm6();
        qm6 qm6Var2 = new qm6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                wb9 d = wb9.d(tL_messageReactions.results.get(i).reaction);
                qm6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                wb9 d2 = wb9.d(tL_messageReactions2.results.get(i2).reaction);
                qm6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = qm6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = qm6Var.j(i3);
            wb9 wb9Var = (wb9) qm6Var.n(i3);
            if (!qm6Var2.d(j2)) {
                z = gk7Var.getMessagesController().H5(j, wb9Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < qm6Var2.m(); i4++) {
            long j3 = qm6Var2.j(i4);
            wb9 wb9Var2 = (wb9) qm6Var2.n(i4);
            if (!qm6Var.d(j3)) {
                z = gk7Var.getMessagesController().H5(j, wb9Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                gk7Var.getMessagesController().F5(0L);
            }
            gk7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        gk7 gk7Var = (gk7) this.b;
        TLRPC.User[] userArr = (TLRPC.User[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        userArr[0] = gk7Var.i0(this.c);
        countDownLatch.countDown();
    }

    private final void g() {
        gk7 gk7Var = (gk7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        gk7Var.getFileLoader().h(arrayList);
        gk7Var.getMessagesController().t3(arrayList2, this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() {
        gk7 gk7Var = (gk7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = gk7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                gk7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            countDownLatch.countDown();
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r6 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i() {
        gk7 gk7Var = (gk7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        gk7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = gk7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                gk7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                gk7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void j() {
        gk7 gk7Var = (gk7) this.b;
        TLRPC.Chat[] chatArr = (TLRPC.Chat[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        chatArr[0] = gk7Var.P(this.c);
        countDownLatch.countDown();
    }

    private final void k() {
        gk7 gk7Var = (gk7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                gk7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    gk7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                gk7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0377  */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l() {
        SQLitePreparedStatement sQLitePreparedStatement;
        qm6 qm6Var;
        int i;
        int i2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i3;
        int i4;
        ArrayList arrayList;
        int i5;
        int i6;
        ?? r6;
        SQLiteCursor queryFinalized;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i7;
        SQLiteCursor sQLiteCursor2;
        gk7 gk7Var = (gk7) this.b;
        long j = this.c;
        TLRPC.Poll poll = (TLRPC.Poll) this.d;
        TLRPC.PollResults pollResults = (TLRPC.PollResults) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                qm6 qm6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (qm6Var2 == null) {
                                    qm6Var2 = new qm6();
                                }
                                ArrayList arrayList2 = (ArrayList) qm6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    qm6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                gk7Var.p(e, z);
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            sQLiteCursor3 = queryFinalized2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor3 = queryFinalized2;
                    }
                }
                queryFinalized2.dispose();
                if (qm6Var2 != null) {
                    gk7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = gk7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = gk7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = qm6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = qm6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) qm6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = gk7Var.b;
                                int i12 = i9;
                                if (i11 == 1) {
                                    Locale locale2 = Locale.US;
                                    try {
                                        StringBuilder sb = new StringBuilder();
                                        i6 = i11;
                                        sb.append("SELECT data FROM messages_topics WHERE mid = ");
                                        sb.append(num);
                                        sb.append(" AND uid = ");
                                        sb.append(j2);
                                        sQLiteCursor2 = sQLiteCursor3;
                                        try {
                                            queryFinalized = sQLiteDatabase2.queryFinalized(sb.toString(), new Object[0]);
                                            sQLitePreparedStatement3 = executeFast2;
                                            r6 = 0;
                                        } catch (Exception e3) {
                                            e = e3;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            z = true;
                                            gk7Var.p(e, z);
                                            if (sQLiteCursor3 != null) {
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            if (sQLiteCursor3 != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor2 = sQLiteCursor3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteCursor2 = sQLiteCursor3;
                                    }
                                } else {
                                    i6 = i11;
                                    Locale locale3 = Locale.US;
                                    r6 = 0;
                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_v2 WHERE mid = " + num + " AND uid = " + j2, new Object[0]);
                                    sQLitePreparedStatement3 = sQLitePreparedStatement5;
                                }
                                if (queryFinalized.next()) {
                                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                                    if (byteBufferValue != 0) {
                                        sQLiteCursor = queryFinalized;
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                        sQLitePreparedStatement4 = executeFast2;
                                        i7 = m;
                                        TLdeserialize.readAttachPath(byteBufferValue, gk7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (poll != null) {
                                                tL_messageMediaPoll.poll = poll;
                                            }
                                            if (pollResults != null) {
                                                k97.e6(tL_messageMediaPoll, pollResults);
                                            }
                                            k97.r5(TLdeserialize);
                                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                            TLdeserialize.serializeToStream(nativeByteBuffer);
                                            sQLitePreparedStatement3.requery();
                                            sQLitePreparedStatement3.bindByteBuffer(1, nativeByteBuffer);
                                            sQLitePreparedStatement3.bindInteger(2, num.intValue());
                                            sQLitePreparedStatement3.bindLong(3, j2);
                                            sQLitePreparedStatement3.step();
                                            nativeByteBuffer.reuse();
                                        }
                                    } else {
                                        sQLiteCursor = queryFinalized;
                                        sQLitePreparedStatement4 = executeFast2;
                                        i7 = m;
                                    }
                                    z2 = true;
                                } else {
                                    sQLiteCursor = queryFinalized;
                                    sQLitePreparedStatement4 = executeFast2;
                                    i7 = m;
                                }
                                sQLiteCursor.dispose();
                                i11 = i6 + 1;
                                i9 = i12;
                                sQLiteCursor3 = sQLiteCursor;
                                executeFast2 = sQLitePreparedStatement4;
                                m = i7;
                            }
                            int i13 = i9;
                            SQLiteCursor sQLiteCursor4 = sQLiteCursor3;
                            SQLitePreparedStatement sQLitePreparedStatement6 = executeFast2;
                            int i14 = m;
                            if (!z2) {
                                SQLiteDatabase sQLiteDatabase3 = gk7Var.b;
                                Locale locale4 = Locale.US;
                                sQLiteDatabase3.executeFast("DELETE FROM polls_v2 WHERE mid = " + num + " AND uid = " + j2).stepThis().dispose();
                            }
                            i9 = i13 + 1;
                            executeFast = sQLitePreparedStatement5;
                            size = i10;
                            sQLiteCursor3 = sQLiteCursor4;
                            executeFast2 = sQLitePreparedStatement6;
                            m = i14;
                        }
                    }
                    SQLitePreparedStatement sQLitePreparedStatement7 = executeFast2;
                    executeFast.dispose();
                    sQLitePreparedStatement7.dispose();
                    SQLitePreparedStatement executeFast3 = gk7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = gk7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = qm6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = qm6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) qm6Var2.n(i15);
                            int size2 = arrayList4.size();
                            SQLiteCursor sQLiteCursor6 = sQLiteCursor5;
                            int i16 = 0;
                            while (i16 < size2) {
                                try {
                                    Integer num2 = (Integer) arrayList4.get(i16);
                                    SQLitePreparedStatement sQLitePreparedStatement8 = executeFast3;
                                    SQLiteCursor sQLiteCursor7 = sQLiteCursor6;
                                    int i17 = 0;
                                    while (i17 < 1) {
                                        boolean z3 = i17 == 1;
                                        try {
                                            SQLiteDatabase sQLiteDatabase4 = gk7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                qm6Var = qm6Var2;
                                                sb2.append("SELECT data, topic_id FROM media_topics WHERE mid = ");
                                                sb2.append(num2);
                                                sb2.append(" AND uid = ");
                                                sb2.append(j3);
                                                i = m2;
                                                queryFinalized2 = sQLiteDatabase4.queryFinalized(sb2.toString(), new Object[0]);
                                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                i2 = 0;
                                            } else {
                                                sQLitePreparedStatement = executeFast4;
                                                qm6Var = qm6Var2;
                                                i = m2;
                                                Locale locale6 = Locale.US;
                                                i2 = 0;
                                                queryFinalized2 = sQLiteDatabase4.queryFinalized("SELECT data FROM media_v4 WHERE mid = " + num2 + " AND uid = " + j3, new Object[0]);
                                                sQLitePreparedStatement2 = sQLitePreparedStatement8;
                                            }
                                            try {
                                                if (queryFinalized2.next()) {
                                                    NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i2);
                                                    i3 = i15;
                                                    long longValue2 = z3 ? queryFinalized2.longValue(1) : 0L;
                                                    if (byteBufferValue2 != null) {
                                                        sQLiteCursor7 = queryFinalized2;
                                                        i4 = i16;
                                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        arrayList = arrayList4;
                                                        i5 = size2;
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, gk7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (poll != null) {
                                                                tL_messageMediaPoll2.poll = poll;
                                                            }
                                                            if (pollResults != null) {
                                                                k97.e6(tL_messageMediaPoll2, pollResults);
                                                            }
                                                            k97.r5(TLdeserialize2);
                                                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(TLdeserialize2.getObjectSize());
                                                            TLdeserialize2.serializeToStream(nativeByteBuffer2);
                                                            sQLitePreparedStatement2.requery();
                                                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer2);
                                                            sQLitePreparedStatement2.bindInteger(2, num2.intValue());
                                                            sQLitePreparedStatement2.bindLong(3, j3);
                                                            if (z3) {
                                                                sQLitePreparedStatement2.bindLong(4, longValue2);
                                                            }
                                                            sQLitePreparedStatement2.step();
                                                            nativeByteBuffer2.reuse();
                                                        }
                                                        sQLiteCursor7.dispose();
                                                        i17++;
                                                        i16 = i4;
                                                        executeFast4 = sQLitePreparedStatement;
                                                        qm6Var2 = qm6Var;
                                                        m2 = i;
                                                        arrayList4 = arrayList;
                                                        i15 = i3;
                                                        size2 = i5;
                                                    } else {
                                                        sQLiteCursor7 = queryFinalized2;
                                                    }
                                                } else {
                                                    sQLiteCursor7 = queryFinalized2;
                                                    i3 = i15;
                                                }
                                                i4 = i16;
                                                arrayList = arrayList4;
                                                i5 = size2;
                                                sQLiteCursor7.dispose();
                                                i17++;
                                                i16 = i4;
                                                executeFast4 = sQLitePreparedStatement;
                                                qm6Var2 = qm6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                gk7Var.p(e, z);
                                                if (sQLiteCursor3 != null) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                if (sQLiteCursor3 != null) {
                                                    sQLiteCursor3.dispose();
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    }
                                    i16++;
                                    sQLiteCursor6 = sQLiteCursor7;
                                    executeFast3 = sQLitePreparedStatement8;
                                    qm6Var2 = qm6Var2;
                                    arrayList4 = arrayList4;
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLiteCursor3 = sQLiteCursor6;
                                } catch (Throwable th6) {
                                    th = th6;
                                    sQLiteCursor3 = sQLiteCursor6;
                                }
                            }
                            i15++;
                            sQLiteCursor5 = sQLiteCursor6;
                            qm6Var2 = qm6Var2;
                        } catch (Exception e8) {
                            e = e8;
                            sQLiteCursor3 = sQLiteCursor5;
                        } catch (Throwable th7) {
                            th = th7;
                            sQLiteCursor3 = sQLiteCursor5;
                        }
                    }
                    SQLitePreparedStatement sQLitePreparedStatement9 = executeFast4;
                    executeFast3.dispose();
                    sQLitePreparedStatement9.dispose();
                    gk7Var.b.commitTransaction();
                    sQLiteCursor3 = sQLiteCursor5;
                }
                if (sQLiteCursor3 != null) {
                    sQLiteCursor3.dispose();
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        ct6 ct6Var = (ct6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        jcc jccVar = new jcc(photoViewer, str, ct6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            ul.A0(photoViewer.D2, createBitmap, new b58(jccVar, createBitmap, (byte) 20));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            jccVar.a(vea.r(ct6Var.I, j, null, true));
        } else {
            jccVar.a(bitmap);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x0404, code lost:
    
        org.telegram.ui.Wallet.c.m("getSecretPhrase: couldn't decrypt " + r0 + " part");
        r5.a(null, "WALLET_PART_" + r0 + "_CANT_DECRYPT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0437, code lost:
    
        if (r9 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0439, code lost:
    
        r0 = r9.share;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x043b, code lost:
    
        if (r0 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x043d, code lost:
    
        r11 = 0;
        java.util.Arrays.fill(r0, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0443, code lost:
    
        java.util.Arrays.fill(r7, r11);
        r8.cleanup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0449, code lost:
    
        if (r6 == null) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0442, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        am9 am9Var;
        oy9 oy9Var;
        b75 b75Var;
        byte b;
        TL_wallet.mnemonic_decryptedKeyPart mnemonic_decryptedkeypart;
        byte b2;
        byte[] bArr;
        byte b3;
        char c;
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLiteCursor sQLiteCursor2;
        SQLiteDatabase sQLiteDatabase;
        long j;
        NativeByteBuffer byteBufferValue;
        byte b4 = 7;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                qh7 qh7Var = (qh7) this.b;
                mkc mkcVar = (mkc) this.d;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.e;
                long j2 = this.c;
                if (mkcVar != null) {
                    mkcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    xj.f(qh7Var.currentAccount, qh7Var.M0(Long.valueOf(j2)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                qh7 qh7Var2 = (qh7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.d;
                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) this.e;
                long j3 = this.c;
                qm6 qm6Var = qh7Var2.U;
                ConcurrentHashMap concurrentHashMap = qh7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = qh7Var2.R;
                qh7Var2.k4(tL_help_promoData.users, false);
                qh7Var2.d4(tL_help_promoData.chats, false);
                qh7Var2.k4(tL_messages_peerDialogs.users, false);
                qh7Var2.d4(tL_messages_peerDialogs.chats, false);
                TLRPC.Dialog dialog = qh7Var2.s2;
                if (dialog != null) {
                    long j4 = dialog.id;
                    if (j4 < 0) {
                        TLRPC.Chat M0 = qh7Var2.M0(Long.valueOf(-j4));
                        if (se2.r0(M0) || M0.restricted) {
                            qh7Var2.r4(qh7Var2.s2);
                        }
                    } else {
                        qh7Var2.r4(dialog);
                    }
                }
                TLRPC.Dialog dialog2 = tL_messages_peerDialogs.dialogs.get(0);
                qh7Var2.s2 = dialog2;
                dialog2.id = j3;
                dialog2.folder_id = 0;
                if (ai3.x(dialog2)) {
                    LongSparseIntArray longSparseIntArray = qh7Var2.R0;
                    TLRPC.Dialog dialog3 = qh7Var2.s2;
                    longSparseIntArray.put(-dialog3.id, dialog3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(qh7Var2.s2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(qh7Var2.s2.id), Integer.valueOf(Math.max(num.intValue(), qh7Var2.s2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(qh7Var2.s2.id));
                concurrentHashMap.put(Long.valueOf(qh7Var2.s2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), qh7Var2.s2.read_outbox_max_id)));
                qh7Var2.T.k(j3, qh7Var2.s2);
                if (!tL_messages_peerDialogs.messages.isEmpty()) {
                    qm6 qm6Var2 = new qm6();
                    qm6 qm6Var3 = new qm6();
                    for (int i = 0; i < tL_messages_peerDialogs.users.size(); i++) {
                        TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                        qm6Var2.k(user.id, user);
                    }
                    for (int i2 = 0; i2 < tL_messages_peerDialogs.chats.size(); i2++) {
                        TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i2);
                        qm6Var3.k(chat.id, chat);
                    }
                    k97 k97Var = new k97(qh7Var2.currentAccount, tL_messages_peerDialogs.messages.get(0), qm6Var2, qm6Var3, false, true);
                    ArrayList arrayList = (ArrayList) qm6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((k97) arrayList.get(0)).A2() && ((k97) arrayList.get(0)).e1() != k97Var.e1()) {
                        arrayList.clear();
                    }
                    arrayList.add(k97Var);
                    qm6Var.k(j3, arrayList);
                    TLRPC.Dialog dialog4 = qh7Var2.s2;
                    if (dialog4.last_message_date == 0) {
                        dialog4.last_message_date = k97Var.k.date;
                    }
                    qh7Var2.l4.d(j3);
                }
                qh7Var2.i5(null);
                qh7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                k40 k40Var = (k40) this.b;
                i40 i40Var = (i40) this.d;
                long j5 = this.c;
                byte[] bArr2 = (byte[]) this.e;
                if (k40Var.G == 7) {
                    long length = i40Var.b.length();
                    k40Var.a(i40Var, length);
                    synchronized (k40Var.l) {
                        if (i40Var.d && !i40Var.e) {
                            i40Var.e = true;
                            k40Var.k.execute(new y30(k40Var, i40Var, length, j5, (byte) 2));
                            k40Var.C = new p30(i40Var.b, j5, bArr2);
                            k40Var.s(8);
                            e27 e27Var = k40Var.f;
                            p30 p30Var = k40Var.C;
                            MediaController mediaController = ((is6) e27Var.b).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.p(p30Var);
                            k40Var.c();
                            k40Var.t();
                            k40Var.l("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                m11 m11Var = (m11) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                h01 h01Var = (h01) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (am9Var = m11Var.f) != null && (oy9Var = ((uy9) am9Var.b).d) != null) {
                    oy9Var.onStreamChannels(arrayList2);
                }
                h01Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                b32 b32Var = (b32) this.b;
                long j7 = this.c;
                gw1 gw1Var = (gw1) this.d;
                nvb nvbVar = (nvb) this.e;
                Context context = b32Var.getContext();
                int i3 = b32Var.N2;
                wb7 wb7Var = gw1Var.y5;
                if (wb7Var == null) {
                    wb7Var = wb7.a();
                }
                new vb7(context, i3, j7, wb7Var, gw1Var, nvbVar, 0, new yy1((Object) b32Var, (Object) gw1Var, (byte) 2)).show();
                return;
            case 6:
                ae2 ae2Var = (ae2) this.b;
                k97 k97Var2 = (k97) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean h3 = k97Var2.h3();
                gw1 gw1Var2 = ae2Var.a;
                heb.a(gw1Var2.getCurrentAccount(), j8, k97Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                k97Var2.M1 = true;
                arrayList3.add(k97Var2);
                gw1Var2.getMessagesStorage().a.b(new cc2(ae2Var, arrayList3, b4));
                if (!h3 && k97Var2.h3() && k97Var2.D == 24) {
                    gw1Var2.dd(arrayList3, true);
                    return;
                } else {
                    gw1Var2.dd(arrayList3, false);
                    return;
                }
            case 7:
                xl3 xl3Var = (xl3) this.b;
                wg7 wg7Var = (wg7) this.d;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.e;
                long j9 = this.c;
                int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (wg7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = wg7Var.j;
                    if (xl3Var.H3(dialog5)) {
                        int size = longSparseIntArray2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            i4 = Math.min(i4, longSparseIntArray2.valueAt(i5));
                        }
                        i4 -= xl3Var.Q2;
                    }
                }
                int i6 = i4;
                TLRPC.EncryptedChat a1 = ai3.B(j9) ? xl3Var.getMessagesController().a1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView v3 = xl3Var.v3();
                if (v3 != null) {
                    if (xl3Var.H3(dialog5)) {
                        xl3Var.L4(j9, false, wg7Var, i6, true);
                        v3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        xl3Var.L4(j9, true, wg7Var, i6, true);
                        v3.k(0L, 78, 1, 1600, null, null);
                        if (wg7Var != null) {
                            ArrayList arrayList4 = wg7Var.h;
                            if (a1 != null) {
                                if (!arrayList4.contains(Long.valueOf(a1.user_id))) {
                                    wg7Var.h.add(Long.valueOf(a1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                wg7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (wg7Var != null) {
                        vi4.z0(wg7Var, wg7Var.g, wg7Var.b, wg7Var.c, wg7Var.n, wg7Var.m, wg7Var.h, wg7Var.i, wg7Var.j, false, false, true, true, false, xl3Var, null);
                    }
                    xl3Var.getMessagesController().y4(xl3Var.Y2, 0L, null);
                    xl3Var.p5(true);
                    if (xl3Var.f0 != null) {
                        int i7 = 0;
                        while (true) {
                            wl3[] wl3VarArr = xl3Var.f0;
                            if (i7 < wl3VarArr.length) {
                                wl3VarArr[i7].d.I = false;
                                i7++;
                            }
                        }
                    }
                    int i8 = qh7.w5;
                    xl3Var.G5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = (TL_wallet.encryptedSecretPhrasePart[]) this.d;
                long j10 = this.c;
                p pVar = (p) this.e;
                int i9 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i9 < encryptedsecretphrasepartArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(encryptedsecretphrasepartArr[i9].data, 0, 32);
                            byte[] bArr4 = encryptedsecretphrasepartArr[i9].data;
                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr4, 32, bArr4.length);
                            long key_from_public_key = ConferenceCall.key_from_public_key(copyOfRange);
                            byte[] decrypt_message_for_one = ConferenceCall.decrypt_message_for_one(ConferenceCall.key_from_ecdh(j10, key_from_public_key), copyOfRange2);
                            ConferenceCall.key_destroy(key_from_public_key);
                            SerializedData serializedData = new SerializedData(decrypt_message_for_one);
                            try {
                                mnemonic_decryptedkeypart = TL_wallet.mnemonic_decryptedKeyPart.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (mnemonic_decryptedkeypart == null) {
                                    break;
                                } else {
                                    try {
                                        byte[] bArr5 = mnemonic_decryptedkeypart.share;
                                        if (bArr5 == null) {
                                            break;
                                        } else {
                                            if (bArr3 == null) {
                                                bArr3 = (byte[]) bArr5.clone();
                                            } else if (bArr5.length != bArr3.length) {
                                                c.m("getSecretPhrase: part " + i9 + " has length " + mnemonic_decryptedkeypart.share.length + " while other had " + bArr3.length);
                                                pVar.a(null, "WALLET_PART_SHARE_UNEQUAL_LENGHTS");
                                                byte[] bArr6 = mnemonic_decryptedkeypart.share;
                                                if (bArr6 != null) {
                                                    b = 0;
                                                    Arrays.fill(bArr6, (byte) 0);
                                                } else {
                                                    b = 0;
                                                }
                                                Arrays.fill(decrypt_message_for_one, b);
                                                serializedData.cleanup();
                                            } else {
                                                for (int i10 = 0; i10 < bArr3.length; i10++) {
                                                    bArr3[i10] = (byte) (bArr3[i10] ^ mnemonic_decryptedkeypart.share[i10]);
                                                }
                                            }
                                            byte[] bArr7 = mnemonic_decryptedkeypart.share;
                                            if (bArr7 != null) {
                                                b3 = 0;
                                                Arrays.fill(bArr7, (byte) 0);
                                            } else {
                                                b3 = 0;
                                            }
                                            Arrays.fill(decrypt_message_for_one, b3);
                                            serializedData.cleanup();
                                            i9++;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (mnemonic_decryptedkeypart == null || (bArr = mnemonic_decryptedkeypart.share) == null) {
                                            b2 = 0;
                                        } else {
                                            b2 = 0;
                                            Arrays.fill(bArr, (byte) 0);
                                        }
                                        Arrays.fill(decrypt_message_for_one, b2);
                                        serializedData.cleanup();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mnemonic_decryptedkeypart = null;
                            }
                        } else if (bArr3 == null) {
                            c.m("getSecretPhrase: no parts???");
                            pVar.a(null, "WALLET_NO_PARTS");
                            if (bArr3 == null) {
                                return;
                            } else {
                                b = 0;
                            }
                        } else {
                            b75Var = new b75(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(b75Var);
                                TL_wallet.WalletState walletState = cVar.e;
                                byte[] bArr8 = walletState instanceof TL_wallet.TL_walletState ? ((TL_wallet.TL_walletState) walletState).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.S("getSecretPhrase, received the phrase!");
                                    pVar.a(b75Var, null);
                                    return;
                                }
                                c.m("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                b75Var.close();
                                pVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (b75Var != null) {
                                    try {
                                        b75Var.close();
                                    } finally {
                                        if (bArr3 != null) {
                                            Arrays.fill(bArr3, (byte) 0);
                                        }
                                    }
                                }
                                pVar.a(null, th.getMessage() == null ? "NULL_ERROR" : th.getMessage());
                                c.n("getSecretPhrase: encryption error", th);
                                if (bArr3 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        b75Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                s75 s75Var = (s75) this.b;
                mkc mkcVar2 = (mkc) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (mkcVar2 != null) {
                    if (j11 != s75Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    mkcVar2.a(str);
                    return;
                }
                return;
            case 10:
                s75 s75Var2 = (s75) this.b;
                b75 b75Var2 = (b75) this.e;
                try {
                    new hcc((Object) s75Var2, this.d, this.c, (byte) 4).a(b75Var2);
                    if (b75Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (b75Var2 != null) {
                        b75Var2.close();
                    }
                }
            case 11:
                td5 td5Var = (td5) this.b;
                long j12 = this.c;
                wd[] wdVarArr = (wd[]) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                qe2 qe2Var = td5Var.P2;
                if (qe2Var == null || td5Var.h2) {
                    return;
                }
                qe2Var.a(j12);
                td5Var.y0(true);
                bi5 bi5Var = td5Var.u3;
                if (bi5Var != null) {
                    bi5Var.dismiss();
                }
                try {
                    wdVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                wdVarArr[0] = null;
                td5Var.X0().k(0L, 34, user2, td5Var.O2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                qh7 qh7Var3 = (qh7) this.b;
                long j13 = this.c;
                dx5 dx5Var = (dx5) this.e;
                String str2 = LaunchActivity.C1;
                if (!(tLObject instanceof TL_stories.TL_stories_peerStories)) {
                    dx5Var.run();
                    return;
                }
                TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                qh7Var3.k4(tL_stories_peerStories.users, false);
                qh7Var3.O1().c0(j13, tL_stories_peerStories.stories);
                dx5Var.run();
                return;
            case 13:
                g66 g66Var = (g66) this.b;
                LaunchActivity launchActivity = g66Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    k5 a = k5.a(launchActivity.P);
                    int i11 = a.a;
                    long j15 = -j14;
                    if (qh7.s1(i11).g1(j15, false, null) != null) {
                        TLRPC.Chat M02 = qh7.s1(i11).M0(Long.valueOf(j15));
                        qh7.s1(i11).j1(j14);
                        xsc.l(M02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    TLRPC.ChatFull N0 = qh7.s1(i11).N0(j15);
                    if (N0 != null) {
                        if (N0.call != null) {
                            qh7.s1(i11).g1(j15, true, new f66(g66Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                gu2.u(null, 2131748899, h41.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                yw6 yw6Var = (yw6) this.b;
                j0c j0cVar = (j0c) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                k0c.a(j0cVar);
                yw6Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                a();
                return;
            case 16:
                qh7 qh7Var4 = (qh7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.e;
                qh7Var4.T0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    qh7Var4.A5(0, -j17, arrayList6);
                    qh7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                yt7 notificationCenter = qh7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(tL_channels_channelParticipant.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(yt7.v1, objArr);
                return;
            case 17:
                b();
                return;
            case 18:
                c();
                return;
            case 19:
                d();
                return;
            case 20:
                e();
                return;
            case 21:
                f();
                return;
            case 22:
                g();
                return;
            case 23:
                h();
                return;
            case 24:
                i();
                return;
            case 25:
                j();
                return;
            case 26:
                k();
                return;
            case 27:
                l();
                return;
            case 28:
                m();
                return;
            default:
                d89 d89Var = (d89) this.b;
                gk7 gk7Var = (gk7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = gk7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    c89 c89Var = new c89();
                                    c89Var.a = queryFinalized.intValue(0);
                                    c89Var.b = queryFinalized.stringValue(1);
                                    c89Var.c = queryFinalized.intValue(2);
                                    c89Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(c89Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        if4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        ul.e3(new rv7(d89Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 17));
                                        return;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                sQLiteCursor = queryFinalized;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLiteCursor = queryFinalized;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList7.size()) {
                        try {
                            c89 c89Var2 = (c89) arrayList7.get(i12);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            int i13 = i12;
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(c89Var2.a);
                                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", objArr2);
                                if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(z3 ? 1 : 0)) == null) {
                                    sQLiteDatabase = sQLiteDatabase2;
                                    j = j18;
                                } else {
                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                                    sQLiteDatabase = sQLiteDatabase2;
                                    TLdeserialize.send_state = queryFinalized.intValue(1);
                                    TLdeserialize.readAttachPath(byteBufferValue, j18);
                                    byteBufferValue.reuse();
                                    TLdeserialize.id = queryFinalized.intValue(2);
                                    TLdeserialize.date = queryFinalized.intValue(3);
                                    TLdeserialize.flags |= TLObject.FLAG_30;
                                    TLdeserialize.quick_reply_shortcut_id = queryFinalized.intValue(4);
                                    TLdeserialize.ttl = queryFinalized.intValue(5);
                                    gk7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    k97 k97Var3 = new k97(d89Var.a, TLdeserialize, false, true);
                                    c89Var2.e = k97Var3;
                                    c89Var2.d = TLdeserialize.id;
                                    k97Var3.r0(false);
                                    c89Var2.e.l(c89Var2.a, c89Var2.b);
                                }
                                queryFinalized.dispose();
                                i12 = i13 + 1;
                                sQLiteDatabase2 = sQLiteDatabase;
                                j18 = j;
                                z2 = false;
                            } catch (Exception e3) {
                                e = e3;
                                sQLiteCursor = sQLiteCursor2;
                                z = true;
                                if4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                ul.e3(new rv7(d89Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 17));
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                sQLiteCursor = sQLiteCursor2;
                                if (sQLiteCursor != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            sQLiteCursor2 = queryFinalized;
                        } catch (Throwable th8) {
                            th = th8;
                            sQLiteCursor2 = queryFinalized;
                        }
                    }
                    sQLiteCursor2 = queryFinalized;
                    if (!arrayList11.isEmpty()) {
                        gk7Var.R(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        gk7Var.m0(arrayList10, arrayList8, false);
                    }
                    sQLiteCursor2.dispose();
                } catch (Exception e5) {
                    e = e5;
                    z = true;
                    sQLiteCursor = null;
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteCursor = null;
                }
                ul.e3(new rv7(d89Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 17));
                return;
        }
    }

    public /* synthetic */ ye7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ye7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ ye7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ ye7(TLObject tLObject, qh7 qh7Var, long j, dx5 dx5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = qh7Var;
        this.c = j;
        this.e = dx5Var;
    }
}

// default package

import android.text.TextUtils;
import j$.util.Comparator$-CC;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class z3b {
    public int a;
    public hg7 b;

    /* JADX WARN: Multi-variable type inference failed */
    public static void a(int i, long j, n57 n57Var, i0d i0dVar) {
        xcd xcdVar;
        a9c a9cVar = n57Var.k;
        agc agcVar = a9cVar.reply_to;
        if ((agcVar instanceof hgc) && agcVar.story_id == i0dVar.id) {
            a9cVar.replyStory = b(i, j, i0dVar);
        }
        int i2 = n57Var.D;
        Object[] objArr = 0;
        if (i2 == 23 || i2 == 24) {
            d57 d57Var = new d57(objArr == true ? 1 : 0);
            d57Var.user_id = pth.n(n57Var.k.media.peer);
            fec fecVar = n57Var.k.media;
            d57Var.peer = fecVar.peer;
            d57Var.id = fecVar.id;
            d57Var.storyItem = b(i, j, i0dVar);
            a9c a9cVar2 = n57Var.k;
            d57Var.via_mention = a9cVar2.media.via_mention;
            a9cVar2.media = d57Var;
        }
        fec fecVar2 = n57Var.k.media;
        if (fecVar2 == null || (xcdVar = fecVar2.webpage) == null || xcdVar.attributes == null) {
            return;
        }
        for (int i3 = 0; i3 < n57Var.k.media.webpage.attributes.size(); i3++) {
            ycd ycdVar = n57Var.k.media.webpage.attributes.get(i3);
            if (ycdVar instanceof ddd) {
                ddd dddVar = (ddd) ycdVar;
                if (dddVar.id == i0dVar.id) {
                    ycdVar.flags |= 1;
                    dddVar.storyItem = b(i, j, i0dVar);
                }
            }
        }
    }

    public static i0d b(int i, long j, i0d i0dVar) {
        if (i0dVar instanceof l0d) {
            return i0dVar;
        }
        int currentTime = ConnectionsManager.getInstance(i).getCurrentTime();
        int i2 = i0dVar.expire_date;
        boolean z = false;
        if (i2 <= 0 ? currentTime - i0dVar.date > 86400 : currentTime > i2) {
            z = true;
        }
        if (i0dVar.pinned || !z || j == 0 || j == yhf.h(i).n) {
            return i0dVar;
        }
        l0d l0dVar = new l0d();
        l0dVar.id = i0dVar.id;
        return l0dVar;
    }

    public static int d(n57 n57Var) {
        xcd xcdVar;
        int i = n57Var.D;
        if (i == 23 || i == 24) {
            return n57Var.k.media.id;
        }
        fec fecVar = n57Var.k.media;
        if (fecVar != null && (xcdVar = fecVar.webpage) != null && xcdVar.attributes != null) {
            for (int i2 = 0; i2 < n57Var.k.media.webpage.attributes.size(); i2++) {
                ycd ycdVar = n57Var.k.media.webpage.attributes.get(i2);
                if (ycdVar instanceof ddd) {
                    return ((ddd) ycdVar).id;
                }
            }
        }
        return n57Var.k.reply_to.story_id;
    }

    public final void c(xj6 xj6Var, Runnable runnable, int i, boolean z, yze yzeVar) {
        z3b z3bVar = this;
        yze yzeVar2 = yzeVar;
        int i2 = z3bVar.a;
        if (xj6Var == null) {
            runnable.run();
            return;
        }
        ArrayList arrayList = new ArrayList();
        xze d = yze.d(yzeVar2, "fillMessagesWithStories: applying stories for existing array");
        int i3 = 0;
        while (i3 < xj6Var.m()) {
            long j = xj6Var.j(i3);
            ArrayList arrayList2 = (ArrayList) xj6Var.n(i3);
            int i4 = 0;
            while (i4 < arrayList2.size()) {
                n57 n57Var = (n57) arrayList2.get(i4);
                i0d e = z3bVar.e(d(n57Var), j);
                if (e != null && !(e instanceof m0d)) {
                    a(i2, j, n57Var, e);
                    arrayList.add(n57Var);
                    arrayList2.remove(i4);
                    i4--;
                    if (arrayList2.isEmpty()) {
                        Object[] objArr = xj6Var.c;
                        Object obj = objArr[i3];
                        Object obj2 = gog.a;
                        if (obj != obj2) {
                            objArr[i3] = obj2;
                            xj6Var.a = true;
                        }
                        i3--;
                    }
                }
                i4++;
            }
            i3++;
        }
        yze.a(d);
        if (z) {
            z3bVar.j(arrayList);
        }
        if (xj6Var.i()) {
            runnable.run();
            return;
        }
        int[] iArr = {xj6Var.m()};
        int i5 = 0;
        while (i5 < xj6Var.m()) {
            long j2 = xj6Var.j(i5);
            ArrayList arrayList3 = (ArrayList) xj6Var.n(i5);
            tme tmeVar = new tme();
            tmeVar.peer = rd7.w1(i2).n1(j2);
            for (int i6 = 0; i6 < arrayList3.size(); i6++) {
                tmeVar.id.add(Integer.valueOf(d((n57) arrayList3.get(i6))));
            }
            StringBuilder o = qm8.o(j2, "fillMessagesWithStories: getStoriesByID did=", " ids=");
            o.append(TextUtils.join(",", tmeVar.id));
            int sendRequest = ConnectionsManager.getInstance(i2).sendRequest(tmeVar, new qr6(z3bVar, yze.d(yzeVar2, o.toString()), arrayList3, j2, z, yzeVar2, iArr, runnable));
            if (i != 0) {
                ConnectionsManager.getInstance(i2).bindRequestToGuid(sendRequest, i);
            }
            i5++;
            z3bVar = this;
            yzeVar2 = yzeVar;
        }
    }

    public final i0d e(int i, long j) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        i0d i0dVar = null;
        try {
            Locale locale = Locale.US;
            SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + j + " AND story_id = " + i, new Object[0]);
            if (queryFinalized.next()) {
                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(1);
                if (byteBufferValue != null) {
                    i0dVar = i0d.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                    i0dVar.dialogId = j;
                    byteBufferValue.reuse();
                }
                if (i0dVar != null) {
                    jbi.a(i0dVar, byteBufferValue2);
                }
                if (byteBufferValue2 != null) {
                    byteBufferValue2.reuse();
                }
            }
            queryFinalized.dispose();
            return i0dVar;
        } catch (SQLiteException e) {
            xc4.g(e, true);
            return i0dVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0267 A[DONT_GENERATE] */
    /* JADX WARN: Type inference failed for: r0v39, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v6, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r8v8, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(u2b u2bVar) {
        boolean z;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        SQLiteDatabase sQLiteDatabase;
        int i;
        SQLiteCursor sQLiteCursor3;
        int i2;
        hg7 hg7Var = this.b;
        SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
        ArrayList<nmc> arrayList = new ArrayList<>();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        int i3 = this.a;
        ConnectionsManager.getInstance(i3).getCurrentTime();
        boolean z2 = true;
        try {
            int i4 = 0;
            SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT dialog_id, max_read FROM stories_counter", new Object[0]);
            try {
                LongSparseIntArray longSparseIntArray = new LongSparseIntArray();
                while (queryFinalized.next()) {
                    try {
                        long longValue = queryFinalized.longValue(0);
                        longSparseIntArray.put(longValue, queryFinalized.intValue(1));
                        if (longValue > 0) {
                            arrayList2.add(Long.valueOf(longValue));
                        } else {
                            arrayList3.add(Long.valueOf(longValue));
                        }
                    } catch (Throwable th) {
                        th = th;
                        z = true;
                        sQLiteCursor = queryFinalized;
                        try {
                            xc4.g(th, z);
                            pm.h3(new kqa((Object) u2bVar, (byte) 21));
                            return;
                        } finally {
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                        }
                    }
                }
                queryFinalized.dispose();
                int i5 = 0;
                while (i5 < longSparseIntArray.size()) {
                    long keyAt = longSparseIntArray.keyAt(i5);
                    int valueAt = longSparseIntArray.valueAt(i5);
                    Locale locale = Locale.US;
                    SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT data, custom_params FROM stories WHERE dialog_id = " + keyAt, new Object[i4]);
                    try {
                        ArrayList<i0d> arrayList4 = new ArrayList<>();
                        queryFinalized2 = queryFinalized2;
                        ?? r9 = z2;
                        while (queryFinalized2.next()) {
                            LongSparseIntArray longSparseIntArray2 = longSparseIntArray;
                            ?? byteBufferValue = queryFinalized2.byteBufferValue(i4);
                            NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(r9);
                            if (byteBufferValue != 0) {
                                sQLiteDatabase = sQLiteDatabase2;
                                i0d a = i0d.a(byteBufferValue, byteBufferValue.readInt32(r9), r9);
                                a.dialogId = keyAt;
                                h0d h0dVar = a.fwd_from;
                                if (h0dVar != null) {
                                    try {
                                        ylc ylcVar = h0dVar.from;
                                        if (ylcVar != null) {
                                            hg7.b(ylcVar, arrayList2, arrayList3);
                                        }
                                    } catch (Throwable th2) {
                                        th = th2;
                                        sQLiteCursor = queryFinalized2;
                                        z = true;
                                        xc4.g(th, z);
                                        pm.h3(new kqa((Object) u2bVar, (byte) 21));
                                        return;
                                    }
                                }
                                int i6 = 0;
                                SQLiteCursor sQLiteCursor4 = queryFinalized2;
                                while (i6 < a.media_areas.size()) {
                                    if (a.media_areas.get(i6) instanceof s8c) {
                                        i2 = i3;
                                        sQLiteCursor2 = sQLiteCursor4;
                                        try {
                                            long j = ((s8c) a.media_areas.get(i6)).channel_id;
                                            if (!arrayList3.contains(Long.valueOf(j))) {
                                                arrayList3.add(Long.valueOf(j));
                                            }
                                        } catch (Throwable th3) {
                                            th = th3;
                                            sQLiteCursor = sQLiteCursor2;
                                            z = true;
                                            xc4.g(th, z);
                                            pm.h3(new kqa((Object) u2bVar, (byte) 21));
                                            return;
                                        }
                                    } else {
                                        i2 = i3;
                                        sQLiteCursor2 = sQLiteCursor4;
                                    }
                                    i6++;
                                    sQLiteCursor4 = sQLiteCursor2;
                                    i3 = i2;
                                }
                                i = i3;
                                sQLiteCursor3 = sQLiteCursor4;
                                ylc ylcVar2 = a.from_id;
                                if (ylcVar2 != null) {
                                    hg7.b(ylcVar2, arrayList2, arrayList3);
                                }
                                jbi.a(a, byteBufferValue2);
                                arrayList4.add(a);
                                byteBufferValue.reuse();
                            } else {
                                sQLiteDatabase = sQLiteDatabase2;
                                i = i3;
                                sQLiteCursor3 = queryFinalized2;
                            }
                            if (byteBufferValue2 != null) {
                                byteBufferValue2.reuse();
                            }
                            longSparseIntArray = longSparseIntArray2;
                            sQLiteDatabase2 = sQLiteDatabase;
                            queryFinalized2 = sQLiteCursor3;
                            i3 = i;
                            r9 = 1;
                            i4 = 0;
                        }
                        LongSparseIntArray longSparseIntArray3 = longSparseIntArray;
                        SQLiteDatabase sQLiteDatabase3 = sQLiteDatabase2;
                        int i7 = i3;
                        queryFinalized2.dispose();
                        omc omcVar = new omc();
                        omcVar.stories = arrayList4;
                        omcVar.max_read_id = valueAt;
                        omcVar.peer = rd7.w1(i7).C1(keyAt);
                        arrayList.add(omcVar);
                        i5++;
                        longSparseIntArray = longSparseIntArray3;
                        sQLiteDatabase2 = sQLiteDatabase3;
                        i3 = i7;
                        z2 = true;
                        i4 = 0;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLiteCursor2 = queryFinalized2;
                    }
                }
                int i8 = i3;
                itd itdVar = new itd();
                itdVar.peer_stories = arrayList;
                itdVar.users = hg7Var.m0(arrayList2);
                ArrayList<jlb> arrayList5 = new ArrayList<>();
                try {
                    hg7Var.T(TextUtils.join(",", arrayList3), arrayList5);
                } catch (Exception e) {
                    arrayList5.clear();
                    hg7Var.p(e, true);
                }
                itdVar.chats = arrayList5;
                int i9 = 0;
                while (true) {
                    int size = itdVar.peer_stories.size();
                    ArrayList<nmc> arrayList6 = itdVar.peer_stories;
                    if (i9 >= size) {
                        Collections.sort(arrayList6, Comparator$-CC.comparingInt(new vn((byte) 21)));
                        pm.h3(new l3b(u2bVar, itdVar, (byte) 7));
                        return;
                    }
                    nmc nmcVar = arrayList6.get(i9);
                    long n = pth.n(nmcVar.peer);
                    ArrayList<i0d> arrayList7 = nmcVar.stories;
                    int currentTime = ConnectionsManager.getInstance(i8).getCurrentTime();
                    SQLiteDatabase sQLiteDatabase4 = hg7Var.b;
                    int i10 = 0;
                    ArrayList arrayList8 = null;
                    ArrayList arrayList9 = null;
                    while (i10 < arrayList7.size()) {
                        i0d i0dVar = arrayList7.get(i10);
                        if (currentTime > arrayList7.get(i10).expire_date) {
                            if (arrayList9 == null) {
                                arrayList9 = new ArrayList();
                                arrayList8 = new ArrayList();
                            }
                            arrayList9.add(Integer.valueOf(i0dVar.id));
                            arrayList8.add(i0dVar);
                            arrayList7.remove(i10);
                            i10--;
                        }
                        i10++;
                    }
                    if (arrayList8 != null) {
                        String join = TextUtils.join(", ", arrayList9);
                        try {
                            Locale locale2 = Locale.US;
                            sQLiteDatabase4.executeFast("DELETE FROM stories WHERE dialog_id = " + n + " AND story_id IN (" + join + ")").stepThis().dispose();
                        } catch (SQLiteException e2) {
                            xc4.g(e2, true);
                        }
                    }
                    if (nmcVar.stories.isEmpty()) {
                        itdVar.peer_stories.remove(i9);
                        i9--;
                    }
                    Collections.sort(nmcVar.stories, o3b.X);
                    i9++;
                }
            } catch (Throwable th5) {
                th = th5;
                sQLiteCursor = queryFinalized;
            }
        } catch (Throwable th6) {
            th = th6;
            z = true;
            sQLiteCursor = null;
        }
    }

    public final void g(long j, nmc nmcVar) {
        SQLiteDatabase sQLiteDatabase = this.b.b;
        if (nmcVar != null) {
            try {
                ArrayList<i0d> arrayList = nmcVar.stories;
                SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
                for (int i = 0; i < arrayList.size(); i++) {
                    executeFast.requery();
                    i0d i0dVar = arrayList.get(i);
                    if (i0dVar instanceof l0d) {
                        xc4.d("try write deleted story");
                    } else {
                        executeFast.bindLong(1, j);
                        executeFast.bindLong(2, i0dVar.id);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i0dVar.getObjectSize());
                        i0dVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(3, nativeByteBuffer);
                        NativeByteBuffer b = jbi.b(i0dVar);
                        if (b != null) {
                            executeFast.bindByteBuffer(4, b);
                            b.reuse();
                        } else {
                            executeFast.bindNull(4);
                        }
                        executeFast.step();
                        nativeByteBuffer.reuse();
                    }
                }
                executeFast.dispose();
                Locale locale = Locale.US;
                sQLiteDatabase.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + nmcVar.max_read_id + ")").stepThis().dispose();
            } catch (Exception e) {
                xc4.g(e, true);
            }
        }
    }

    public final void h(long j, i0d i0dVar) {
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            if (i0dVar instanceof l0d) {
                xc4.d("putStoryInternal: try write deleted story");
                return;
            }
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, i0dVar.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i0dVar.getObjectSize());
            i0dVar.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = jbi.b(i0dVar);
            if (b != null) {
                executeFast.bindByteBuffer(4, b);
                b.reuse();
            } else {
                executeFast.bindNull(4);
            }
            executeFast.step();
            nativeByteBuffer.reuse();
            executeFast.dispose();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    public final void i(int i, long j) {
        nmc nmcVar;
        nmc nmcVar2;
        hg7 hg7Var = this.b;
        int i2 = this.a;
        if (j > 0) {
            x8d c2 = rd7.w1(i2).c2(j);
            if (c2 != null && (nmcVar2 = c2.stories) != null) {
                nmcVar2.max_read_id = i;
                hg7Var.r2(c2, false);
            }
        } else {
            nlb P0 = rd7.w1(i2).P0(-j);
            if (P0 != null && (nmcVar = P0.stories) != null) {
                nmcVar.max_read_id = i;
                hg7Var.U1(P0, false);
            }
        }
        hg7Var.a.b(new x3b(this, j, i, (byte) 1));
    }

    public final void j(List list) {
        hg7 hg7Var = this.b;
        try {
            SQLiteDatabase sQLiteDatabase = hg7Var.b;
            if (list.isEmpty()) {
                return;
            }
            SQLitePreparedStatement executeFast = sQLiteDatabase.executeFast("UPDATE messages_v2 SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast2 = sQLiteDatabase.executeFast("UPDATE messages_topics SET replydata = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast3 = sQLiteDatabase.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
            SQLitePreparedStatement executeFast4 = sQLiteDatabase.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
            for (int i = 0; i < list.size(); i++) {
                n57 n57Var = (n57) list.get(i);
                int i2 = 0;
                while (i2 < 2) {
                    if (n57Var.k.replyStory != null) {
                        SQLitePreparedStatement sQLitePreparedStatement = i2 == 0 ? executeFast : executeFast2;
                        if (sQLitePreparedStatement != null) {
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(n57Var.k.replyStory.getObjectSize());
                            n57Var.k.replyStory.serializeToStream(nativeByteBuffer);
                            sQLitePreparedStatement.requery();
                            sQLitePreparedStatement.bindByteBuffer(1, nativeByteBuffer);
                            sQLitePreparedStatement.bindInteger(2, n57Var.j1());
                            sQLitePreparedStatement.bindLong(3, n57.E0(n57Var.k));
                            sQLitePreparedStatement.step();
                        }
                    } else {
                        SQLitePreparedStatement sQLitePreparedStatement2 = i2 == 0 ? executeFast3 : executeFast4;
                        if (sQLitePreparedStatement2 != null) {
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(n57Var.k.getObjectSize());
                            n57Var.k.serializeToStream(nativeByteBuffer2);
                            sQLitePreparedStatement2.requery();
                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer2);
                            sQLitePreparedStatement2.bindInteger(2, n57Var.j1());
                            sQLitePreparedStatement2.bindLong(3, n57.E0(n57Var.k));
                            sQLitePreparedStatement2.step();
                        }
                    }
                    i2++;
                }
            }
            executeFast.dispose();
            executeFast2.dispose();
            executeFast3.dispose();
            executeFast4.dispose();
        } catch (Throwable th) {
            hg7Var.p(th, true);
        }
    }

    public final void k(long j, i0d i0dVar) {
        if (j == 0) {
            return;
        }
        this.b.a.b(new ft9((Object) this, j, (Object) i0dVar, (byte) 8));
    }

    public final void l(long j, i0d i0dVar) {
        if (j == 0 || i0dVar == null) {
            return;
        }
        if (i0dVar instanceof l0d) {
            xc4.d("StoriesStorage: try write deleted story");
        }
        if (c4b.w(this.a, i0dVar)) {
            xc4.d("StoriesStorage: try write expired story");
        }
        try {
            SQLitePreparedStatement executeFast = this.b.b.executeFast("REPLACE INTO stories VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindLong(2, i0dVar.id);
            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i0dVar.getObjectSize());
            i0dVar.serializeToStream(nativeByteBuffer);
            executeFast.bindByteBuffer(3, nativeByteBuffer);
            NativeByteBuffer b = jbi.b(i0dVar);
            if (b != null) {
                executeFast.bindByteBuffer(4, b);
                b.reuse();
            } else {
                executeFast.bindNull(4);
            }
            executeFast.step();
            nativeByteBuffer.reuse();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }
}

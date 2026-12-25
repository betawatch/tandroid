// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.AutoMessageHeardReceiver;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class w90 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ w90(int i, int i2, long j, qs7 qs7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = qs7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x022a, code lost:
    
        if (r12 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0139, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0137, code lost:
    
        if (r6 == 16) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0254  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        z63 A0;
        String nativeSessionPush;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement executeFast;
        TLRPC.TL_forumTopic tL_forumTopic;
        int i;
        int i2;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        sQLitePreparedStatement = null;
        long j = this.d;
        int i3 = this.e;
        int i4 = this.c;
        Object obj = this.f;
        Object obj2 = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                int i5 = AutoMessageHeardReceiver.a;
                cq7.w1(((k5) obj2).a).o4((TLRPC.User) obj, true, false);
                cq7 w1 = cq7.w1(i4);
                long j2 = this.d;
                int i6 = this.e;
                w1.w3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                cq7.w1(i4).G3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                cq7.w1(((k5) obj2).a).g4((TLRPC.Chat) obj, true);
                cq7 w12 = cq7.w1(i4);
                long j3 = this.d;
                int i8 = this.e;
                w12.w3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                cq7.w1(i4).G3(j3, 0L);
                return;
            case 2:
                xl6 xl6Var = (xl6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = xl6Var.q;
                boolean z = false;
                xl6Var.u = false;
                if (i4 != xl6Var.r || xl6Var.d == null || fArr == null) {
                    return;
                }
                int i9 = 0;
                while (true) {
                    int[] iArr = DictationLid.m;
                    if (i9 >= iArr.length) {
                        i9 = -1;
                    } else if (iArr[i9] <= i3) {
                        i9++;
                    }
                }
                xl6Var.s = i9;
                if (i9 < 0) {
                    xl6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                du3 n = DictationLid.n(DictationLid.i(i3), fArr);
                z63 z63Var = (z63) xl6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = xl6Var.a;
                yw2.w(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(n);
                sb.append(" (");
                sb.append(z63Var);
                sb.append(")");
                rk4.b(sb.toString());
                if (n != null) {
                    String str = n.a;
                    if (!n.c || (A0 = DictationAsr.A0(str, z63Var, false)) == null) {
                        return;
                    }
                    dt3 dt3Var = (dt3) A0.b;
                    int max = Math.max(0, i3 - xl6Var.o);
                    xl6Var.o = Math.max(xl6Var.o, i3);
                    if (dt3Var == ((dt3) z63Var.b) && ((String) A0.c).equals((String) z63Var.c)) {
                        xl6Var.v = true;
                        if (!str.equals(xl6Var.k)) {
                            xl6Var.l = 0;
                        }
                        xl6Var.k = str;
                        xl6Var.l = Math.min(30000, xl6Var.l + max);
                        xl6Var.m = null;
                        xl6Var.n = 0;
                        return;
                    }
                    if (!xl6Var.v || n.b >= 0.8f) {
                        if (!str.equals(xl6Var.m)) {
                            xl6Var.m = str;
                            xl6Var.n = 0;
                        }
                        int min = Math.min(30000, xl6Var.n + max);
                        xl6Var.n = min;
                        if (min < xl6Var.l / 4) {
                            StringBuilder l = bxb.l(i10, "Dictation: live captions ", ": staying in ");
                            l.append(xl6Var.k);
                            l.append(" (");
                            l.append(xl6Var.l);
                            l.append(" ms), ");
                            l.append(xl6Var.m);
                            l.append(" has ");
                            l.append(xl6Var.n);
                            l.append(" ms");
                            rk4.b(l.toString());
                            return;
                        }
                        if (!DictationAsr.S(dt3Var)) {
                            cn.g3(new rs3(A0, b2));
                            return;
                        }
                        it3 c = it3.c(A0, xl6Var);
                        if (c != null) {
                            xl6Var.v = true;
                            xl6Var.k = str;
                            xl6Var.l = xl6Var.n;
                            xl6Var.m = null;
                            xl6Var.n = 0;
                            StringBuilder l2 = bxb.l(i10, "Dictation: live captions ", ": replaying ");
                            l2.append(byteArrayOutputStream.size() / 32);
                            l2.append(" ms in ");
                            l2.append(A0);
                            rk4.b(l2.toString());
                            it3 it3Var = xl6Var.d;
                            long j4 = it3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                it3Var.c = 0L;
                                DictationAsr.s0((dt3) it3Var.e);
                            }
                            xl6Var.d = c;
                            xl6Var.h = 0;
                            xl6Var.g = 0;
                            int i11 = xl6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            it3 it3Var2 = xl6Var.d;
                            int length = byteArray.length;
                            long j5 = it3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                it3Var2.b(nativeSessionPush);
                            }
                            if (xl6Var.w != i11 || xl6Var.j.isEmpty()) {
                                return;
                            }
                            xl6Var.j = "";
                            cn.g3(new k91((Object) xl6Var, xl6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                i57 i57Var = (i57) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast2 = i57Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i3);
                        executeFast2.step();
                        executeFast2.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast3 = i57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.requery();
                    int i12 = 4;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        i12 += ((TLRPC.TL_messages_stickerSet) arrayList.get(i13)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i12);
                    nativeByteBuffer.writeInt32(arrayList.size());
                    while (r10 < arrayList.size()) {
                        ((TLRPC.TL_messages_stickerSet) arrayList.get(r10)).serializeToStream(nativeByteBuffer);
                        r10++;
                    }
                    executeFast3.bindInteger(1, i4 + 1);
                    executeFast3.bindByteBuffer(2, nativeByteBuffer);
                    executeFast3.bindInteger(3, i3);
                    executeFast3.bindLong(4, j);
                    executeFast3.step();
                    nativeByteBuffer.reuse();
                    executeFast3.dispose();
                    return;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 4:
                qs7 qs7Var = (qs7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = qs7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            qs7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            qs7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            qs7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        qs7Var.b.commitTransaction();
                        throw th;
                    }
                    try {
                        executeFast.requery();
                        executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                        executeFast.bindLong(2, j6);
                        executeFast.bindLong(3, qs7Var.u0(4, j6) ? im3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                        executeFast.step();
                        executeFast.dispose();
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        qs7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        qs7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        qs7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data, edit_date FROM topics WHERE did = " + j6 + " AND topic_id = " + tL_forumTopic2.id, new Object[0]);
                try {
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        i = sQLiteCursor.intValue(1);
                        if (byteBufferValue != null) {
                            tL_forumTopic = TLRPC.TL_forumTopic.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                            byteBufferValue.reuse();
                        } else {
                            tL_forumTopic = null;
                        }
                    } else {
                        tL_forumTopic = null;
                        i = 0;
                    }
                    sQLiteCursor.dispose();
                    if (tL_forumTopic != null && (i == 0 || i <= i3)) {
                        if ((i14 & 1) != 0) {
                            tL_forumTopic.title = tL_forumTopic2.title;
                        }
                        if ((i14 & 2) != 0) {
                            tL_forumTopic.icon_emoji_id = tL_forumTopic2.icon_emoji_id;
                            tL_forumTopic.flags |= 1;
                            int i16 = tL_forumTopic2.icon_color;
                            if (i16 != 0) {
                                tL_forumTopic.icon_color = i16;
                            }
                        }
                        if ((i14 & 4) != 0) {
                            tL_forumTopic.pinned = tL_forumTopic2.pinned;
                            tL_forumTopic.pinnedOrder = tL_forumTopic2.pinnedOrder;
                        }
                        r10 = tL_forumTopic.pinned ? tL_forumTopic.pinnedOrder + 1 : 0;
                        if ((i14 & 8) != 0) {
                            tL_forumTopic.closed = tL_forumTopic2.closed;
                        }
                        if ((i14 & 32) != 0) {
                            tL_forumTopic.hidden = tL_forumTopic2.hidden;
                        }
                        SQLitePreparedStatement executeFast4 = qs7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        try {
                            qs7Var.b.beginTransaction();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_forumTopic.getObjectSize());
                            tL_forumTopic.serializeToStream(nativeByteBuffer2);
                            executeFast4.bindByteBuffer(1, nativeByteBuffer2);
                            executeFast4.bindInteger(2, r10);
                            executeFast4.bindInteger(3, tL_forumTopic.hidden ? 1 : 0);
                            executeFast4.bindInteger(4, i3);
                            executeFast4.bindLong(5, j6);
                            executeFast4.bindLong(6, tL_forumTopic.id);
                            executeFast4.step();
                            nativeByteBuffer2.reuse();
                            cn.g3(new vk7((Object) qs7Var, j6, (Object) tL_forumTopic2, i14, (byte) 11));
                            executeFast = executeFast4;
                            break;
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            qs7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            qs7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            qs7Var.b.commitTransaction();
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    qs7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    qs7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    qs7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                qs7 qs7Var2 = (qs7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                try {
                    if (j != 0) {
                        qs7Var2.W0(i3, j, arrayList2);
                        return;
                    }
                    try {
                        jv6 jv6Var = new jv6();
                        jv6 jv6Var2 = new jv6();
                        SQLiteDatabase sQLiteDatabase2 = qs7Var2.b;
                        Locale locale2 = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                int intValue = queryFinalized.intValue(1);
                                int intValue2 = queryFinalized.intValue(2);
                                if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                    ArrayList arrayList3 = (ArrayList) jv6Var.f(longValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        jv6Var.k(longValue, arrayList3);
                                    }
                                    arrayList3.add(Integer.valueOf(intValue));
                                } else {
                                    SparseArray sparseArray = (SparseArray) jv6Var2.f(longValue);
                                    if (sparseArray == null) {
                                        sparseArray = new SparseArray();
                                        jv6Var2.k(longValue, sparseArray);
                                    }
                                    ArrayList arrayList4 = (ArrayList) sparseArray.get(i2);
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                        sparseArray.put(i2, arrayList4);
                                    }
                                    arrayList4.add(Integer.valueOf(intValue));
                                }
                            } catch (Exception e6) {
                                e = e6;
                                sQLiteCursor2 = queryFinalized;
                                qs7Var2.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                sQLiteCursor3 = queryFinalized;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        int m = jv6Var.m();
                        for (int i17 = 0; i17 < m; i17++) {
                            qs7Var2.W0(i3, jv6Var.j(i17), (ArrayList) jv6Var.n(i17));
                        }
                        int m2 = jv6Var2.m();
                        while (r10 < m2) {
                            qs7Var2.C(jv6Var2.j(r10), (SparseArray) jv6Var2.n(r10));
                            r10++;
                        }
                        return;
                    } catch (Exception e7) {
                        e = e7;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
                break;
        }
    }

    public /* synthetic */ w90(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ w90(xl6 xl6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = xl6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ w90(i57 i57Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = i57Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ w90(qs7 qs7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = qs7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}

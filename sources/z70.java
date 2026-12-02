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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z70 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z70(int i, int i2, long j, pj7 pj7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = pj7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:134:0x0229, code lost:
    
        if (r12 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0138, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0136, code lost:
    
        if (r6 == 16) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0253  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        no3 f0;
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
        switch (b) {
            case 0:
                int i5 = AutoMessageHeardReceiver.a;
                zg7.s1(((k5) obj2).a).h4((TLRPC.User) obj, true, false);
                zg7 s1 = zg7.s1(i4);
                long j2 = this.d;
                int i6 = this.e;
                s1.q3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                zg7.s1(i4).A3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                zg7.s1(((k5) obj2).a).Z3((TLRPC.Chat) obj, true);
                zg7 s12 = zg7.s1(i4);
                long j3 = this.d;
                int i8 = this.e;
                s12.q3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                zg7.s1(i4).A3(j3, 0L);
                return;
            case 2:
                sc6 sc6Var = (sc6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = sc6Var.q;
                boolean z = false;
                sc6Var.u = false;
                if (i4 != sc6Var.r || sc6Var.d == null || fArr == null) {
                    return;
                }
                int i9 = 0;
                while (true) {
                    int[] iArr = DictationLid.j;
                    if (i9 >= iArr.length) {
                        i9 = -1;
                    } else if (iArr[i9] <= i3) {
                        i9++;
                    }
                }
                sc6Var.s = i9;
                if (i9 < 0) {
                    sc6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                mp3 l = DictationLid.l(DictationLid.h(i3), fArr);
                no3 no3Var = (no3) sc6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = sc6Var.a;
                wt2.w(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(l);
                sb.append(" (");
                sb.append(no3Var);
                sb.append(")");
                ve4.b(sb.toString());
                if (l != null) {
                    String str = l.a;
                    if (!l.c || (f0 = DictationAsr.f0(str, no3Var, false)) == null) {
                        return;
                    }
                    lo3 lo3Var = (lo3) f0.b;
                    int max = Math.max(0, i3 - sc6Var.o);
                    sc6Var.o = Math.max(sc6Var.o, i3);
                    if (lo3Var == ((lo3) no3Var.b) && ((String) f0.c).equals((String) no3Var.c)) {
                        sc6Var.v = true;
                        if (!str.equals(sc6Var.k)) {
                            sc6Var.l = 0;
                        }
                        sc6Var.k = str;
                        sc6Var.l = Math.min(30000, sc6Var.l + max);
                        sc6Var.m = null;
                        sc6Var.n = 0;
                        return;
                    }
                    if (!sc6Var.v || l.b >= 0.8f) {
                        if (!str.equals(sc6Var.m)) {
                            sc6Var.m = str;
                            sc6Var.n = 0;
                        }
                        int min = Math.min(30000, sc6Var.n + max);
                        sc6Var.n = min;
                        if (min < sc6Var.l / 4) {
                            StringBuilder m = dn9.m(i10, "Dictation: live captions ", ": staying in ");
                            m.append(sc6Var.k);
                            m.append(" (");
                            m.append(sc6Var.l);
                            m.append(" ms), ");
                            m.append(sc6Var.m);
                            m.append(" has ");
                            m.append(sc6Var.n);
                            m.append(" ms");
                            ve4.b(m.toString());
                            return;
                        }
                        if (!DictationAsr.D(lo3Var)) {
                            ol.d3(new qc6(f0, (byte) 0));
                            return;
                        }
                        ro3 c = ro3.c(f0, sc6Var);
                        if (c != null) {
                            sc6Var.v = true;
                            sc6Var.k = str;
                            sc6Var.l = sc6Var.n;
                            sc6Var.m = null;
                            sc6Var.n = 0;
                            StringBuilder m2 = dn9.m(i10, "Dictation: live captions ", ": replaying ");
                            m2.append(byteArrayOutputStream.size() / 32);
                            m2.append(" ms in ");
                            m2.append(f0);
                            ve4.b(m2.toString());
                            ro3 ro3Var = sc6Var.d;
                            long j4 = ro3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                ro3Var.c = 0L;
                                DictationAsr.Z((lo3) ro3Var.e);
                            }
                            sc6Var.d = c;
                            sc6Var.h = 0;
                            sc6Var.g = 0;
                            int i11 = sc6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            ro3 ro3Var2 = sc6Var.d;
                            int length = byteArray.length;
                            long j5 = ro3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                ro3Var2.b(nativeSessionPush);
                            }
                            if (sc6Var.w != i11 || sc6Var.j.isEmpty()) {
                                return;
                            }
                            sc6Var.j = "";
                            ol.d3(new h71((Object) sc6Var, sc6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                hw6 hw6Var = (hw6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast2 = hw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i3);
                        executeFast2.step();
                        executeFast2.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast3 = hw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.requery();
                    int i12 = 4;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        i12 += ((TLRPC.TL_messages_stickerSet) arrayList.get(i13)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i12);
                    nativeByteBuffer.writeInt32(arrayList.size());
                    while (r11 < arrayList.size()) {
                        ((TLRPC.TL_messages_stickerSet) arrayList.get(r11)).serializeToStream(nativeByteBuffer);
                        r11++;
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
                    ve4.g(e, true);
                    return;
                }
            case 4:
                pj7 pj7Var = (pj7) obj2;
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = pj7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        try {
                            pj7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            pj7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            pj7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        pj7Var.b.commitTransaction();
                        throw th;
                    }
                    try {
                        executeFast.requery();
                        executeFast.bindInteger(1, tL_forumTopic2.totalMessagesCount);
                        executeFast.bindLong(2, j6);
                        executeFast.bindLong(3, pj7Var.u0(4, j6) ? uh3.n(tL_forumTopic2.from_id) : tL_forumTopic2.id);
                        executeFast.step();
                        executeFast.dispose();
                        break;
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        pj7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        pj7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        pj7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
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
                        r11 = tL_forumTopic.pinned ? tL_forumTopic.pinnedOrder + 1 : 0;
                        if ((i14 & 8) != 0) {
                            tL_forumTopic.closed = tL_forumTopic2.closed;
                        }
                        if ((i14 & 32) != 0) {
                            tL_forumTopic.hidden = tL_forumTopic2.hidden;
                        }
                        SQLitePreparedStatement executeFast4 = pj7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        try {
                            pj7Var.b.beginTransaction();
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_forumTopic.getObjectSize());
                            tL_forumTopic.serializeToStream(nativeByteBuffer2);
                            executeFast4.bindByteBuffer(1, nativeByteBuffer2);
                            executeFast4.bindInteger(2, r11);
                            executeFast4.bindInteger(3, tL_forumTopic.hidden ? 1 : 0);
                            executeFast4.bindInteger(4, i3);
                            executeFast4.bindLong(5, j6);
                            executeFast4.bindLong(6, tL_forumTopic.id);
                            executeFast4.step();
                            nativeByteBuffer2.reuse();
                            ol.d3(new ub7((Object) pj7Var, j6, (Object) tL_forumTopic2, i14, (byte) 10));
                            executeFast = executeFast4;
                            break;
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            pj7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            pj7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            pj7Var.b.commitTransaction();
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    pj7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    pj7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    pj7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                pj7 pj7Var2 = (pj7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                try {
                    if (j != 0) {
                        pj7Var2.T0(i3, j, arrayList2);
                        return;
                    }
                    try {
                        am6 am6Var = new am6();
                        am6 am6Var2 = new am6();
                        SQLiteDatabase sQLiteDatabase2 = pj7Var2.b;
                        Locale locale2 = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                int intValue = queryFinalized.intValue(1);
                                int intValue2 = queryFinalized.intValue(2);
                                if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                    ArrayList arrayList3 = (ArrayList) am6Var.f(longValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        am6Var.k(longValue, arrayList3);
                                    }
                                    arrayList3.add(Integer.valueOf(intValue));
                                } else {
                                    SparseArray sparseArray = (SparseArray) am6Var2.f(longValue);
                                    if (sparseArray == null) {
                                        sparseArray = new SparseArray();
                                        am6Var2.k(longValue, sparseArray);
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
                                pj7Var2.p(e, true);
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
                        int m3 = am6Var.m();
                        for (int i17 = 0; i17 < m3; i17++) {
                            pj7Var2.T0(i3, am6Var.j(i17), (ArrayList) am6Var.n(i17));
                        }
                        int m4 = am6Var2.m();
                        while (r11 < m4) {
                            pj7Var2.C(am6Var2.j(r11), (SparseArray) am6Var2.n(r11));
                            r11++;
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

    public /* synthetic */ z70(k5 k5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = k5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ z70(sc6 sc6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = sc6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ z70(hw6 hw6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = hw6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ z70(pj7 pj7Var, int i, TLRPC.TL_forumTopic tL_forumTopic, long j, int i2) {
        this.a = (byte) 4;
        this.b = pj7Var;
        this.c = i;
        this.f = tL_forumTopic;
        this.d = j;
        this.e = i2;
    }
}

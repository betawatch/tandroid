// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class z96 implements Runnable {
    public final /* synthetic */ byte a = 3;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z96(int i, int i2, long j, hg7 hg7Var, ArrayList arrayList) {
        this.e = hg7Var;
        this.d = j;
        this.f = arrayList;
        this.b = i;
        this.c = i2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(15:68|(8:172|173|175|176|(1:178)(1:183)|179|180|(3:182|114|115))(1:70)|71|72|73|74|(3:153|154|(7:156|78|(1:151)(21:82|(1:84)|85|(2:87|(1:89))|90|(1:92)|93|(1:95)|96|(1:98)|99|(1:101)|128|129|130|(1:132)|133|134|135|136|137)|(1:139)|113|114|115))(1:76)|77|78|(0)|151|(0)|113|114|115) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0261, code lost:
    
        r8.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0266, code lost:
    
        r1.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0250, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x024e, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x0259, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x025a, code lost:
    
        r2 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0254, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x0256, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x0257, code lost:
    
        r2 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x0252, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x024a  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        qg2 z0;
        String nativeSessionPush;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement executeFast;
        SQLiteDatabase sQLiteDatabase;
        hg7 hg7Var;
        NativeByteBuffer byteBufferValue;
        int intValue;
        xvb a;
        int i;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        sQLitePreparedStatement = null;
        int i2 = this.b;
        long j = this.d;
        int i3 = this.c;
        Object obj = this.f;
        Object obj2 = this.e;
        byte b2 = 1;
        switch (b) {
            case 0:
                ba6 ba6Var = (ba6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = ba6Var.q;
                boolean z = false;
                ba6Var.u = false;
                if (i2 != ba6Var.r || ba6Var.d == null || fArr == null) {
                    return;
                }
                int i4 = 0;
                while (true) {
                    int[] iArr = DictationLid.m;
                    if (i4 >= iArr.length) {
                        i4 = -1;
                    } else if (iArr[i4] <= i3) {
                        i4++;
                    }
                }
                ba6Var.s = i4;
                if (i4 < 0) {
                    ba6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                ao3 n = DictationLid.n(DictationLid.i(i3), fArr);
                qg2 qg2Var = (qg2) ba6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i5 = ba6Var.a;
                sr2.v(sb, i5, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(n);
                sb.append(" (");
                sb.append(qg2Var);
                sb.append(")");
                xc4.b(sb.toString());
                if (n != null) {
                    String str = n.a;
                    if (!n.c || (z0 = DictationAsr.z0(str, qg2Var, false)) == null) {
                        return;
                    }
                    int max = Math.max(0, i3 - ba6Var.o);
                    ba6Var.o = Math.max(ba6Var.o, i3);
                    if (z0.K(qg2Var)) {
                        ba6Var.v = true;
                        if (!str.equals(ba6Var.k)) {
                            ba6Var.l = 0;
                        }
                        ba6Var.k = str;
                        ba6Var.l = Math.min(30000, ba6Var.l + max);
                        ba6Var.m = null;
                        ba6Var.n = 0;
                        return;
                    }
                    if (!ba6Var.v || n.b >= 0.8f) {
                        if (!str.equals(ba6Var.m)) {
                            ba6Var.m = str;
                            ba6Var.n = 0;
                        }
                        int min = Math.min(30000, ba6Var.n + max);
                        ba6Var.n = min;
                        if (min < ba6Var.l / 4) {
                            StringBuilder m = dja.m(i5, "Dictation: live captions ", ": staying in ");
                            m.append(ba6Var.k);
                            m.append(" (");
                            m.append(ba6Var.l);
                            m.append(" ms), ");
                            m.append(ba6Var.m);
                            m.append(" has ");
                            m.append(ba6Var.n);
                            m.append(" ms");
                            xc4.b(m.toString());
                            return;
                        }
                        if (!DictationAsr.R((ym3) z0.b)) {
                            pm.h3(new lm3(z0, b2));
                            return;
                        }
                        dn3 c = dn3.c(z0, ba6Var);
                        if (c != null) {
                            ba6Var.v = true;
                            ba6Var.k = str;
                            ba6Var.l = ba6Var.n;
                            ba6Var.m = null;
                            ba6Var.n = 0;
                            StringBuilder m2 = dja.m(i5, "Dictation: live captions ", ": replaying ");
                            m2.append(byteArrayOutputStream.size() / 32);
                            m2.append(" ms in ");
                            m2.append(z0);
                            xc4.b(m2.toString());
                            dn3 dn3Var = ba6Var.d;
                            long j2 = dn3Var.c;
                            if (j2 != 0) {
                                DictationAsr.nativeSessionFree(j2);
                                dn3Var.c = 0L;
                                DictationAsr.s0((ym3) dn3Var.e);
                            }
                            ba6Var.d = c;
                            ba6Var.h = 0;
                            ba6Var.g = 0;
                            int i6 = ba6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            dn3 dn3Var2 = ba6Var.d;
                            int length = byteArray.length;
                            long j3 = dn3Var2.c;
                            if (j3 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j3, byteArray, 0, length);
                                dn3Var2.b(nativeSessionPush);
                            }
                            if (ba6Var.w != i6 || ba6Var.j.isEmpty()) {
                                return;
                            }
                            ba6Var.j = "";
                            pm.h3(new k71((Object) ba6Var, ba6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 1:
                ut6 ut6Var = (ut6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast2 = ut6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i3);
                        executeFast2.step();
                        executeFast2.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast3 = ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.requery();
                    int i7 = 4;
                    for (int i8 = 0; i8 < arrayList.size(); i8++) {
                        i7 += ((jpd) arrayList.get(i8)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i7);
                    nativeByteBuffer.writeInt32(arrayList.size());
                    while (r7 < arrayList.size()) {
                        ((jpd) arrayList.get(r7)).serializeToStream(nativeByteBuffer);
                        r7++;
                    }
                    executeFast3.bindInteger(1, i2 + 1);
                    executeFast3.bindByteBuffer(2, nativeByteBuffer);
                    executeFast3.bindInteger(3, i3);
                    executeFast3.bindLong(4, j);
                    executeFast3.step();
                    nativeByteBuffer.reuse();
                    executeFast3.dispose();
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 2:
                hg7 hg7Var2 = (hg7) obj2;
                xvb xvbVar = (xvb) obj;
                int i9 = this.b;
                int i10 = i9 & 16;
                long j4 = this.d;
                if (i10 != 0) {
                    try {
                        executeFast = hg7Var2.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor = null;
                        hg7Var = hg7Var2;
                        try {
                            hg7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            sQLiteDatabase = hg7Var.b;
                            sQLiteDatabase.commitTransaction();
                            return;
                        } catch (Throwable th) {
                            th = th;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            hg7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = null;
                        hg7Var = hg7Var2;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        hg7Var.b.commitTransaction();
                        throw th;
                    }
                    try {
                        executeFast.requery();
                        executeFast.bindInteger(1, xvbVar.totalMessagesCount);
                        executeFast.bindLong(2, j4);
                        executeFast.bindLong(3, hg7Var2.w0(4, j4) ? pth.n(xvbVar.from_id) : xvbVar.id);
                        executeFast.step();
                        executeFast.dispose();
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = null;
                        hg7Var = hg7Var2;
                        sQLitePreparedStatement = executeFast;
                        hg7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        sQLiteDatabase = hg7Var.b;
                        sQLiteDatabase.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                        hg7Var = hg7Var2;
                        sQLitePreparedStatement = executeFast;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        hg7Var.b.commitTransaction();
                        throw th;
                    }
                    if (i9 == 16) {
                        executeFast.dispose();
                        sQLiteDatabase = hg7Var2.b;
                        sQLiteDatabase.commitTransaction();
                        return;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase2 = hg7Var2.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase2.queryFinalized("SELECT data, edit_date FROM topics WHERE did = " + j4 + " AND topic_id = " + xvbVar.id, new Object[0]);
                if (sQLiteCursor.next()) {
                    try {
                        byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        intValue = sQLiteCursor.intValue(1);
                    } catch (Exception e4) {
                        e = e4;
                        sQLitePreparedStatement = executeFast;
                        hg7Var = hg7Var2;
                        hg7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        sQLiteDatabase = hg7Var.b;
                        sQLiteDatabase.commitTransaction();
                        return;
                    } catch (Throwable th4) {
                        th = th4;
                        sQLitePreparedStatement = executeFast;
                        hg7Var = hg7Var2;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        hg7Var.b.commitTransaction();
                        throw th;
                    }
                    if (byteBufferValue != null) {
                        a = xvb.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                        byteBufferValue.reuse();
                        sQLiteCursor.dispose();
                        if (a != null || (intValue != 0 && intValue > i3)) {
                            hg7Var = hg7Var2;
                        } else {
                            if ((i9 & 1) != 0) {
                                a.title = xvbVar.title;
                            }
                            if ((i9 & 2) != 0) {
                                a.icon_emoji_id = xvbVar.icon_emoji_id;
                                a.flags |= 1;
                                int i11 = xvbVar.icon_color;
                                if (i11 != 0) {
                                    a.icon_color = i11;
                                }
                            }
                            if ((i9 & 4) != 0) {
                                a.pinned = xvbVar.pinned;
                                a.pinnedOrder = xvbVar.pinnedOrder;
                            }
                            r7 = a.pinned ? a.pinnedOrder + 1 : 0;
                            if ((i9 & 8) != 0) {
                                a.closed = xvbVar.closed;
                            }
                            if ((i9 & 32) != 0) {
                                a.hidden = xvbVar.hidden;
                            }
                            SQLitePreparedStatement executeFast4 = hg7Var2.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                            try {
                                hg7Var2.b.beginTransaction();
                                if (a.peer == null) {
                                    a.peer = a.from_id;
                                }
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(a.getObjectSize());
                                a.serializeToStream(nativeByteBuffer2);
                                executeFast4.bindByteBuffer(1, nativeByteBuffer2);
                                executeFast4.bindInteger(2, r7);
                                executeFast4.bindInteger(3, a.hidden ? 1 : 0);
                                executeFast4.bindInteger(4, i3);
                                executeFast4.bindLong(5, j4);
                                executeFast4.bindLong(6, a.id);
                                executeFast4.step();
                                nativeByteBuffer2.reuse();
                                hg7Var = hg7Var2;
                            } catch (Exception e5) {
                                e = e5;
                                hg7Var = hg7Var2;
                            } catch (Throwable th5) {
                                th = th5;
                                hg7Var = hg7Var2;
                            }
                            try {
                                pm.h3(new o87((Object) hg7Var, j4, (Object) xvbVar, i9, (byte) 12));
                                executeFast = executeFast4;
                            } catch (Exception e6) {
                                e = e6;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = executeFast4;
                                hg7Var.p(e, true);
                                if (sQLitePreparedStatement != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                sQLiteDatabase = hg7Var.b;
                                sQLiteDatabase.commitTransaction();
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = executeFast4;
                                if (sQLitePreparedStatement != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                hg7Var.b.commitTransaction();
                                throw th;
                            }
                        }
                        if (executeFast != null) {
                            executeFast.dispose();
                        }
                        sQLiteDatabase = hg7Var.b;
                        sQLiteDatabase.commitTransaction();
                        return;
                    }
                } else {
                    intValue = 0;
                }
                a = null;
                sQLiteCursor.dispose();
                if (a != null) {
                }
                hg7Var = hg7Var2;
                if (executeFast != null) {
                }
                sQLiteDatabase = hg7Var.b;
                sQLiteDatabase.commitTransaction();
                return;
            default:
                hg7 hg7Var3 = (hg7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                try {
                    if (j != 0) {
                        hg7Var3.Y0(i3, j, arrayList2);
                        return;
                    }
                    try {
                        xj6 xj6Var = new xj6();
                        xj6 xj6Var2 = new xj6();
                        SQLiteDatabase sQLiteDatabase3 = hg7Var3.b;
                        Locale locale2 = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase3.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                int intValue2 = queryFinalized.intValue(1);
                                int intValue3 = queryFinalized.intValue(2);
                                if (intValue3 <= 0 || intValue3 == Integer.MAX_VALUE || i2 == 0 || (i = intValue3 + i2) < i3) {
                                    ArrayList arrayList3 = (ArrayList) xj6Var.f(longValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        xj6Var.k(longValue, arrayList3);
                                    }
                                    arrayList3.add(Integer.valueOf(intValue2));
                                } else {
                                    SparseArray sparseArray = (SparseArray) xj6Var2.f(longValue);
                                    if (sparseArray == null) {
                                        sparseArray = new SparseArray();
                                        xj6Var2.k(longValue, sparseArray);
                                    }
                                    ArrayList arrayList4 = (ArrayList) sparseArray.get(i);
                                    if (arrayList4 == null) {
                                        arrayList4 = new ArrayList();
                                        sparseArray.put(i, arrayList4);
                                    }
                                    arrayList4.add(Integer.valueOf(intValue2));
                                }
                            } catch (Exception e7) {
                                e = e7;
                                sQLiteCursor2 = queryFinalized;
                                hg7Var3.p(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                sQLiteCursor3 = queryFinalized;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        int m3 = xj6Var.m();
                        for (int i12 = 0; i12 < m3; i12++) {
                            hg7Var3.Y0(i3, xj6Var.j(i12), (ArrayList) xj6Var.n(i12));
                        }
                        int m4 = xj6Var2.m();
                        while (r7 < m4) {
                            hg7Var3.D(xj6Var2.j(r7), (SparseArray) xj6Var2.n(r7));
                            r7++;
                        }
                        return;
                    } catch (Exception e8) {
                        e = e8;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
                break;
        }
    }

    public /* synthetic */ z96(ba6 ba6Var, int i, float[] fArr, int i2, long j) {
        this.e = ba6Var;
        this.b = i;
        this.f = fArr;
        this.c = i2;
        this.d = j;
    }

    public /* synthetic */ z96(ut6 ut6Var, ArrayList arrayList, int i, int i2, long j) {
        this.e = ut6Var;
        this.f = arrayList;
        this.b = i;
        this.c = i2;
        this.d = j;
    }

    public /* synthetic */ z96(hg7 hg7Var, int i, xvb xvbVar, long j, int i2) {
        this.e = hg7Var;
        this.b = i;
        this.f = xvbVar;
        this.d = j;
        this.c = i2;
    }
}

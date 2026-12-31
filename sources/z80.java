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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.Dictation.DictationLid;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class z80 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ z80(int i, int i2, long j, wi7 wi7Var, ArrayList arrayList) {
        this.a = (byte) 5;
        this.b = wi7Var;
        this.d = j;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0234, code lost:
    
        if (r12 != null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:138:0x0139, code lost:
    
        r12.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0137, code lost:
    
        if (r6 == 16) goto L59;
     */
    /* JADX WARN: Removed duplicated region for block: B:110:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x025e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oh2 A0;
        String nativeSessionPush;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement executeFast;
        fyb fybVar;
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
                gg7.w1(((l5) obj2).a).n4((s8d) obj, true, false);
                gg7 w1 = gg7.w1(i4);
                long j2 = this.d;
                int i6 = this.e;
                w1.u3(j2, i6, i6, 0, false, 0L, 0, true, 0);
                gg7.w1(i4).E3(j2, 0L);
                return;
            case 1:
                int i7 = AutoMessageHeardReceiver.a;
                gg7.w1(((l5) obj2).a).f4(true, (iqb) obj);
                gg7 w12 = gg7.w1(i4);
                long j3 = this.d;
                int i8 = this.e;
                w12.u3(j3, i8, i8, 0, false, 0L, 0, true, 0);
                gg7.w1(i4).E3(j3, 0L);
                return;
            case 2:
                dc6 dc6Var = (dc6) obj2;
                float[] fArr = (float[]) obj;
                ByteArrayOutputStream byteArrayOutputStream = dc6Var.q;
                boolean z = false;
                dc6Var.u = false;
                if (i4 != dc6Var.r || dc6Var.d == null || fArr == null) {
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
                dc6Var.s = i9;
                if (i9 < 0) {
                    dc6Var.p.reset();
                    byteArrayOutputStream.reset();
                }
                jp3 n = DictationLid.n(DictationLid.i(i3), fArr);
                oh2 oh2Var = (oh2) dc6Var.d.d;
                StringBuilder sb = new StringBuilder("Dictation: live captions ");
                int i10 = dc6Var.a;
                os2.w(sb, i10, ": tinylid ", i3, " ms speech in ");
                sb.append(j);
                sb.append(" ms: ");
                sb.append(n);
                sb.append(" (");
                sb.append(oh2Var);
                sb.append(")");
                qe4.b(sb.toString());
                if (n != null) {
                    String str = n.a;
                    if (!n.c || (A0 = DictationAsr.A0(str, oh2Var, false)) == null) {
                        return;
                    }
                    io3 io3Var = (io3) A0.b;
                    int max = Math.max(0, i3 - dc6Var.o);
                    dc6Var.o = Math.max(dc6Var.o, i3);
                    if (io3Var == ((io3) oh2Var.b) && ((String) A0.c).equals((String) oh2Var.c)) {
                        dc6Var.v = true;
                        if (!str.equals(dc6Var.k)) {
                            dc6Var.l = 0;
                        }
                        dc6Var.k = str;
                        dc6Var.l = Math.min(30000, dc6Var.l + max);
                        dc6Var.m = null;
                        dc6Var.n = 0;
                        return;
                    }
                    if (!dc6Var.v || n.b >= 0.8f) {
                        if (!str.equals(dc6Var.m)) {
                            dc6Var.m = str;
                            dc6Var.n = 0;
                        }
                        int min = Math.min(30000, dc6Var.n + max);
                        dc6Var.n = min;
                        if (min < dc6Var.l / 4) {
                            StringBuilder n2 = loa.n(i10, "Dictation: live captions ", ": staying in ");
                            n2.append(dc6Var.k);
                            n2.append(" (");
                            n2.append(dc6Var.l);
                            n2.append(" ms), ");
                            n2.append(dc6Var.m);
                            n2.append(" has ");
                            n2.append(dc6Var.n);
                            n2.append(" ms");
                            qe4.b(n2.toString());
                            return;
                        }
                        if (!DictationAsr.S(io3Var)) {
                            pm.h3(new xn3(A0, b2));
                            return;
                        }
                        no3 c = no3.c(A0, dc6Var);
                        if (c != null) {
                            dc6Var.v = true;
                            dc6Var.k = str;
                            dc6Var.l = dc6Var.n;
                            dc6Var.m = null;
                            dc6Var.n = 0;
                            StringBuilder n3 = loa.n(i10, "Dictation: live captions ", ": replaying ");
                            n3.append(byteArrayOutputStream.size() / 32);
                            n3.append(" ms in ");
                            n3.append(A0);
                            qe4.b(n3.toString());
                            no3 no3Var = dc6Var.d;
                            long j4 = no3Var.c;
                            if (j4 != 0) {
                                DictationAsr.nativeSessionFree(j4);
                                no3Var.c = 0L;
                                DictationAsr.s0((io3) no3Var.e);
                            }
                            dc6Var.d = c;
                            dc6Var.h = 0;
                            dc6Var.g = 0;
                            int i11 = dc6Var.w;
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            no3 no3Var2 = dc6Var.d;
                            int length = byteArray.length;
                            long j5 = no3Var2.c;
                            if (j5 != 0) {
                                nativeSessionPush = DictationAsr.nativeSessionPush(j5, byteArray, 0, length);
                                no3Var2.b(nativeSessionPush);
                            }
                            if (dc6Var.w != i11 || dc6Var.j.isEmpty()) {
                                return;
                            }
                            dc6Var.j = "";
                            pm.h3(new q71((Object) dc6Var, dc6Var.f, (Object) "", z, (byte) 2));
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            case 3:
                cw6 cw6Var = (cw6) obj2;
                ArrayList arrayList = (ArrayList) obj;
                try {
                    if (arrayList == null) {
                        SQLitePreparedStatement executeFast2 = cw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_v2 SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindLong(1, i3);
                        executeFast2.step();
                        executeFast2.dispose();
                        return;
                    }
                    SQLitePreparedStatement executeFast3 = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_v2 VALUES(?, ?, ?, ?)");
                    executeFast3.requery();
                    int i12 = 4;
                    for (int i13 = 0; i13 < arrayList.size(); i13++) {
                        i12 += ((dpd) arrayList.get(i13)).getObjectSize();
                    }
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(i12);
                    nativeByteBuffer.writeInt32(arrayList.size());
                    while (r10 < arrayList.size()) {
                        ((dpd) arrayList.get(r10)).serializeToStream(nativeByteBuffer);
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
                    qe4.g(e, true);
                    return;
                }
            case 4:
                wi7 wi7Var = (wi7) obj2;
                fyb fybVar2 = (fyb) obj;
                int i14 = this.c;
                int i15 = i14 & 16;
                long j6 = this.d;
                if (i15 != 0) {
                    try {
                        executeFast = wi7Var.b.executeFast("UPDATE topics SET total_messages_count = ? WHERE did = ? AND topic_id = ?");
                        try {
                            executeFast.requery();
                            executeFast.bindInteger(1, fybVar2.totalMessagesCount);
                            executeFast.bindLong(2, j6);
                            executeFast.bindLong(3, wi7Var.w0(4, j6) ? nth.n(fybVar2.from_id) : fybVar2.id);
                            executeFast.step();
                            executeFast.dispose();
                            break;
                        } catch (Exception e2) {
                            e = e2;
                            sQLiteCursor = null;
                            sQLitePreparedStatement = executeFast;
                            try {
                                wi7Var.p(e, true);
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                wi7Var.b.commitTransaction();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                wi7Var.b.commitTransaction();
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            sQLiteCursor = null;
                            sQLitePreparedStatement = executeFast;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            wi7Var.b.commitTransaction();
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                        sQLiteCursor = null;
                        wi7Var.p(e, true);
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        wi7Var.b.commitTransaction();
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (sQLiteCursor != null) {
                        }
                        wi7Var.b.commitTransaction();
                        throw th;
                    }
                } else {
                    executeFast = null;
                }
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data, edit_date FROM topics WHERE did = " + j6 + " AND topic_id = " + fybVar2.id, new Object[0]);
                try {
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        i = sQLiteCursor.intValue(1);
                        if (byteBufferValue != null) {
                            fybVar = fyb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                            byteBufferValue.reuse();
                        } else {
                            fybVar = null;
                        }
                    } else {
                        fybVar = null;
                        i = 0;
                    }
                    sQLiteCursor.dispose();
                    if (fybVar != null && (i == 0 || i <= i3)) {
                        if ((i14 & 1) != 0) {
                            fybVar.title = fybVar2.title;
                        }
                        if ((i14 & 2) != 0) {
                            fybVar.icon_emoji_id = fybVar2.icon_emoji_id;
                            fybVar.flags |= 1;
                            int i16 = fybVar2.icon_color;
                            if (i16 != 0) {
                                fybVar.icon_color = i16;
                            }
                        }
                        if ((i14 & 4) != 0) {
                            fybVar.pinned = fybVar2.pinned;
                            fybVar.pinnedOrder = fybVar2.pinnedOrder;
                        }
                        r10 = fybVar.pinned ? fybVar.pinnedOrder + 1 : 0;
                        if ((i14 & 8) != 0) {
                            fybVar.closed = fybVar2.closed;
                        }
                        if ((i14 & 32) != 0) {
                            fybVar.hidden = fybVar2.hidden;
                        }
                        SQLitePreparedStatement executeFast4 = wi7Var.b.executeFast("UPDATE topics SET data = ?, pinned = ?, hidden = ?, edit_date = ? WHERE did = ? AND topic_id = ?");
                        try {
                            wi7Var.b.beginTransaction();
                            if (fybVar.peer == null) {
                                fybVar.peer = fybVar.from_id;
                            }
                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(fybVar.getObjectSize());
                            fybVar.serializeToStream(nativeByteBuffer2);
                            executeFast4.bindByteBuffer(1, nativeByteBuffer2);
                            executeFast4.bindInteger(2, r10);
                            executeFast4.bindInteger(3, fybVar.hidden ? 1 : 0);
                            executeFast4.bindInteger(4, i3);
                            executeFast4.bindLong(5, j6);
                            executeFast4.bindLong(6, fybVar.id);
                            executeFast4.step();
                            nativeByteBuffer2.reuse();
                            pm.h3(new bb7((Object) wi7Var, j6, (Object) fybVar2, i14, (byte) 12));
                            executeFast = executeFast4;
                            break;
                        } catch (Exception e4) {
                            e = e4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            wi7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            wi7Var.b.commitTransaction();
                            return;
                        } catch (Throwable th4) {
                            th = th4;
                            sQLitePreparedStatement = executeFast4;
                            sQLiteCursor = null;
                            if (sQLitePreparedStatement != null) {
                            }
                            if (sQLiteCursor != null) {
                            }
                            wi7Var.b.commitTransaction();
                            throw th;
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    sQLitePreparedStatement = executeFast;
                    wi7Var.p(e, true);
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    wi7Var.b.commitTransaction();
                    return;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (sQLiteCursor != null) {
                    }
                    wi7Var.b.commitTransaction();
                    throw th;
                }
                break;
            default:
                wi7 wi7Var2 = (wi7) obj2;
                ArrayList arrayList2 = (ArrayList) obj;
                try {
                    if (j != 0) {
                        wi7Var2.Y0(i3, j, arrayList2);
                        return;
                    }
                    try {
                        bm6 bm6Var = new bm6();
                        bm6 bm6Var2 = new bm6();
                        SQLiteDatabase sQLiteDatabase2 = wi7Var2.b;
                        Locale locale2 = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT uid, mid, ttl FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList2) + ") AND is_channel = 0", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                int intValue = queryFinalized.intValue(1);
                                int intValue2 = queryFinalized.intValue(2);
                                if (intValue2 <= 0 || intValue2 == Integer.MAX_VALUE || i4 == 0 || (i2 = intValue2 + i4) < i3) {
                                    ArrayList arrayList3 = (ArrayList) bm6Var.f(longValue);
                                    if (arrayList3 == null) {
                                        arrayList3 = new ArrayList();
                                        bm6Var.k(longValue, arrayList3);
                                    }
                                    arrayList3.add(Integer.valueOf(intValue));
                                } else {
                                    SparseArray sparseArray = (SparseArray) bm6Var2.f(longValue);
                                    if (sparseArray == null) {
                                        sparseArray = new SparseArray();
                                        bm6Var2.k(longValue, sparseArray);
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
                                wi7Var2.p(e, true);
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
                        int m = bm6Var.m();
                        for (int i17 = 0; i17 < m; i17++) {
                            wi7Var2.Y0(i3, bm6Var.j(i17), (ArrayList) bm6Var.n(i17));
                        }
                        int m2 = bm6Var2.m();
                        while (r10 < m2) {
                            wi7Var2.D(bm6Var2.j(r10), (SparseArray) bm6Var2.n(r10));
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

    public /* synthetic */ z80(l5 l5Var, TLObject tLObject, int i, long j, int i2, byte b) {
        this.a = b;
        this.b = l5Var;
        this.f = tLObject;
        this.c = i;
        this.d = j;
        this.e = i2;
    }

    public /* synthetic */ z80(dc6 dc6Var, int i, float[] fArr, int i2, long j) {
        this.a = (byte) 2;
        this.b = dc6Var;
        this.c = i;
        this.f = fArr;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ z80(cw6 cw6Var, ArrayList arrayList, int i, int i2, long j) {
        this.a = (byte) 3;
        this.b = cw6Var;
        this.f = arrayList;
        this.c = i;
        this.e = i2;
        this.d = j;
    }

    public /* synthetic */ z80(wi7 wi7Var, int i, fyb fybVar, long j, int i2) {
        this.a = (byte) 4;
        this.b = wi7Var;
        this.c = i;
        this.f = fybVar;
        this.d = j;
        this.e = i2;
    }
}

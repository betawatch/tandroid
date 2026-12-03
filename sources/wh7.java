// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class wh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pj7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ String e;

    public /* synthetic */ wh7(pj7 pj7Var, long j, long j2, String str, byte b) {
        this.a = b;
        this.b = pj7Var;
        this.c = j;
        this.d = j2;
        this.e = str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0122, code lost:
    
        if (r12 != 0) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        long j;
        SQLiteCursor sQLiteCursor;
        long j2;
        ?? r5 = 0;
        switch (this.a) {
            case 0:
                pj7 pj7Var = this.b;
                long j3 = this.c;
                long j4 = this.d;
                String str = this.e;
                ArrayList arrayList = new ArrayList();
                SQLiteCursor sQLiteCursor2 = 0;
                sQLiteCursor2 = 0;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = pj7Var.b;
                        Locale locale = Locale.US;
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_v2 WHERE uid = " + j3 + " ORDER BY date DESC LIMIT 20", new Object[0]);
                        while (sQLiteCursor2.next()) {
                            try {
                                int intValue = sQLiteCursor2.intValue(r5);
                                NativeByteBuffer byteBufferValue = sQLiteCursor2.byteBufferValue(1);
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r5), r5);
                                if (TLdeserialize != null) {
                                    j2 = j3;
                                    try {
                                        TLdeserialize.readAttachPath(byteBufferValue, ygc.h(pj7Var.currentAccount).n);
                                    } catch (Exception e) {
                                        e = e;
                                        j = j2;
                                        ve4.g(e, true);
                                        sQLiteCursor = sQLiteCursor2;
                                        break;
                                    }
                                } else {
                                    j2 = j3;
                                }
                                if (vh3.n(TLdeserialize.from_id) == j4) {
                                    TLdeserialize.flags2 |= TLObject.FLAG_12;
                                    TLdeserialize.from_rank = str;
                                    arrayList.add(new Pair(Integer.valueOf(intValue), TLdeserialize));
                                }
                                j3 = j2;
                                r5 = 0;
                            } catch (Exception e2) {
                                e = e2;
                                j2 = j3;
                                j = j2;
                                ve4.g(e, true);
                                sQLiteCursor = sQLiteCursor2;
                            }
                        }
                        j2 = j3;
                        sQLiteCursor2.dispose();
                        int i = 0;
                        while (i < arrayList.size()) {
                            int intValue2 = ((Integer) ((Pair) arrayList.get(i)).first).intValue();
                            TLRPC.Message message = (TLRPC.Message) ((Pair) arrayList.get(i)).second;
                            SQLitePreparedStatement executeFast = pj7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                            executeFast.requery();
                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(message.getObjectSize());
                            u87.r5(message);
                            message.serializeToStream(nativeByteBuffer);
                            executeFast.bindByteBuffer(1, nativeByteBuffer);
                            executeFast.bindInteger(2, intValue2);
                            j = j2;
                            try {
                                executeFast.bindLong(3, j);
                                executeFast.step();
                                executeFast.dispose();
                                nativeByteBuffer.reuse();
                                i++;
                                j2 = j;
                            } catch (Exception e3) {
                                e = e3;
                                ve4.g(e, true);
                                sQLiteCursor = sQLiteCursor2;
                            }
                        }
                        j = j2;
                        sQLiteCursor = sQLiteCursor2;
                    } catch (Exception e4) {
                        e = e4;
                        j = j3;
                    }
                    sQLiteCursor.dispose();
                    if (arrayList.size() > 0) {
                        pl.e3(new wh7(pj7Var, j, j4, str, (byte) 1));
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (sQLiteCursor2 != 0) {
                        sQLiteCursor2.dispose();
                    }
                    throw th;
                }
            default:
                pj7 pj7Var2 = this.b;
                es7.f(pj7Var2.currentAccount).k(2, 0);
                es7.f(pj7Var2.currentAccount).k(es7.Y3, Long.valueOf(-this.c), Long.valueOf(this.d), this.e);
                return;
        }
    }
}

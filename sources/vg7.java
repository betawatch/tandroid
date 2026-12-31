// default package

import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class vg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean[] d;
    public final /* synthetic */ CountDownLatch e;

    public /* synthetic */ vg7(wi7 wi7Var, long j, boolean[] zArr, CountDownLatch countDownLatch, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.c = j;
        this.d = zArr;
        this.e = countDownLatch;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0035, code lost:
    
        if (r1 == null) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0110  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Exception e;
        SQLiteCursor sQLiteCursor;
        lqb lqbVar;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        SQLiteCursor sQLiteCursor2 = null;
        CountDownLatch countDownLatch = this.e;
        boolean[] zArr = this.d;
        long j = this.c;
        wi7 wi7Var = this.b;
        switch (b) {
            case 0:
                try {
                    sQLiteCursor = wi7Var.b.queryFinalized("SELECT info FROM chat_settings_v2 WHERE uid = " + j, new Object[0]);
                    try {
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                lqbVar = null;
                            } else {
                                lqbVar = lqb.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                byteBufferValue.reuse();
                            }
                            sQLiteCursor.dispose();
                            zArr[0] = (lqbVar instanceof mqb) && lqbVar.migrated_from_chat_id != 0;
                            countDownLatch.countDown();
                        } catch (Exception e2) {
                            e = e2;
                            wi7Var.p(e, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            countDownLatch.countDown();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor2 = sQLiteCursor;
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        countDownLatch.countDown();
                        throw th;
                    }
                } catch (Exception e3) {
                    e = e3;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteCursor2 != null) {
                    }
                    countDownLatch.countDown();
                    throw th;
                }
                countDownLatch.countDown();
                return;
            case 1:
                try {
                    try {
                        long e4 = wi7Var.getUserConfig().e();
                        sQLiteCursor2 = wi7Var.b.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + (-j) + " AND out = 0 ORDER BY mid DESC LIMIT 100", new Object[0]);
                        while (true) {
                            if (sQLiteCursor2.next()) {
                                NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                    gac gacVar = TLdeserialize.action;
                                    if ((gacVar instanceof rac) && gacVar.users.contains(Long.valueOf(e4))) {
                                        zArr[0] = true;
                                    }
                                }
                            }
                        }
                        sQLiteCursor2.dispose();
                    } catch (Throwable th3) {
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        countDownLatch.countDown();
                        throw th3;
                    }
                } catch (Exception e5) {
                    wi7Var.p(e5, true);
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                }
                countDownLatch.countDown();
                return;
            default:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wi7Var.b;
                        Locale locale = Locale.US;
                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT random_id FROM randoms_v2 WHERE random_id = " + j, new Object[0]);
                        if (sQLiteCursor2.next()) {
                            zArr[0] = true;
                        }
                    } catch (Exception e6) {
                        wi7Var.p(e6, true);
                        break;
                    }
                    sQLiteCursor2.dispose();
                    countDownLatch.countDown();
                    return;
                } catch (Throwable th4) {
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                    throw th4;
                }
        }
    }
}

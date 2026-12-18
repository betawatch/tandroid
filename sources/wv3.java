// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class wv3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bw3 b;
    public final /* synthetic */ ug7 c;

    public /* synthetic */ wv3(bw3 bw3Var, ug7 ug7Var, byte b) {
        this.a = b;
        this.b = bw3Var;
        this.c = ug7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ug7 ug7Var = this.c;
        bw3 bw3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = bw3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, ug7Var.F0().dc_id);
                    executeFast.bindLong(2, ug7Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    pj4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    bw3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + ug7Var.F0().dc_id + " AND id = " + ug7Var.F0().id).stepThis().dispose();
                    bw3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    pj4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(ug7Var.k.getObjectSize());
                    ug7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = bw3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, ug7Var.F0().dc_id);
                    executeFast2.bindLong(3, ug7Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    pj4.g(e3, true);
                    return;
                }
        }
    }
}

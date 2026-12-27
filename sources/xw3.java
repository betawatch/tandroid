// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cx3 b;
    public final /* synthetic */ vh7 c;

    public /* synthetic */ xw3(cx3 cx3Var, vh7 vh7Var, byte b) {
        this.a = b;
        this.b = cx3Var;
        this.c = vh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        vh7 vh7Var = this.c;
        cx3 cx3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, vh7Var.I0().dc_id);
                    executeFast.bindLong(2, vh7Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    cx3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + vh7Var.I0().dc_id + " AND id = " + vh7Var.I0().id).stepThis().dispose();
                    cx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mk4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vh7Var.k.getObjectSize());
                    vh7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = cx3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, vh7Var.I0().dc_id);
                    executeFast2.bindLong(3, vh7Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    mk4.g(e3, true);
                    return;
                }
        }
    }
}

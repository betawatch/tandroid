// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class ww3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bx3 b;
    public final /* synthetic */ hh7 c;

    public /* synthetic */ ww3(bx3 bx3Var, hh7 hh7Var, byte b) {
        this.a = b;
        this.b = bx3Var;
        this.c = hh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hh7 hh7Var = this.c;
        bx3 bx3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = bx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, hh7Var.I0().dc_id);
                    executeFast.bindLong(2, hh7Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    lk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    bx3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + hh7Var.I0().dc_id + " AND id = " + hh7Var.I0().id).stepThis().dispose();
                    bx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(hh7Var.k.getObjectSize());
                    hh7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = bx3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, hh7Var.I0().dc_id);
                    executeFast2.bindLong(3, hh7Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    lk4.g(e3, true);
                    return;
                }
        }
    }
}

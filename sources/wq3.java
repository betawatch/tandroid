// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class wq3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cr3 b;
    public final /* synthetic */ n57 c;

    public /* synthetic */ wq3(cr3 cr3Var, n57 n57Var, byte b) {
        this.a = b;
        this.b = cr3Var;
        this.c = n57Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        n57 n57Var = this.c;
        cr3 cr3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = cr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, n57Var.I0().dc_id);
                    executeFast.bindLong(2, n57Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    cr3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + n57Var.I0().dc_id + " AND id = " + n57Var.I0().id).stepThis().dispose();
                    cr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(n57Var.k.getObjectSize());
                    n57Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = cr3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, n57Var.I0().dc_id);
                    executeFast2.bindLong(3, n57Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    xc4.g(e3, true);
                    return;
                }
        }
    }
}

// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class veb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xeb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ veb(xeb xebVar, long j, int i, byte b) {
        this.a = b;
        this.b = xebVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        xeb xebVar = this.b;
        switch (b) {
            case 0:
                zk7 zk7Var = xebVar.b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    zk7Var.p(th, true);
                    return;
                }
            default:
                zk7 zk7Var2 = xebVar.b;
                SQLiteDatabase sQLiteDatabase2 = zk7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    zk7Var2.p(th2, true);
                }
        }
    }
}

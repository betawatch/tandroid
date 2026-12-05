// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class vdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ydb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ vdb(ydb ydbVar, long j, int i, byte b) {
        this.a = b;
        this.b = ydbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ydb ydbVar = this.b;
        switch (b) {
            case 0:
                ak7 ak7Var = ydbVar.b;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    ak7Var.p(th, true);
                    return;
                }
            default:
                ak7 ak7Var2 = ydbVar.b;
                SQLiteDatabase sQLiteDatabase2 = ak7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    ak7Var2.p(th2, true);
                }
        }
    }
}

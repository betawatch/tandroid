// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wob implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zob b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ wob(zob zobVar, long j, int i, byte b) {
        this.a = b;
        this.b = zobVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        zob zobVar = this.b;
        switch (b) {
            case 0:
                ms7 ms7Var = zobVar.b;
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    ms7Var.p(th, true);
                    return;
                }
            default:
                ms7 ms7Var2 = zobVar.b;
                SQLiteDatabase sQLiteDatabase2 = ms7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    ms7Var2.p(th2, true);
                }
        }
    }
}

// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class wpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ypb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ wpb(ypb ypbVar, long j, int i, byte b) {
        this.a = b;
        this.b = ypbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ypb ypbVar = this.b;
        switch (b) {
            case 0:
                at7 at7Var = ypbVar.b;
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    at7Var.p(th, true);
                    return;
                }
            default:
                at7 at7Var2 = ypbVar.b;
                SQLiteDatabase sQLiteDatabase2 = at7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    at7Var2.p(th2, true);
                }
        }
    }
}

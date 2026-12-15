// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vkc implements xqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1a b;

    public /* synthetic */ vkc(b1a b1aVar, byte b) {
        this.a = b;
        this.b = b1aVar;
    }

    @Override // xqb
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        b1a b1aVar = this.b;
        switch (b) {
            case 0:
                b1aVar.getClass();
                int i = sl2.e;
                q9d q9dVar = new q9d();
                q9dVar.a = null;
                q9dVar.b = new ArrayList();
                q9dVar.c = null;
                q9dVar.d = "";
                HashMap hashMap = new HashMap();
                a = b1aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) b1a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new fd8(b1aVar, hashMap, q9dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long c = b1aVar.b.c() - b1aVar.d.d;
                a = b1aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(c)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            b1aVar.e(rawQuery.getInt(0), wk6.c, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = a.delete("events", "timestamp_ms < ?", strArr);
                    a.setTransactionSuccessful();
                    a.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
        }
    }
}

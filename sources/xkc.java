// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class xkc implements zqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d1a b;

    public /* synthetic */ xkc(d1a d1aVar, byte b) {
        this.a = b;
        this.b = d1aVar;
    }

    @Override // zqb
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        d1a d1aVar = this.b;
        switch (b) {
            case 0:
                d1aVar.getClass();
                int i = sl2.e;
                s9d s9dVar = new s9d();
                s9dVar.a = null;
                s9dVar.b = new ArrayList();
                s9dVar.c = null;
                s9dVar.d = "";
                HashMap hashMap = new HashMap();
                a = d1aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) d1a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new hd8(d1aVar, hashMap, s9dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long c = d1aVar.b.c() - d1aVar.d.d;
                a = d1aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(c)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            d1aVar.e(rawQuery.getInt(0), yk6.c, rawQuery.getString(1));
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

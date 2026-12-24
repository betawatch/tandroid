// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class xvc implements c1c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ daa b;

    public /* synthetic */ xvc(daa daaVar, byte b) {
        this.a = b;
        this.b = daaVar;
    }

    @Override // c1c
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        daa daaVar = this.b;
        switch (b) {
            case 0:
                daaVar.getClass();
                int i = yn2.e;
                omd omdVar = new omd((byte) 3, false);
                omdVar.b = null;
                omdVar.c = new ArrayList();
                omdVar.d = null;
                omdVar.e = "";
                HashMap hashMap = new HashMap();
                a = daaVar.a();
                a.beginTransaction();
                try {
                    yn2 yn2Var = (yn2) daa.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new kl8(daaVar, hashMap, omdVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return yn2Var;
                } finally {
                }
            default:
                long u = daaVar.b.u() - daaVar.d.d;
                a = daaVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(u)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            daaVar.f(rawQuery.getInt(0), mr6.c, rawQuery.getString(1));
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

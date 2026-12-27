// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import j$.util.Objects;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class x8a implements Closeable {
    public static final ka4 f = new ka4("proto");
    public final eba a;
    public final wn2 b;
    public final wn2 c;
    public final kc0 d;
    public final jd9 e;

    public x8a(wn2 wn2Var, wn2 wn2Var2, kc0 kc0Var, eba ebaVar, jd9 jd9Var) {
        this.a = ebaVar;
        this.b = wn2Var;
        this.c = wn2Var2;
        this.d = kc0Var;
        this.e = jd9Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, ld0 ld0Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(ld0Var.a, String.valueOf(r29.a(ld0Var.c))));
        byte[] bArr = ld0Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    public static String j(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((yc0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object l(Cursor cursor, v8a v8aVar) {
        try {
            return v8aVar.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        eba ebaVar = this.a;
        Objects.requireNonNull(ebaVar);
        wn2 wn2Var = this.c;
        long t = wn2Var.t();
        while (true) {
            try {
                return ebaVar.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (wn2Var.t() >= this.d.c + t) {
                    throw new nzb("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final Object d(v8a v8aVar) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = v8aVar.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, ld0 ld0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, ld0Var);
        if (b == null) {
            return arrayList;
        }
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new ek8((Object) this, (Object) arrayList, (Object) ld0Var, (byte) 9));
        return arrayList;
    }

    public final void f(long j, dr6 dr6Var, String str) {
        d(new hv0((Object) str, (Object) dr6Var, j, (byte) 8));
    }

    public final Object i(ozb ozbVar) {
        SQLiteDatabase a = a();
        wn2 wn2Var = this.c;
        long t = wn2Var.t();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object f2 = ozbVar.f();
                    a.setTransactionSuccessful();
                    return f2;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (wn2Var.t() >= this.d.c + t) {
                    throw new nzb("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}

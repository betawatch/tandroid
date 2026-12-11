// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class zj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zk7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ sk7 d;

    public /* synthetic */ zj7(zk7 zk7Var, long j, sk7 sk7Var, byte b) {
        this.a = b;
        this.b = zk7Var;
        this.c = j;
        this.d = sk7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        final sk7 sk7Var = this.d;
        long j = this.c;
        zk7 zk7Var = this.b;
        Object[] objArr = 0;
        final byte b2 = 1;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = zk7Var.b;
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT COUNT(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                        final int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(0) : 0;
                        sQLiteCursor.dispose();
                        am.f3(new Runnable() { // from class: ej7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                int i = intValue;
                                sk7 sk7Var2 = sk7Var;
                                switch (b3) {
                                    case 0:
                                        sk7Var2.a(i);
                                        break;
                                    default:
                                        sk7Var2.a(i);
                                        break;
                                }
                            }
                        });
                    } catch (Exception e) {
                        zk7Var.p(e, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        if (zk7Var.K.f(j) == null) {
                            sQLiteCursor = zk7Var.b.queryFinalized("SELECT folder_id FROM dialogs WHERE did = ?", Long.valueOf(j));
                            r7 = sQLiteCursor.next() ? sQLiteCursor.intValue(0) : -1;
                            sQLiteCursor.dispose();
                        }
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        am.f3(new Runnable() { // from class: ej7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr2;
                                int i = r2;
                                sk7 sk7Var2 = sk7Var;
                                switch (b3) {
                                    case 0:
                                        sk7Var2.a(i);
                                        break;
                                    default:
                                        sk7Var2.a(i);
                                        break;
                                }
                            }
                        });
                        if (sQLiteCursor == null) {
                            return;
                        }
                    } catch (Exception e2) {
                        zk7Var.p(e2, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
        }
    }
}

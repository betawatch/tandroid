// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class xh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wi7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ pi7 d;

    public /* synthetic */ xh7(wi7 wi7Var, long j, pi7 pi7Var, byte b) {
        this.a = b;
        this.b = wi7Var;
        this.c = j;
        this.d = pi7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        final pi7 pi7Var = this.d;
        long j = this.c;
        wi7 wi7Var = this.b;
        Object[] objArr = 0;
        final byte b2 = 1;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wi7Var.b;
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT COUNT(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                        final int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(0) : 0;
                        sQLiteCursor.dispose();
                        pm.h3(new Runnable() { // from class: ah7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                int i = intValue;
                                pi7 pi7Var2 = pi7Var;
                                switch (b3) {
                                    case 0:
                                        pi7Var2.a(i);
                                        break;
                                    default:
                                        pi7Var2.a(i);
                                        break;
                                }
                            }
                        });
                    } catch (Exception e) {
                        wi7Var.p(e, true);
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
                        if (wi7Var.N.f(j) == null) {
                            sQLiteCursor = wi7Var.b.queryFinalized("SELECT folder_id FROM dialogs WHERE did = ?", Long.valueOf(j));
                            r7 = sQLiteCursor.next() ? sQLiteCursor.intValue(0) : -1;
                            sQLiteCursor.dispose();
                        }
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        pm.h3(new Runnable() { // from class: ah7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr2;
                                int i = r2;
                                pi7 pi7Var2 = pi7Var;
                                switch (b3) {
                                    case 0:
                                        pi7Var2.a(i);
                                        break;
                                    default:
                                        pi7Var2.a(i);
                                        break;
                                }
                            }
                        });
                        if (sQLiteCursor == null) {
                            return;
                        }
                    } catch (Exception e2) {
                        wi7Var.p(e2, true);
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

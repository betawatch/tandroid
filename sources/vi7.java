// default package

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class vi7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak7 b;
    public final /* synthetic */ int c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ vi7(ak7 ak7Var, ArrayList arrayList, int i) {
        this.a = (byte) 2;
        this.b = ak7Var;
        this.d = arrayList;
        this.c = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:149:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0139  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Exception e;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement executeFast;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement executeFast2;
        byte b = this.a;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r2 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r2 = null;
        r2 = null;
        r2 = null;
        SQLiteCursor sQLiteCursor = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        int i = 0;
        ArrayList arrayList = this.d;
        int i2 = this.c;
        ak7 ak7Var = this.b;
        switch (b) {
            case 0:
                try {
                    if (i2 == 1) {
                        try {
                            ak7Var.b.executeFast("DELETE FROM wallpapers2 WHERE num >= -1").stepThis().dispose();
                        } catch (Exception e2) {
                            e = e2;
                            ak7Var.p(e, true);
                            sQLiteDatabase = ak7Var.b;
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.commitTransaction();
                            }
                            if (sQLitePreparedStatement4 == null) {
                                sQLitePreparedStatement4.dispose();
                                return;
                            }
                            return;
                        }
                    }
                    ak7Var.b.beginTransaction();
                    SQLiteDatabase sQLiteDatabase2 = ak7Var.b;
                    executeFast = i2 != 0 ? sQLiteDatabase2.executeFast("REPLACE INTO wallpapers2 VALUES(?, ?, ?)") : sQLiteDatabase2.executeFast("UPDATE wallpapers2 SET data = ? WHERE uid = ?");
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    int size = arrayList.size();
                    while (i < size) {
                        TLRPC.WallPaper wallPaper = (TLRPC.WallPaper) arrayList.get(i);
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(wallPaper.getObjectSize());
                        wallPaper.serializeToStream(nativeByteBuffer);
                        if (i2 != 0) {
                            executeFast.bindLong(1, wallPaper.id);
                            executeFast.bindByteBuffer(2, nativeByteBuffer);
                            if (i2 < 0) {
                                executeFast.bindInteger(3, i2);
                            } else {
                                executeFast.bindInteger(3, i2 == 2 ? -1 : i);
                            }
                        } else {
                            executeFast.bindByteBuffer(1, nativeByteBuffer);
                            executeFast.bindLong(2, wallPaper.id);
                        }
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        i++;
                    }
                    executeFast.dispose();
                    ak7Var.b.commitTransaction();
                    SQLiteDatabase sQLiteDatabase3 = ak7Var.b;
                    if (sQLiteDatabase3 != null) {
                        sQLiteDatabase3.commitTransaction();
                        return;
                    }
                    return;
                } catch (Exception e3) {
                    sQLitePreparedStatement4 = executeFast;
                    e = e3;
                    ak7Var.p(e, true);
                    sQLiteDatabase = ak7Var.b;
                    if (sQLiteDatabase != null) {
                    }
                    if (sQLitePreparedStatement4 == null) {
                    }
                } catch (Throwable th2) {
                    sQLitePreparedStatement2 = executeFast;
                    th = th2;
                    SQLiteDatabase sQLiteDatabase4 = ak7Var.b;
                    if (sQLiteDatabase4 != null) {
                        sQLiteDatabase4.commitTransaction();
                    }
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th;
                }
            case 1:
                try {
                    ak7Var.b.beginTransaction();
                    ak7Var.b.executeFast("DELETE FROM shortcut_widget WHERE id = " + i2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = ak7Var.b.executeFast("REPLACE INTO shortcut_widget VALUES(?, ?, ?)");
                    if (arrayList.isEmpty()) {
                        executeFast3.requery();
                        executeFast3.bindInteger(1, i2);
                        executeFast3.bindLong(2, -1L);
                        executeFast3.bindInteger(3, 0);
                        executeFast3.step();
                    } else {
                        int size2 = arrayList.size();
                        while (i < size2) {
                            long j = ((zj7) arrayList.get(i)).a;
                            executeFast3.requery();
                            executeFast3.bindInteger(1, i2);
                            executeFast3.bindLong(2, j);
                            executeFast3.bindInteger(3, i);
                            executeFast3.step();
                            i++;
                        }
                    }
                    executeFast3.dispose();
                    ak7Var.b.commitTransaction();
                    return;
                } catch (Exception e4) {
                    ak7Var.p(e4, true);
                    return;
                }
            case 2:
                try {
                    try {
                        ArrayList arrayList2 = new ArrayList();
                        SQLiteDatabase sQLiteDatabase5 = ak7Var.b;
                        Locale locale = Locale.US;
                        try {
                            SQLiteCursor queryFinalized = sQLiteDatabase5.queryFinalized("SELECT did, folder_id FROM dialogs WHERE pinned > 0 AND did NOT IN (" + TextUtils.join(",", arrayList) + ")", new Object[0]);
                            while (queryFinalized.next()) {
                                try {
                                    long longValue = queryFinalized.longValue(0);
                                    if (queryFinalized.intValue(1) == i2 && !uh3.B(longValue) && !uh3.C(longValue)) {
                                        arrayList2.add(Long.valueOf(queryFinalized.longValue(0)));
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    sQLiteCursor = queryFinalized;
                                    sQLitePreparedStatement = null;
                                } catch (Throwable th3) {
                                    th = th3;
                                    sQLiteCursor = queryFinalized;
                                    sQLitePreparedStatement = null;
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                            queryFinalized.dispose();
                            if (arrayList2.isEmpty()) {
                                return;
                            }
                            sQLitePreparedStatement = ak7Var.b.executeFast("UPDATE dialogs SET pinned = ? WHERE did = ?");
                            for (int i3 = 0; i3 < arrayList2.size(); i3++) {
                                try {
                                    try {
                                        long longValue2 = ((Long) arrayList2.get(i3)).longValue();
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindInteger(1, 0);
                                        sQLitePreparedStatement.bindLong(2, longValue2);
                                        sQLitePreparedStatement.step();
                                    } catch (Exception e6) {
                                        e = e6;
                                        ak7Var.p(e, true);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        if (sQLitePreparedStatement == null) {
                                            sQLitePreparedStatement.dispose();
                                            return;
                                        }
                                        return;
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    throw th;
                                }
                            }
                            sQLitePreparedStatement.dispose();
                            return;
                        } catch (Exception e7) {
                            e = e7;
                            sQLitePreparedStatement = null;
                            ak7Var.p(e, true);
                            if (sQLiteCursor != null) {
                            }
                            if (sQLitePreparedStatement == null) {
                            }
                        }
                    } catch (Exception e8) {
                        e = e8;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
                break;
            default:
                try {
                    try {
                        ak7Var.b.beginTransaction();
                        ak7Var.b.executeFast("DELETE FROM dialog_filter_cache WHERE filter_id = " + i2).stepThis().dispose();
                        executeFast2 = ak7Var.b.executeFast("REPLACE INTO dialog_filter_cache VALUES(?, ?, ?)");
                    } catch (Exception e9) {
                        e = e9;
                    }
                } catch (Throwable th6) {
                    th = th6;
                }
                try {
                    int size3 = arrayList.size();
                    while (i < size3) {
                        Pair pair = (Pair) arrayList.get(i);
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i2);
                        executeFast2.bindLong(2, ((Long) pair.first).longValue());
                        executeFast2.bindInteger(3, ((Integer) pair.second).intValue());
                        executeFast2.step();
                        i++;
                    }
                    executeFast2.dispose();
                    ak7Var.b.commitTransaction();
                    return;
                } catch (Exception e10) {
                    e = e10;
                    sQLitePreparedStatement3 = executeFast2;
                    ak7Var.p(e, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement3 = executeFast2;
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                    }
                    throw th;
                }
        }
    }

    public /* synthetic */ vi7(ak7 ak7Var, int i, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ak7Var;
        this.c = i;
        this.d = arrayList;
    }
}

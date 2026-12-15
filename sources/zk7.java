// default package

import android.os.SystemClock;
import android.util.SparseArray;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class zk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl7 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ zk7(zl7 zl7Var, boolean z, byte b) {
        this.a = b;
        this.b = zl7Var;
        this.c = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01b4 A[Catch: Exception -> 0x0241, all -> 0x0263, TryCatch #8 {Exception -> 0x0241, blocks: (B:82:0x0198, B:84:0x019c, B:86:0x01bd, B:88:0x01c3, B:90:0x01cf, B:92:0x01f1, B:93:0x01f3, B:95:0x01f7, B:96:0x01f9, B:97:0x01fc, B:100:0x0202, B:103:0x020d, B:105:0x0213, B:107:0x0219, B:108:0x021d, B:111:0x023d, B:120:0x01b4), top: B:81:0x0198, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0141 A[Catch: all -> 0x0186, TRY_LEAVE, TryCatch #4 {all -> 0x0186, blocks: (B:65:0x0131, B:67:0x0141), top: B:64:0x0131 }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019c A[Catch: Exception -> 0x0241, all -> 0x0263, TryCatch #8 {Exception -> 0x0241, blocks: (B:82:0x0198, B:84:0x019c, B:86:0x01bd, B:88:0x01c3, B:90:0x01cf, B:92:0x01f1, B:93:0x01f3, B:95:0x01f7, B:96:0x01f9, B:97:0x01fc, B:100:0x0202, B:103:0x020d, B:105:0x0213, B:107:0x0219, B:108:0x021d, B:111:0x023d, B:120:0x01b4), top: B:81:0x0198, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c3 A[Catch: Exception -> 0x0241, all -> 0x0263, TryCatch #8 {Exception -> 0x0241, blocks: (B:82:0x0198, B:84:0x019c, B:86:0x01bd, B:88:0x01c3, B:90:0x01cf, B:92:0x01f1, B:93:0x01f3, B:95:0x01f7, B:96:0x01f9, B:97:0x01fc, B:100:0x0202, B:103:0x020d, B:105:0x0213, B:107:0x0219, B:108:0x021d, B:111:0x023d, B:120:0x01b4), top: B:81:0x0198, outer: #2 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        int i;
        int i2;
        int i3;
        int i4;
        HashMap hashMap;
        SQLiteCursor queryFinalized;
        SQLiteCursor queryFinalized2;
        boolean next;
        switch (this.a) {
            case 0:
                zl7 zl7Var = this.b;
                boolean z = this.c;
                int i5 = 6;
                try {
                    queryFinalized2 = zl7Var.b.queryFinalized("SELECT name FROM sqlite_master WHERE type='table' AND name='user_contacts_v6'", new Object[0]);
                    try {
                        next = queryFinalized2.next();
                        queryFinalized2.dispose();
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor = queryFinalized2;
                        try {
                            zl7Var.p(th, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            try {
                                sQLiteCursor = zl7Var.b.queryFinalized("SELECT COUNT(key) FROM user_contacts_v7 WHERE 1", new Object[0]);
                                if (sQLiteCursor.next()) {
                                }
                                sQLiteCursor.dispose();
                            } catch (Throwable th2) {
                                th = th2;
                                i = 0;
                                i2 = 0;
                            }
                            hashMap = new HashMap(i3);
                            try {
                                try {
                                    SQLiteDatabase sQLiteDatabase = zl7Var.b;
                                    if (i4 == 0) {
                                    }
                                    sQLiteCursor = queryFinalized;
                                    while (sQLiteCursor.next()) {
                                    }
                                    sQLiteCursor.dispose();
                                } catch (Throwable th3) {
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    throw th3;
                                }
                            } catch (Exception e) {
                                hashMap.clear();
                                zl7Var.p(e, true);
                            }
                            zl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                            return;
                        } finally {
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = null;
                }
                if (next) {
                    SQLiteCursor queryFinalized3 = zl7Var.b.queryFinalized("SELECT COUNT(uid) FROM user_contacts_v6 WHERE 1", new Object[0]);
                    int min = queryFinalized3.next() ? Math.min(5000, queryFinalized3.intValue(0)) : 16;
                    queryFinalized3.dispose();
                    SparseArray sparseArray = new SparseArray(min);
                    queryFinalized2 = zl7Var.b.queryFinalized("SELECT us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v6 as us LEFT JOIN user_phones_v6 as up ON us.uid = up.uid WHERE 1", new Object[0]);
                    while (queryFinalized2.next()) {
                        int intValue = queryFinalized2.intValue(0);
                        yx2 yx2Var = (yx2) sparseArray.get(intValue);
                        if (yx2Var == null) {
                            yx2Var = new yx2();
                            yx2Var.i = queryFinalized2.stringValue(1);
                            yx2Var.j = queryFinalized2.stringValue(2);
                            yx2Var.l = queryFinalized2.intValue(i5);
                            if (yx2Var.i == null) {
                                yx2Var.i = "";
                            }
                            if (yx2Var.j == null) {
                                yx2Var.j = "";
                            }
                            yx2Var.a = intValue;
                            sparseArray.put(intValue, yx2Var);
                        }
                        String stringValue = queryFinalized2.stringValue(3);
                        if (stringValue != null) {
                            yx2Var.e.add(stringValue);
                            String stringValue2 = queryFinalized2.stringValue(4);
                            if (stringValue2 == null) {
                                continue;
                            } else {
                                if (stringValue2.length() == 8 && stringValue.length() != 8) {
                                    stringValue2 = vf8.i(stringValue, false);
                                }
                                yx2Var.g.add(stringValue2);
                                yx2Var.h.add(Integer.valueOf(queryFinalized2.intValue(5)));
                                yx2Var.f.add("");
                                if (sparseArray.size() == 5000) {
                                    queryFinalized2.dispose();
                                    by2 contactsController = zl7Var.getContactsController();
                                    contactsController.getClass();
                                    Utilities.e.b(new kc2(contactsController, sparseArray, (byte) 29));
                                    return;
                                }
                                i5 = 6;
                            }
                        }
                    }
                    queryFinalized2.dispose();
                    by2 contactsController2 = zl7Var.getContactsController();
                    contactsController2.getClass();
                    Utilities.e.b(new kc2(contactsController2, sparseArray, (byte) 29));
                    return;
                }
                sQLiteCursor = null;
                sQLiteCursor = zl7Var.b.queryFinalized("SELECT COUNT(key) FROM user_contacts_v7 WHERE 1", new Object[0]);
                if (sQLiteCursor.next()) {
                    i4 = 0;
                    i = 0;
                    i3 = 16;
                } else {
                    i = sQLiteCursor.intValue(0);
                    try {
                        int min2 = Math.min(5000, i);
                        int i6 = i > 5000 ? i - 5000 : 0;
                        try {
                            if (o21.a) {
                                bg4.b(zl7Var.currentAccount + " current cached contacts count = " + i);
                            }
                            i4 = i6;
                            i3 = min2;
                        } catch (Throwable th5) {
                            th = th5;
                            i2 = i6;
                            i3 = min2;
                            try {
                                zl7Var.p(th, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                i4 = i2;
                                hashMap = new HashMap(i3);
                                SQLiteDatabase sQLiteDatabase2 = zl7Var.b;
                                if (i4 == 0) {
                                }
                                sQLiteCursor = queryFinalized;
                                while (sQLiteCursor.next()) {
                                }
                                sQLiteCursor.dispose();
                                zl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                                return;
                            } finally {
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i2 = 0;
                        i3 = 16;
                        zl7Var.p(th, true);
                        if (sQLiteCursor != null) {
                        }
                        i4 = i2;
                        hashMap = new HashMap(i3);
                        SQLiteDatabase sQLiteDatabase22 = zl7Var.b;
                        if (i4 == 0) {
                        }
                        sQLiteCursor = queryFinalized;
                        while (sQLiteCursor.next()) {
                        }
                        sQLiteCursor.dispose();
                        zl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                        return;
                    }
                }
                sQLiteCursor.dispose();
                hashMap = new HashMap(i3);
                SQLiteDatabase sQLiteDatabase222 = zl7Var.b;
                if (i4 == 0) {
                    queryFinalized = sQLiteDatabase222.queryFinalized("SELECT us.key, us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v7 as us LEFT JOIN user_phones_v7 as up ON us.key = up.key WHERE 1 LIMIT 0," + i, new Object[0]);
                } else {
                    queryFinalized = sQLiteDatabase222.queryFinalized("SELECT us.key, us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v7 as us LEFT JOIN user_phones_v7 as up ON us.key = up.key WHERE 1", new Object[0]);
                }
                sQLiteCursor = queryFinalized;
                while (sQLiteCursor.next()) {
                    String stringValue3 = sQLiteCursor.stringValue(0);
                    yx2 yx2Var2 = (yx2) hashMap.get(stringValue3);
                    if (yx2Var2 == null) {
                        yx2Var2 = new yx2();
                        yx2Var2.a = sQLiteCursor.intValue(1);
                        yx2Var2.i = sQLiteCursor.stringValue(2);
                        yx2Var2.j = sQLiteCursor.stringValue(3);
                        yx2Var2.l = sQLiteCursor.intValue(7);
                        if (yx2Var2.i == null) {
                            yx2Var2.i = "";
                        }
                        if (yx2Var2.j == null) {
                            yx2Var2.j = "";
                        }
                        hashMap.put(stringValue3, yx2Var2);
                    }
                    String stringValue4 = sQLiteCursor.stringValue(4);
                    if (stringValue4 != null) {
                        yx2Var2.e.add(stringValue4);
                        String stringValue5 = sQLiteCursor.stringValue(5);
                        if (stringValue5 == null) {
                            continue;
                        } else {
                            if (stringValue5.length() == 8 && stringValue4.length() != 8) {
                                stringValue5 = vf8.i(stringValue4, false);
                            }
                            yx2Var2.g.add(stringValue5);
                            yx2Var2.h.add(Integer.valueOf(sQLiteCursor.intValue(6)));
                            yx2Var2.f.add("");
                            if (hashMap.size() == 5000) {
                                sQLiteCursor.dispose();
                                zl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                                return;
                            }
                        }
                    }
                }
                sQLiteCursor.dispose();
                zl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                return;
            case 1:
                zl7 zl7Var2 = this.b;
                boolean z2 = this.c;
                zl7Var2.q(true);
                zl7Var2.Z0(1);
                if (z2) {
                    Utilities.d.b(new xj7(zl7Var2, (byte) 11));
                    return;
                }
                return;
            default:
                zl7 zl7Var3 = this.b;
                boolean z3 = this.c;
                zl7Var3.a0 = false;
                if (!z3) {
                    zl7Var3.I1(60000L);
                    return;
                } else {
                    zl7Var3.b0 = SystemClock.elapsedRealtime();
                    zl7Var3.I1(0L);
                    return;
                }
        }
    }
}

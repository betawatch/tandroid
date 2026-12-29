// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class wk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ wk7(cn7 cn7Var, boolean z, ArrayList arrayList) {
        this.a = (byte) 2;
        this.b = cn7Var;
        this.d = z;
        this.c = arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:103:? A[RETURN, SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Exception e;
        SQLiteDatabase sQLiteDatabase;
        byte b = this.a;
        int i = 0;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        ArrayList arrayList = this.c;
        boolean z = this.d;
        cn7 cn7Var = this.b;
        switch (b) {
            case 0:
                cn7Var.getClass();
                try {
                    try {
                        if (z) {
                            cn7Var.b.beginTransaction();
                            SQLitePreparedStatement executeFast = cn7Var.b.executeFast("UPDATE users SET status = ? WHERE uid = ?");
                            try {
                                int size = arrayList.size();
                                for (int i2 = 0; i2 < size; i2++) {
                                    k2d k2dVar = (k2d) arrayList.get(i2);
                                    executeFast.requery();
                                    h3d h3dVar = k2dVar.status;
                                    if (h3dVar != null) {
                                        executeFast.bindInteger(1, h3dVar.expires);
                                    } else {
                                        executeFast.bindInteger(1, 0);
                                    }
                                    executeFast.bindLong(2, k2dVar.id);
                                    executeFast.step();
                                }
                                executeFast.dispose();
                                cn7Var.b.commitTransaction();
                            } catch (Exception e2) {
                                e = e2;
                                sQLitePreparedStatement = executeFast;
                                cn7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLitePreparedStatement = executeFast;
                                SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } else {
                            ArrayList arrayList2 = new ArrayList();
                            sp6 sp6Var = new sp6();
                            int size2 = arrayList.size();
                            for (int i3 = 0; i3 < size2; i3++) {
                                k2d k2dVar2 = (k2d) arrayList.get(i3);
                                arrayList2.add(Long.valueOf(k2dVar2.id));
                                sp6Var.k(k2dVar2.id, k2dVar2);
                            }
                            ArrayList arrayList3 = new ArrayList();
                            cn7Var.o0(arrayList2, arrayList3, false);
                            int size3 = arrayList3.size();
                            while (i < size3) {
                                k2d k2dVar3 = (k2d) arrayList3.get(i);
                                k2d k2dVar4 = (k2d) sp6Var.f(k2dVar3.id);
                                if (k2dVar4 != null) {
                                    if (k2dVar4.first_name == null || k2dVar4.last_name == null) {
                                        TLRPC.UserProfilePhoto userProfilePhoto = k2dVar4.photo;
                                        if (userProfilePhoto != null) {
                                            k2dVar3.photo = userProfilePhoto;
                                        } else {
                                            String str = k2dVar4.phone;
                                            if (str != null) {
                                                k2dVar3.phone = str;
                                            }
                                        }
                                    } else {
                                        if (!faf.y(k2dVar3)) {
                                            k2dVar3.first_name = k2dVar4.first_name;
                                            k2dVar3.last_name = k2dVar4.last_name;
                                        }
                                        k2dVar3.username = k2dVar4.username;
                                    }
                                }
                                i++;
                            }
                            if (!arrayList3.isEmpty()) {
                                cn7Var.b.beginTransaction();
                                cn7Var.u1(arrayList3);
                                cn7Var.b.commitTransaction();
                            }
                        }
                        SQLiteDatabase sQLiteDatabase4 = cn7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                            return;
                        }
                        return;
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            case 1:
                cn7Var.m1(arrayList, z);
                return;
            default:
                try {
                    if (z) {
                        try {
                            cn7Var.b.executeFast("DELETE FROM contacts WHERE 1").stepThis().dispose();
                        } catch (Exception e4) {
                            e = e4;
                            cn7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            sQLiteDatabase = cn7Var.b;
                            if (sQLiteDatabase == null) {
                                return;
                            }
                            sQLiteDatabase.commitTransaction();
                            return;
                        }
                    }
                    cn7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = cn7Var.b.executeFast("REPLACE INTO contacts VALUES(?, ?)");
                    while (i < arrayList.size()) {
                        try {
                            zzb zzbVar = (zzb) arrayList.get(i);
                            executeFast2.requery();
                            executeFast2.bindLong(1, zzbVar.user_id);
                            executeFast2.bindInteger(2, zzbVar.mutual ? 1 : 0);
                            executeFast2.step();
                            i++;
                        } catch (Exception e5) {
                            sQLitePreparedStatement = executeFast2;
                            e = e5;
                            cn7Var.p(e, true);
                            if (sQLitePreparedStatement != null) {
                            }
                            sQLiteDatabase = cn7Var.b;
                            if (sQLiteDatabase == null) {
                            }
                            sQLiteDatabase.commitTransaction();
                            return;
                        } catch (Throwable th3) {
                            sQLitePreparedStatement = executeFast2;
                            th = th3;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            SQLiteDatabase sQLiteDatabase5 = cn7Var.b;
                            if (sQLiteDatabase5 != null) {
                                sQLiteDatabase5.commitTransaction();
                            }
                            throw th;
                        }
                    }
                    executeFast2.dispose();
                    cn7Var.b.commitTransaction();
                    sQLiteDatabase = cn7Var.b;
                    if (sQLiteDatabase == null) {
                        return;
                    }
                    sQLiteDatabase.commitTransaction();
                    return;
                } catch (Throwable th4) {
                    th = th4;
                }
        }
    }

    public /* synthetic */ wk7(cn7 cn7Var, ArrayList arrayList, boolean z, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.c = arrayList;
        this.d = z;
    }
}

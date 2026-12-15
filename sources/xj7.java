// default package

import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class xj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zl7 b;

    public /* synthetic */ xj7(zl7 zl7Var, byte b) {
        this.a = b;
        this.b = zl7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:320:0x06e5, code lost:
    
        if (r10 != null) goto L332;
     */
    /* JADX WARN: Code restructure failed: missing block: B:388:0x078f, code lost:
    
        if (r4 != null) goto L385;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:296:0x06b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:364:0x0761 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:414:0x0679 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v100, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r0v104, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v18 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z2;
        boolean z3;
        ?? r10;
        SQLitePreparedStatement sQLitePreparedStatement3;
        Throwable th;
        SQLitePreparedStatement sQLitePreparedStatement4;
        String message;
        SQLitePreparedStatement sQLitePreparedStatement5;
        SQLitePreparedStatement sQLitePreparedStatement6;
        String str;
        long intValue;
        SQLiteCursor queryFinalized;
        byte b = 3;
        SQLiteCursor sQLiteCursor = null;
        int i = 0;
        ?? r12 = 1;
        switch (this.a) {
            case 0:
                zl7 zl7Var = this.b;
                zl7Var.X = null;
                if (zl7Var.b == null || zl7Var.c == null || zl7Var.Z || !zl7Var.getMessagesController().q3) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    String[][] strArr = zl7.s0;
                    if (i2 >= 4) {
                        return;
                    }
                    String str2 = strArr[i2][0];
                    try {
                        if (zl7Var.q0(str2)) {
                            try {
                                zl7Var.X0(str2);
                            } catch (Exception e) {
                                e = e;
                                z = r12;
                                bg4.g(e, z);
                                return;
                            }
                        } else {
                            if (zl7Var.a0) {
                                return;
                            }
                            byte b2 = 20;
                            if (zl7Var.Y >= 20) {
                                StringBuilder p = ct8.p("deferred index ", str2, " given up for this launch after ");
                                p.append(zl7Var.Y);
                                p.append(" attempts");
                                bg4.b(p.toString());
                                return;
                            }
                            if (!zl7Var.j()) {
                                zl7Var.I1(60000L);
                                return;
                            }
                            if (zl7Var.c != null && zl7Var.c0 < b && (zl7Var.b0 == 0 || SystemClock.elapsedRealtime() - zl7Var.b0 >= 60000)) {
                                long length = zl7Var.c.length();
                                try {
                                    ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    activityManager.getMemoryInfo(memoryInfo);
                                    if (length >= 67108864 && length <= memoryInfo.availMem / 2 && zl7.t0.compareAndSet(false, r12)) {
                                        zl7Var.a0 = r12;
                                        zl7Var.c0 += r12;
                                        ?? thread = new Thread(new hw6((Object) zl7Var, (Object) zl7Var.c, length, (byte) 14), "deferredIndexPrewarm_" + zl7Var.currentAccount);
                                        thread.setPriority(r12);
                                        thread.start();
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    bg4.g(th2, r12);
                                }
                            }
                            if (!zl7.t0.compareAndSet(false, r12)) {
                                zl7Var.I1(20000L);
                                return;
                            }
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            StringBuilder p2 = ct8.p("deferred index ", str2, " build started, db size ");
                            p2.append(zl7Var.c.length());
                            p2.append(", attempts before = ");
                            o40.q(zl7Var.Y, p2);
                            try {
                                sQLiteDatabase = new SQLiteDatabase(zl7Var.c.getPath());
                                try {
                                    sQLiteDatabase.interrupt();
                                    int tryTransactionState = zl7Var.b.tryTransactionState();
                                    zl7Var.b.setInterruptOnBusy(sQLiteDatabase);
                                    if (tryTransactionState != 0) {
                                        throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                                    }
                                    try {
                                        sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                        synchronized (zl7Var.V) {
                                            try {
                                                zl7Var.W = sQLiteDatabase;
                                            } finally {
                                            }
                                        }
                                        Thread thread2 = new Thread(new af7(zl7Var, sQLiteDatabase, b2), "deferredIndexWatchdog_" + zl7Var.currentAccount);
                                        try {
                                            thread2.setPriority(5);
                                            thread2.start();
                                            int i3 = 0;
                                            while (true) {
                                                String[] strArr2 = zl7.s0[i2];
                                                if (i3 <= strArr2.length) {
                                                    if (i3 == 0) {
                                                        str = "BEGIN IMMEDIATE";
                                                    } else if (i3 < strArr2.length) {
                                                        str = strArr2[i3];
                                                    } else {
                                                        if (zl7Var.b.tryTransactionState() != 0) {
                                                            throw new SQLiteException("interrupted: the app's connection started a transaction");
                                                        }
                                                        str = "COMMIT";
                                                    }
                                                    sQLitePreparedStatement2 = sQLiteDatabase.executeFast(str);
                                                    try {
                                                        int step = sQLitePreparedStatement2.step();
                                                        sQLitePreparedStatement2.dispose();
                                                        if (step < 0) {
                                                            throw new SQLiteException("database is locked");
                                                        }
                                                        i3++;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        try {
                                                            message = th.getMessage();
                                                            try {
                                                                if (message != null) {
                                                                    try {
                                                                        if (message.contains("interrupt")) {
                                                                            z3 = r12;
                                                                            StringBuilder sb = new StringBuilder();
                                                                            sb.append("deferred index ");
                                                                            sb.append(str2);
                                                                            sb.append(" not built after ");
                                                                            sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                            sb.append("ms: ");
                                                                            sb.append(message);
                                                                            bg4.b(sb.toString());
                                                                            synchronized (zl7Var.V) {
                                                                                zl7Var.W = null;
                                                                            }
                                                                            if (r10 != 0) {
                                                                                r10.interrupt();
                                                                            }
                                                                            if (sQLitePreparedStatement3 != null) {
                                                                                sQLitePreparedStatement3.dispose();
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                for (int i4 = 0; i4 < 20; i4++) {
                                                                                    try {
                                                                                        sQLitePreparedStatement5 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                                        try {
                                                                                            sQLitePreparedStatement5.step();
                                                                                        } catch (Throwable th4) {
                                                                                            th = th4;
                                                                                            try {
                                                                                                String message2 = th.getMessage();
                                                                                                if (message2 != null && message2.contains("no transaction")) {
                                                                                                    break;
                                                                                                } else {
                                                                                                    if (sQLitePreparedStatement5 != null) {
                                                                                                        sQLitePreparedStatement5.dispose();
                                                                                                    }
                                                                                                }
                                                                                            } finally {
                                                                                                if (sQLitePreparedStatement5 != null) {
                                                                                                    sQLitePreparedStatement5.dispose();
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    } catch (Throwable th5) {
                                                                                        th = th5;
                                                                                        sQLitePreparedStatement5 = null;
                                                                                    }
                                                                                    sQLitePreparedStatement5.dispose();
                                                                                }
                                                                            }
                                                                            try {
                                                                                zl7Var.b.setInterruptOnBusy(null);
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                sQLiteDatabase.close();
                                                                            }
                                                                            zl7.t0.set(false);
                                                                            z2 = false;
                                                                            if (!z2) {
                                                                                if (zl7Var.Z) {
                                                                                    return;
                                                                                }
                                                                                int i5 = zl7Var.Y + (z3 ? 1 : 5);
                                                                                zl7Var.Y = i5;
                                                                                zl7Var.I1(Math.min(600000L, i5 * 30000));
                                                                                return;
                                                                            }
                                                                            StringBuilder p3 = ct8.p("deferred index ", str2, " built in ");
                                                                            p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                            p3.append("ms, attempts before = ");
                                                                            p3.append(zl7Var.Y);
                                                                            bg4.b(p3.toString());
                                                                            zl7Var.X0(str2);
                                                                            i2++;
                                                                            b = 3;
                                                                            r12 = 1;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                                        synchronized (zl7Var.V) {
                                                                            zl7Var.W = null;
                                                                        }
                                                                        if (r10 != 0) {
                                                                            r10.interrupt();
                                                                        }
                                                                        if (sQLitePreparedStatement3 != null) {
                                                                            sQLitePreparedStatement3.dispose();
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            for (int i6 = 0; i6 < 20; i6++) {
                                                                                try {
                                                                                    sQLitePreparedStatement4 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                                    try {
                                                                                        sQLitePreparedStatement4.step();
                                                                                    } catch (Throwable th7) {
                                                                                        th = th7;
                                                                                        try {
                                                                                            String message3 = th.getMessage();
                                                                                            if (message3 != null && message3.contains("no transaction")) {
                                                                                                break;
                                                                                            } else {
                                                                                                if (sQLitePreparedStatement4 != null) {
                                                                                                    sQLitePreparedStatement4.dispose();
                                                                                                }
                                                                                            }
                                                                                        } finally {
                                                                                            if (sQLitePreparedStatement4 != null) {
                                                                                                sQLitePreparedStatement4.dispose();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    sQLitePreparedStatement4 = null;
                                                                                }
                                                                                sQLitePreparedStatement4.dispose();
                                                                            }
                                                                        }
                                                                        try {
                                                                            zl7Var.b.setInterruptOnBusy(null);
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            sQLiteDatabase.close();
                                                                        }
                                                                        zl7.t0.set(false);
                                                                        throw th;
                                                                    }
                                                                }
                                                                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                sb.append("ms: ");
                                                                sb.append(message);
                                                                bg4.b(sb.toString());
                                                                synchronized (zl7Var.V) {
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                th = th;
                                                                synchronized (zl7Var.V) {
                                                                }
                                                            }
                                                            z3 = false;
                                                            StringBuilder sb2 = new StringBuilder();
                                                            sb2.append("deferred index ");
                                                            sb2.append(str2);
                                                            sb2.append(" not built after ");
                                                            sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                        }
                                                    }
                                                } else {
                                                    z2 = zl7Var.q0(str2);
                                                    synchronized (zl7Var.V) {
                                                        zl7Var.W = null;
                                                    }
                                                    thread2.interrupt();
                                                    if (!z2) {
                                                        for (int i7 = 0; i7 < 20; i7++) {
                                                            try {
                                                                sQLitePreparedStatement6 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                try {
                                                                    sQLitePreparedStatement6.step();
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    try {
                                                                        String message4 = th.getMessage();
                                                                        if (message4 != null && message4.contains("no transaction")) {
                                                                            break;
                                                                        } else {
                                                                            if (sQLitePreparedStatement6 != null) {
                                                                                sQLitePreparedStatement6.dispose();
                                                                            }
                                                                        }
                                                                    } finally {
                                                                        if (sQLitePreparedStatement6 != null) {
                                                                            sQLitePreparedStatement6.dispose();
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                sQLitePreparedStatement6 = null;
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        zl7Var.b.setInterruptOnBusy(null);
                                                    } catch (Throwable unused3) {
                                                    }
                                                    sQLiteDatabase.close();
                                                    zl7.t0.set(false);
                                                    z3 = false;
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            sQLitePreparedStatement2 = null;
                                            r10 = thread2;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        sQLitePreparedStatement = null;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement;
                                        r10 = sQLitePreparedStatement;
                                        message = th.getMessage();
                                        if (message != null) {
                                        }
                                        z3 = false;
                                        StringBuilder sb22 = new StringBuilder();
                                        sb22.append("deferred index ");
                                        sb22.append(str2);
                                        sb22.append(" not built after ");
                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                        sb22.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                        sb22.append("ms: ");
                                        sb22.append(message);
                                        bg4.b(sb22.toString());
                                        synchronized (zl7Var.V) {
                                        }
                                    }
                                } catch (Throwable th15) {
                                    zl7Var.Z = r12;
                                    throw th15;
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                sQLiteDatabase = null;
                                sQLitePreparedStatement = null;
                            }
                        }
                        i2++;
                        b = 3;
                        r12 = 1;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                    }
                }
                break;
            case 1:
                zl7 zl7Var2 = this.b;
                if (zl7Var2.R) {
                    return;
                }
                zl7Var2.R = true;
                rv7.f(zl7Var2.currentAccount).k(rv7.X4, Boolean.TRUE);
                bm.g3(new xj7(zl7Var2, b), 15000L);
                return;
            case 2:
                zl7 zl7Var3 = this.b;
                try {
                    to6 to6Var = new to6();
                    Map<String, ?> all = lj7.s1(zl7Var3.currentAccount).Z3.getAll();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        if (key.startsWith("notify2_")) {
                            Integer num = (Integer) entry.getValue();
                            if (num.intValue() == 2 || num.intValue() == 3) {
                                String replace = key.replace("notify2_", "");
                                if (num.intValue() == 2) {
                                    intValue = 1;
                                } else {
                                    intValue = ((Integer) all.get("notifyuntil_" + replace)) != null ? (r0.intValue() << 32) | 1 : 1L;
                                }
                                try {
                                    to6Var.k(Long.parseLong(replace), Long.valueOf(intValue));
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        zl7Var3.b.beginTransaction();
                        SQLitePreparedStatement executeFast = zl7Var3.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        while (i < to6Var.m()) {
                            executeFast.requery();
                            executeFast.bindLong(1, to6Var.j(i));
                            executeFast.bindLong(2, ((Long) to6Var.n(i)).longValue());
                            executeFast.step();
                            i++;
                        }
                        executeFast.dispose();
                        zl7Var3.b.commitTransaction();
                        return;
                    } catch (Exception e4) {
                        zl7Var3.p(e4, true);
                        return;
                    }
                } catch (Throwable th17) {
                    zl7Var3.p(th17, true);
                    return;
                }
            case 3:
                zl7 zl7Var4 = this.b;
                zl7Var4.R = false;
                rv7.f(zl7Var4.currentAccount).k(rv7.X4, Boolean.FALSE);
                return;
            case 4:
                zl7 zl7Var5 = this.b;
                try {
                    zl7Var5.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e5) {
                    zl7Var5.p(e5, true);
                }
                int i8 = zl7Var5.currentAccount;
                ConcurrentHashMap concurrentHashMap = nbd.a;
                bm.f3(new ox0(i8, (byte) 18));
                return;
            case 5:
                zl7 zl7Var6 = this.b;
                if (zl7Var6.R) {
                    zl7Var6.R = false;
                    rv7.f(zl7Var6.currentAccount).k(rv7.X4, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                rv7.f(this.b.currentAccount).k(rv7.f5, new Object[0]);
                return;
            case 7:
                zl7 zl7Var7 = this.b;
                zl7Var7.R = true;
                rv7.f(zl7Var7.currentAccount).k(rv7.X4, Boolean.TRUE);
                return;
            case 8:
                zl7 zl7Var8 = this.b;
                zl7Var8.R = false;
                rv7.f(zl7Var8.currentAccount).k(rv7.X4, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e6) {
                    bg4.g(e6, true);
                    return;
                }
            case 10:
                zl7 zl7Var9 = this.b;
                ArrayList arrayList = zl7Var9.getMessagesController().I0;
                int size = arrayList.size();
                while (i < size) {
                    ((qi7) arrayList.get(i)).d = ((qi7) arrayList.get(i)).e;
                    i++;
                }
                zl7Var9.L = zl7Var9.N;
                zl7Var9.M = zl7Var9.O;
                return;
            case 11:
                this.b.getMessagesController().X0();
                return;
            case 12:
                zl7 zl7Var10 = this.b;
                for (int i9 = 0; i9 < 2; i9++) {
                    zl7Var10.getUserConfig().w(i9, 0, 0, 0L, 0L, 0L, 0L);
                    zl7Var10.getUserConfig().y(i9, 0);
                }
                dlc userConfig = zl7Var10.getUserConfig();
                userConfig.j().edit().remove("filtersLoaded").apply();
                userConfig.Q = false;
                dlc userConfig2 = zl7Var10.getUserConfig();
                SharedPreferences.Editor edit = userConfig2.j().edit();
                for (String str3 : userConfig2.j().getAll().keySet()) {
                    if (str3.startsWith("2pinnedDialogsLoaded")) {
                        edit.remove(str3);
                    }
                }
                edit.apply();
                zl7Var10.getNotificationCenter().k(rv7.Q4, new Object[0]);
                zl7Var10.getMediaDataController().H0(false, true, null);
                zl7Var10.getNotificationCenter().k(rv7.y5, new Object[0]);
                zl7Var10.getMessagesController().O1().p();
                return;
            case 13:
                this.b.Z0(1);
                return;
            case 14:
                this.b.x1(true);
                return;
            case 15:
                zl7 zl7Var11 = this.b;
                try {
                    zl7Var11.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e7) {
                    zl7Var11.p(e7, true);
                    return;
                }
            case 16:
                this.b.getNotificationCenter().k(rv7.H1, new Object[0]);
                return;
            case 17:
                zl7 zl7Var12 = this.b;
                try {
                    zl7Var12.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
                    return;
                } catch (Exception e8) {
                    zl7Var12.p(e8, true);
                    return;
                }
            case 18:
                zl7 zl7Var13 = this.b;
                try {
                    zl7Var13.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    zl7Var13.p(e9, true);
                    return;
                }
            case 19:
                zl7 zl7Var14 = this.b;
                zl7Var14.q(true);
                zl7Var14.t();
                zl7Var14.Z0(1);
                bm.f3(new xj7(zl7Var14, (byte) 25));
                return;
            case 20:
                zl7 zl7Var15 = this.b;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i10 = 1;
                try {
                    try {
                        queryFinalized = zl7Var15.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
                    } catch (Throwable th18) {
                        th = th18;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (queryFinalized.next()) {
                        long intValue2 = queryFinalized.intValue(0);
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = intValue2;
                        tL_contact.mutual = queryFinalized.intValue(1) == 1;
                        arrayList2.add(tL_contact);
                        arrayList4.add(Long.valueOf(tL_contact.user_id));
                    }
                    queryFinalized.dispose();
                    if (!arrayList4.isEmpty()) {
                        zl7Var15.m0(arrayList4, arrayList3, false);
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLiteCursor = queryFinalized;
                    arrayList2.clear();
                    arrayList3.clear();
                    zl7Var15.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    by2 contactsController = zl7Var15.getContactsController();
                    contactsController.getClass();
                    bm.f3(new sx2(contactsController, arrayList3, i10, arrayList2, (byte) 0));
                    return;
                } catch (Throwable th19) {
                    th = th19;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
                by2 contactsController2 = zl7Var15.getContactsController();
                contactsController2.getClass();
                bm.f3(new sx2(contactsController2, arrayList3, i10, arrayList2, (byte) 0));
                return;
            case 21:
                zl7 zl7Var16 = this.b;
                if (zl7Var16.X != null || zl7Var16.a0) {
                    return;
                }
                zl7Var16.Y = 0;
                zl7Var16.I1(15000L);
                return;
            case 22:
                zl7 zl7Var17 = this.b;
                ArrayList arrayList5 = zl7Var17.getMessagesController().I0;
                int size2 = arrayList5.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    ((qi7) arrayList5.get(i11)).d = ((qi7) arrayList5.get(i11)).e;
                }
                zl7Var17.L = zl7Var17.N;
                zl7Var17.M = zl7Var17.O;
                rv7 notificationCenter = zl7Var17.getNotificationCenter();
                int i12 = lj7.w5;
                notificationCenter.k(2, 256);
                return;
            case 23:
                this.b.B0();
                return;
            case 24:
                this.b.getMessagesController().F1().a();
                return;
            case 25:
                zl7 zl7Var18 = this.b;
                zl7Var18.getNotificationCenter().k(rv7.y5, new Object[0]);
                zl7Var18.getNotificationCenter().k(rv7.Q4, new Object[0]);
                zl7Var18.getMessagesController().F1().a();
                return;
            case 26:
                this.b.F0();
                return;
            case 27:
                this.b.E0();
                return;
            case 28:
                this.b.getNotificationCenter().k(rv7.y5, new Object[0]);
                return;
            default:
                zl7 zl7Var19 = this.b;
                ArrayList arrayList6 = zl7Var19.getMessagesController().I0;
                int size3 = arrayList6.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((qi7) arrayList6.get(i13)).d = ((qi7) arrayList6.get(i13)).e;
                }
                zl7Var19.L = zl7Var19.N;
                zl7Var19.M = zl7Var19.O;
                rv7 notificationCenter2 = zl7Var19.getNotificationCenter();
                int i14 = lj7.w5;
                notificationCenter2.k(2, 256);
                return;
        }
    }
}

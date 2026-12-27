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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class xq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ at7 b;

    public /* synthetic */ xq7(at7 at7Var, byte b) {
        this.a = b;
        this.b = at7Var;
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
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, byte, int] */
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
                at7 at7Var = this.b;
                at7Var.a0 = null;
                if (at7Var.b == null || at7Var.c == null || at7Var.c0 || !at7Var.getMessagesController().t3) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    String[][] strArr = at7.v0;
                    if (i2 >= 4) {
                        return;
                    }
                    String str2 = strArr[i2][0];
                    try {
                        if (at7Var.r0(str2)) {
                            try {
                                at7Var.Y0(str2);
                            } catch (Exception e) {
                                e = e;
                                z = r12;
                                mk4.g(e, z);
                                return;
                            }
                        } else {
                            if (at7Var.d0) {
                                return;
                            }
                            if (at7Var.b0 >= 20) {
                                StringBuilder p = g19.p("deferred index ", str2, " given up for this launch after ");
                                p.append(at7Var.b0);
                                p.append(" attempts");
                                mk4.b(p.toString());
                                return;
                            }
                            if (!at7Var.j()) {
                                at7Var.J1(60000L);
                                return;
                            }
                            if (at7Var.c != null && at7Var.f0 < b && (at7Var.e0 == 0 || SystemClock.elapsedRealtime() - at7Var.e0 >= 60000)) {
                                long length = at7Var.c.length();
                                try {
                                    ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    activityManager.getMemoryInfo(memoryInfo);
                                    if (length >= 67108864 && length <= memoryInfo.availMem / 2 && at7.w0.compareAndSet(false, r12)) {
                                        at7Var.d0 = r12;
                                        at7Var.f0 += r12;
                                        ?? thread = new Thread(new zo6((Object) at7Var, (Object) at7Var.c, length, (byte) 16), "deferredIndexPrewarm_" + at7Var.currentAccount);
                                        thread.setPriority(r12);
                                        thread.start();
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    mk4.g(th2, r12);
                                }
                            }
                            if (!at7.w0.compareAndSet(false, r12)) {
                                at7Var.J1(20000L);
                                return;
                            }
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            StringBuilder p2 = g19.p("deferred index ", str2, " build started, db size ");
                            p2.append(at7Var.c.length());
                            p2.append(", attempts before = ");
                            w50.q(at7Var.b0, p2);
                            try {
                                sQLiteDatabase = new SQLiteDatabase(at7Var.c.getPath());
                                try {
                                    sQLiteDatabase.interrupt();
                                    int tryTransactionState = at7Var.b.tryTransactionState();
                                    at7Var.b.setInterruptOnBusy(sQLiteDatabase);
                                    if (tryTransactionState != 0) {
                                        throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                                    }
                                    try {
                                        sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                        synchronized (at7Var.Y) {
                                            try {
                                                at7Var.Z = sQLiteDatabase;
                                            } finally {
                                            }
                                        }
                                        Thread thread2 = new Thread(new vq7(at7Var, sQLiteDatabase, r12), "deferredIndexWatchdog_" + at7Var.currentAccount);
                                        try {
                                            thread2.setPriority(5);
                                            thread2.start();
                                            int i3 = 0;
                                            while (true) {
                                                String[] strArr2 = at7.v0[i2];
                                                if (i3 <= strArr2.length) {
                                                    if (i3 == 0) {
                                                        str = "BEGIN IMMEDIATE";
                                                    } else if (i3 < strArr2.length) {
                                                        str = strArr2[i3];
                                                    } else {
                                                        if (at7Var.b.tryTransactionState() != 0) {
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
                                                                            mk4.b(sb.toString());
                                                                            synchronized (at7Var.Y) {
                                                                                at7Var.Z = null;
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
                                                                                at7Var.b.setInterruptOnBusy(null);
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                sQLiteDatabase.close();
                                                                            }
                                                                            at7.w0.set(false);
                                                                            z2 = false;
                                                                            if (!z2) {
                                                                                if (at7Var.c0) {
                                                                                    return;
                                                                                }
                                                                                int i5 = at7Var.b0 + (z3 ? 1 : 5);
                                                                                at7Var.b0 = i5;
                                                                                at7Var.J1(Math.min(600000L, i5 * 30000));
                                                                                return;
                                                                            }
                                                                            StringBuilder p3 = g19.p("deferred index ", str2, " built in ");
                                                                            p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                            p3.append("ms, attempts before = ");
                                                                            p3.append(at7Var.b0);
                                                                            mk4.b(p3.toString());
                                                                            at7Var.Y0(str2);
                                                                            i2++;
                                                                            b = 3;
                                                                            r12 = 1;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        sQLitePreparedStatement3 = sQLitePreparedStatement2;
                                                                        synchronized (at7Var.Y) {
                                                                            at7Var.Z = null;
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
                                                                            at7Var.b.setInterruptOnBusy(null);
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            sQLiteDatabase.close();
                                                                        }
                                                                        at7.w0.set(false);
                                                                        throw th;
                                                                    }
                                                                }
                                                                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                sb.append("ms: ");
                                                                sb.append(message);
                                                                mk4.b(sb.toString());
                                                                synchronized (at7Var.Y) {
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                th = th;
                                                                synchronized (at7Var.Y) {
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
                                                    z2 = at7Var.r0(str2);
                                                    synchronized (at7Var.Y) {
                                                        at7Var.Z = null;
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
                                                        at7Var.b.setInterruptOnBusy(null);
                                                    } catch (Throwable unused3) {
                                                    }
                                                    sQLiteDatabase.close();
                                                    at7.w0.set(false);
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
                                        mk4.b(sb22.toString());
                                        synchronized (at7Var.Y) {
                                        }
                                    }
                                } catch (Throwable th15) {
                                    at7Var.c0 = r12;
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
                at7 at7Var2 = this.b;
                if (at7Var2.U) {
                    return;
                }
                at7Var2.U = true;
                e38.f(at7Var2.currentAccount).k(e38.b5, Boolean.TRUE);
                an.i3(new xq7(at7Var2, b), 15000L);
                return;
            case 2:
                at7 at7Var3 = this.b;
                try {
                    fv6 fv6Var = new fv6();
                    Map<String, ?> all = kq7.w1(at7Var3.currentAccount).c4.getAll();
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
                                    fv6Var.k(Long.parseLong(replace), Long.valueOf(intValue));
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        at7Var3.b.beginTransaction();
                        SQLitePreparedStatement executeFast = at7Var3.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        while (i < fv6Var.m()) {
                            executeFast.requery();
                            executeFast.bindLong(1, fv6Var.j(i));
                            executeFast.bindLong(2, ((Long) fv6Var.n(i)).longValue());
                            executeFast.step();
                            i++;
                        }
                        executeFast.dispose();
                        at7Var3.b.commitTransaction();
                        return;
                    } catch (Exception e4) {
                        at7Var3.p(e4, true);
                        return;
                    }
                } catch (Throwable th17) {
                    at7Var3.p(th17, true);
                    return;
                }
            case 3:
                at7 at7Var4 = this.b;
                at7Var4.U = false;
                e38.f(at7Var4.currentAccount).k(e38.b5, Boolean.FALSE);
                return;
            case 4:
                at7 at7Var5 = this.b;
                try {
                    at7Var5.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e5) {
                    at7Var5.p(e5, true);
                }
                int i8 = at7Var5.currentAccount;
                ConcurrentHashMap concurrentHashMap = v7f.a;
                an.h3(new wy0(i8, (byte) 18));
                return;
            case 5:
                at7 at7Var6 = this.b;
                if (at7Var6.U) {
                    at7Var6.U = false;
                    e38.f(at7Var6.currentAccount).k(e38.b5, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                e38.f(this.b.currentAccount).k(e38.j5, new Object[0]);
                return;
            case 7:
                at7 at7Var7 = this.b;
                at7Var7.U = true;
                e38.f(at7Var7.currentAccount).k(e38.b5, Boolean.TRUE);
                return;
            case 8:
                at7 at7Var8 = this.b;
                at7Var8.U = false;
                e38.f(at7Var8.currentAccount).k(e38.b5, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e6) {
                    mk4.g(e6, true);
                    return;
                }
            case 10:
                at7 at7Var9 = this.b;
                ArrayList arrayList = at7Var9.getMessagesController().L0;
                int size = arrayList.size();
                while (i < size) {
                    ((qp7) arrayList.get(i)).d = ((qp7) arrayList.get(i)).e;
                    i++;
                }
                at7Var9.O = at7Var9.Q;
                at7Var9.P = at7Var9.R;
                return;
            case 11:
                this.b.getMessagesController().Z0();
                return;
            case 12:
                at7 at7Var10 = this.b;
                for (int i9 = 0; i9 < 2; i9++) {
                    at7Var10.getUserConfig().w(i9, 0, 0, 0L, 0L, 0L, 0L);
                    at7Var10.getUserConfig().y(i9, 0);
                }
                mfe userConfig = at7Var10.getUserConfig();
                userConfig.j().edit().remove("filtersLoaded").apply();
                userConfig.T = false;
                mfe userConfig2 = at7Var10.getUserConfig();
                SharedPreferences.Editor edit = userConfig2.j().edit();
                for (String str3 : userConfig2.j().getAll().keySet()) {
                    if (str3.startsWith("2pinnedDialogsLoaded")) {
                        edit.remove(str3);
                    }
                }
                edit.apply();
                at7Var10.getNotificationCenter().k(e38.U4, new Object[0]);
                at7Var10.getMediaDataController().I0(false, true, null);
                at7Var10.getNotificationCenter().k(e38.C5, new Object[0]);
                at7Var10.getMessagesController().S1().p();
                return;
            case 13:
                this.b.a1(1);
                return;
            case 14:
                this.b.y1(true);
                return;
            case 15:
                at7 at7Var11 = this.b;
                try {
                    at7Var11.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e7) {
                    at7Var11.p(e7, true);
                    return;
                }
            case 16:
                this.b.getNotificationCenter().k(e38.H1, new Object[0]);
                return;
            case 17:
                at7 at7Var12 = this.b;
                try {
                    at7Var12.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
                    return;
                } catch (Exception e8) {
                    at7Var12.p(e8, true);
                    return;
                }
            case 18:
                at7 at7Var13 = this.b;
                try {
                    at7Var13.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    at7Var13.p(e9, true);
                    return;
                }
            case 19:
                at7 at7Var14 = this.b;
                at7Var14.q(true);
                at7Var14.t();
                at7Var14.a1(1);
                an.h3(new xq7(at7Var14, (byte) 25));
                return;
            case 20:
                at7 at7Var15 = this.b;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i10 = 1;
                try {
                    try {
                        queryFinalized = at7Var15.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                        at7Var15.n0(arrayList4, arrayList3, false);
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLiteCursor = queryFinalized;
                    arrayList2.clear();
                    arrayList3.clear();
                    at7Var15.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    b03 contactsController = at7Var15.getContactsController();
                    contactsController.getClass();
                    an.h3(new rz2(contactsController, arrayList3, i10, arrayList2, (byte) 0));
                    return;
                } catch (Throwable th19) {
                    th = th19;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
                b03 contactsController2 = at7Var15.getContactsController();
                contactsController2.getClass();
                an.h3(new rz2(contactsController2, arrayList3, i10, arrayList2, (byte) 0));
                return;
            case 21:
                at7 at7Var16 = this.b;
                if (at7Var16.a0 != null || at7Var16.d0) {
                    return;
                }
                at7Var16.b0 = 0;
                at7Var16.J1(15000L);
                return;
            case 22:
                at7 at7Var17 = this.b;
                ArrayList arrayList5 = at7Var17.getMessagesController().L0;
                int size2 = arrayList5.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    ((qp7) arrayList5.get(i11)).d = ((qp7) arrayList5.get(i11)).e;
                }
                at7Var17.O = at7Var17.Q;
                at7Var17.P = at7Var17.R;
                e38 notificationCenter = at7Var17.getNotificationCenter();
                int i12 = kq7.A5;
                notificationCenter.k(2, 256);
                return;
            case 23:
                this.b.C0();
                return;
            case 24:
                this.b.getMessagesController().J1().a();
                return;
            case 25:
                at7 at7Var18 = this.b;
                at7Var18.getNotificationCenter().k(e38.C5, new Object[0]);
                at7Var18.getNotificationCenter().k(e38.U4, new Object[0]);
                at7Var18.getMessagesController().J1().a();
                return;
            case 26:
                this.b.G0();
                return;
            case 27:
                this.b.F0();
                return;
            case 28:
                this.b.getNotificationCenter().k(e38.C5, new Object[0]);
                return;
            default:
                at7 at7Var19 = this.b;
                ArrayList arrayList6 = at7Var19.getMessagesController().L0;
                int size3 = arrayList6.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((qp7) arrayList6.get(i13)).d = ((qp7) arrayList6.get(i13)).e;
                }
                at7Var19.O = at7Var19.Q;
                at7Var19.P = at7Var19.R;
                e38 notificationCenter2 = at7Var19.getNotificationCenter();
                int i14 = kq7.A5;
                notificationCenter2.k(2, 256);
                return;
        }
    }
}

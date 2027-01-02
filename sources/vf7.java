// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class vf7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ vf7(hg7 hg7Var, int i, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3, boolean z, int i2, CountDownLatch countDownLatch) {
        this.e = hg7Var;
        this.b = i;
        this.f = arrayList;
        this.h = arrayList2;
        this.n = arrayList3;
        this.c = z;
        this.d = i2;
        this.r = countDownLatch;
    }

    @Override // java.lang.Runnable
    public final void run() {
        float[] fArr;
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        Object obj4 = this.f;
        int i = this.d;
        boolean z = this.c;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                hg7 hg7Var = (hg7) obj5;
                int i2 = this.b;
                ArrayList arrayList = (ArrayList) obj4;
                ArrayList arrayList2 = (ArrayList) obj3;
                ArrayList arrayList3 = (ArrayList) obj2;
                CountDownLatch countDownLatch = (CountDownLatch) obj;
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        ArrayList arrayList4 = new ArrayList();
                        ArrayList arrayList5 = new ArrayList();
                        SQLiteDatabase sQLiteDatabase = hg7Var.b;
                        Locale locale = Locale.US;
                        SQLiteCursor queryFinalized = sQLiteDatabase.queryFinalized("SELECT did FROM shortcut_widget WHERE id = " + i2 + " ORDER BY ord ASC", new Object[0]);
                        while (queryFinalized.next()) {
                            try {
                                long longValue = queryFinalized.longValue(0);
                                if (longValue != -1) {
                                    arrayList.add(Long.valueOf(longValue));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (pth.D(longValue)) {
                                            arrayList4.add(Long.valueOf(longValue));
                                        } else {
                                            arrayList5.add(Long.valueOf(-longValue));
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor = queryFinalized;
                                hg7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                countDownLatch.countDown();
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                countDownLatch.countDown();
                                throw th;
                            }
                        }
                        queryFinalized.dispose();
                        if (!z && arrayList.isEmpty()) {
                            if (i == 0) {
                                SQLiteCursor queryFinalized2 = hg7Var.b.queryFinalized("SELECT did FROM dialogs WHERE folder_id = 0 ORDER BY pinned DESC, date DESC LIMIT 0,10", new Object[0]);
                                while (queryFinalized2.next()) {
                                    long longValue2 = queryFinalized2.longValue(0);
                                    if (!pth.C(longValue2)) {
                                        arrayList.add(Long.valueOf(longValue2));
                                        if (arrayList2 != null && arrayList3 != null) {
                                            if (pth.D(longValue2)) {
                                                arrayList4.add(Long.valueOf(longValue2));
                                            } else {
                                                arrayList5.add(Long.valueOf(-longValue2));
                                            }
                                        }
                                    }
                                }
                                queryFinalized2.dispose();
                            } else {
                                SQLiteCursor queryFinalized3 = hg7Var.getMessagesStorage().b.queryFinalized("SELECT did FROM chat_hints WHERE type = 0 ORDER BY rating DESC LIMIT 4", new Object[0]);
                                while (queryFinalized3.next()) {
                                    long longValue3 = queryFinalized3.longValue(0);
                                    arrayList.add(Long.valueOf(longValue3));
                                    if (arrayList2 != null && arrayList3 != null) {
                                        if (pth.D(longValue3)) {
                                            arrayList4.add(Long.valueOf(longValue3));
                                        } else {
                                            arrayList5.add(Long.valueOf(-longValue3));
                                        }
                                    }
                                }
                                queryFinalized3.dispose();
                            }
                        }
                        if (arrayList2 != null && arrayList3 != null) {
                            if (!arrayList5.isEmpty()) {
                                hg7Var.T(TextUtils.join(",", arrayList5), arrayList3);
                            }
                            if (!arrayList4.isEmpty()) {
                                hg7Var.o0(arrayList4, arrayList2, false);
                            }
                        }
                    } catch (Exception e2) {
                        e = e2;
                    }
                    countDownLatch.countDown();
                    return;
                } catch (Throwable th2) {
                    th = th2;
                }
                break;
            default:
                j5b j5bVar = (j5b) obj5;
                qg2 qg2Var = (qg2) obj4;
                boolean[] zArr = (boolean[]) obj3;
                b5b b5bVar = (b5b) obj2;
                String[] strArr = (String[]) obj;
                if (j5bVar.i) {
                    return;
                }
                int i3 = j5bVar.m;
                int i4 = this.b;
                if (i3 == i4 && j5bVar.n) {
                    j5bVar.m = -1;
                }
                if (z) {
                    j5bVar.g(j5b.c(j5bVar.y.get()), i);
                    return;
                }
                if (qg2Var != null && !zArr[0] && i == 0) {
                    new Thread(new n29((Object) j5bVar, b5bVar.c, (Object) new yq(i4, b5bVar, qg2Var), (Object) new yba((Object) j5bVar, i4, (Object) b5bVar, (Object) qg2Var, (byte) 10), (byte) 14), "StoryCaptions").start();
                    return;
                }
                if (qg2Var != null || strArr[0] != null) {
                    j5bVar.m(i4, b5bVar, qg2Var, strArr[0]);
                    return;
                }
                if (i >= 2 || b5bVar == null || (fArr = b5bVar.a) == null) {
                    return;
                }
                long length = fArr.length / 16;
                long j = b5bVar.c;
                if (length >= (j - b5bVar.b) - 2000) {
                    if (i == 0) {
                        new Thread(new n29((Object) j5bVar, j, (Object) null, (Object) new s4b(j5bVar, i4, i, (byte) 0), (byte) 14), "StoryCaptions").start();
                        return;
                    } else {
                        j5bVar.g(i4 + 1, i + 1);
                        return;
                    }
                }
                return;
        }
    }

    public /* synthetic */ vf7(j5b j5bVar, int i, boolean z, int i2, qg2 qg2Var, boolean[] zArr, b5b b5bVar, String[] strArr) {
        this.e = j5bVar;
        this.b = i;
        this.c = z;
        this.d = i2;
        this.f = qg2Var;
        this.h = zArr;
        this.n = b5bVar;
        this.r = strArr;
    }
}

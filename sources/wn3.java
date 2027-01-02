// default package

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class wn3 implements Runnable {
    public final /* synthetic */ byte a = 4;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wn3(zn3 zn3Var, boolean z, float[] fArr, long j, int i) {
        this.e = zn3Var;
        this.d = z;
        this.f = fArr;
        this.c = j;
        this.b = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00ea  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        i0d i0dVar;
        SQLiteDatabase sQLiteDatabase;
        StringBuilder sb;
        SQLiteCursor queryFinalized;
        Throwable th;
        byte b = this.a;
        r3 = null;
        r3 = null;
        r3 = null;
        r3 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        w3b a = null;
        long j = this.c;
        int i = this.b;
        boolean z = this.d;
        Object obj = this.f;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                zn3 zn3Var = (zn3) obj2;
                float[] fArr = (float[]) obj;
                ExecutorService executorService = DictationLid.a;
                zn3Var.e(i, j, z ? fArr : null);
                return;
            case 1:
                LaunchActivity launchActivity = (LaunchActivity) obj2;
                TLObject tLObject = (TLObject) obj;
                String str = LaunchActivity.I1;
                if (tLObject instanceof ntd) {
                    ntd ntdVar = (ntd) tLObject;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= ntdVar.stories.size()) {
                            i0dVar = null;
                        } else if (ntdVar.stories.get(i2).id == i) {
                            i0dVar = ntdVar.stories.get(i2);
                        } else {
                            i2++;
                        }
                    }
                    if (i0dVar != null) {
                        i0dVar.dialogId = j;
                        e R = LaunchActivity.R();
                        if (R != null) {
                            if (R instanceof dk3) {
                                try {
                                    a = w3b.a(((dk3) R).I0.h);
                                } catch (Exception unused) {
                                }
                            }
                            w3b w3bVar = a;
                            R.getOrCreateStoryViewer().z();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(Long.valueOf(j));
                            if (z) {
                                R.getOrCreateStoryViewer().z1 = true;
                            }
                            R.getOrCreateStoryViewer().K(launchActivity, i0dVar, arrayList, 0, null, null, w3bVar, false);
                            return;
                        }
                        return;
                    }
                }
                d41.Y().Q(R.raw.error, 36, md6.M0(2131743985, null)).k(false);
                return;
            case 2:
                hg7 hg7Var = (hg7) obj2;
                String str2 = (String) obj;
                if (z) {
                    try {
                        sQLiteDatabase = hg7Var.b;
                        sb = new StringBuilder();
                        Locale locale = Locale.US;
                    } catch (SQLiteException e) {
                        e = e;
                        queryFinalized = null;
                        e.printStackTrace();
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized == null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        queryFinalized = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized != null) {
                        }
                        throw th;
                    }
                    try {
                        sb.append("SELECT " + str2 + " FROM dialogs WHERE did = ");
                        sb.append(j);
                        queryFinalized = sQLiteDatabase.queryFinalized(sb.toString(), new Object[0]);
                        try {
                            try {
                                r1 = queryFinalized.next() ? Math.max(0, queryFinalized.intValue(0)) : 0;
                                queryFinalized.dispose();
                            } catch (SQLiteException e2) {
                                e = e2;
                                e.printStackTrace();
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                if (queryFinalized == null) {
                                    queryFinalized.dispose();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (sQLitePreparedStatement != null) {
                                sQLitePreparedStatement.dispose();
                            }
                            if (queryFinalized != null) {
                                queryFinalized.dispose();
                            }
                            throw th;
                        }
                    } catch (SQLiteException e3) {
                        e = e3;
                        queryFinalized = null;
                        e.printStackTrace();
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized == null) {
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        queryFinalized = null;
                        if (sQLitePreparedStatement != null) {
                        }
                        if (queryFinalized != null) {
                        }
                        throw th;
                    }
                }
                int i3 = r1 + i;
                SQLiteDatabase sQLiteDatabase2 = hg7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                SQLitePreparedStatement executeFast = sQLiteDatabase2.executeFast("UPDATE dialogs SET " + str2 + " = ? WHERE did = ?");
                try {
                    executeFast.bindInteger(1, i3);
                    executeFast.bindLong(2, j);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (SQLiteException e4) {
                    e = e4;
                    sQLitePreparedStatement = executeFast;
                    queryFinalized = null;
                    e.printStackTrace();
                    if (sQLitePreparedStatement != null) {
                    }
                    if (queryFinalized == null) {
                    }
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = executeFast;
                    queryFinalized = null;
                    if (sQLitePreparedStatement != null) {
                    }
                    if (queryFinalized != null) {
                    }
                    throw th;
                }
            case 3:
                ((hg7) obj2).J1(this.c, (List) obj, this.d, true, this.b);
                return;
            default:
                bvb bvbVar = (bvb) obj2;
                xjf xjfVar = (xjf) obj;
                if (bvbVar != null && z && "HIDDEN_CHANNELS_LIMIT".equals(bvbVar.text)) {
                    vo7.e(i).g.remove(Long.valueOf(j));
                }
                xjfVar.a(bvbVar);
                return;
        }
    }

    public /* synthetic */ wn3(hg7 hg7Var, long j, List list, boolean z, int i) {
        this.e = hg7Var;
        this.c = j;
        this.f = list;
        this.d = z;
        this.b = i;
    }

    public /* synthetic */ wn3(hg7 hg7Var, boolean z, String str, long j, int i, String str2) {
        this.e = hg7Var;
        this.d = z;
        this.f = str;
        this.c = j;
        this.b = i;
    }

    public /* synthetic */ wn3(bvb bvbVar, boolean z, int i, long j, xjf xjfVar) {
        this.e = bvbVar;
        this.d = z;
        this.b = i;
        this.c = j;
        this.f = xjfVar;
    }

    public /* synthetic */ wn3(LaunchActivity launchActivity, TLObject tLObject, int i, long j, boolean z) {
        this.e = launchActivity;
        this.f = tLObject;
        this.b = i;
        this.c = j;
        this.d = z;
    }
}

// default package

import android.content.Context;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.VoIPGroupNotification;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class vh7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ boolean f;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object r;

    public /* synthetic */ vh7(gj7 gj7Var, long j, int i, int i2, long j2, w9d w9dVar, boolean z, qo1 qo1Var) {
        this.h = gj7Var;
        this.c = j;
        this.b = i;
        this.e = i2;
        this.d = j2;
        this.n = w9dVar;
        this.f = z;
        this.r = qo1Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008b, code lost:
    
        if (0 == 0) goto L20;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        Object obj = this.r;
        Object obj2 = this.n;
        Object obj3 = this.h;
        switch (b) {
            case 0:
                final gj7 gj7Var = (gj7) obj3;
                final long j = this.c;
                final int i = this.b;
                final int i2 = this.e;
                final w9d w9dVar = (w9d) obj2;
                final qo1 qo1Var = (qo1) obj;
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                messagesStorage.getClass();
                final ArrayList arrayList = new ArrayList();
                SQLiteCursor sQLiteCursor = null;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = messagesStorage.b;
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT mid FROM messages_v2 WHERE uid = " + j + " AND date >= " + i + " AND date <= " + i2, new Object[0]);
                        while (sQLiteCursor.next()) {
                            try {
                                arrayList.add(Integer.valueOf(sQLiteCursor.intValue(0)));
                            } catch (Exception e) {
                                messagesStorage.p(e, true);
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Throwable th) {
                        if (0 != 0) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    messagesStorage.p(e2, true);
                    break;
                }
                sQLiteCursor.dispose();
                gj7Var.getMessagesStorage().T0(j, arrayList, false, true, 0, 0);
                gj7Var.getMessagesStorage().X1(j, 0L, arrayList, null);
                final long j2 = this.d;
                final boolean z = this.f;
                nm.h3(new Runnable() { // from class: yh7
                    @Override // java.lang.Runnable
                    public final void run() {
                        gj7 gj7Var2 = gj7.this;
                        yv7 notificationCenter = gj7Var2.getNotificationCenter();
                        long j3 = j2;
                        notificationCenter.k(yv7.v, arrayList, Long.valueOf(j3), Boolean.FALSE);
                        int i3 = w9dVar.offset;
                        qo1 qo1Var2 = qo1Var;
                        if (i3 > 0) {
                            gj7Var2.b0(j, j3, i, i2, z, qo1Var2);
                        } else {
                            qo1Var2.run();
                        }
                    }
                });
                return;
            default:
                VoIPGroupNotification.lambda$request$0((TLObject) obj3, this.b, this.c, this.d, this.e, this.f, (Context) obj2, (String) obj);
                return;
        }
    }

    public /* synthetic */ vh7(TLObject tLObject, int i, long j, long j2, int i2, boolean z, Context context, String str) {
        this.h = tLObject;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = z;
        this.n = context;
        this.r = str;
    }
}

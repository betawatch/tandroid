// default package

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vi2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ vi2(y40 y40Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = y40Var;
        this.c = j;
        this.d = z;
        this.f = document;
        this.b = runnable;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x007a, code lost:
    
        if (r3 == null) goto L21;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.ChatFull P0;
        TLRPC.UserFull userFull;
        String str;
        Exception exc;
        qe5 qe5Var;
        ef5 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        qe5 qe5Var2 = null;
        switch (this.a) {
            case 0:
                ej2 ej2Var = (ej2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = ej2Var.currentAccount;
                    if (j >= 0) {
                        userFull = wp7.w1(i).c2(j);
                        P0 = null;
                    } else {
                        P0 = wp7.w1(i).P0(-j);
                        userFull = null;
                    }
                    if (userFull != null) {
                        wallPaper = userFull.wallpaper;
                    } else if (P0 != null) {
                        wallPaper = P0.wallpaper;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < updates.updates.size()) {
                            if (updates.updates.get(i2) instanceof wbc) {
                                TLRPC.MessageAction messageAction = ((wbc) updates.updates.get(i2)).message.action;
                                if (messageAction instanceof TLRPC.TL_messageActionSetChatWallPaper) {
                                    if (z) {
                                        TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) messageAction;
                                        tL_messageActionSetChatWallPaper.wallpaper.uploadingImage = str2;
                                        if (wallPaper != null && (str = wallPaper.uploadingImage) != null && str.equals(str2)) {
                                            tL_messageActionSetChatWallPaper.wallpaper.stripedThumb = wallPaper.stripedThumb;
                                        }
                                        if (userFull != null) {
                                            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
                                            userFull.wallpaper = wallPaper2;
                                            userFull.flags |= 16777216;
                                            ej2Var.p(j, wallPaper2);
                                            ej2Var.getMessagesStorage().q2(userFull, false);
                                            q28.f(ej2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (P0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            P0.wallpaper = wallPaper3;
                                            P0.flags2 |= 128;
                                            ej2Var.p(j, wallPaper3);
                                            ej2Var.getMessagesStorage().T1(P0, false);
                                            q28 f = q28.f(ej2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, P0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    wp7.w1(ej2Var.currentAccount).e4(updates.updates, updates.users, updates.chats, false, updates.date);
                    q28.f(ej2Var.currentAccount).k(q28.D5, new Object[0]);
                    return;
                }
                return;
            case 1:
                f31.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (e31) this.f);
                return;
            case 2:
                y40 y40Var = (y40) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = wp7.w1(y40Var.a).K1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = aee.h(y40Var.a).e();
                TLRPC.UserFull c2 = wp7.w1(y40Var.a).c2(e);
                if (c2 != null) {
                    if (z2) {
                        c2.flags2 |= TLObject.FLAG_21;
                        c2.saved_music = document;
                    } else {
                        TLRPC.Document document2 = c2.saved_music;
                        if (document2 != null && document2.id == j2) {
                            c2.flags2 &= -2097153;
                            c2.saved_music = null;
                        }
                    }
                    ms7.b0(y40Var.a).q2(c2, true);
                    q28.f(y40Var.a).k(q28.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                ff5 ff5Var = (ff5) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                ege egeVar = (ege) this.f;
                try {
                    ff5Var.f = null;
                    Object obj = ff5.g;
                    synchronized (obj) {
                        ff5Var.c(j3);
                        s = ff5Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        qe5Var = ff5Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                ff5Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(ff5Var.b).getCurrentTime();
                                        if (ff5Var.d.exists()) {
                                            ff5Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!ff5Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            an.h3(new wt3((byte) 9));
                                        }
                                    } catch (Exception e2) {
                                        ff5Var.m(e2);
                                    }
                                }
                            }
                            qe5Var2 = qe5Var;
                        } catch (Exception e3) {
                            exc = e3;
                            ff5Var.m(exc);
                            if (qe5Var != null) {
                                qe5Var.close();
                            }
                            an.h3(new dn7(ff5Var, qe5Var2, egeVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    qe5Var = null;
                }
                an.h3(new dn7(ff5Var, qe5Var2, egeVar, j3));
                return;
            default:
                ms7 ms7Var = (ms7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = ms7Var.b;
                        if (z4) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT outbox_max FROM dialogs WHERE did = " + j4, new Object[0]);
                            if (sQLiteCursor.next()) {
                                numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                            }
                        } else {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid, inbox_max FROM dialogs WHERE did = " + j4, new Object[0]);
                            if (sQLiteCursor.next()) {
                                int intValue = sQLiteCursor.intValue(0);
                                int intValue2 = sQLiteCursor.intValue(1);
                                if (intValue2 > intValue) {
                                    numArr[0] = 0;
                                } else {
                                    numArr[0] = Integer.valueOf(intValue2);
                                }
                            }
                        }
                    } finally {
                    }
                } catch (Exception e5) {
                    ms7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ vi2(ej2 ej2Var, TLObject tLObject, long j, boolean z, String str, wd wdVar) {
        this.e = ej2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ vi2(ff5 ff5Var, long j, String str, boolean z, ege egeVar) {
        this.e = ff5Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = egeVar;
    }

    public /* synthetic */ vi2(ms7 ms7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = ms7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ vi2(Context context, String str, long j, boolean z, e31 e31Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = e31Var;
    }
}

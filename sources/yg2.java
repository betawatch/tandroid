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
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yg2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ yg2(p30 p30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = p30Var;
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
        TLRPC.ChatFull N0;
        TLRPC.UserFull userFull;
        String str;
        Exception exc;
        y85 y85Var;
        o95 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        y85 y85Var2 = null;
        switch (this.a) {
            case 0:
                hh2 hh2Var = (hh2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = hh2Var.currentAccount;
                    if (j >= 0) {
                        userFull = lj7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = lj7.s1(i).N0(-j);
                        userFull = null;
                    }
                    if (userFull != null) {
                        wallPaper = userFull.wallpaper;
                    } else if (N0 != null) {
                        wallPaper = N0.wallpaper;
                    }
                    int i2 = 0;
                    while (true) {
                        if (i2 < updates.updates.size()) {
                            if (updates.updates.get(i2) instanceof TL_update.TL_updateNewMessage) {
                                TLRPC.MessageAction messageAction = ((TL_update.TL_updateNewMessage) updates.updates.get(i2)).message.action;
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
                                            hh2Var.p(j, wallPaper2);
                                            hh2Var.getMessagesStorage().p2(userFull, false);
                                            rv7.f(hh2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            hh2Var.p(j, wallPaper3);
                                            hh2Var.getMessagesStorage().S1(N0, false);
                                            rv7 f = rv7.f(hh2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    lj7.s1(hh2Var.currentAccount).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    rv7.f(hh2Var.currentAccount).k(rv7.z5, new Object[0]);
                    return;
                }
                return;
            case 1:
                v11.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (u11) this.f);
                return;
            case 2:
                p30 p30Var = (p30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = lj7.s1(p30Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = dlc.h(p30Var.a).e();
                TLRPC.UserFull Y1 = lj7.s1(p30Var.a).Y1(e);
                if (Y1 != null) {
                    if (z2) {
                        Y1.flags2 |= TLObject.FLAG_21;
                        Y1.saved_music = document;
                    } else {
                        TLRPC.Document document2 = Y1.saved_music;
                        if (document2 != null && document2.id == j2) {
                            Y1.flags2 &= -2097153;
                            Y1.saved_music = null;
                        }
                    }
                    zl7.a0(p30Var.a).p2(Y1, true);
                    rv7.f(p30Var.a).k(rv7.Z3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                p95 p95Var = (p95) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                xmc xmcVar = (xmc) this.f;
                try {
                    p95Var.f = null;
                    Object obj = p95.g;
                    synchronized (obj) {
                        p95Var.c(j3);
                        s = p95Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        y85Var = p95Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                p95Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(p95Var.b).getCurrentTime();
                                        if (p95Var.d.exists()) {
                                            p95Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!p95Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            bm.f3(new fp3((byte) 10));
                                        }
                                    } catch (Exception e2) {
                                        p95Var.m(e2);
                                    }
                                }
                            }
                            y85Var2 = y85Var;
                        } catch (Exception e3) {
                            exc = e3;
                            p95Var.m(exc);
                            if (y85Var != null) {
                                y85Var.close();
                            }
                            bm.f3(new rg7(p95Var, y85Var2, xmcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    y85Var = null;
                }
                bm.f3(new rg7(p95Var, y85Var2, xmcVar, j3));
                return;
            default:
                zl7 zl7Var = (zl7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = zl7Var.b;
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
                    zl7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ yg2(hh2 hh2Var, TLObject tLObject, long j, boolean z, String str, vc vcVar) {
        this.e = hh2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ yg2(p95 p95Var, long j, String str, boolean z, xmc xmcVar) {
        this.e = p95Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = xmcVar;
    }

    public /* synthetic */ yg2(zl7 zl7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = zl7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ yg2(Context context, String str, long j, boolean z, u11 u11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = u11Var;
    }
}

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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
        w85 w85Var;
        m95 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        w85 w85Var2 = null;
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
                        userFull = ij7.s1(i).Y1(j);
                        N0 = null;
                    } else {
                        N0 = ij7.s1(i).N0(-j);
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
                                            hh2Var.getMessagesStorage().o2(userFull, false);
                                            ov7.f(hh2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            hh2Var.p(j, wallPaper3);
                                            hh2Var.getMessagesStorage().R1(N0, false);
                                            ov7 f = ov7.f(hh2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    ij7.s1(hh2Var.currentAccount).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    ov7.f(hh2Var.currentAccount).k(ov7.z5, new Object[0]);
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
                HashSet hashSet = ij7.s1(p30Var.a).G1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = wkc.h(p30Var.a).e();
                TLRPC.UserFull Y1 = ij7.s1(p30Var.a).Y1(e);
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
                    wl7.a0(p30Var.a).o2(Y1, true);
                    ov7.f(p30Var.a).k(ov7.Z3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                n95 n95Var = (n95) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                qmc qmcVar = (qmc) this.f;
                try {
                    n95Var.f = null;
                    Object obj = n95.g;
                    synchronized (obj) {
                        n95Var.c(j3);
                        s = n95Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        w85Var = n95Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                n95Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(n95Var.b).getCurrentTime();
                                        if (n95Var.d.exists()) {
                                            n95Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!n95Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            bm.f3(new cp3((byte) 10));
                                        }
                                    } catch (Exception e2) {
                                        n95Var.m(e2);
                                    }
                                }
                            }
                            w85Var2 = w85Var;
                        } catch (Exception e3) {
                            exc = e3;
                            n95Var.m(exc);
                            if (w85Var != null) {
                                w85Var.close();
                            }
                            bm.f3(new og7(n95Var, w85Var2, qmcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    w85Var = null;
                }
                bm.f3(new og7(n95Var, w85Var2, qmcVar, j3));
                return;
            default:
                wl7 wl7Var = (wl7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wl7Var.b;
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
                    wl7Var.p(e5, true);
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

    public /* synthetic */ yg2(n95 n95Var, long j, String str, boolean z, qmc qmcVar) {
        this.e = n95Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = qmcVar;
    }

    public /* synthetic */ yg2(wl7 wl7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = wl7Var;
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

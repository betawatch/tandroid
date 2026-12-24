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

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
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
        j95 j95Var;
        x95 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        j95 j95Var2 = null;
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
                        userFull = pk7.u1(i).a2(j);
                        N0 = null;
                    } else {
                        N0 = pk7.u1(i).N0(-j);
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
                                            xw7.f(hh2Var.currentAccount).k(70, Long.valueOf(j), userFull);
                                        } else if (N0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            N0.wallpaper = wallPaper3;
                                            N0.flags2 |= 128;
                                            hh2Var.p(j, wallPaper3);
                                            hh2Var.getMessagesStorage().S1(N0, false);
                                            xw7 f = xw7.f(hh2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(33, N0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    pk7.u1(hh2Var.currentAccount).a4(updates.updates, updates.users, updates.chats, false, updates.date);
                    xw7.f(hh2Var.currentAccount).k(xw7.C5, new Object[0]);
                    return;
                }
                return;
            case 1:
                s11.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (r11) this.f);
                return;
            case 2:
                p30 p30Var = (p30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = pk7.u1(p30Var.a).I1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = znc.h(p30Var.a).e();
                TLRPC.UserFull a2 = pk7.u1(p30Var.a).a2(e);
                if (a2 != null) {
                    if (z2) {
                        a2.flags2 |= TLObject.FLAG_21;
                        a2.saved_music = document;
                    } else {
                        TLRPC.Document document2 = a2.saved_music;
                        if (document2 != null && document2.id == j2) {
                            a2.flags2 &= -2097153;
                            a2.saved_music = null;
                        }
                    }
                    en7.a0(p30Var.a).p2(a2, true);
                    xw7.f(p30Var.a).k(xw7.c4, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                y95 y95Var = (y95) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                cqc cqcVar = (cqc) this.f;
                try {
                    y95Var.f = null;
                    Object obj = y95.g;
                    synchronized (obj) {
                        y95Var.c(j3);
                        s = y95Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        j95Var = y95Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                y95Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(y95Var.b).getCurrentTime();
                                        if (y95Var.d.exists()) {
                                            y95Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!y95Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            bm.g3(new fp3((byte) 10));
                                        }
                                    } catch (Exception e2) {
                                        y95Var.m(e2);
                                    }
                                }
                            }
                            j95Var2 = j95Var;
                        } catch (Exception e3) {
                            exc = e3;
                            y95Var.m(exc);
                            if (j95Var != null) {
                                j95Var.close();
                            }
                            bm.g3(new ph7(y95Var, j95Var2, cqcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    j95Var = null;
                }
                bm.g3(new ph7(y95Var, j95Var2, cqcVar, j3));
                return;
            default:
                en7 en7Var = (en7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = en7Var.b;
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
                    en7Var.p(e5, true);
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

    public /* synthetic */ yg2(y95 y95Var, long j, String str, boolean z, cqc cqcVar) {
        this.e = y95Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = cqcVar;
    }

    public /* synthetic */ yg2(en7 en7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = en7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ yg2(Context context, String str, long j, boolean z, r11 r11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = r11Var;
    }
}

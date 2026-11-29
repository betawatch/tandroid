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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf2 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ xf2(i30 i30Var, long j, boolean z, TLRPC.Document document, Runnable runnable) {
        this.e = i30Var;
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
        TLRPC.ChatFull O0;
        TLRPC.UserFull userFull;
        String str;
        Exception exc;
        v45 v45Var;
        c55 s;
        TLRPC.WallPaper wallPaper = null;
        r3 = null;
        SQLiteCursor sQLiteCursor = null;
        r3 = null;
        r3 = null;
        v45 v45Var2 = null;
        switch (this.a) {
            case 0:
                gg2 gg2Var = (gg2) this.e;
                TLObject tLObject = (TLObject) this.f;
                long j = this.c;
                boolean z = this.d;
                String str2 = (String) this.b;
                if (tLObject instanceof TLRPC.Updates) {
                    TLRPC.Updates updates = (TLRPC.Updates) tLObject;
                    int i = gg2Var.currentAccount;
                    if (j >= 0) {
                        userFull = ye7.t1(i).Z1(j);
                        O0 = null;
                    } else {
                        O0 = ye7.t1(i).O0(-j);
                        userFull = null;
                    }
                    if (userFull != null) {
                        wallPaper = userFull.wallpaper;
                    } else if (O0 != null) {
                        wallPaper = O0.wallpaper;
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
                                            gg2Var.p(j, wallPaper2);
                                            gg2Var.getMessagesStorage().l2(userFull, false);
                                            op7.f(gg2Var.currentAccount).k(68, Long.valueOf(j), userFull);
                                        } else if (O0 != null) {
                                            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
                                            O0.wallpaper = wallPaper3;
                                            O0.flags2 |= 128;
                                            gg2Var.p(j, wallPaper3);
                                            gg2Var.getMessagesStorage().P1(O0, false);
                                            op7 f = op7.f(gg2Var.currentAccount);
                                            Boolean bool = Boolean.FALSE;
                                            f.k(31, O0, 0, bool, bool);
                                        }
                                    }
                                }
                            }
                            i2++;
                        }
                    }
                    ye7.t1(gg2Var.currentAccount).Y3(updates.updates, updates.users, updates.chats, false, updates.date);
                    op7.f(gg2Var.currentAccount).k(op7.x5, new Object[0]);
                    return;
                }
                return;
            case 1:
                m11.s((Context) this.e, Uri.parse((String) this.b), this.c == 0, this.d, (l11) this.f);
                return;
            case 2:
                i30 i30Var = (i30) this.e;
                long j2 = this.c;
                boolean z2 = this.d;
                TLRPC.Document document = (TLRPC.Document) this.f;
                Runnable runnable = (Runnable) this.b;
                HashSet hashSet = ye7.t1(i30Var.a).H1().b;
                if (z2) {
                    hashSet.add(Long.valueOf(j2));
                } else {
                    hashSet.remove(Long.valueOf(j2));
                }
                long e = aec.h(i30Var.a).e();
                TLRPC.UserFull Z1 = ye7.t1(i30Var.a).Z1(e);
                if (Z1 != null) {
                    if (z2) {
                        Z1.flags2 |= TLObject.FLAG_21;
                        Z1.saved_music = document;
                    } else {
                        TLRPC.Document document2 = Z1.saved_music;
                        if (document2 != null && document2.id == j2) {
                            Z1.flags2 &= -2097153;
                            Z1.saved_music = null;
                        }
                    }
                    nh7.a0(i30Var.a).l2(Z1, true);
                    op7.f(i30Var.a).k(op7.X3, Long.valueOf(e));
                }
                runnable.run();
                return;
            case 3:
                d55 d55Var = (d55) this.e;
                long j3 = this.c;
                String str3 = (String) this.b;
                boolean z3 = this.d;
                rfc rfcVar = (rfc) this.f;
                try {
                    d55Var.f = null;
                    Object obj = d55.g;
                    synchronized (obj) {
                        d55Var.c(j3);
                        s = d55Var.s();
                    }
                    if (((LinkedHashMap) s.e).containsKey(str3)) {
                        v45Var = d55Var.h(s, str3, j3);
                        try {
                            synchronized (obj) {
                                d55Var.c(j3);
                                if (z3) {
                                    try {
                                        s.a = ConnectionsManager.getInstance(d55Var.b).getCurrentTime();
                                        if (d55Var.d.exists()) {
                                            d55Var.w(s, new LinkedHashMap());
                                        } else {
                                            if (!d55Var.r().edit().putInt("lastUsageDate", s.a).commit()) {
                                                throw new IOException("usage write");
                                            }
                                            hm.c3(new qn3((byte) 11));
                                        }
                                    } catch (Exception e2) {
                                        d55Var.m(e2);
                                    }
                                }
                            }
                            v45Var2 = v45Var;
                        } catch (Exception e3) {
                            exc = e3;
                            d55Var.m(exc);
                            if (v45Var != null) {
                                v45Var.close();
                            }
                            hm.c3(new gc7(d55Var, v45Var2, rfcVar, j3));
                            return;
                        }
                    }
                } catch (Exception e4) {
                    exc = e4;
                    v45Var = null;
                }
                hm.c3(new gc7(d55Var, v45Var2, rfcVar, j3));
                return;
            default:
                nh7 nh7Var = (nh7) this.e;
                boolean z4 = this.d;
                long j4 = this.c;
                Integer[] numArr = (Integer[]) this.f;
                CountDownLatch countDownLatch = (CountDownLatch) this.b;
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = nh7Var.b;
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
                    nh7Var.p(e5, true);
                    break;
                }
                sQLiteCursor.dispose();
                countDownLatch.countDown();
                return;
        }
    }

    public /* synthetic */ xf2(gg2 gg2Var, TLObject tLObject, long j, boolean z, String str, kd kdVar) {
        this.e = gg2Var;
        this.f = tLObject;
        this.c = j;
        this.d = z;
        this.b = str;
    }

    public /* synthetic */ xf2(d55 d55Var, long j, String str, boolean z, rfc rfcVar) {
        this.e = d55Var;
        this.c = j;
        this.b = str;
        this.d = z;
        this.f = rfcVar;
    }

    public /* synthetic */ xf2(nh7 nh7Var, boolean z, long j, Integer[] numArr, CountDownLatch countDownLatch) {
        this.e = nh7Var;
        this.d = z;
        this.c = j;
        this.f = numArr;
        this.b = countDownLatch;
    }

    public /* synthetic */ xf2(Context context, String str, long j, boolean z, l11 l11Var) {
        this.e = context;
        this.b = str;
        this.c = j;
        this.d = z;
        this.f = l11Var;
    }
}

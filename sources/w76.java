// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONObject;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class w76 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ w76(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    private final void a() {
        l69 l69Var = (l69) this.c;
        ArrayList arrayList = l69Var.b;
        TLRPC.Message message = (TLRPC.Message) this.d;
        String str = (String) this.e;
        int i = l69Var.a;
        int i2 = message.flags & TLObject.FLAG_30;
        int i3 = this.b;
        if (i2 != 0) {
            k69 c = l69Var.c(message.quick_reply_shortcut_id);
            int i4 = es7.F1;
            if (c == null) {
                k69 k69Var = new k69();
                k69Var.a = message.quick_reply_shortcut_id;
                k69Var.d = message.id;
                u87 u87Var = new u87(i, message, false, true);
                k69Var.e = u87Var;
                u87Var.r0(false);
                if (str != null) {
                    k69Var.b = str;
                    l69Var.a(str);
                }
                k69Var.e.l(i3, str);
                k69Var.f = 1;
                arrayList.add(k69Var);
                for (int i5 = 0; i5 < arrayList.size(); i5++) {
                    ((k69) arrayList.get(i5)).c = i5;
                }
                pj7 a0 = pj7.a0(i);
                a0.a.b(new s49(a0, k69Var, (byte) 7));
                es7.f(i).k(i4, new Object[0]);
            } else {
                int i6 = c.d;
                int i7 = message.id;
                if (i6 == i7) {
                    c.d = i7;
                    u87 u87Var2 = new u87(i, message, false, true);
                    c.e = u87Var2;
                    u87Var2.r0(false);
                    l69Var.l();
                    es7.f(i).k(i4, new Object[0]);
                } else if ((message.flags & 32768) == 0) {
                    c.f++;
                    l69Var.l();
                    es7.f(i).k(i4, new Object[0]);
                }
            }
        }
        if (str == null && i3 == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(message);
            pj7.a0(i).l1(arrayList2, true, true, false, ns3.q(i).l(), false, 5, message.quick_reply_shortcut_id);
            long e = ygc.h(i).e();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(new u87(i, message, true, true));
            ah7.s1(i).A5(5, e, arrayList3);
        }
    }

    private final void b() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        xu0 xu0Var = (xu0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            xu0Var.a(Boolean.FALSE, "cancelled");
        } else {
            bia.b(this.b, user, userFull, xu0Var);
        }
    }

    private final void c() {
        int i;
        lia liaVar = (lia) this.c;
        hia hiaVar = (hia) this.e;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = liaVar.c;
        boolean z = hiaVar != null;
        liaVar.d = z;
        if (!z || (i = this.b) < 0 || i >= arrayList2.size()) {
            liaVar.i = arrayList;
        } else {
            liaVar.a++;
            ((kia) arrayList2.get(i)).c++;
            liaVar.g.edit().putInt(ep9.j(i, "score"), ((kia) arrayList2.get(i)).c).putInt("scoreall", liaVar.a).apply();
            liaVar.i = null;
        }
        liaVar.e.a(hiaVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r10v0, types: [la4] */
    /* JADX WARN: Type inference failed for: r10v1, types: [uz0] */
    /* JADX WARN: Type inference failed for: r10v2, types: [uz0] */
    /* JADX WARN: Type inference failed for: r2v53, types: [int] */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55 */
    /* JADX WARN: Type inference failed for: r2v56 */
    /* JADX WARN: Type inference failed for: r2v57, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v58, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v60, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v126 */
    /* JADX WARN: Type inference failed for: r3v127 */
    /* JADX WARN: Type inference failed for: r3v128 */
    /* JADX WARN: Type inference failed for: r3v129 */
    /* JADX WARN: Type inference failed for: r3v38, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v42, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v43, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v44 */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v46 */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v53, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v54 */
    /* JADX WARN: Type inference failed for: r4v20, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        NativeByteBuffer byteBufferValue;
        boolean z;
        int i2;
        boolean z2;
        int i3;
        int i4;
        int i5;
        tq7 tq7Var;
        JSONObject jSONObject;
        TLRPC.WebPage webPage;
        byte b = 7;
        int i6 = -1;
        byte b2 = 6;
        byte b3 = 5;
        byte b4 = 4;
        la4 la4Var = null;
        byte b5 = 1;
        boolean z3 = false;
        switch (this.a) {
            case 0:
                k86 k86Var = (k86) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i7 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                mc9 mc9Var = k86Var.j1;
                ArrayList arrayList2 = k86Var.r2;
                arrayList2.clear();
                ArrayList arrayList3 = k86Var.q2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i8 = 0; i8 < i7; i8++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i8));
                }
                k86Var.z2 = false;
                k86Var.A2.b(k86Var.e2 + 4);
                int i9 = 0;
                while (true) {
                    if (i9 >= mc9Var.getChildCount()) {
                        i = 0;
                    } else if (mc9Var.getChildAt(i9) instanceof i86) {
                        i = mc9Var.getChildAt(i9).getTop();
                    } else {
                        i9++;
                    }
                }
                k86Var.s1();
                if (k86Var.c2 >= 0 && i != 0) {
                    ((w86) mc9Var.getLayoutManager()).g1(k86Var.c2 + 1, i);
                }
                if (k86Var.D2 == null) {
                    k86Var.D2 = k86.a1(k86Var.Y1, k86Var.a);
                }
                int max = Math.max(arrayList3.size(), k86Var.D2.e);
                h86 h86Var = k86Var.o2;
                if (h86Var != null) {
                    h86Var.j(max, false);
                    k86Var.o2.setBagePosition(max / k86Var.D2.f);
                    h86 h86Var2 = k86Var.o2;
                    h86Var2.I = true;
                    h86Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                yd6 yd6Var = (yd6) this.c;
                int i10 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (yd6Var.w) {
                    return;
                }
                if (!yd6Var.F && i10 == yd6Var.E) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(yd6Var.E))) {
                            yd6Var.v();
                        } else {
                            yd6Var.x();
                        }
                    } else if (tLObject instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                        ah7.s1(yd6Var.e).k4(groupcall.users, false);
                        ah7.s1(yd6Var.e).d4(groupcall.chats, false);
                        yd6Var.s = groupcall.call;
                        es7.f(yd6Var.e).k(es7.F2, Long.valueOf(yd6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            ve4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            pl.e3(new wd6(yd6Var, b2));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            pl.e3(new wd6(yd6Var, b));
                        }
                    }
                }
                if (yd6Var.I) {
                    Runnable runnable = yd6Var.J;
                    if (runnable != null) {
                        pl.r(runnable);
                    }
                    wd6 wd6Var = new wd6(yd6Var, (byte) 8);
                    yd6Var.J = wd6Var;
                    pl.f3(wd6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((qf6) this.c).f((nf6) this.d, null, true, this.b, (ie7) this.e);
                return;
            case 3:
                iw6 iw6Var = (iw6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i11 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = iw6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i11);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = iw6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i11);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ve4.g(e, true);
                    return;
                }
            case 4:
                q37 q37Var = (q37) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i12 = this.b;
                tfa tfaVar = (tfa) this.e;
                p17 p17Var = q37Var.b;
                p17Var.F0();
                u07 N = p17Var.N(iBinder);
                qu2 qu2Var = N != null ? (qu2) ((ct) p17Var.c).get(N) : null;
                r10 = qu2Var != null ? qu2Var.b : 0;
                if (r10 != 0) {
                    synchronized (r10.c) {
                        wda wdaVar = (wda) ((ct) r10.d).remove(Integer.valueOf(i12));
                        if (wdaVar != null) {
                            if (wdaVar.r.getClass() == tfa.class) {
                                wdaVar.l(tfaVar);
                            } else {
                                amd.f("SequencedFutureManager", "Type mismatch, expected " + wdaVar.r.getClass() + ", but was " + tfa.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                q37 q37Var2 = (q37) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                m37 m37Var = (m37) this.e;
                int i13 = this.b;
                u07 N2 = q37Var2.b.N(iBinder2);
                if (N2 != null) {
                    m37Var.a(N2, i13);
                    return;
                }
                return;
            case 6:
                ((ah7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((ah7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((ah7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((ah7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                ah7 ah7Var = (ah7) this.c;
                bm6 bm6Var = (bm6) this.d;
                bm6 bm6Var2 = (bm6) this.e;
                int i14 = this.b;
                ah7Var.O1 = false;
                if (bm6Var == null && bm6Var2 == null) {
                    ah7Var.P1 = 0;
                    ah7Var.Q1 = null;
                    ah7Var.R1 = null;
                    return;
                }
                ah7Var.P1 = i14;
                ah7Var.Q1 = bm6Var;
                ah7Var.R1 = bm6Var2;
                if (ah7Var.S1 != null) {
                    Utilities.d.a(ah7Var.S1);
                    ah7Var.S1 = null;
                }
                if (ah7Var.G(false)) {
                    return;
                }
                ah7Var.S1 = new oe7(ah7Var, b);
                Utilities.d.c(ah7Var.S1, Math.abs(ah7Var.getConnectionsManager().getCurrentTime() - ah7Var.P1) * 1000);
                return;
            case 11:
                ah7 ah7Var2 = (ah7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i15 = this.b;
                dg7 dg7Var = (dg7) this.e;
                if (!(tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    dg7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                ah7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                ah7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = ah7Var2.f0;
                dg7 dg7Var2 = new dg7();
                dg7Var2.a = false;
                dg7Var2.b = System.currentTimeMillis();
                dg7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i15, dg7Var2);
                ah7Var2.getNotificationCenter().k(es7.C5, Integer.valueOf(i15));
                return;
            case 12:
                pj7 pj7Var = (pj7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        pj7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = pj7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        try {
                            if (r2.next()) {
                                try {
                                    byteBufferValue = r2.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    r3 = 0;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    r3 = readInt32 == 911761060 ? TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false) : TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                    try {
                                        byteBufferValue.reuse();
                                        r3 = r3;
                                    } catch (Exception e3) {
                                        e = e3;
                                        try {
                                            pj7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            pj7Var.p(e, true);
                                            r4.run(r3, null);
                                            if (r2 != 0) {
                                                r2.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    r2.dispose();
                                    r4.run(r3, null);
                                    return;
                                }
                            }
                            r3 = 0;
                            r2.dispose();
                            r4.run(r3, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            r3 = 0;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = 0;
                        r4.run(r3, null);
                        if (r2 != 0) {
                            r2.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    r2 = 0;
                    r3 = 0;
                } catch (Throwable th3) {
                    th = th3;
                    r2 = 0;
                    r3 = 0;
                }
            case 13:
                xq7 xq7Var = (xq7) this.c;
                uq7 uq7Var = (uq7) this.d;
                int i16 = this.b;
                TLObject tLObject3 = (TLObject) this.e;
                if (xq7Var.h) {
                    return;
                }
                uq7Var.B = false;
                HashSet hashSet = uq7Var.f;
                ArrayList arrayList4 = uq7Var.a;
                if (uq7Var.s && uq7Var.x) {
                    return;
                }
                int size = arrayList4.size();
                int i17 = 0;
                while (true) {
                    if (i17 < size) {
                        Object obj = arrayList4.get(i17);
                        i17++;
                        if (obj instanceof u87) {
                            z = true;
                        }
                    } else {
                        z = false;
                    }
                }
                if (z && (tq7Var = uq7Var.g) != null) {
                    if (tq7Var.getChildCount() > 0) {
                        i6 = uq7Var.g.f3.K0();
                        View m = i6 >= 0 ? uq7Var.g.f3.m(i6) : null;
                        if (m != null) {
                            i2 = m.getTop() - uq7Var.g.getPaddingTop();
                        }
                    } else {
                        i6 = 0;
                        i2 = 0;
                    }
                    if (i16 == 0 || !(tLObject3 instanceof TL_feed.ForYouFeed)) {
                        int i18 = i6;
                        if (i16 == 1 || !(tLObject3 instanceof TL_feed.TL_feedMessages)) {
                            return;
                        }
                        TL_feed.TL_feedMessages tL_feedMessages = (TL_feed.TL_feedMessages) tLObject3;
                        xq7Var.k0(tL_feedMessages.users, tL_feedMessages.chats);
                        TL_feed.FeedPosition feedPosition = tL_feedMessages.read_max_position;
                        if (feedPosition != null && xq7.I0(feedPosition, uq7Var.G)) {
                            uq7Var.G = tL_feedMessages.read_max_position;
                        }
                        ArrayList<TLRPC.Message> arrayList5 = tL_feedMessages.messages;
                        int size2 = arrayList5.size();
                        int i19 = 0;
                        while (true) {
                            if (i19 < size2) {
                                TLRPC.Message message = arrayList5.get(i19);
                                int i20 = i19 + 1;
                                TLRPC.Message message2 = message;
                                if (message2 == null || message2.peer_id == null) {
                                    i3 = i20;
                                } else {
                                    HashSet hashSet2 = uq7Var.b;
                                    StringBuilder sb = new StringBuilder();
                                    i3 = i20;
                                    sb.append(u87.B0(message2));
                                    sb.append(":");
                                    sb.append(message2.id);
                                    if (hashSet2.contains(sb.toString())) {
                                        z2 = true;
                                    }
                                }
                                i19 = i3;
                            } else {
                                z2 = false;
                            }
                        }
                        if (z && !z2 && tL_feedMessages.messages.size() >= 30) {
                            uq7Var.D = true;
                            xq7Var.u1(1, true);
                            return;
                        }
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList<TLRPC.Message> arrayList7 = tL_feedMessages.messages;
                        int size3 = arrayList7.size();
                        int i21 = 0;
                        int i22 = 0;
                        while (i22 < size3) {
                            TLRPC.Message message3 = arrayList7.get(i22);
                            i22++;
                            TLRPC.Message message4 = message3;
                            int size4 = arrayList4.size();
                            if (xq7Var.g0(uq7Var, message4, i21)) {
                                if (arrayList4.size() > size4) {
                                    i21++;
                                }
                                arrayList6.add(xq7.d1(message4));
                            }
                        }
                        if (i21 <= 0) {
                            xq7Var.u1(1, true);
                            return;
                        }
                        if (z && uq7Var.G == null) {
                            hashSet.addAll(arrayList6);
                        }
                        xq7.q1(uq7Var);
                        xq7Var.h1(1);
                        tq7 tq7Var2 = uq7Var.g;
                        if (tq7Var2 != null) {
                            tq7Var2.g3.O(false);
                            if (z && i18 >= 0) {
                                uq7Var.g.f3.g1(i18 + i21, i2);
                            }
                            uq7Var.g.post(new aq7(xq7Var, (byte) 5));
                            return;
                        }
                        return;
                    }
                    TL_feed.ForYouFeed forYouFeed = (TL_feed.ForYouFeed) tLObject3;
                    Long valueOf = (forYouFeed.flags & 1) != 0 ? Long.valueOf(forYouFeed.recommendation_id) : null;
                    xq7Var.k0(forYouFeed.users, forYouFeed.chats);
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList<TL_feed.FeedItem> arrayList9 = forYouFeed.items;
                    int size5 = arrayList9.size();
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = 0;
                    while (i23 < size5) {
                        TL_feed.FeedItem feedItem = arrayList9.get(i23);
                        i23++;
                        TL_feed.FeedItem feedItem2 = feedItem;
                        ArrayList<TL_feed.FeedItem> arrayList10 = arrayList9;
                        if (feedItem2 instanceof TL_feed.TL_feedItemMessage) {
                            TLRPC.Message message5 = ((TL_feed.TL_feedItemMessage) feedItem2).message;
                            i4 = i6;
                            i25++;
                            xq7.i0(uq7Var, Collections.singletonList(message5), new xc4(valueOf, i25, "preview"));
                            int size6 = arrayList4.size();
                            if (xq7Var.g0(uq7Var, message5, i24)) {
                                if (arrayList4.size() > size6) {
                                    i24++;
                                }
                                arrayList8.add(xq7.d1(message5));
                            }
                        } else {
                            i4 = i6;
                            if (feedItem2 instanceof TL_feed.TL_feedItemMessageGroup) {
                                ArrayList<TLRPC.Message> arrayList11 = ((TL_feed.TL_feedItemMessageGroup) feedItem2).messages;
                                if (arrayList11 != null) {
                                    i25++;
                                    xq7.i0(uq7Var, arrayList11, new xc4(valueOf, i25, "preview"));
                                }
                                TLRPC.Message Y0 = xq7.Y0(arrayList11);
                                int size7 = arrayList4.size();
                                if (xq7Var.g0(uq7Var, Y0, i24)) {
                                    i5 = size5;
                                    if (arrayList4.size() > size7) {
                                        i24++;
                                    }
                                    if (Y0 != null) {
                                        arrayList8.add(xq7.d1(Y0));
                                    }
                                } else {
                                    i5 = size5;
                                }
                                if (arrayList11 != null) {
                                    int size8 = arrayList11.size();
                                    int i26 = 0;
                                    while (i26 < size8) {
                                        TLRPC.Message message6 = arrayList11.get(i26);
                                        i26++;
                                        ArrayList<TLRPC.Message> arrayList12 = arrayList11;
                                        TLRPC.Message message7 = message6;
                                        if (message7 != Y0) {
                                            xq7Var.g0(uq7Var, message7, i24);
                                        }
                                        arrayList11 = arrayList12;
                                    }
                                }
                                i6 = i4;
                                arrayList9 = arrayList10;
                                size5 = i5;
                            }
                        }
                        i5 = size5;
                        i6 = i4;
                        arrayList9 = arrayList10;
                        size5 = i5;
                    }
                    int i27 = i6;
                    if (i24 > 0) {
                        if (z) {
                            hashSet.addAll(arrayList8);
                        }
                        xq7.q1(uq7Var);
                        xq7Var.h1(0);
                        tq7 tq7Var3 = uq7Var.g;
                        if (tq7Var3 != null) {
                            tq7Var3.g3.O(false);
                            if (z && i27 >= 0) {
                                uq7Var.g.f3.g1(i27 + i24, i2);
                            }
                            uq7Var.g.post(new aq7(xq7Var, (byte) 4));
                            return;
                        }
                        return;
                    }
                    return;
                }
                i2 = 0;
                if (i16 == 0) {
                }
                int i182 = i6;
                if (i16 == 1) {
                    return;
                } else {
                    return;
                }
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i28 = this.b;
                ArrayList arrayList13 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof osb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    return;
                }
                String M0 = qf6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i28 >= 0 && i28 < arrayList13.size()) {
                    ((ou7) arrayList13.get(i28)).f = M0;
                }
                ((osb) view).c(qf6.M0(2131743253, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                pw0 pw0Var = (pw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i29 = this.b;
                sv7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (pw0Var != null) {
                    boolean z4 = pw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    pw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i29).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 16:
                bxa bxaVar = (bxa) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i30 = this.b;
                bxaVar.run();
                gy7.v(tL_starGiftUnique, qf6.a0(null, null, 2131749465, str3));
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                pl.f3(new ww1(i30, 0, 0L, str4, false), gy7.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i31 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = qf6.M0(2131747359, null);
                alertDialog$Builder.a.U = qf6.M0(2131747360, null);
                alertDialog$Builder.j(qf6.M0(2131751555, null), new nn((Object) passkeysActivity, (Object) passkey, (Object) str5, i31, (byte) 6));
                alertDialog$Builder.g(qf6.M0(2131752562, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i32 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                jic jicVar = (jic) this.e;
                qd qdVar = new qd(3, null, context);
                qdVar.q(500L);
                qdVar.setOnCancelListener(new pq2(i32, ConnectionsManager.getInstance(i32).sendRequestTyped(registerpasskey, new qc(z3 ? 1 : 0), new ne7(qdVar, jicVar, b2)), jicVar, b5));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                hr5 hr5Var = (hr5) this.d;
                int i33 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        ka4 ka4Var = new ka4(a.b);
                        ka4Var.g(0);
                        ka4Var.f(0);
                        ka4Var.b = false;
                        la4Var = ka4Var.a();
                        if (la4Var.c.k()) {
                            oo3 oo3Var = new oo3((byte) 4);
                            Bitmap bitmap = hr5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            oo3Var.d = bitmap;
                            pd0 pd0Var = (pd0) oo3Var.b;
                            pd0Var.a = width;
                            pd0Var.b = height;
                            pd0Var.c = i33;
                            pl.e3(new tv6((Object) photoViewer, (Object) str6, la4Var.h(oo3Var).size() != 0, (byte) 13));
                        } else {
                            if (e21.a) {
                                ve4.d("face detection is not operational");
                            }
                            pl.e3(new bb8(photoViewer, hr5Var, str6, b4));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r10.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    ve4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                la4Var.d();
                return;
            case 20:
                wg8 wg8Var = (wg8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                bm6 bm6Var3 = (bm6) this.e;
                c41.v(wg8Var.S2.E, null, frameLayout, bm6Var3.m(), bm6Var3.m() == 1 ? ((TLRPC.Dialog) bm6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                rj.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((q59) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                q59 q59Var = (q59) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i34 = this.b;
                q59Var.W4 = false;
                if (q59Var.X4 == null) {
                    q59Var.X4 = bitmap2;
                    q59Var.Y4 = iArr2;
                    q59Var.Z4 = i34;
                    return;
                }
                return;
            case 24:
                a();
                return;
            case 25:
                a2a.c(((a2a) this.c).getContext(), this.b, ((x1a) this.d).a.g(), (stb) this.e);
                return;
            case 26:
                h3a h3aVar = (h3a) this.c;
                TLRPC.Message message8 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i35 = this.b;
                TLRPC.MessageAction messageAction = message8.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                h3aVar.getMessagesStorage().d2(message8.random_id, 0L, Integer.valueOf(message8.id), message8.id, messages_sentencryptedmessage.date, 0, 0);
                pl.e3(new q49(h3aVar, message8, i35, b3));
                return;
            case 27:
                b();
                return;
            case 28:
                c();
                return;
            default:
                hka hkaVar = (hka) this.c;
                int i36 = this.b;
                TLObject tLObject4 = (TLObject) this.d;
                String str7 = (String) this.e;
                HashMap hashMap = hkaVar.w;
                if (i36 != hkaVar.E) {
                    return;
                }
                hkaVar.y = 0;
                if (tLObject4 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject4;
                    ah7.s1(hkaVar.c).k4(webpagepreview.users, false);
                    ah7.s1(hkaVar.c).d4(webpagepreview.chats, false);
                    TLRPC.MessageMedia messageMedia = webpagepreview.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaWebPage) {
                        webPage = ((TLRPC.TL_messageMediaWebPage) messageMedia).webpage;
                        if (!(webPage instanceof TLRPC.TL_webPage)) {
                            if (hashMap.size() > 5) {
                                Iterator it = hashMap.keySet().iterator();
                                while (it.hasNext() && hashMap.size() > 5) {
                                    it.next();
                                    it.remove();
                                }
                            }
                            hashMap.put(str7, webPage);
                            hkaVar.x = webPage;
                            hka.a(hkaVar.a[0], webPage, str7);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            hkaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            hkaVar.x = null;
                            if (hkaVar.b != 0) {
                                hkaVar.b = (byte) 0;
                                gka gkaVar = hkaVar.I;
                                if (gkaVar != null) {
                                    ((xi3) gkaVar).f(0);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                webPage = null;
                if (!(webPage instanceof TLRPC.TL_webPage)) {
                }
        }
    }

    public /* synthetic */ w76(lia liaVar, hia hiaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = liaVar;
        this.e = hiaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ w76(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ w76(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ w76(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}

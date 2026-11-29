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
import java.util.HashMap;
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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class v56 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ v56(int i, TLRPC.TL_error tL_error, e eVar, TLRPC.TL_payments_assignPlayMarketTransaction tL_payments_assignPlayMarketTransaction) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = tL_payments_assignPlayMarketTransaction;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081  */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r2v62, types: [int] */
    /* JADX WARN: Type inference failed for: r2v63 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v67, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v69, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v109 */
    /* JADX WARN: Type inference failed for: r3v110 */
    /* JADX WARN: Type inference failed for: r3v111 */
    /* JADX WARN: Type inference failed for: r3v112 */
    /* JADX WARN: Type inference failed for: r3v29, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v34, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v36 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v41 */
    /* JADX WARN: Type inference failed for: r3v43 */
    /* JADX WARN: Type inference failed for: r3v44, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r4v24, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r8v0, types: [n94] */
    /* JADX WARN: Type inference failed for: r8v1, types: [vz0] */
    /* JADX WARN: Type inference failed for: r8v2, types: [vz0] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        TLRPC.WebPage webPage;
        byte b = 7;
        byte b2 = 4;
        byte b3 = 3;
        n94 n94Var = null;
        byte b4 = 1;
        switch (this.a) {
            case 0:
                j66 j66Var = (j66) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i2 = this.b;
                TLRPC.TL_messages_inactiveChats tL_messages_inactiveChats = (TLRPC.TL_messages_inactiveChats) this.e;
                u99 u99Var = j66Var.n1;
                ArrayList arrayList2 = j66Var.v2;
                arrayList2.clear();
                ArrayList arrayList3 = j66Var.u2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i3 = 0; i3 < i2; i3++) {
                    arrayList3.add(tL_messages_inactiveChats.chats.get(i3));
                }
                j66Var.D2 = false;
                j66Var.E2.b(j66Var.i2 + 4);
                int i4 = 0;
                while (true) {
                    if (i4 >= u99Var.getChildCount()) {
                        i = 0;
                    } else if (u99Var.getChildAt(i4) instanceof h66) {
                        i = u99Var.getChildAt(i4).getTop();
                    } else {
                        i4++;
                    }
                }
                j66Var.y1();
                if (j66Var.g2 >= 0 && i != 0) {
                    ((v66) u99Var.getLayoutManager()).g1(j66Var.g2 + 1, i);
                }
                if (j66Var.H2 == null) {
                    j66Var.H2 = j66.g1(j66Var.c2, j66Var.a);
                }
                int max = Math.max(arrayList3.size(), j66Var.H2.e);
                g66 g66Var = j66Var.s2;
                if (g66Var != null) {
                    g66Var.j(max, false);
                    j66Var.s2.setBagePosition(max / j66Var.H2.f);
                    g66 g66Var2 = j66Var.s2;
                    g66Var2.I = true;
                    g66Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                wb6 wb6Var = (wb6) this.c;
                int i5 = this.b;
                TLObject tLObject = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (wb6Var.w) {
                    return;
                }
                if (!wb6Var.F && i5 == wb6Var.E) {
                    if (tLObject instanceof Vector) {
                        if (((Vector) tLObject).toIntArray().contains(Integer.valueOf(wb6Var.E))) {
                            wb6Var.v();
                        } else {
                            wb6Var.x();
                        }
                    } else if (tLObject instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
                        ye7.t1(wb6Var.e).k4(groupcall.users, false);
                        ye7.t1(wb6Var.e).d4(groupcall.chats, false);
                        wb6Var.s = groupcall.call;
                        op7.f(wb6Var.e).k(op7.F2, Long.valueOf(wb6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            fd4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            hm.c3(new ub6(wb6Var, (byte) 6));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            hm.c3(new ub6(wb6Var, b));
                        }
                    }
                }
                if (wb6Var.I) {
                    Runnable runnable = wb6Var.J;
                    if (runnable != null) {
                        hm.r(runnable);
                    }
                    ub6 ub6Var = new ub6(wb6Var, (byte) 8);
                    wb6Var.J = ub6Var;
                    hm.d3(ub6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((nd6) this.c).f((ld6) this.d, null, true, this.b, (ec7) this.e);
                return;
            case 3:
                iu6 iu6Var = (iu6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i6 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = iu6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i6);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = iu6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i6);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    fd4.g(e, true);
                    return;
                }
            case 4:
                p17 p17Var = (p17) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i7 = this.b;
                zca zcaVar = (zca) this.e;
                oz6 oz6Var = p17Var.b;
                oz6Var.B0();
                uy6 M = oz6Var.M(iBinder);
                au2 au2Var = M != null ? (au2) ((qt) oz6Var.c).get(M) : null;
                r8 = au2Var != null ? au2Var.b : 0;
                if (r8 != 0) {
                    synchronized (r8.c) {
                        cba cbaVar = (cba) ((qt) r8.d).remove(Integer.valueOf(i7));
                        if (cbaVar != null) {
                            if (cbaVar.r.getClass() == zca.class) {
                                cbaVar.l(zcaVar);
                            } else {
                                rid.f("SequencedFutureManager", "Type mismatch, expected " + cbaVar.r.getClass() + ", but was " + zca.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                p17 p17Var2 = (p17) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                l17 l17Var = (l17) this.e;
                int i8 = this.b;
                uy6 M2 = p17Var2.b.M(iBinder2);
                if (M2 != null) {
                    l17Var.a(M2, i8);
                    return;
                }
                return;
            case 6:
                ((ye7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getReplies) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((ye7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getSavedHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((ye7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getPeerDialogs) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((ye7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (TLRPC.TL_messages_getHistory) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                ye7 ye7Var = (ye7) this.c;
                zj6 zj6Var = (zj6) this.d;
                zj6 zj6Var2 = (zj6) this.e;
                int i9 = this.b;
                ye7Var.M1 = false;
                if (zj6Var == null && zj6Var2 == null) {
                    ye7Var.N1 = 0;
                    ye7Var.O1 = null;
                    ye7Var.P1 = null;
                    return;
                }
                ye7Var.N1 = i9;
                ye7Var.O1 = zj6Var;
                ye7Var.P1 = zj6Var2;
                if (ye7Var.Q1 != null) {
                    Utilities.d.a(ye7Var.Q1);
                    ye7Var.Q1 = null;
                }
                if (ye7Var.G(false)) {
                    return;
                }
                ye7Var.Q1 = new tc7(ye7Var, b);
                Utilities.d.d(ye7Var.Q1, Math.abs(ye7Var.getConnectionsManager().getCurrentTime() - ye7Var.N1) * 1000);
                return;
            case 11:
                ye7 ye7Var2 = (ye7) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i10 = this.b;
                be7 be7Var = (be7) this.e;
                if (!(tLObject2 instanceof TL_chatlists.TL_chatlists_chatlistUpdates)) {
                    be7Var.a = false;
                    return;
                }
                TL_chatlists.TL_chatlists_chatlistUpdates tL_chatlists_chatlistUpdates = (TL_chatlists.TL_chatlists_chatlistUpdates) tLObject2;
                ye7Var2.d4(tL_chatlists_chatlistUpdates.chats, false);
                ye7Var2.k4(tL_chatlists_chatlistUpdates.users, false);
                SparseArray sparseArray = ye7Var2.d0;
                be7 be7Var2 = new be7();
                be7Var2.a = false;
                be7Var2.b = System.currentTimeMillis();
                be7Var2.c = tL_chatlists_chatlistUpdates;
                sparseArray.put(i10, be7Var2);
                ye7Var2.getNotificationCenter().k(op7.C5, Integer.valueOf(i10));
                return;
            case 12:
                nh7 nh7Var = (nh7) this.c;
                ?? r2 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        nh7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r2).stepThis().dispose();
                        r2 = nh7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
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
                                            nh7Var.p(e, true);
                                            r3 = r3;
                                            r2.dispose();
                                            r4.run(r3, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            nh7Var.p(e, true);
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
                ((qo7) this.c).o0(this.b, (s67) this.e, (ArrayList) this.d);
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i11 = this.b;
                ArrayList arrayList4 = notificationsCustomSettingsActivity.J;
                int[] iArr = notificationsCustomSettingsActivity.E;
                if (!(view instanceof rpb)) {
                    notificationsCustomSettingsActivity.q0(true);
                    return;
                }
                String M0 = nd6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i11 >= 0 && i11 < arrayList4.size()) {
                    ((wr7) arrayList4.get(i11)).f = M0;
                }
                ((rpb) view).c(nd6.M0(2131743237, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                qw0 qw0Var = (qw0) this.d;
                TLRPC.TL_messages_requestUrlAuth tL_messages_requestUrlAuth = (TLRPC.TL_messages_requestUrlAuth) this.e;
                int i12 = this.b;
                zs7.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (qw0Var != null) {
                    boolean z = qw0.R0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    qw0Var.v("oauth_result_failed", jSONObject);
                }
                if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
                    return;
                }
                TLRPC.TL_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLRPC.TL_messages_declineUrlAuth();
                tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
                ConnectionsManager.getInstance(i12).sendRequest(tL_messages_declineUrlAuth, null);
                return;
            case 16:
                eua euaVar = (eua) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i13 = this.b;
                euaVar.run();
                nv7.v(tL_starGiftUnique, nd6.a0(null, null, 2131749441, str3));
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                hm.d3(new yw1(i13, 0, 0L, str4, false), nv7.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                TL_account.Passkey passkey = (TL_account.Passkey) this.d;
                String str5 = (String) this.e;
                int i14 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.S = nd6.M0(2131747340, null);
                alertDialog$Builder.a.U = nd6.M0(2131747341, null);
                alertDialog$Builder.j(nd6.M0(2131751531, null), new ao((Object) passkeysActivity, (Object) passkey, (Object) str5, i14, (byte) 6));
                alertDialog$Builder.g(nd6.M0(2131752538, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i15 = this.b;
                TL_account.registerPasskey registerpasskey = (TL_account.registerPasskey) this.d;
                kfc kfcVar = (kfc) this.e;
                ie ieVar = new ie(3, null, context);
                ieVar.q(500L);
                ieVar.setOnCancelListener(new eq2(i15, ConnectionsManager.getInstance(i15).sendRequestTyped(registerpasskey, new lc(r10 ? (byte) 1 : (byte) 0), new yb7(ieVar, kfcVar, b)), kfcVar, b4));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                hp5 hp5Var = (hp5) this.d;
                int i16 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.e9;
                try {
                    try {
                        m94 m94Var = new m94(a.b);
                        m94Var.g(0);
                        m94Var.f(0);
                        m94Var.b = false;
                        n94Var = m94Var.a();
                        if (n94Var.c.k()) {
                            wn3 wn3Var = new wn3((byte) 4);
                            Bitmap bitmap = hp5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            wn3Var.d = bitmap;
                            rd0 rd0Var = (rd0) wn3Var.b;
                            rd0Var.a = width;
                            rd0Var.b = height;
                            rd0Var.c = i16;
                            hm.c3(new tt6((Object) photoViewer, (Object) str6, n94Var.h(wn3Var).size() != 0, (byte) 13));
                        } else {
                            if (f21.a) {
                                fd4.d("face detection is not operational");
                            }
                            hm.c3(new kf7((Object) photoViewer, (Object) hp5Var, (Object) str6, (byte) 29));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r8.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    fd4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                n94Var.d();
                return;
            case 20:
                de8 de8Var = (de8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                zj6 zj6Var3 = (zj6) this.e;
                d41.v(de8Var.W2.E, null, frameLayout, zj6Var3.m(), zj6Var3.m() == 1 ? ((TLRPC.Dialog) zj6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                jk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (TLRPC.TL_payments_assignPlayMarketTransaction) this.e, new Object[0]);
                return;
            case 22:
                ((w29) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                w29 w29Var = (w29) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i17 = this.b;
                w29Var.W4 = false;
                if (w29Var.X4 == null) {
                    w29Var.X4 = bitmap2;
                    w29Var.Y4 = iArr2;
                    w29Var.Z4 = i17;
                    return;
                }
                return;
            case 24:
                q39 q39Var = (q39) this.c;
                ArrayList arrayList5 = q39Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i18 = this.b;
                int i19 = q39Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    p39 c = q39Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        p39 p39Var = new p39();
                        p39Var.a = message.quick_reply_shortcut_id;
                        p39Var.d = message.id;
                        s67 s67Var = new s67(i19, message, false, true);
                        p39Var.e = s67Var;
                        s67Var.r0(false);
                        if (str7 != null) {
                            p39Var.b = str7;
                            q39Var.a(str7);
                        }
                        p39Var.e.l(i18, str7);
                        p39Var.f = 1;
                        arrayList5.add(p39Var);
                        for (int i20 = 0; i20 < arrayList5.size(); i20++) {
                            ((p39) arrayList5.get(i20)).c = i20;
                        }
                        nh7 a0 = nh7.a0(i19);
                        a0.a.c(new d29(a0, p39Var, b3));
                        op7.f(i19).k(op7.F1, new Object[0]);
                    } else {
                        int i21 = c.d;
                        int i22 = message.id;
                        if (i21 == i22) {
                            c.d = i22;
                            s67 s67Var2 = new s67(i19, message, false, true);
                            c.e = s67Var2;
                            s67Var2.r0(false);
                            q39Var.l();
                            op7.f(i19).k(op7.F1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            q39Var.l();
                            op7.f(i19).k(op7.F1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i18 == 0) {
                    ArrayList arrayList6 = new ArrayList();
                    arrayList6.add(message);
                    nh7.a0(i19).k1(arrayList6, true, true, false, sr3.q(i19).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = aec.h(i19).e();
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(new s67(i19, message, true, true));
                    ye7.t1(i19).A5(5, e8, arrayList7);
                    return;
                }
                return;
            case 25:
                iz9.c(((iz9) this.c).getContext(), this.b, ((fz9) this.d).a.g(), (wqb) this.e);
                return;
            case 26:
                p0a p0aVar = (p0a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                TLRPC.messages_SentEncryptedMessage messages_sentencryptedmessage = (TLRPC.messages_SentEncryptedMessage) this.e;
                int i23 = this.b;
                TLRPC.MessageAction messageAction = message2.action;
                if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        messages_sentencryptedmessage.date = 0;
                    }
                }
                p0aVar.getMessagesStorage().c2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, messages_sentencryptedmessage.date, 0, 0);
                hm.c3(new p59(p0aVar, message2, i23, b2));
                return;
            case 27:
                TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
                yu0 yu0Var = (yu0) this.d;
                int i24 = this.b;
                TLRPC.User user = (TLRPC.User) this.e;
                if (userFull == null) {
                    yu0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    hfa.b(i24, user, userFull, yu0Var);
                    return;
                }
            case 28:
                qfa qfaVar = (qfa) this.c;
                mfa mfaVar = (mfa) this.e;
                int i25 = this.b;
                ArrayList arrayList8 = (ArrayList) this.d;
                ArrayList arrayList9 = qfaVar.c;
                boolean z2 = mfaVar != null;
                qfaVar.d = z2;
                if (!z2 || i25 < 0 || i25 >= arrayList9.size()) {
                    qfaVar.i = arrayList8;
                } else {
                    qfaVar.a++;
                    ((pfa) arrayList9.get(i25)).c++;
                    qfaVar.g.edit().putInt(mk9.k(i25, "score"), ((pfa) arrayList9.get(i25)).c).putInt("scoreall", qfaVar.a).apply();
                    qfaVar.i = null;
                }
                qfaVar.e.a(mfaVar);
                return;
            default:
                mha mhaVar = (mha) this.c;
                int i26 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                String str8 = (String) this.e;
                HashMap hashMap = mhaVar.w;
                if (i26 != mhaVar.E) {
                    return;
                }
                mhaVar.y = 0;
                if (tLObject3 instanceof TL_account.webPagePreview) {
                    TL_account.webPagePreview webpagepreview = (TL_account.webPagePreview) tLObject3;
                    ye7.t1(mhaVar.c).k4(webpagepreview.users, false);
                    ye7.t1(mhaVar.c).d4(webpagepreview.chats, false);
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
                            hashMap.put(str8, webPage);
                            mhaVar.x = webPage;
                            mha.a(mhaVar.a[0], webPage, str8);
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPagePending) {
                            mhaVar.x = webPage;
                            return;
                        }
                        if (webPage instanceof TLRPC.TL_webPageEmpty) {
                            mhaVar.x = null;
                            if (mhaVar.b != 0) {
                                mhaVar.b = (byte) 0;
                                lha lhaVar = mhaVar.I;
                                if (lhaVar != null) {
                                    ((gi3) lhaVar).e(0);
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

    public /* synthetic */ v56(qo7 qo7Var, int i, s67 s67Var, ArrayList arrayList) {
        this.a = (byte) 13;
        this.c = qo7Var;
        this.b = i;
        this.e = s67Var;
        this.d = arrayList;
    }

    public /* synthetic */ v56(qfa qfaVar, mfa mfaVar, int i, ArrayList arrayList) {
        this.a = (byte) 28;
        this.c = qfaVar;
        this.e = mfaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ v56(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ v56(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ v56(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}

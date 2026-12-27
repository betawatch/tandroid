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
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wg6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ wg6(int i, TLRPC.TL_error tL_error, e eVar, rcd rcdVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = rcdVar;
    }

    private final void a() {
        tfa tfaVar = (tfa) this.c;
        TLRPC.Message message = (TLRPC.Message) this.d;
        jnc jncVar = (jnc) this.e;
        TLRPC.MessageAction messageAction = message.action;
        if (messageAction instanceof TLRPC.TL_messageEncryptedAction) {
            TLRPC.DecryptedMessageAction decryptedMessageAction = messageAction.encryptedAction;
            if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                jncVar.date = 0;
            }
        }
        tfaVar.getMessagesStorage().g2(message.random_id, 0L, Integer.valueOf(message.id), message.id, jncVar.date, 0, 0);
        an.h3(new p89((Object) tfaVar, (Object) message, this.b, (byte) 9));
    }

    private final void b() {
        TLRPC.UserFull userFull = (TLRPC.UserFull) this.c;
        pw0 pw0Var = (pw0) this.d;
        TLRPC.User user = (TLRPC.User) this.e;
        if (userFull == null) {
            pw0Var.a(Boolean.FALSE, "cancelled");
        } else {
            eva.b(this.b, user, userFull, pw0Var);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v81, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r11v0, types: [sf4] */
    /* JADX WARN: Type inference failed for: r11v1, types: [m11] */
    /* JADX WARN: Type inference failed for: r11v2, types: [m11] */
    /* JADX WARN: Type inference failed for: r2v30, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$TL_messages_stickerSet] */
    /* JADX WARN: Type inference failed for: r2v52, types: [int] */
    /* JADX WARN: Type inference failed for: r2v53 */
    /* JADX WARN: Type inference failed for: r2v54 */
    /* JADX WARN: Type inference failed for: r2v55, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v56, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r2v58, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r3v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v40, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v42 */
    /* JADX WARN: Type inference failed for: r4v24, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v13, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.StringBuilder] */
    @Override // java.lang.Runnable
    public final void run() {
        int i;
        TLObject tLObject;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        boolean z;
        byte b = 7;
        sf4 sf4Var = null;
        int i2 = 0;
        switch (this.a) {
            case 0:
                kh6 kh6Var = (kh6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                jmc jmcVar = (jmc) this.e;
                oo9 oo9Var = kh6Var.m1;
                ArrayList arrayList2 = kh6Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = kh6Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(jmcVar.chats.get(i4));
                }
                kh6Var.C2 = false;
                kh6Var.D2.b(kh6Var.h2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= oo9Var.getChildCount()) {
                        i = 0;
                    } else if (oo9Var.getChildAt(i5) instanceof ih6) {
                        i = oo9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                kh6Var.t1();
                if (kh6Var.f2 >= 0 && i != 0) {
                    ((xh6) oo9Var.getLayoutManager()).g1(kh6Var.f2 + 1, i);
                }
                if (kh6Var.G2 == null) {
                    kh6Var.G2 = kh6.b1(kh6Var.b2, kh6Var.a);
                }
                int max = Math.max(arrayList3.size(), kh6Var.G2.b);
                hh6 hh6Var = kh6Var.r2;
                if (hh6Var != null) {
                    hh6Var.j(max, false);
                    kh6Var.r2.setBagePosition(max / kh6Var.G2.c);
                    hh6 hh6Var2 = kh6Var.r2;
                    hh6Var2.L = true;
                    hh6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                ym6 ym6Var = (ym6) this.c;
                int i6 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.e;
                if (ym6Var.w) {
                    return;
                }
                if (!ym6Var.I && i6 == ym6Var.H) {
                    if (tLObject2 instanceof Vector) {
                        if (((Vector) tLObject2).toIntArray().contains(Integer.valueOf(ym6Var.H))) {
                            ym6Var.v();
                        } else {
                            ym6Var.x();
                        }
                    } else if (tLObject2 instanceof TL_phone.groupCall) {
                        TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject2;
                        kq7.w1(ym6Var.e).q4(groupcall.users, false);
                        kq7.w1(ym6Var.e).j4(groupcall.chats, false);
                        ym6Var.s = groupcall.call;
                        e38.f(ym6Var.e).k(e38.H2, Long.valueOf(ym6Var.s.id));
                    } else if (tL_error != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error.text)) {
                            mk4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            an.h3(new wm6(ym6Var, (byte) 6));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                            an.h3(new wm6(ym6Var, b));
                        }
                    }
                }
                if (ym6Var.L) {
                    Runnable runnable = ym6Var.M;
                    if (runnable != null) {
                        an.r(runnable);
                    }
                    wm6 wm6Var = new wm6(ym6Var, (byte) 8);
                    ym6Var.M = wm6Var;
                    an.i3(wm6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((qo6) this.c).f((no6) this.d, null, true, this.b, (pn7) this.e);
                return;
            case 3:
                q57 q57Var = (q57) this.c;
                ?? r2 = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (r2 != null) {
                        SQLitePreparedStatement executeFast = q57Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(r2.getObjectSize());
                        r2.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i7);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = q57Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    mk4.g(e, true);
                    return;
                }
            case 4:
                uc7 uc7Var = (uc7) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                usa usaVar = (usa) this.e;
                ta7 ta7Var = uc7Var.b;
                ta7Var.L0();
                z97 L = ta7Var.L(iBinder);
                lx2 lx2Var = L != null ? (lx2) ((pu) ta7Var.c).get(L) : null;
                r11 = lx2Var != null ? lx2Var.b : 0;
                if (r11 != 0) {
                    synchronized (r11.c) {
                        sqa sqaVar = (sqa) ((pu) r11.d).remove(Integer.valueOf(i8));
                        if (sqaVar != null) {
                            if (sqaVar.r.getClass() == usa.class) {
                                sqaVar.l(usaVar);
                            } else {
                                rmf.g("SequencedFutureManager", "Type mismatch, expected " + sqaVar.r.getClass() + ", but was " + usa.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                uc7 uc7Var2 = (uc7) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                qc7 qc7Var = (qc7) this.e;
                int i9 = this.b;
                z97 L2 = uc7Var2.b.L(iBinder2);
                if (L2 != null) {
                    qc7Var.a(L2, i9);
                    return;
                }
                return;
            case 6:
                ((kq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (u6d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((kq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (v7d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((kq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (a8d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((kq7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (k7d) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                kq7 kq7Var = (kq7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i10 = this.b;
                mp7 mp7Var = (mp7) this.e;
                if (!(tLObject3 instanceof vic)) {
                    mp7Var.a = false;
                    return;
                }
                vic vicVar = (vic) tLObject3;
                kq7Var.j4(vicVar.chats, false);
                kq7Var.q4(vicVar.users, false);
                SparseArray sparseArray = kq7Var.i0;
                mp7 mp7Var2 = new mp7();
                mp7Var2.a = false;
                mp7Var2.b = System.currentTimeMillis();
                mp7Var2.c = vicVar;
                sparseArray.put(i10, mp7Var2);
                kq7Var.getNotificationCenter().k(e38.I5, Integer.valueOf(i10));
                return;
            case 11:
                kq7 kq7Var2 = (kq7) this.c;
                fv6 fv6Var = (fv6) this.d;
                fv6 fv6Var2 = (fv6) this.e;
                int i11 = this.b;
                kq7Var2.R1 = false;
                if (fv6Var == null && fv6Var2 == null) {
                    kq7Var2.S1 = 0;
                    kq7Var2.T1 = null;
                    kq7Var2.U1 = null;
                    return;
                }
                kq7Var2.S1 = i11;
                kq7Var2.T1 = fv6Var;
                kq7Var2.U1 = fv6Var2;
                if (kq7Var2.V1 != null) {
                    Utilities.d.a(kq7Var2.V1);
                    kq7Var2.V1 = null;
                }
                if (kq7Var2.G(false)) {
                    return;
                }
                kq7Var2.V1 = new xn7(kq7Var2, b);
                Utilities.d.c(kq7Var2.V1, Math.abs(kq7Var2.getConnectionsManager().getCurrentTime() - kq7Var2.S1) * 1000);
                return;
            case 12:
                at7 at7Var = (at7) this.c;
                ?? r22 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    try {
                        at7Var.b.executeFast("DELETE FROM botcache WHERE date < " + r22).stepThis().dispose();
                        r22 = at7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                    } catch (Throwable th) {
                        th = th;
                    }
                    try {
                        try {
                            if (r22.next()) {
                                try {
                                    byteBufferValue = r22.byteBufferValue(0);
                                } catch (Exception e2) {
                                    e = e2;
                                    tLObject = null;
                                }
                                if (byteBufferValue != null) {
                                    int readInt32 = byteBufferValue.readInt32(false);
                                    tLObject = readInt32 == 911761060 ? TLRPC.TL_messages_botCallbackAnswer.TLdeserialize(byteBufferValue, readInt32, false) : TLRPC.messages_BotResults.TLdeserialize(byteBufferValue, readInt32, false);
                                    try {
                                        byteBufferValue.reuse();
                                    } catch (Exception e3) {
                                        e = e3;
                                        try {
                                            at7Var.p(e, true);
                                            r22.dispose();
                                            r4.run(tLObject, null);
                                            return;
                                        } catch (Exception e4) {
                                            e = e4;
                                            at7Var.p(e, true);
                                            r4.run(tLObject, null);
                                            if (r22 != 0) {
                                                r22.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    }
                                    r22.dispose();
                                    r4.run(tLObject, null);
                                    return;
                                }
                            }
                            tLObject = null;
                            r22.dispose();
                            r4.run(tLObject, null);
                            return;
                        } catch (Exception e5) {
                            e = e5;
                            tLObject = null;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        r3 = 0;
                        r4.run(r3, null);
                        if (r22 != 0) {
                            r22.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e6) {
                    e = e6;
                    r22 = 0;
                    tLObject = null;
                } catch (Throwable th3) {
                    th = th3;
                    r22 = 0;
                    r3 = 0;
                }
            case 13:
                TLObject tLObject4 = (TLObject) this.c;
                int i12 = this.b;
                j2d j2dVar = (j2d) this.d;
                t18 t18Var = (t18) this.e;
                boolean z2 = tLObject4 instanceof TLRPC.TL_boolTrue;
                if (z2) {
                    ArrayList<Integer> arrayList4 = j2dVar.category_ids;
                    TL_feed.TL_interestCategories f = p18.f(i12);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        p18.e(i12).r(i12);
                    }
                }
                t18Var.a(Boolean.valueOf(z2));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i13 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof fqd)) {
                    notificationsCustomSettingsActivity.y0(true);
                    return;
                }
                String M0 = qo6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i13 >= 0 && i13 < arrayList5.size()) {
                    ((l58) arrayList5.get(i13)).f = M0;
                }
                ((fqd) view).c(qo6.M0(2131743063, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                hy0 hy0Var = (hy0) this.d;
                jad jadVar = (jad) this.e;
                int i14 = this.b;
                o68.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (hy0Var != null) {
                    boolean z3 = hy0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    hy0Var.v("oauth_result_failed", jSONObject);
                }
                if (jadVar == null || TextUtils.isEmpty(jadVar.url)) {
                    return;
                }
                z3d z3dVar = new z3d();
                z3dVar.url = jadVar.url;
                ConnectionsManager.getInstance(i14).sendRequest(z3dVar, null);
                return;
            case 16:
                mab mabVar = (mab) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i15 = this.b;
                mabVar.run();
                u98.x(tL_starGiftUnique, qo6.a0(null, null, 2131749373, str3), null);
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                an.i3(new ty1(i15, 0, 0L, str4, false), u98.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                m6c m6cVar = (m6c) this.d;
                String str5 = (String) this.e;
                int i16 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = qo6.M0(2131747210, null);
                alertDialog$Builder.a.X = qo6.M0(2131747211, null);
                alertDialog$Builder.j(qo6.M0(2131751521, null), new ap((Object) passkeysActivity, (Object) m6cVar, (Object) str5, i16, (byte) 6));
                alertDialog$Builder.g(qo6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i17 = this.b;
                htc htcVar = (htc) this.d;
                jhe jheVar = (jhe) this.e;
                df dfVar = new df(3, null, context);
                dfVar.r(500L);
                dfVar.setOnCancelListener(new jt2(i17, ConnectionsManager.getInstance(i17).sendRequestTyped(htcVar, new oc((byte) 0), new en7(dfVar, jheVar, (byte) 8)), jheVar, (byte) 1));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                qz5 qz5Var = (qz5) this.d;
                int i18 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.i9;
                try {
                    try {
                        rf4 rf4Var = new rf4(a.b);
                        rf4Var.g(0);
                        rf4Var.f(0);
                        rf4Var.b = false;
                        sf4Var = rf4Var.a();
                        if (sf4Var.c.k()) {
                            t63 t63Var = new t63((byte) 9);
                            Bitmap bitmap = qz5Var.c;
                            int width = bitmap.getWidth();
                            int height = bitmap.getHeight();
                            t63Var.d = bitmap;
                            jf0 jf0Var = (jf0) t63Var.b;
                            jf0Var.a = width;
                            jf0Var.b = height;
                            jf0Var.c = i18;
                            an.h3(new y47((Object) photoViewer, (Object) str6, sf4Var.h(t63Var).size() != 0, (byte) 14));
                        } else {
                            if (a41.a) {
                                mk4.d("face detection is not operational");
                            }
                            an.h3(new m98((Object) photoViewer, (Object) qz5Var, (Object) str6, (byte) 15));
                        }
                    } catch (Throwable th4) {
                        if (0 != 0) {
                            r11.d();
                        }
                        throw th4;
                    }
                } catch (Exception e7) {
                    mk4.g(e7, true);
                    if (0 == 0) {
                        return;
                    }
                }
                sf4Var.d();
                return;
            case 20:
                ms8 ms8Var = (ms8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                fv6 fv6Var3 = (fv6) this.e;
                x51.v(ms8Var.V2.H, null, frameLayout, fv6Var3.m(), fv6Var3.m() == 1 ? ((TLRPC.Dialog) fv6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                dl.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (rcd) this.e, new Object[0]);
                return;
            case 22:
                ((vh9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                vh9 vh9Var = (vh9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i19 = this.b;
                vh9Var.Z4 = false;
                if (vh9Var.a5 == null) {
                    vh9Var.a5 = bitmap2;
                    vh9Var.b5 = iArr2;
                    vh9Var.c5 = i19;
                    return;
                }
                return;
            case 24:
                pi9 pi9Var = (pi9) this.c;
                ArrayList arrayList6 = pi9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i20 = this.b;
                int i21 = pi9Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    oi9 c = pi9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        oi9 oi9Var = new oi9();
                        oi9Var.a = message.quick_reply_shortcut_id;
                        oi9Var.d = message.id;
                        vh7 vh7Var = new vh7(i21, message, false, true);
                        oi9Var.e = vh7Var;
                        vh7Var.s0(false);
                        if (str7 != null) {
                            oi9Var.b = str7;
                            pi9Var.a(str7);
                        }
                        oi9Var.e.l(i20, str7);
                        oi9Var.f = 1;
                        arrayList6.add(oi9Var);
                        for (int i22 = 0; i22 < arrayList6.size(); i22++) {
                            ((oi9) arrayList6.get(i22)).c = i22;
                        }
                        at7 b0 = at7.b0(i21);
                        b0.a.b(new wg9(b0, oi9Var, (byte) 8));
                        e38.f(i21).k(e38.H1, new Object[0]);
                    } else {
                        int i23 = c.d;
                        int i24 = message.id;
                        if (i23 == i24) {
                            c.d = i24;
                            vh7 vh7Var2 = new vh7(i21, message, false, true);
                            c.e = vh7Var2;
                            vh7Var2.s0(false);
                            pi9Var.l();
                            e38.f(i21).k(e38.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            pi9Var.l();
                            e38.f(i21).k(e38.H1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i20 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    at7.b0(i21).o1(arrayList7, true, true, false, cx3.q(i21).l(), false, 5, message.quick_reply_shortcut_id);
                    long e8 = mfe.h(i21).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new vh7(i21, message, true, true));
                    kq7.w1(i21).G5(5, e8, arrayList8);
                    return;
                }
                return;
            case 25:
                ju9 ju9Var = (ju9) this.c;
                int i25 = this.b;
                TLObject tLObject5 = (TLObject) this.d;
                String str8 = (String) this.e;
                HashMap hashMap = ju9Var.o;
                HashMap hashMap2 = ju9Var.q;
                HashMap hashMap3 = ju9Var.p;
                qhe qheVar = ju9Var.d;
                ArrayList arrayList9 = ju9Var.j;
                ArrayList arrayList10 = ju9Var.i;
                ArrayList arrayList11 = ju9Var.h;
                ArrayList arrayList12 = ju9Var.e;
                int i26 = ju9Var.a;
                if (i25 == ju9Var.C) {
                    ju9Var.B = -1;
                    if (!(tLObject5 instanceof TL_stars.resaleStarGifts)) {
                        ju9Var.z = false;
                        ju9Var.A = true;
                        if (qheVar != null) {
                            qheVar.a(Boolean.valueOf(TextUtils.isEmpty(str8)));
                            return;
                        }
                        return;
                    }
                    TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject5;
                    kq7.w1(i26).q4(resalestargifts.users, false);
                    kq7.w1(i26).j4(resalestargifts.chats, false);
                    if (TextUtils.isEmpty(str8)) {
                        arrayList12.clear();
                        ju9Var.g = 0;
                        ju9Var.w = 0;
                        z = true;
                    } else {
                        z = false;
                    }
                    ArrayList<TL_stars.StarGift> arrayList13 = resalestargifts.gifts;
                    int size = arrayList13.size();
                    while (i2 < size) {
                        TL_stars.StarGift starGift = arrayList13.get(i2);
                        i2++;
                        String str9 = str8;
                        TL_stars.StarGift starGift2 = starGift;
                        boolean z4 = z;
                        if (starGift2 instanceof TL_stars.TL_starGiftUnique) {
                            TL_stars.TL_starGiftUnique tL_starGiftUnique2 = (TL_stars.TL_starGiftUnique) starGift2;
                            if (geb.D1(i26, tL_starGiftUnique2) || (ju9Var.x && u98.p(tL_starGiftUnique2))) {
                                ju9Var.w++;
                            } else {
                                arrayList12.add(tL_starGiftUnique2);
                            }
                        }
                        str8 = str9;
                        z = z4;
                    }
                    String str10 = str8;
                    boolean z5 = z;
                    ju9Var.f = Math.max(arrayList12.size(), resalestargifts.count - ju9Var.w);
                    if (TLObject.hasFlag(resalestargifts.flags, 8)) {
                        ju9Var.g = resalestargifts.unlisted_count;
                    }
                    ju9Var.A = arrayList12.size() >= ju9Var.f || TextUtils.isEmpty(resalestargifts.next_offset);
                    ju9Var.s = resalestargifts.next_offset;
                    ju9Var.z = false;
                    ArrayList<TL_stars.StarGiftAttribute> arrayList14 = resalestargifts.attributes;
                    if (arrayList14 != null && !arrayList14.isEmpty()) {
                        arrayList11.clear();
                        arrayList10.clear();
                        arrayList9.clear();
                        arrayList11.addAll(sgb.j(resalestargifts.attributes, TL_stars.starGiftAttributeModel.class));
                        arrayList10.addAll(sgb.j(resalestargifts.attributes, TL_stars.starGiftAttributeBackdrop.class));
                        arrayList9.addAll(sgb.j(resalestargifts.attributes, TL_stars.starGiftAttributePattern.class));
                        ju9Var.k = resalestargifts.attributes_hash;
                        if (ju9Var.b.isEmpty() && ju9Var.k != 0) {
                            hu9 hu9Var = new hu9();
                            ArrayList arrayList15 = hu9Var.d;
                            ArrayList arrayList16 = hu9Var.c;
                            ArrayList arrayList17 = hu9Var.b;
                            hu9Var.a = ju9Var.k;
                            arrayList17.addAll(arrayList11);
                            arrayList16.addAll(arrayList10);
                            arrayList15.addAll(arrayList9);
                            ju9.F[i26] = hu9Var;
                            ju9.G[i26] = true;
                            ArrayList arrayList18 = new ArrayList();
                            arrayList18.addAll(arrayList17);
                            arrayList18.addAll(arrayList16);
                            arrayList18.addAll(arrayList15);
                            at7 b02 = at7.b0(i26);
                            b02.a.b(new zc9(arrayList18, b02, hu9Var, (byte) 6));
                        }
                    }
                    if (!resalestargifts.counters.isEmpty() || TextUtils.isEmpty(str10)) {
                        hashMap3.clear();
                        hashMap2.clear();
                        hashMap.clear();
                        ArrayList<TL_stars.starGiftAttributeCounter> arrayList19 = resalestargifts.counters;
                        int size2 = arrayList19.size();
                        int i27 = 0;
                        while (i27 < size2) {
                            TL_stars.starGiftAttributeCounter stargiftattributecounter = arrayList19.get(i27);
                            i27++;
                            TL_stars.starGiftAttributeCounter stargiftattributecounter2 = stargiftattributecounter;
                            TL_stars.StarGiftAttributeId starGiftAttributeId = stargiftattributecounter2.attribute;
                            if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdBackdrop) {
                                hashMap3.put(Integer.valueOf(starGiftAttributeId.backdrop_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdPattern) {
                                hashMap2.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            } else if (starGiftAttributeId instanceof TL_stars.starGiftAttributeIdModel) {
                                hashMap.put(Long.valueOf(starGiftAttributeId.document_id), Integer.valueOf(stargiftattributecounter2.count));
                            }
                        }
                    }
                    if (qheVar != null) {
                        qheVar.a(Boolean.valueOf(z5));
                        return;
                    }
                    return;
                }
                return;
            case 26:
                mea.c(((mea) this.c).getContext(), this.b, ((jea) this.d).a.g(), (krd) this.e);
                return;
            case 27:
                a();
                return;
            case 28:
                b();
                return;
            default:
                ova ovaVar = (ova) this.c;
                kva kvaVar = (kva) this.e;
                int i28 = this.b;
                ArrayList arrayList20 = (ArrayList) this.d;
                ArrayList arrayList21 = ovaVar.c;
                boolean z6 = kvaVar != null;
                ovaVar.d = z6;
                if (!z6 || i28 < 0 || i28 >= arrayList21.size()) {
                    ovaVar.i = arrayList20;
                } else {
                    ovaVar.a++;
                    ((nva) arrayList21.get(i28)).c++;
                    ovaVar.g.edit().putInt(ayb.i(i28, "score"), ((nva) arrayList21.get(i28)).c).putInt("scoreall", ovaVar.a).apply();
                    ovaVar.i = null;
                }
                ovaVar.e.a(kvaVar);
                return;
        }
    }

    public /* synthetic */ wg6(ova ovaVar, kva kvaVar, int i, ArrayList arrayList) {
        this.a = (byte) 29;
        this.c = ovaVar;
        this.e = kvaVar;
        this.b = i;
        this.d = arrayList;
    }

    public /* synthetic */ wg6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ wg6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ wg6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }
}

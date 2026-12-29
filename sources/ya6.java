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
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.NotificationsCustomSettingsActivity;
import org.telegram.ui.PasskeysActivity;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ya6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ya6(int i, ArrayList arrayList, HashMap hashMap, ga4 ga4Var) {
        this.a = (byte) 26;
        this.b = i;
        this.d = arrayList;
        this.c = hashMap;
        this.e = ga4Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0571  */
    /* JADX WARN: Removed duplicated region for block: B:200:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:206:0x057e  */
    /* JADX WARN: Type inference failed for: r0v82, types: [org.telegram.SQLite.SQLiteDatabase] */
    /* JADX WARN: Type inference failed for: r3v101 */
    /* JADX WARN: Type inference failed for: r3v102 */
    /* JADX WARN: Type inference failed for: r3v105 */
    /* JADX WARN: Type inference failed for: r3v106 */
    /* JADX WARN: Type inference failed for: r3v43, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r3v45 */
    /* JADX WARN: Type inference failed for: r3v47, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v50 */
    /* JADX WARN: Type inference failed for: r3v51 */
    /* JADX WARN: Type inference failed for: r3v52 */
    /* JADX WARN: Type inference failed for: r3v55 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58, types: [org.telegram.tgnet.TLObject] */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r4v26, types: [org.telegram.tgnet.RequestDelegate] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object[]] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        TLObject tLObject;
        TLRPC.TL_error tL_error;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        TLObject tLObject2;
        NativeByteBuffer byteBufferValue;
        JSONObject jSONObject;
        dc4 dc4Var;
        SQLiteCursor sQLiteCursor3;
        NativeByteBuffer byteBufferValue2;
        byte b = 8;
        byte b2 = 5;
        byte b3 = 7;
        a43 a43Var = null;
        byte b4 = 1;
        int i2 = 0;
        switch (this.a) {
            case 0:
                kb6 kb6Var = (kb6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                int i3 = this.b;
                dfd dfdVar = (dfd) this.e;
                ch9 ch9Var = kb6Var.m1;
                ArrayList arrayList2 = kb6Var.u2;
                arrayList2.clear();
                ArrayList arrayList3 = kb6Var.t2;
                arrayList3.clear();
                arrayList2.addAll(arrayList);
                for (int i4 = 0; i4 < i3; i4++) {
                    arrayList3.add(dfdVar.chats.get(i4));
                }
                kb6Var.C2 = false;
                kb6Var.D2.b(kb6Var.h2 + 4);
                int i5 = 0;
                while (true) {
                    if (i5 >= ch9Var.getChildCount()) {
                        i = 0;
                    } else if (ch9Var.getChildAt(i5) instanceof ib6) {
                        i = ch9Var.getChildAt(i5).getTop();
                    } else {
                        i5++;
                    }
                }
                kb6Var.t1();
                if (kb6Var.f2 >= 0 && i != 0) {
                    ((xb6) ch9Var.getLayoutManager()).g1(kb6Var.f2 + 1, i);
                }
                if (kb6Var.G2 == null) {
                    kb6Var.G2 = kb6.b1(kb6Var.b2, kb6Var.a);
                }
                int max = Math.max(arrayList3.size(), kb6Var.G2.b);
                hb6 hb6Var = kb6Var.r2;
                if (hb6Var != null) {
                    hb6Var.j(max, false);
                    kb6Var.r2.setBagePosition(max / kb6Var.G2.c);
                    hb6 hb6Var2 = kb6Var.r2;
                    hb6Var2.L = true;
                    hb6Var2.requestLayout();
                    return;
                }
                return;
            case 1:
                wg6 wg6Var = (wg6) this.c;
                int i6 = this.b;
                TLObject tLObject3 = (TLObject) this.d;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.e;
                if (wg6Var.w) {
                    return;
                }
                if (!wg6Var.I && i6 == wg6Var.H) {
                    if (tLObject3 instanceof Vector) {
                        if (((Vector) tLObject3).toIntArray().contains(Integer.valueOf(wg6Var.H))) {
                            wg6Var.v();
                        } else {
                            wg6Var.x();
                        }
                    } else if (tLObject3 instanceof ijd) {
                        ijd ijdVar = (ijd) tLObject3;
                        mk7.w1(wg6Var.e).o4(ijdVar.users, false);
                        mk7.w1(wg6Var.e).h4(ijdVar.chats, false);
                        wg6Var.s = ijdVar.call;
                        ex7.f(wg6Var.e).k(ex7.H2, Long.valueOf(wg6Var.s.id));
                    } else if (tL_error2 != null) {
                        if ("GROUPCALL_JOIN_MISSING".equals(tL_error2.text)) {
                            ug4.b("[LivePlayer] received GROUPCALL_JOIN_MISSING on checkGroupCall => rejoining");
                            nm.h3(new ug6(wg6Var, (byte) 6));
                        } else if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error2.text)) {
                            nm.h3(new ug6(wg6Var, (byte) 7));
                        }
                    }
                }
                if (wg6Var.L) {
                    Runnable runnable = wg6Var.M;
                    if (runnable != null) {
                        nm.r(runnable);
                    }
                    ug6 ug6Var = new ug6(wg6Var, (byte) 8);
                    wg6Var.M = ug6Var;
                    nm.i3(ug6Var, 4000L);
                    return;
                }
                return;
            case 2:
                ((fj6) this.c).f((cj6) this.d, null, true, this.b, (lh7) this.e);
                return;
            case 3:
                zz6 zz6Var = (zz6) this.c;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) this.d;
                String str = (String) this.e;
                int i7 = this.b;
                try {
                    if (tL_messages_stickerSet != null) {
                        SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickers_dice VALUES(?, ?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_messages_stickerSet.getObjectSize());
                        tL_messages_stickerSet.serializeToStream(nativeByteBuffer);
                        executeFast.bindString(1, str);
                        executeFast.bindByteBuffer(2, nativeByteBuffer);
                        executeFast.bindInteger(3, i7);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = zz6Var.getMessagesStorage().b.executeFast("UPDATE stickers_dice SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i7);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 4:
                f77 f77Var = (f77) this.c;
                IBinder iBinder = (IBinder) this.d;
                int i8 = this.b;
                gka gkaVar = (gka) this.e;
                cl2 cl2Var = f77Var.b;
                cl2Var.K();
                j47 u = cl2Var.u(iBinder);
                uu2 uu2Var = u != null ? (uu2) ((bu) cl2Var.c).get(u) : null;
                l01 l01Var = uu2Var != null ? uu2Var.b : null;
                if (l01Var != null) {
                    synchronized (l01Var.d) {
                        jia jiaVar = (jia) ((bu) l01Var.e).remove(Integer.valueOf(i8));
                        if (jiaVar != null) {
                            if (jiaVar.r.getClass() == gka.class) {
                                jiaVar.l(gkaVar);
                            } else {
                                tgg.g("SequencedFutureManager", "Type mismatch, expected " + jiaVar.r.getClass() + ", but was " + gka.class);
                            }
                        }
                    }
                    return;
                }
                return;
            case 5:
                f77 f77Var2 = (f77) this.c;
                IBinder iBinder2 = (IBinder) this.d;
                b77 b77Var = (b77) this.e;
                int i9 = this.b;
                j47 u2 = f77Var2.b.u(iBinder2);
                if (u2 != null) {
                    b77Var.a(u2, i9);
                    return;
                }
                return;
            case 6:
                ((mk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (q1e) this.d, (TLRPC.TL_error) this.e);
                return;
            case 7:
                ((mk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (q2e) this.d, (TLRPC.TL_error) this.e);
                return;
            case 8:
                ((mk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (v2e) this.d, (TLRPC.TL_error) this.e);
                return;
            case 9:
                ((mk7) this.c).getNotificationCenter().k(19, Integer.valueOf(this.b), (f2e) this.d, (TLRPC.TL_error) this.e);
                return;
            case 10:
                mk7 mk7Var = (mk7) this.c;
                TLObject tLObject4 = (TLObject) this.d;
                int i10 = this.b;
                oj7 oj7Var = (oj7) this.e;
                if (!(tLObject4 instanceof q9d)) {
                    oj7Var.a = false;
                    return;
                }
                q9d q9dVar = (q9d) tLObject4;
                mk7Var.h4(q9dVar.chats, false);
                mk7Var.o4(q9dVar.users, false);
                SparseArray sparseArray = mk7Var.i0;
                oj7 oj7Var2 = new oj7();
                oj7Var2.a = false;
                oj7Var2.b = System.currentTimeMillis();
                oj7Var2.c = q9dVar;
                sparseArray.put(i10, oj7Var2);
                mk7Var.getNotificationCenter().k(ex7.I5, Integer.valueOf(i10));
                return;
            case 11:
                mk7 mk7Var2 = (mk7) this.c;
                sp6 sp6Var = (sp6) this.d;
                sp6 sp6Var2 = (sp6) this.e;
                int i11 = this.b;
                mk7Var2.R1 = false;
                if (sp6Var == null && sp6Var2 == null) {
                    mk7Var2.S1 = 0;
                    mk7Var2.T1 = null;
                    mk7Var2.U1 = null;
                    return;
                }
                mk7Var2.S1 = i11;
                mk7Var2.T1 = sp6Var;
                mk7Var2.U1 = sp6Var2;
                if (mk7Var2.V1 != null) {
                    Utilities.d.a(mk7Var2.V1);
                    mk7Var2.V1 = null;
                }
                if (mk7Var2.G(false)) {
                    return;
                }
                mk7Var2.V1 = new ei7(mk7Var2, b2);
                Utilities.d.c(mk7Var2.V1, Math.abs(mk7Var2.getConnectionsManager().getCurrentTime() - mk7Var2.S1) * 1000);
                return;
            case 12:
                cn7 cn7Var = (cn7) this.c;
                int i12 = this.b;
                ?? r3 = (String) this.d;
                ?? r4 = (RequestDelegate) this.e;
                try {
                    cn7Var.b.executeFast("DELETE FROM botcache WHERE date < " + i12).stepThis().dispose();
                    sQLiteCursor2 = cn7Var.b.queryFinalized("SELECT data FROM botcache WHERE id = ?", new Object[]{r3});
                    try {
                        try {
                            try {
                                if (sQLiteCursor2.next()) {
                                    try {
                                        byteBufferValue = sQLiteCursor2.byteBufferValue(0);
                                    } catch (Exception e2) {
                                        e = e2;
                                        r3 = 0;
                                    }
                                    if (byteBufferValue != null) {
                                        int readInt32 = byteBufferValue.readInt32(false);
                                        r3 = readInt32 == 911761060 ? ddd.a(byteBufferValue, readInt32, false) : edd.TLdeserialize(byteBufferValue, readInt32, false);
                                        try {
                                            byteBufferValue.reuse();
                                            r3 = r3;
                                        } catch (Exception e3) {
                                            e = e3;
                                            try {
                                                cn7Var.p(e, true);
                                                r3 = r3;
                                                sQLiteCursor2.dispose();
                                                r4.run(r3, null);
                                                return;
                                            } catch (Exception e4) {
                                                e = e4;
                                                try {
                                                    cn7Var.p(e, true);
                                                    r4.run(r3, null);
                                                    if (sQLiteCursor2 == null) {
                                                        sQLiteCursor2.dispose();
                                                        return;
                                                    }
                                                    return;
                                                } catch (Throwable th) {
                                                    th = th;
                                                    tL_error = null;
                                                    sQLiteCursor = sQLiteCursor2;
                                                    tLObject = r3;
                                                    r4.run(tLObject, tL_error);
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                        sQLiteCursor2.dispose();
                                        r4.run(r3, null);
                                        return;
                                    }
                                }
                                r3 = 0;
                                sQLiteCursor2.dispose();
                                r4.run(r3, null);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteCursor = sQLiteCursor2;
                                tLObject2 = r3;
                                tL_error = null;
                                tLObject = tLObject2;
                                r4.run(tLObject, tL_error);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor = sQLiteCursor2;
                            tLObject2 = null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        r3 = 0;
                        cn7Var.p(e, true);
                        r4.run(r3, null);
                        if (sQLiteCursor2 == null) {
                        }
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    tLObject = null;
                    tL_error = null;
                    sQLiteCursor = null;
                }
            case 13:
                TLObject tLObject5 = (TLObject) this.c;
                int i13 = this.b;
                hxd hxdVar = (hxd) this.d;
                vv7 vv7Var = (vv7) this.e;
                boolean d = mob.d(psb.b, tLObject5);
                if (d) {
                    ArrayList<Integer> arrayList4 = hxdVar.category_ids;
                    xad f = rv7.f(i13);
                    if (f != null) {
                        f.selected = new ArrayList<>(arrayList4);
                        rv7.e(i13).r(i13);
                    }
                }
                vv7Var.a(Boolean.valueOf(d));
                return;
            case 14:
                NotificationsCustomSettingsActivity notificationsCustomSettingsActivity = (NotificationsCustomSettingsActivity) this.c;
                View view = (View) this.d;
                String str2 = (String) this.e;
                int i14 = this.b;
                ArrayList arrayList5 = notificationsCustomSettingsActivity.M;
                int[] iArr = notificationsCustomSettingsActivity.H;
                if (!(view instanceof nke)) {
                    notificationsCustomSettingsActivity.y0(true);
                    return;
                }
                String M0 = fj6.M0(iArr[Utilities.j(notificationsCustomSettingsActivity.getNotificationsSettings().getInt(str2, 0), iArr.length - 1, 0)], null);
                if (i14 >= 0 && i14 < arrayList5.size()) {
                    ((lz7) arrayList5.get(i14)).f = M0;
                }
                ((nke) view).c(fj6.M0(2131743029, "Vibrate"), M0, true, true);
                return;
            case 15:
                boolean[] zArr = (boolean[]) this.c;
                hx0 hx0Var = (hx0) this.d;
                e5e e5eVar = (e5e) this.e;
                int i15 = this.b;
                n08.a = null;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (hx0Var != null) {
                    boolean z = hx0.U0;
                    try {
                        jSONObject = new JSONObject();
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    hx0Var.v("oauth_result_failed", jSONObject);
                }
                if (e5eVar == null || TextUtils.isEmpty(e5eVar.url)) {
                    return;
                }
                wyd wydVar = new wyd();
                wydVar.url = e5eVar.url;
                ConnectionsManager.getInstance(i15).sendRequest(wydVar, null);
                return;
            case 16:
                f1b f1bVar = (f1b) this.c;
                TL_stars.TL_starGiftUnique tL_starGiftUnique = (TL_stars.TL_starGiftUnique) this.d;
                String str3 = (String) this.e;
                int i16 = this.b;
                f1bVar.run();
                v38.x(tL_starGiftUnique, fj6.a0(null, null, 2131749373, str3), null);
                String str4 = tL_starGiftUnique.slug;
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                nm.i3(new zw1(i16, 0, 0L, str4, false), v38.b[0]);
                return;
            case 17:
                PasskeysActivity passkeysActivity = (PasskeysActivity) this.c;
                mkc mkcVar = (mkc) this.d;
                String str5 = (String) this.e;
                int i17 = this.b;
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(passkeysActivity.getParentActivity());
                alertDialog$Builder.a.V = fj6.M0(2131747177, null);
                alertDialog$Builder.a.X = fj6.M0(2131747178, null);
                alertDialog$Builder.j(fj6.M0(2131751521, null), new no((Object) passkeysActivity, (Object) mkcVar, (Object) str5, i17, (byte) 6));
                alertDialog$Builder.g(fj6.M0(2131752532, null), null);
                alertDialog$Builder.c(-1);
                alertDialog$Builder.o();
                return;
            case 18:
                Context context = (Context) this.c;
                int i18 = this.b;
                hod hodVar = (hod) this.d;
                nbf nbfVar = (nbf) this.e;
                ze zeVar = new ze(3, null, context);
                zeVar.r(500L);
                zeVar.setOnCancelListener(new vq2(i18, ConnectionsManager.getInstance(i18).sendRequestTyped(hodVar, new lc(r11 ? (byte) 1 : (byte) 0), new fh7(zeVar, nbfVar, b)), nbfVar, b4));
                return;
            case 19:
                PhotoViewer photoViewer = (PhotoViewer) this.c;
                cu5 cu5Var = (cu5) this.d;
                int i19 = this.b;
                String str6 = (String) this.e;
                Drawable[] drawableArr = PhotoViewer.m9;
                try {
                    try {
                        cc4 cc4Var = new cc4(a.b);
                        cc4Var.g(0);
                        cc4Var.f(0);
                        cc4Var.b = false;
                        dc4Var = cc4Var.a();
                        try {
                            if (dc4Var.c.k()) {
                                cl2 cl2Var2 = new cl2((byte) 12);
                                Bitmap bitmap = cu5Var.c;
                                int width = bitmap.getWidth();
                                int height = bitmap.getHeight();
                                cl2Var2.d = bitmap;
                                qe0 qe0Var = (qe0) cl2Var2.b;
                                qe0Var.a = width;
                                qe0Var.b = height;
                                qe0Var.c = i19;
                                nm.h3(new kz6((Object) photoViewer, (Object) str6, dc4Var.h(cl2Var2).size() != 0, (byte) 14));
                            } else {
                                if (z21.a) {
                                    ug4.d("face detection is not operational");
                                }
                                nm.h3(new s28((Object) photoViewer, (Object) cu5Var, (Object) str6, (byte) 17));
                            }
                        } catch (Exception e7) {
                            e = e7;
                            ug4.g(e, true);
                            if (dc4Var == null) {
                                return;
                            }
                            dc4Var.d();
                            return;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                        if (a43Var != null) {
                            a43Var.d();
                        }
                        throw th;
                    }
                } catch (Exception e8) {
                    e = e8;
                    dc4Var = null;
                } catch (Throwable th6) {
                    th = th6;
                    a43Var = null;
                    if (a43Var != null) {
                    }
                    throw th;
                }
                dc4Var.d();
                return;
            case 20:
                vl8 vl8Var = (vl8) this.c;
                FrameLayout frameLayout = (FrameLayout) this.d;
                sp6 sp6Var3 = (sp6) this.e;
                v41.v(vl8Var.V2.H, null, frameLayout, sp6Var3.m(), sp6Var3.m() == 1 ? ((g0c) sp6Var3.n(0)).id : 0L, this.b, -115203550, -1, 1500, false, null).j();
                return;
            case 21:
                qk.c0(this.b, (TLRPC.TL_error) this.c, (e) this.d, (m7e) this.e, new Object[0]);
                return;
            case 22:
                ((pa9) this.c).d1(this.b, (String) this.d, (String) this.e);
                return;
            case 23:
                pa9 pa9Var = (pa9) this.c;
                Bitmap bitmap2 = (Bitmap) this.d;
                int[] iArr2 = (int[]) this.e;
                int i20 = this.b;
                pa9Var.e5 = false;
                if (pa9Var.f5 == null) {
                    pa9Var.f5 = bitmap2;
                    pa9Var.g5 = iArr2;
                    pa9Var.h5 = i20;
                    return;
                }
                return;
            case 24:
                jb9 jb9Var = (jb9) this.c;
                ArrayList arrayList6 = jb9Var.b;
                TLRPC.Message message = (TLRPC.Message) this.d;
                String str7 = (String) this.e;
                int i21 = this.b;
                int i22 = jb9Var.a;
                if ((message.flags & TLObject.FLAG_30) != 0) {
                    ib9 c = jb9Var.c(message.quick_reply_shortcut_id);
                    if (c == null) {
                        ib9 ib9Var = new ib9();
                        ib9Var.a = message.quick_reply_shortcut_id;
                        ib9Var.d = message.id;
                        dc7 dc7Var = new dc7(i22, message, false, true);
                        ib9Var.e = dc7Var;
                        dc7Var.s0(false);
                        if (str7 != null) {
                            ib9Var.b = str7;
                            jb9Var.a(str7);
                        }
                        ib9Var.e.l(i21, str7);
                        ib9Var.f = 1;
                        arrayList6.add(ib9Var);
                        for (int i23 = 0; i23 < arrayList6.size(); i23++) {
                            ((ib9) arrayList6.get(i23)).c = i23;
                        }
                        cn7 c0 = cn7.c0(i22);
                        c0.a.b(new n99(c0, ib9Var, (byte) 10));
                        ex7.f(i22).k(ex7.H1, new Object[0]);
                    } else {
                        int i24 = c.d;
                        int i25 = message.id;
                        if (i24 == i25) {
                            c.d = i25;
                            dc7 dc7Var2 = new dc7(i22, message, false, true);
                            c.e = dc7Var2;
                            dc7Var2.s0(false);
                            jb9Var.l();
                            ex7.f(i22).k(ex7.H1, new Object[0]);
                        } else if ((message.flags & 32768) == 0) {
                            c.f++;
                            jb9Var.l();
                            ex7.f(i22).k(ex7.H1, new Object[0]);
                        }
                    }
                }
                if (str7 == null && i21 == 0) {
                    ArrayList arrayList7 = new ArrayList();
                    arrayList7.add(message);
                    cn7.c0(i22).p1(arrayList7, true, true, false, bu3.q(i22).l(), false, 5, message.quick_reply_shortcut_id);
                    long e9 = t9f.h(i22).e();
                    ArrayList arrayList8 = new ArrayList();
                    arrayList8.add(new dc7(i22, message, true, true));
                    mk7.w1(i22).E5(5, e9, arrayList8);
                    return;
                }
                return;
            case 25:
                ArrayList arrayList9 = (ArrayList) this.d;
                cn7 cn7Var2 = (cn7) this.c;
                int i26 = this.b;
                ga4 ga4Var = (ga4) this.e;
                HashMap hashMap = new HashMap();
                int size = arrayList9.size();
                int i27 = 0;
                while (i27 < size) {
                    int i28 = i27 + 1;
                    Long l = (Long) arrayList9.get(i27);
                    long longValue = l.longValue();
                    hashMap.put(l, a43Var);
                    try {
                        sQLiteCursor3 = cn7Var2.b.queryFinalized("SELECT data, hash FROM star_gift_attributes WHERE id = " + longValue, new Object[0]);
                        try {
                            try {
                                if (sQLiteCursor3.next() && (byteBufferValue2 = sQLiteCursor3.byteBufferValue(0)) != null) {
                                    ArrayList deserialize = Vector.deserialize((InputSerializedData) byteBufferValue2, (Vector.TLDeserializer) new rfe((byte) 12), false);
                                    byteBufferValue2.reuse();
                                    if (!deserialize.isEmpty()) {
                                        hashMap.put(l, new vm9(deserialize, sQLiteCursor3.longValue(1)));
                                    }
                                }
                            } catch (Throwable th7) {
                                th = th7;
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e10) {
                            e = e10;
                            ug4.g(e, true);
                            if (sQLiteCursor3 == null) {
                                i27 = i28;
                                a43Var = null;
                            }
                            sQLiteCursor3.dispose();
                            i27 = i28;
                            a43Var = null;
                        }
                    } catch (Exception e11) {
                        e = e11;
                        sQLiteCursor3 = null;
                    } catch (Throwable th8) {
                        th = th8;
                        sQLiteCursor3 = null;
                    }
                    sQLiteCursor3.dispose();
                    i27 = i28;
                    a43Var = null;
                }
                nm.h3(new ya6(i26, arrayList9, hashMap, ga4Var));
                return;
            case 26:
                int i29 = this.b;
                ArrayList arrayList10 = (ArrayList) this.d;
                HashMap hashMap2 = (HashMap) this.c;
                ga4 ga4Var2 = (ga4) this.e;
                HashMap l2 = xm9.l(i29);
                int size2 = arrayList10.size();
                while (i2 < size2) {
                    Object obj = arrayList10.get(i2);
                    i2++;
                    Long l3 = (Long) obj;
                    l3.getClass();
                    if (!l2.containsKey(l3)) {
                        l2.put(l3, (vm9) hashMap2.get(l3));
                    }
                }
                ga4Var2.run();
                return;
            case 27:
                m6a.c(((m6a) this.c).getContext(), this.b, ((j6a) this.d).a.g(), (ule) this.e);
                return;
            case 28:
                t7a t7aVar = (t7a) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                ogd ogdVar = (ogd) this.e;
                int i30 = this.b;
                aec aecVar = message2.action;
                if (aecVar instanceof TLRPC.TL_messageEncryptedAction) {
                    TLRPC.DecryptedMessageAction decryptedMessageAction = aecVar.encryptedAction;
                    if (!(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionScreenshotMessages) && !(decryptedMessageAction instanceof TLRPC.TL_decryptedMessageActionSetMessageTTL)) {
                        ogdVar.date = 0;
                    }
                }
                t7aVar.getMessagesStorage().h2(message2.random_id, 0L, Integer.valueOf(message2.id), message2.id, ogdVar.date, 0, 0);
                nm.h3(new n19(t7aVar, message2, i30, b3));
                return;
            default:
                l2d l2dVar = (l2d) this.c;
                pv0 pv0Var = (pv0) this.d;
                int i31 = this.b;
                k2d k2dVar = (k2d) this.e;
                if (l2dVar == null) {
                    pv0Var.a(Boolean.FALSE, "cancelled");
                    return;
                } else {
                    pma.b(i31, k2dVar, l2dVar, pv0Var);
                    return;
                }
        }
    }

    public /* synthetic */ ya6(int i, TLRPC.TL_error tL_error, e eVar, m7e m7eVar) {
        this.a = (byte) 21;
        this.b = i;
        this.c = tL_error;
        this.d = eVar;
        this.e = m7eVar;
    }

    public /* synthetic */ ya6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ya6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ya6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ ya6(ArrayList arrayList, cn7 cn7Var, int i, ga4 ga4Var) {
        this.a = (byte) 25;
        this.d = arrayList;
        this.c = cn7Var;
        this.b = i;
        this.e = ga4Var;
    }
}

// default package

import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.Surface;
import android.view.View;
import java.util.ArrayList;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tlgen.TLMethod_payments_getSavedStarGift;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class ys1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ys1(int i, int i2, String str, String str2) {
        this.a = (byte) 3;
        this.b = i;
        this.d = str;
        this.e = str2;
        this.c = i2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        int i2 = -1;
        byte b = 2;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                ((wx1) this.d).didReceivedNotification(this.b, this.c, (Object[]) this.e);
                break;
            case 1:
                yv1 yv1Var = (yv1) this.d;
                do1 do1Var = (do1) this.e;
                int i3 = this.b;
                int i4 = this.c;
                qh7 messageObject = do1Var.getMessageObject();
                wx1 wx1Var = yv1Var.a.U;
                wx1Var.Bb(i3, messageObject.i1(), true, qh7.E0(messageObject.k) == wx1Var.h7 ? 1 : 0, true, 0, Integer.valueOf(i4), null, null);
                break;
            case 2:
                gx1 gx1Var = (gx1) this.d;
                dg2 dg2Var = (dg2) this.e;
                int i5 = this.b;
                int i6 = this.c;
                wx1 wx1Var2 = gx1Var.a;
                if (wx1Var2.T1 != null) {
                    dg2Var.getLocationInWindow(new int[2]);
                    wx1Var2.T1.setTranslationY(bs1.h(520.0f, r5[1] - r3.getTop(), i5));
                    wx1Var2.T1.q(0.0f, (-cn.M(16.0f)) + r5[0] + i6);
                    wx1Var2.T1.y();
                    break;
                }
                break;
            case 3:
                ConnectionsManager.lambda$onIntegrityCheckClassic$27(this.b, (String) this.d, (String) this.e, this.c);
                break;
            case 4:
                final cq3 cq3Var = (cq3) this.d;
                TLRPC.Dialog dialog = (TLRPC.Dialog) this.e;
                int i7 = this.b;
                int i8 = this.c;
                dq3 dq3Var = cq3Var.h;
                eq3 eq3Var = cq3Var.i;
                ArrayList arrayList = eq3Var.W1;
                if (arrayList != null) {
                    arrayList.remove(dialog);
                    int i9 = dialog.pinnedNum;
                    eq3Var.b1 = null;
                    dq3Var.a.invalidate();
                    int M0 = dq3Var.c.M0();
                    if (M0 == i7 - 1) {
                        dq3Var.c.m(M0).requestLayout();
                    }
                    if (eq3Var.getMessagesController().K2(dialog.id, false)) {
                        eq3Var.getMessagesController().k2();
                        dq3Var.y.D();
                        dq3Var.b(true);
                        break;
                    } else {
                        int b3 = eq3Var.getMessagesController().b(eq3Var.b3 == 0 ? 1 : 0, -1, dialog.id);
                        if (b3 != 2 || i8 != 0) {
                            dq3Var.y.D();
                            dq3Var.b(true);
                        }
                        if (eq3Var.b3 == 0) {
                            if (b3 == 2) {
                                boolean z = xwa.m1;
                                if (z) {
                                    xwa.m1 = !z;
                                    SharedPreferences.Editor edit = cq7.g1().edit();
                                    edit.putBoolean("archiveHidden", xwa.m1);
                                    edit.apply();
                                }
                                dq3Var.y.D();
                                if (i8 == 0) {
                                    eq3Var.c5(true, true);
                                    dq3Var.b(true);
                                    eq3Var.P2();
                                } else {
                                    dq3Var.b(true);
                                    if (!xwa.m1 && dq3Var.c.K0() == 0) {
                                        eq3Var.j2 = true;
                                        dq3Var.a.C0(0, -cn.M(xwa.l1 ? 76.0f : 70.0f), null);
                                    }
                                }
                                i = ((e) eq3Var).currentAccount;
                                eq3Var.W1.add(0, (TLRPC.Dialog) eq3Var.v3(i, dq3Var.s, eq3Var.b3, false).get(0));
                                dq3Var.b(true);
                                cn.h3(new Runnable() { // from class: bq3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = r2;
                                        cq3 cq3Var2 = cq3Var;
                                        switch (b4) {
                                            case 0:
                                                cq3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                cq3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            } else if (b3 == 1) {
                                vo9 N = dq3Var.a.N(0);
                                if (N != null) {
                                    View view = N.a;
                                    if (view instanceof am3) {
                                        am3 am3Var = (am3) view;
                                        if (am3Var.d2.n == 2) {
                                            am3Var.e2 = true;
                                            am3Var.f2 = 0.0f;
                                            d7c.s1.P(true, 0.0f);
                                            d7c.s1.start();
                                            am3Var.invalidate();
                                        }
                                    }
                                }
                                cn.h3(new Runnable() { // from class: bq3
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        byte b4 = b2;
                                        cq3 cq3Var2 = cq3Var;
                                        switch (b4) {
                                            case 0:
                                                cq3Var2.i.c5(false, true);
                                                break;
                                            default:
                                                cq3Var2.i.c5(false, true);
                                                break;
                                        }
                                    }
                                }, 300L);
                            }
                            SharedPreferences g1 = cq7.g1();
                            r6 = (g1.getBoolean("archivehint_l", false) || xwa.m1) ? (byte) 1 : (byte) 0;
                            if (r6 == 0) {
                                g1.edit().putBoolean("archivehint_l", true).commit();
                            }
                            UndoView D3 = eq3Var.D3();
                            if (D3 != null) {
                                D3.l(dialog.id, r6 != 0 ? 2 : 3, null, new gs7((Object) cq3Var, (Object) dialog, i9, (byte) 19));
                            }
                        }
                        if (eq3Var.b3 != 0 && eq3Var.W1.isEmpty()) {
                            dq3Var.a.setEmptyView(null);
                            dq3Var.x.setVisibility(4);
                            break;
                        }
                    }
                }
                break;
            case 5:
                sd4 sd4Var = (sd4) this.d;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.e;
                int i10 = this.b;
                int i11 = this.c;
                yd4 yd4Var = sd4Var.a;
                Surface surface = new Surface(surfaceTexture);
                yd4Var.t1(surface);
                yd4Var.U = surface;
                yd4Var.g1(i10, i11);
                break;
            case 6:
                cz5 cz5Var = (cz5) this.d;
                String str = (String) this.e;
                int i12 = this.b;
                int i13 = this.c;
                sz5 sz5Var = cz5Var.b;
                if (i12 != 1) {
                    sz5Var.s.b(new wy5(sz5Var, str, b));
                }
                v28.f(i13).k(v28.b2, str, Integer.valueOf(i12));
                break;
            case 7:
                cq7 cq7Var = (cq7) this.d;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.e;
                int i14 = this.b;
                int i15 = this.c;
                cq7Var.n1.clear();
                cq7Var.u1.clear();
                qs7 messagesStorage = cq7Var.getMessagesStorage();
                messagesStorage.I();
                cq7Var.G4(true, messagesStorage.w, updates_difference.pts, i14, i15);
                cq7Var.S1().p();
                break;
            case 8:
                lp7 lp7Var = (lp7) this.d;
                TLRPC.photos_Photos photos_photos = (TLRPC.photos_Photos) this.e;
                int i16 = this.b;
                int i17 = this.c;
                lp7Var.h.p4(photos_photos.users, false);
                lp7Var.d(i16, i17, photos_photos);
                break;
            case 9:
                lp7 lp7Var2 = (lp7) this.d;
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) this.e;
                int i18 = this.b;
                int i19 = this.c;
                cq7 cq7Var2 = lp7Var2.h;
                cq7Var2.p4(messages_messages.users, false);
                cq7Var2.i4(messages_messages.chats, false);
                TLRPC.TL_photos_photos tL_photos_photos = new TLRPC.TL_photos_photos();
                tL_photos_photos.count = messages_messages.count;
                int i20 = 0;
                for (int i21 = 0; i21 < messages_messages.messages.size(); i21++) {
                    TLRPC.MessageAction messageAction = messages_messages.messages.get(i21).action;
                    if (messageAction != null) {
                        TLRPC.Photo photo = messageAction.photo;
                        if (photo instanceof TLRPC.TL_photo) {
                            tL_photos_photos.photos.add(photo);
                        }
                    }
                    i20++;
                }
                if (i18 == 0 && messages_messages.messages.size() >= messages_messages.count) {
                    tL_photos_photos.count -= i20;
                }
                lp7Var2.d(i18, i19, tL_photos_photos);
                break;
            case 10:
                qs7 qs7Var = (qs7) this.d;
                int i22 = this.b;
                int i23 = this.c;
                byte[] bArr = (byte[]) this.e;
                try {
                    SQLitePreparedStatement executeFast = qs7Var.b.executeFast("UPDATE params SET lsv = ?, sg = ?, pbytes = ? WHERE id = 1");
                    executeFast.bindInteger(1, i22);
                    executeFast.bindInteger(2, i23);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(bArr != null ? bArr.length : 1);
                    if (bArr != null) {
                        nativeByteBuffer.writeBytes(bArr);
                    }
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    executeFast.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e) {
                    qs7Var.p(e, true);
                    return;
                }
            case 11:
                v28 v28Var = (v28) this.d;
                int i24 = this.b;
                Object[] objArr = (Object[]) this.e;
                int i25 = this.c;
                v28Var.l(objArr, i24, false);
                v28Var.q.remove(i25);
                break;
            case 12:
                String str2 = (String) this.d;
                int i26 = this.b;
                ut9 ut9Var = (ut9) this.e;
                int i27 = this.c;
                TL_stars.TL_inputSavedStarGiftSlug tL_inputSavedStarGiftSlug = new TL_stars.TL_inputSavedStarGiftSlug();
                tL_inputSavedStarGiftSlug.slug = str2;
                TLMethod_payments_getSavedStarGift tLMethod_payments_getSavedStarGift = new TLMethod_payments_getSavedStarGift();
                tLMethod_payments_getSavedStarGift.stargift.add(tL_inputSavedStarGiftSlug);
                ConnectionsManager.getInstance(i26).sendRequest(tLMethod_payments_getSavedStarGift, new qm7(ut9Var, i27, i26, str2, (byte) 2));
                break;
            default:
                nbc nbcVar = (nbc) this.d;
                int i28 = this.b;
                int i29 = this.c;
                Bitmap bitmap = (Bitmap) this.e;
                if (i28 != nbcVar.j) {
                    if (bitmap != null) {
                        bitmap.recycle();
                        break;
                    }
                } else {
                    nbcVar.k = -1;
                    if (bitmap == null) {
                        nbcVar.h.put(i29, true);
                        nbcVar.a.invalidate();
                        break;
                    } else {
                        if (nbcVar.g.size() >= nbcVar.i) {
                            SparseArray sparseArray = nbcVar.g;
                            for (int i30 = 0; i30 < sparseArray.size(); i30++) {
                                if (i2 < 0 || Math.abs(sparseArray.keyAt(i30) - i29) > Math.abs(sparseArray.keyAt(i2) - i29)) {
                                    i2 = i30;
                                }
                            }
                            if (i2 >= 0) {
                                mbc mbcVar = (mbc) sparseArray.valueAt(i2);
                                sparseArray.removeAt(i2);
                                Bitmap bitmap2 = mbcVar.a;
                                if (bitmap2 != null) {
                                    bitmap2.recycle();
                                }
                            }
                        }
                        mbc mbcVar2 = new mbc();
                        mbcVar2.a = bitmap;
                        mbcVar2.b = SystemClock.uptimeMillis();
                        nbcVar.g.put(i29, mbcVar2);
                        nbcVar.a.invalidate();
                        break;
                    }
                }
                break;
        }
    }

    public /* synthetic */ ys1(Object obj, int i, int i2, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = i2;
        this.e = obj2;
    }

    public /* synthetic */ ys1(Object obj, int i, Object obj2, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.e = obj2;
        this.c = i2;
    }

    public /* synthetic */ ys1(Object obj, Object obj2, int i, int i2, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = i;
        this.c = i2;
    }
}

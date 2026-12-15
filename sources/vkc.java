// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class vkc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vkc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        uxb y0;
        r3 = null;
        r3 = null;
        x67 x67Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                wkc wkcVar = (wkc) this.c;
                boolean z = this.b;
                if (wkcVar.b) {
                    synchronized (wkcVar.a) {
                        try {
                            SharedPreferences.Editor edit = wkcVar.j().edit();
                            if (wkcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", wkc.t0);
                            }
                            edit.putBoolean("registeredForPush", wkcVar.d);
                            edit.putInt("lastSendMessageId", wkcVar.e);
                            edit.putInt("contactsSavedCount", wkcVar.h);
                            edit.putInt("lastBroadcastId", wkcVar.f);
                            edit.putInt("lastContactsSyncTime", wkcVar.r);
                            edit.putInt("lastHintsSyncTime", wkcVar.s);
                            edit.putBoolean("draftsLoaded", wkcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", wkcVar.x);
                            edit.putInt("ratingLoadTime", wkcVar.E);
                            edit.putInt("botRatingLoadTime", wkcVar.F);
                            edit.putInt("botGuestRatingLoadTime", wkcVar.G);
                            edit.putInt("webappRatingLoadTime", wkcVar.H);
                            edit.putBoolean("contactsReimported", wkcVar.I);
                            edit.putInt("loginTime", wkcVar.Z);
                            edit.putBoolean("syncContacts", wkcVar.V);
                            edit.putBoolean("showCallsTab", wkcVar.X);
                            edit.putBoolean("suggestContacts", wkcVar.W);
                            edit.putBoolean("hasSecureData", wkcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", wkcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", wkcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", wkcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", wkcVar.J);
                            edit.putInt("sharingMyLocationUntil", wkcVar.R);
                            edit.putInt("lastMyLocationShareTime", wkcVar.S);
                            edit.putBoolean("filtersLoaded", wkcVar.Q);
                            edit.putString("premiumGiftsStickerPack", wkcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", wkcVar.g0);
                            edit.putString("genericAnimationsStickerPack", wkcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", wkcVar.i0);
                            edit.putInt("6migrateOffsetId", wkcVar.K);
                            if (wkcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", wkcVar.L);
                                edit.putLong("6migrateOffsetUserId", wkcVar.M);
                                edit.putLong("6migrateOffsetChatId", wkcVar.N);
                                edit.putLong("6migrateOffsetChannelId", wkcVar.O);
                                edit.putLong("6migrateOffsetAccess", wkcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = wkcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    wkcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            doa.x();
                            if (wkcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                wkcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (wkcVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                wkcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            zf4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z2 = this.b;
                b1Var.H2 = null;
                b1Var.F2 = z2;
                if (z2) {
                    b1Var.G2 = SystemClock.uptimeMillis();
                }
                b1Var.x2.setLoading(z2);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z3 = this.b;
                t7Var.M = null;
                if (t7Var.getParent() != null) {
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z3) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.r0 = true;
                return;
            case 3:
                vj2 vj2Var = (vj2) this.c;
                boolean z4 = this.b;
                x40 x40Var = (x40) vj2Var.c;
                String str = gmc.a;
                o94 o94Var = ((j94) x40Var).a;
                if (o94Var.d0 != z4) {
                    o94Var.d0 = z4;
                    o94Var.m.e(23, new g94(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                ps0 ps0Var = (ps0) this.c;
                boolean z5 = this.b;
                hpa hpaVar = ps0Var.a0;
                if (z5) {
                    new ss0(hpaVar.a, fi6.M0(2131746335, null), new ah2(hpaVar, r4)).show();
                    return;
                } else {
                    hpaVar.b(ps0Var.a.E);
                    return;
                }
            case 5:
                fy0 fy0Var = (fy0) this.c;
                boolean z6 = this.b;
                dy0 dy0Var = fy0Var.F;
                xx0 xx0Var = fy0Var.E;
                if (xx0Var.getWebView() != null) {
                    xx0Var.getWebView().animate().cancel();
                    xx0Var.getWebView().animate().alpha(0.0f).start();
                }
                dy0Var.setLoadProgress(0.0f);
                dy0Var.setAlpha(1.0f);
                dy0Var.setVisibility(0);
                xx0Var.setBotUser(z6 ? null : ij7.s1(fy0Var.I).X1(Long.valueOf(fy0Var.J)));
                if (!z6) {
                    xx0Var.p(fy0Var.I, fy0Var.J);
                }
                ov7.f(xx0Var.N).d(new kv0(xx0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                p11 p11Var = (p11) this.c;
                boolean z7 = this.b;
                g11 g11Var = p11Var.d;
                boolean z8 = !z7;
                g11Var.getClass();
                g11Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                v11.u((Context) this.c, fi6.M0(this.b ? 2131753016 : 2131748103, null));
                return;
            case 9:
                ru1 ru1Var = (ru1) this.c;
                boolean z9 = this.b;
                uob uobVar = ru1Var.b.s1;
                if (uobVar == null || !z9) {
                    return;
                }
                uobVar.setVisibility(8);
                return;
            case 10:
                na2 na2Var = (na2) this.c;
                if (this.b) {
                    ((ra2) na2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                fb2 fb2Var = (fb2) this.c;
                fb2Var.x0.autotranslation = this.b;
                fb2Var.getMessagesController().b4(fb2Var.x0, false);
                return;
            case 12:
                vg2 vg2Var = (vg2) this.c;
                boolean z10 = this.b;
                tg2 tg2Var = vg2Var.m1;
                if (tg2Var == null || tg2Var.d == null || vg2Var.I) {
                    return;
                }
                vg2Var.J0(z10, true);
                if (vg2Var.B1 != null) {
                    vg2Var.E1 = true;
                    TLRPC.WallPaper wallPaper = vg2Var.E0() ? null : vg2Var.n1.g;
                    c24 c24Var = vg2Var.B1.a;
                    boolean z11 = c24Var.a;
                    ew1 ew1Var = vg2Var.n1;
                    if (z11) {
                        ew1Var.r(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        ew1Var.r(c24Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (bm.R1() && (y0 = vg2.y0(z10)) != null && y0 != vxb.I) {
                    vg2Var.Y1 = z10 != vg2Var.p1;
                    vg2Var.N0(y0);
                }
                if (tg2Var.d != null) {
                    while (b < tg2Var.d.size()) {
                        ((ug2) tg2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    tg2Var.f();
                    return;
                }
                return;
            case 13:
                ((qr2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                nm3 nm3Var = (nm3) this.c;
                dk.I(nm3Var.getParentActivity(), this.b ? nm3Var.getUserConfig().e() : -1L, new rl3(nm3Var), nm3Var.getResourceProvider());
                return;
            case 16:
                v14 v14Var = (v14) this.c;
                if (this.b) {
                    return;
                }
                v14Var.E.setVisibility(8);
                return;
            case 17:
                uf4 uf4Var = (uf4) this.c;
                boolean z12 = this.b;
                Iterator it = uf4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = uf4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            lh4 lh4Var = (lh4) ((Map.Entry) it2.next()).getValue();
                            if (lh4Var.m == 1) {
                                Utilities.d.b(new vkc(b3, lh4Var, z12));
                                bm.f3(new hh4(lh4Var, b2));
                            }
                        }
                        return;
                    }
                    lh4 lh4Var2 = (lh4) ((Map.Entry) it.next()).getValue();
                    if (lh4Var2.m == 1) {
                        Utilities.d.b(new vkc(b3, lh4Var2, z12));
                        bm.f3(new hh4(lh4Var2, b2));
                    }
                }
            case 18:
                lh4 lh4Var3 = (lh4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = lh4Var3.p;
                if (lh4Var3.i != z13) {
                    lh4Var3.i = z13;
                    if (o21.a) {
                        zf4.b("network changed to slow = " + lh4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(lh4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    lh4Var3.b();
                    lh4Var3.b = false;
                    lh4Var3.c = false;
                    lh4Var3.k = 0;
                    lh4Var3.r = 0;
                    lh4Var3.v = 0L;
                    lh4Var3.w = 0L;
                    lh4Var3.x = 0;
                    lh4Var3.y = null;
                    lh4Var3.z = null;
                    lh4Var3.A = null;
                    lh4Var3.K = 0;
                    Arrays.fill(lh4Var3.g, 0);
                    lh4Var3.N = 0;
                    lh4Var3.P = false;
                    lh4Var3.Q.clear();
                    lh4Var3.d++;
                    r4 = lh4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r4; i2++) {
                        lh4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                hi4 hi4Var = (hi4) this.c;
                hi4Var.d0(hi4Var.P, this.b);
                return;
            case 20:
                kr4 kr4Var = (kr4) this.c;
                kr4Var.U0(kr4Var.p2, this.b);
                return;
            case 21:
                ux4 ux4Var = (ux4) this.c;
                if (this.b) {
                    return;
                }
                ux4Var.J.setVisibility(8);
                return;
            case 22:
                bl5 bl5Var = (bl5) this.c;
                if (this.b) {
                    return;
                }
                bl5Var.r.setVisibility(8);
                return;
            case 23:
                ((og6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                lj6 lj6Var = (lj6) this.c;
                if (this.b) {
                    return;
                }
                lj6Var.b.setVisibility(8);
                return;
            case 25:
                zj6 zj6Var = (zj6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    zj6Var.L = Boolean.FALSE;
                }
                if (zj6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    zj6Var.p();
                    return;
                }
                try {
                    ((jp3) a.i()).getLastLocation(new sj6(zj6Var, b));
                    ((jp3) a.i()).requestLocationUpdates(zj6Var.O, zj6Var.r);
                    return;
                } catch (Throwable th) {
                    zf4.g(th, true);
                    return;
                }
            case 26:
                io6 io6Var = (io6) this.c;
                if (this.b) {
                    return;
                }
                io6Var.X.setVisibility(8);
                return;
            case 27:
                g77 g77Var = (g77) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = g77Var.c;
                boolean isEmpty = TextUtils.isEmpty(g77Var.t);
                String str2 = g77Var.t;
                g77Var.w = true;
                g77Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) o40.h(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    x67Var = new x67(g77Var, r5 ? (byte) 1 : (byte) 0);
                }
                x67 x67Var2 = x67Var;
                if (isEmpty) {
                    bm.g3(x67Var2, 300L);
                }
                w67 w67Var = g77Var.i;
                long j = g77Var.j;
                LongSparseArray longSparseArray = g77Var.d;
                y67 y67Var = new y67(g77Var, isEmpty, x67Var2, str2, z16);
                w67Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ij7.s1(w67Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = w67Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                g77Var.v = w67Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new au0((zg0) w67Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) y67Var, (byte) 2));
                return;
            case 28:
                ij7 ij7Var = (ij7) this.c;
                boolean z17 = this.b;
                ij7Var.J0 = null;
                ij7Var.K0.clear();
                ij7Var.getNotificationCenter().k(ov7.P2, new Object[0]);
                if (z17) {
                    ij7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                o58 o58Var = (o58) this.c;
                if (this.b) {
                    return;
                }
                o58Var.y0.setVisibility(8);
                return;
        }
    }
}

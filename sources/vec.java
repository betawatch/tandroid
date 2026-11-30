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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class vec implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ vec(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        wrb E0;
        r4 = null;
        r4 = null;
        b37 b37Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                wec wecVar = (wec) this.c;
                boolean z = this.b;
                if (wecVar.b) {
                    synchronized (wecVar.a) {
                        try {
                            SharedPreferences.Editor edit = wecVar.j().edit();
                            if (wecVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", wec.t0);
                            }
                            edit.putBoolean("registeredForPush", wecVar.d);
                            edit.putInt("lastSendMessageId", wecVar.e);
                            edit.putInt("contactsSavedCount", wecVar.h);
                            edit.putInt("lastBroadcastId", wecVar.f);
                            edit.putInt("lastContactsSyncTime", wecVar.r);
                            edit.putInt("lastHintsSyncTime", wecVar.s);
                            edit.putBoolean("draftsLoaded", wecVar.w);
                            edit.putBoolean("unreadDialogsLoaded", wecVar.x);
                            edit.putInt("ratingLoadTime", wecVar.E);
                            edit.putInt("botRatingLoadTime", wecVar.F);
                            edit.putInt("botGuestRatingLoadTime", wecVar.G);
                            edit.putInt("webappRatingLoadTime", wecVar.H);
                            edit.putBoolean("contactsReimported", wecVar.I);
                            edit.putInt("loginTime", wecVar.Z);
                            edit.putBoolean("syncContacts", wecVar.V);
                            edit.putBoolean("showCallsTab", wecVar.X);
                            edit.putBoolean("suggestContacts", wecVar.W);
                            edit.putBoolean("hasSecureData", wecVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", wecVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", wecVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", wecVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", wecVar.J);
                            edit.putInt("sharingMyLocationUntil", wecVar.R);
                            edit.putInt("lastMyLocationShareTime", wecVar.S);
                            edit.putBoolean("filtersLoaded", wecVar.Q);
                            edit.putString("premiumGiftsStickerPack", wecVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", wecVar.g0);
                            edit.putString("genericAnimationsStickerPack", wecVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", wecVar.i0);
                            edit.putInt("6migrateOffsetId", wecVar.K);
                            if (wecVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", wecVar.L);
                                edit.putLong("6migrateOffsetUserId", wecVar.M);
                                edit.putLong("6migrateOffsetChatId", wecVar.N);
                                edit.putLong("6migrateOffsetChannelId", wecVar.O);
                                edit.putLong("6migrateOffsetAccess", wecVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = wecVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    wecVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            qia.x();
                            if (wecVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                wecVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (wecVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                wecVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ed4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                b1 b1Var = (b1) this.c;
                boolean z2 = this.b;
                b1Var.L2 = null;
                b1Var.J2 = z2;
                if (z2) {
                    b1Var.K2 = SystemClock.uptimeMillis();
                }
                b1Var.B2.setLoading(z2);
                return;
            case 2:
                r7 r7Var = (r7) this.c;
                boolean z3 = this.b;
                r7Var.M = null;
                if (r7Var.getParent() != null) {
                    r7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z3) {
                    r7Var.performHapticFeedback(0);
                }
                r7Var.U(null, null);
                r7Var.r0 = true;
                return;
            case 3:
                uh2 uh2Var = (uh2) this.c;
                boolean z4 = this.b;
                o30 o30Var = (o30) uh2Var.c;
                String str = egc.a;
                d74 d74Var = ((y64) o30Var).a;
                if (d74Var.d0 != z4) {
                    d74Var.d0 = z4;
                    d74Var.m.e(23, new v64(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                gr0 gr0Var = (gr0) this.c;
                boolean z5 = this.b;
                vja vjaVar = gr0Var.a0;
                if (z5) {
                    new jr0(vjaVar.a, xd6.M0(2131746412, null), new df2(vjaVar, r3)).show();
                    return;
                } else {
                    vjaVar.b(gr0Var.a.E);
                    return;
                }
            case 5:
                xw0 xw0Var = (xw0) this.c;
                boolean z6 = this.b;
                vw0 vw0Var = xw0Var.F;
                pw0 pw0Var = xw0Var.E;
                if (pw0Var.getWebView() != null) {
                    pw0Var.getWebView().animate().cancel();
                    pw0Var.getWebView().animate().alpha(0.0f).start();
                }
                vw0Var.setLoadProgress(0.0f);
                vw0Var.setAlpha(1.0f);
                vw0Var.setVisibility(0);
                pw0Var.setBotUser(z6 ? null : ef7.s1(xw0Var.I).X1(Long.valueOf(xw0Var.J)));
                if (!z6) {
                    pw0Var.p(xw0Var.I, xw0Var.J);
                }
                lq7.f(pw0Var.N).d(new bu0(pw0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                h01 h01Var = (h01) this.c;
                boolean z7 = this.b;
                yz0 yz0Var = h01Var.d;
                boolean z8 = !z7;
                yz0Var.getClass();
                yz0Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                n01.u((Context) this.c, xd6.M0(this.b ? 2131753014 : 2131748138, null));
                return;
            case 9:
                nt1 nt1Var = (nt1) this.c;
                boolean z9 = this.b;
                xib xibVar = nt1Var.b.s1;
                if (xibVar == null || !z9) {
                    return;
                }
                xibVar.setVisibility(8);
                return;
            case 10:
                w82 w82Var = (w82) this.c;
                if (this.b) {
                    ((a92) w82Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                n92 n92Var = (n92) this.c;
                n92Var.x0.autotranslation = this.b;
                n92Var.getMessagesController().a4(n92Var.x0, false);
                return;
            case 12:
                ye2 ye2Var = (ye2) this.c;
                boolean z10 = this.b;
                we2 we2Var = ye2Var.q1;
                if (we2Var == null || we2Var.d == null || ye2Var.J) {
                    return;
                }
                ye2Var.P0(z10, true);
                if (ye2Var.F1 != null) {
                    ye2Var.I1 = true;
                    TLRPC.WallPaper wallPaper = ye2Var.K0() ? null : ye2Var.r1.g;
                    qz3 qz3Var = ye2Var.F1.a;
                    boolean z11 = qz3Var.a;
                    av1 av1Var = ye2Var.r1;
                    if (z11) {
                        av1Var.q(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        av1Var.q(qz3Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (hl.P1() && (E0 = ye2.E0(z10)) != null && E0 != xrb.I) {
                    ye2Var.c2 = z10 != ye2Var.t1;
                    ye2Var.T0(E0);
                }
                if (we2Var.d != null) {
                    while (b < we2Var.d.size()) {
                        ((xe2) we2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    we2Var.f();
                    return;
                }
                return;
            case 13:
                ((pp2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                gk3 gk3Var = (gk3) this.c;
                jj.J(gk3Var.getParentActivity(), this.b ? gk3Var.getUserConfig().e() : -1L, new jj3(gk3Var), gk3Var.getResourceProvider());
                return;
            case 16:
                jz3 jz3Var = (jz3) this.c;
                if (this.b) {
                    return;
                }
                jz3Var.E.setVisibility(8);
                return;
            case 17:
                zc4 zc4Var = (zc4) this.c;
                boolean z12 = this.b;
                Iterator it = zc4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = zc4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            pe4 pe4Var = (pe4) ((Map.Entry) it2.next()).getValue();
                            if (pe4Var.m == 1) {
                                Utilities.d.c(new vec(b3, pe4Var, z12));
                                hl.d3(new le4(pe4Var, b2));
                            }
                        }
                        return;
                    }
                    pe4 pe4Var2 = (pe4) ((Map.Entry) it.next()).getValue();
                    if (pe4Var2.m == 1) {
                        Utilities.d.c(new vec(b3, pe4Var2, z12));
                        hl.d3(new le4(pe4Var2, b2));
                    }
                }
            case 18:
                pe4 pe4Var3 = (pe4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = pe4Var3.p;
                if (pe4Var3.i != z13) {
                    pe4Var3.i = z13;
                    if (g11.a) {
                        ed4.b("network changed to slow = " + pe4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(pe4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    pe4Var3.b();
                    pe4Var3.b = false;
                    pe4Var3.c = false;
                    pe4Var3.k = 0;
                    pe4Var3.r = 0;
                    pe4Var3.v = 0L;
                    pe4Var3.w = 0L;
                    pe4Var3.x = 0;
                    pe4Var3.y = null;
                    pe4Var3.z = null;
                    pe4Var3.A = null;
                    pe4Var3.K = 0;
                    Arrays.fill(pe4Var3.g, 0);
                    pe4Var3.N = 0;
                    pe4Var3.P = false;
                    pe4Var3.Q.clear();
                    pe4Var3.d++;
                    r3 = pe4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r3; i2++) {
                        pe4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                mf4 mf4Var = (mf4) this.c;
                mf4Var.b0(mf4Var.P, this.b);
                return;
            case 20:
                so4 so4Var = (so4) this.c;
                so4Var.a1(so4Var.t2, this.b);
                return;
            case 21:
                yu4 yu4Var = (yu4) this.c;
                if (this.b) {
                    return;
                }
                yu4Var.J.setVisibility(8);
                return;
            case 22:
                wg5 wg5Var = (wg5) this.c;
                if (this.b) {
                    return;
                }
                wg5Var.r.setVisibility(8);
                return;
            case 23:
                ((gc6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                df6 df6Var = (df6) this.c;
                if (this.b) {
                    return;
                }
                df6Var.b.setVisibility(8);
                return;
            case 25:
                rf6 rf6Var = (rf6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    rf6Var.L = Boolean.FALSE;
                }
                if (rf6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    rf6Var.p();
                    return;
                }
                try {
                    ((cn3) a.i()).getLastLocation(new kf6(rf6Var, b));
                    ((cn3) a.i()).requestLocationUpdates(rf6Var.O, rf6Var.r);
                    return;
                } catch (Throwable th) {
                    ed4.g(th, true);
                    return;
                }
            case 26:
                ak6 ak6Var = (ak6) this.c;
                if (this.b) {
                    return;
                }
                ak6Var.X.setVisibility(8);
                return;
            case 27:
                k37 k37Var = (k37) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = k37Var.c;
                boolean isEmpty = TextUtils.isEmpty(k37Var.t);
                String str2 = k37Var.t;
                k37Var.w = true;
                k37Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) b00.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    b37Var = new b37(k37Var, r5 ? (byte) 1 : (byte) 0);
                }
                b37 b37Var2 = b37Var;
                if (isEmpty) {
                    hl.e3(b37Var2, 300L);
                }
                a37 a37Var = k37Var.i;
                long j = k37Var.j;
                LongSparseArray longSparseArray = k37Var.d;
                c37 c37Var = new c37(k37Var, isEmpty, b37Var2, str2, z16);
                a37Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ef7.s1(a37Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = a37Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                k37Var.v = a37Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new rs0((rf0) a37Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) c37Var, (byte) 2));
                return;
            default:
                ef7 ef7Var = (ef7) this.c;
                boolean z17 = this.b;
                ef7Var.H0 = null;
                ef7Var.I0.clear();
                ef7Var.getNotificationCenter().k(lq7.N2, new Object[0]);
                if (z17) {
                    ef7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

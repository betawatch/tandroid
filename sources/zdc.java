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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zdc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zdc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        arb E0;
        r4 = null;
        r4 = null;
        t27 t27Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                aec aecVar = (aec) this.c;
                boolean z = this.b;
                if (aecVar.b) {
                    synchronized (aecVar.a) {
                        try {
                            SharedPreferences.Editor edit = aecVar.j().edit();
                            if (aecVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", aec.t0);
                            }
                            edit.putBoolean("registeredForPush", aecVar.d);
                            edit.putInt("lastSendMessageId", aecVar.e);
                            edit.putInt("contactsSavedCount", aecVar.h);
                            edit.putInt("lastBroadcastId", aecVar.f);
                            edit.putInt("lastContactsSyncTime", aecVar.r);
                            edit.putInt("lastHintsSyncTime", aecVar.s);
                            edit.putBoolean("draftsLoaded", aecVar.w);
                            edit.putBoolean("unreadDialogsLoaded", aecVar.x);
                            edit.putInt("ratingLoadTime", aecVar.E);
                            edit.putInt("botRatingLoadTime", aecVar.F);
                            edit.putInt("botGuestRatingLoadTime", aecVar.G);
                            edit.putInt("webappRatingLoadTime", aecVar.H);
                            edit.putBoolean("contactsReimported", aecVar.I);
                            edit.putInt("loginTime", aecVar.Z);
                            edit.putBoolean("syncContacts", aecVar.V);
                            edit.putBoolean("showCallsTab", aecVar.X);
                            edit.putBoolean("suggestContacts", aecVar.W);
                            edit.putBoolean("hasSecureData", aecVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", aecVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", aecVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", aecVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", aecVar.J);
                            edit.putInt("sharingMyLocationUntil", aecVar.R);
                            edit.putInt("lastMyLocationShareTime", aecVar.S);
                            edit.putBoolean("filtersLoaded", aecVar.Q);
                            edit.putString("premiumGiftsStickerPack", aecVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", aecVar.g0);
                            edit.putString("genericAnimationsStickerPack", aecVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", aecVar.i0);
                            edit.putInt("6migrateOffsetId", aecVar.K);
                            if (aecVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", aecVar.L);
                                edit.putLong("6migrateOffsetUserId", aecVar.M);
                                edit.putLong("6migrateOffsetChatId", aecVar.N);
                                edit.putLong("6migrateOffsetChannelId", aecVar.O);
                                edit.putLong("6migrateOffsetAccess", aecVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = aecVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    aecVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            rha.x();
                            if (aecVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                aecVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (aecVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                aecVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            fd4.g(e, true);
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
                nz6 nz6Var = (nz6) this.c;
                boolean z4 = this.b;
                o40 o40Var = (o40) nz6Var.c;
                String str = ifc.a;
                v74 v74Var = ((q74) o40Var).a;
                if (v74Var.d0 != z4) {
                    v74Var.d0 = z4;
                    v74Var.m.e(23, new n74(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                gs0 gs0Var = (gs0) this.c;
                boolean z5 = this.b;
                wia wiaVar = gs0Var.a0;
                if (z5) {
                    new js0(wiaVar.a, nd6.M0(2131746388, null), new zf2(wiaVar, r3)).show();
                    return;
                } else {
                    wiaVar.b(gs0Var.a.E);
                    return;
                }
            case 5:
                wx0 wx0Var = (wx0) this.c;
                boolean z6 = this.b;
                ux0 ux0Var = wx0Var.F;
                ox0 ox0Var = wx0Var.E;
                if (ox0Var.getWebView() != null) {
                    ox0Var.getWebView().animate().cancel();
                    ox0Var.getWebView().animate().alpha(0.0f).start();
                }
                ux0Var.setLoadProgress(0.0f);
                ux0Var.setAlpha(1.0f);
                ux0Var.setVisibility(0);
                ox0Var.setBotUser(z6 ? null : ye7.t1(wx0Var.I).Y1(Long.valueOf(wx0Var.J)));
                if (!z6) {
                    ox0Var.p(wx0Var.I, wx0Var.J);
                }
                op7.f(ox0Var.N).d(new bv0(ox0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                g11 g11Var = (g11) this.c;
                boolean z7 = this.b;
                x01 x01Var = g11Var.d;
                boolean z8 = !z7;
                x01Var.getClass();
                x01Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                m11.u((Context) this.c, nd6.M0(this.b ? 2131752990 : 2131748114, null));
                return;
            case 9:
                ku1 ku1Var = (ku1) this.c;
                boolean z9 = this.b;
                aib aibVar = ku1Var.b.s1;
                if (aibVar == null || !z9) {
                    return;
                }
                aibVar.setVisibility(8);
                return;
            case 10:
                s92 s92Var = (s92) this.c;
                if (this.b) {
                    ((w92) s92Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ja2 ja2Var = (ja2) this.c;
                ja2Var.x0.autotranslation = this.b;
                ja2Var.getMessagesController().b4(ja2Var.x0, false);
                return;
            case 12:
                uf2 uf2Var = (uf2) this.c;
                boolean z10 = this.b;
                sf2 sf2Var = uf2Var.q1;
                if (sf2Var == null || sf2Var.d == null || uf2Var.J) {
                    return;
                }
                uf2Var.P0(z10, true);
                if (uf2Var.F1 != null) {
                    uf2Var.I1 = true;
                    TLRPC.WallPaper wallPaper = uf2Var.K0() ? null : uf2Var.r1.g;
                    j04 j04Var = uf2Var.F1.a;
                    boolean z11 = j04Var.a;
                    xv1 xv1Var = uf2Var.r1;
                    if (z11) {
                        xv1Var.q(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        xv1Var.q(j04Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (hm.O1() && (E0 = uf2.E0(z10)) != null && E0 != brb.I) {
                    uf2Var.c2 = z10 != uf2Var.t1;
                    uf2Var.T0(E0);
                }
                if (sf2Var.d != null) {
                    while (b < sf2Var.d.size()) {
                        ((tf2) sf2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    sf2Var.f();
                    return;
                }
                return;
            case 13:
                ((lq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                bl3 bl3Var = (bl3) this.c;
                jk.J(bl3Var.getParentActivity(), this.b ? bl3Var.getUserConfig().e() : -1L, new ek3(bl3Var), bl3Var.getResourceProvider());
                return;
            case 16:
                c04 c04Var = (c04) this.c;
                if (this.b) {
                    return;
                }
                c04Var.E.setVisibility(8);
                return;
            case 17:
                ad4 ad4Var = (ad4) this.c;
                boolean z12 = this.b;
                Iterator it = ad4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = ad4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            qe4 qe4Var = (qe4) ((Map.Entry) it2.next()).getValue();
                            if (qe4Var.m == 1) {
                                Utilities.d.c(new zdc(b3, qe4Var, z12));
                                hm.c3(new me4(qe4Var, b2));
                            }
                        }
                        return;
                    }
                    qe4 qe4Var2 = (qe4) ((Map.Entry) it.next()).getValue();
                    if (qe4Var2.m == 1) {
                        Utilities.d.c(new zdc(b3, qe4Var2, z12));
                        hm.c3(new me4(qe4Var2, b2));
                    }
                }
            case 18:
                qe4 qe4Var3 = (qe4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = qe4Var3.p;
                if (qe4Var3.i != z13) {
                    qe4Var3.i = z13;
                    if (f21.a) {
                        fd4.b("network changed to slow = " + qe4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(qe4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    qe4Var3.b();
                    qe4Var3.b = false;
                    qe4Var3.c = false;
                    qe4Var3.k = 0;
                    qe4Var3.r = 0;
                    qe4Var3.v = 0L;
                    qe4Var3.w = 0L;
                    qe4Var3.x = 0;
                    qe4Var3.y = null;
                    qe4Var3.z = null;
                    qe4Var3.A = null;
                    qe4Var3.K = 0;
                    Arrays.fill(qe4Var3.g, 0);
                    qe4Var3.N = 0;
                    qe4Var3.P = false;
                    qe4Var3.Q.clear();
                    qe4Var3.d++;
                    r3 = qe4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r3; i2++) {
                        qe4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                nf4 nf4Var = (nf4) this.c;
                nf4Var.c0(nf4Var.P, this.b);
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
                ng5 ng5Var = (ng5) this.c;
                if (this.b) {
                    return;
                }
                ng5Var.r.setVisibility(8);
                return;
            case 23:
                ((xb6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                te6 te6Var = (te6) this.c;
                if (this.b) {
                    return;
                }
                te6Var.b.setVisibility(8);
                return;
            case 25:
                hf6 hf6Var = (hf6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    hf6Var.L = Boolean.FALSE;
                }
                if (hf6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    hf6Var.p();
                    return;
                }
                try {
                    ((wn3) a.i()).getLastLocation(new af6(hf6Var, b));
                    ((wn3) a.i()).requestLocationUpdates(hf6Var.O, hf6Var.r);
                    return;
                } catch (Throwable th) {
                    fd4.g(th, true);
                    return;
                }
            case 26:
                rj6 rj6Var = (rj6) this.c;
                if (this.b) {
                    return;
                }
                rj6Var.X.setVisibility(8);
                return;
            case 27:
                c37 c37Var = (c37) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = c37Var.c;
                boolean isEmpty = TextUtils.isEmpty(c37Var.t);
                String str2 = c37Var.t;
                c37Var.w = true;
                c37Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) b10.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    t27Var = new t27(c37Var, r5 ? (byte) 1 : (byte) 0);
                }
                t27 t27Var2 = t27Var;
                if (isEmpty) {
                    hm.d3(t27Var2, 300L);
                }
                s27 s27Var = c37Var.i;
                long j = c37Var.j;
                LongSparseArray longSparseArray = c37Var.d;
                u27 u27Var = new u27(c37Var, isEmpty, t27Var2, str2, z16);
                s27Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = ye7.t1(s27Var.currentAccount).k1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = s27Var.getMessagesController().r1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                c37Var.v = s27Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new st0((rg0) s27Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) u27Var, (byte) 2));
                return;
            default:
                ye7 ye7Var = (ye7) this.c;
                boolean z17 = this.b;
                ye7Var.H0 = null;
                ye7Var.I0.clear();
                ye7Var.getNotificationCenter().k(op7.N2, new Object[0]);
                if (z17) {
                    ye7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

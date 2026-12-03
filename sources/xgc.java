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

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class xgc implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xgc(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        wtb y0;
        r4 = null;
        r4 = null;
        t47 t47Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                ygc ygcVar = (ygc) this.c;
                boolean z = this.b;
                if (ygcVar.b) {
                    synchronized (ygcVar.a) {
                        try {
                            SharedPreferences.Editor edit = ygcVar.j().edit();
                            if (ygcVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", ygc.t0);
                            }
                            edit.putBoolean("registeredForPush", ygcVar.d);
                            edit.putInt("lastSendMessageId", ygcVar.e);
                            edit.putInt("contactsSavedCount", ygcVar.h);
                            edit.putInt("lastBroadcastId", ygcVar.f);
                            edit.putInt("lastContactsSyncTime", ygcVar.r);
                            edit.putInt("lastHintsSyncTime", ygcVar.s);
                            edit.putBoolean("draftsLoaded", ygcVar.w);
                            edit.putBoolean("unreadDialogsLoaded", ygcVar.x);
                            edit.putInt("ratingLoadTime", ygcVar.E);
                            edit.putInt("botRatingLoadTime", ygcVar.F);
                            edit.putInt("botGuestRatingLoadTime", ygcVar.G);
                            edit.putInt("webappRatingLoadTime", ygcVar.H);
                            edit.putBoolean("contactsReimported", ygcVar.I);
                            edit.putInt("loginTime", ygcVar.Z);
                            edit.putBoolean("syncContacts", ygcVar.V);
                            edit.putBoolean("showCallsTab", ygcVar.X);
                            edit.putBoolean("suggestContacts", ygcVar.W);
                            edit.putBoolean("hasSecureData", ygcVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", ygcVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", ygcVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", ygcVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", ygcVar.J);
                            edit.putInt("sharingMyLocationUntil", ygcVar.R);
                            edit.putInt("lastMyLocationShareTime", ygcVar.S);
                            edit.putBoolean("filtersLoaded", ygcVar.Q);
                            edit.putString("premiumGiftsStickerPack", ygcVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", ygcVar.g0);
                            edit.putString("genericAnimationsStickerPack", ygcVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", ygcVar.i0);
                            edit.putInt("6migrateOffsetId", ygcVar.K);
                            if (ygcVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", ygcVar.L);
                                edit.putLong("6migrateOffsetUserId", ygcVar.M);
                                edit.putLong("6migrateOffsetChatId", ygcVar.N);
                                edit.putLong("6migrateOffsetChannelId", ygcVar.O);
                                edit.putLong("6migrateOffsetAccess", ygcVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = ygcVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    ygcVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            mka.x();
                            if (ygcVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                ygcVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (ygcVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                ygcVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            ve4.g(e, true);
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
                aj2 aj2Var = (aj2) this.c;
                boolean z4 = this.b;
                l40 l40Var = (l40) aj2Var.c;
                String str = hic.a;
                t84 t84Var = ((o84) l40Var).a;
                if (t84Var.d0 != z4) {
                    t84Var.d0 = z4;
                    t84Var.m.e(23, new l84(r5 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                ds0 ds0Var = (ds0) this.c;
                boolean z5 = this.b;
                qla qlaVar = ds0Var.a0;
                if (z5) {
                    new gs0(qlaVar.a, pf6.M0(2131746407, null), new jg2(qlaVar, r3)).show();
                    return;
                } else {
                    qlaVar.b(ds0Var.a.E);
                    return;
                }
            case 5:
                ux0 ux0Var = (ux0) this.c;
                boolean z6 = this.b;
                sx0 sx0Var = ux0Var.F;
                mx0 mx0Var = ux0Var.E;
                if (mx0Var.getWebView() != null) {
                    mx0Var.getWebView().animate().cancel();
                    mx0Var.getWebView().animate().alpha(0.0f).start();
                }
                sx0Var.setLoadProgress(0.0f);
                sx0Var.setAlpha(1.0f);
                sx0Var.setVisibility(0);
                mx0Var.setBotUser(z6 ? null : zg7.s1(ux0Var.I).X1(Long.valueOf(ux0Var.J)));
                if (!z6) {
                    mx0Var.p(ux0Var.I, ux0Var.J);
                }
                es7.f(mx0Var.N).d(new zu0(mx0Var, r5 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                e11 e11Var = (e11) this.c;
                boolean z7 = this.b;
                v01 v01Var = e11Var.d;
                boolean z8 = !z7;
                v01Var.getClass();
                v01Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                k11.u((Context) this.c, pf6.M0(this.b ? 2131753014 : 2131748135, null));
                return;
            case 9:
                mu1 mu1Var = (mu1) this.c;
                boolean z9 = this.b;
                wkb wkbVar = mu1Var.b.s1;
                if (wkbVar == null || !z9) {
                    return;
                }
                wkbVar.setVisibility(8);
                return;
            case 10:
                da2 da2Var = (da2) this.c;
                if (this.b) {
                    ((ha2) da2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                ua2 ua2Var = (ua2) this.c;
                ua2Var.x0.autotranslation = this.b;
                ua2Var.getMessagesController().Z3(ua2Var.x0, false);
                return;
            case 12:
                eg2 eg2Var = (eg2) this.c;
                boolean z10 = this.b;
                cg2 cg2Var = eg2Var.m1;
                if (cg2Var == null || cg2Var.d == null || eg2Var.I) {
                    return;
                }
                eg2Var.J0(z10, true);
                if (eg2Var.B1 != null) {
                    eg2Var.E1 = true;
                    TLRPC.WallPaper wallPaper = eg2Var.E0() ? null : eg2Var.n1.g;
                    h14 h14Var = eg2Var.B1.a;
                    boolean z11 = h14Var.a;
                    zv1 zv1Var = eg2Var.n1;
                    if (z11) {
                        zv1Var.q(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        zv1Var.q(h14Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (ol.P1() && (y0 = eg2.y0(z10)) != null && y0 != xtb.I) {
                    eg2Var.Y1 = z10 != eg2Var.p1;
                    eg2Var.N0(y0);
                }
                if (cg2Var.d != null) {
                    while (b < cg2Var.d.size()) {
                        ((dg2) cg2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    cg2Var.f();
                    return;
                }
                return;
            case 13:
                ((vq2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                rl3 rl3Var = (rl3) this.c;
                qj.I(rl3Var.getParentActivity(), this.b ? rl3Var.getUserConfig().e() : -1L, new vk3(rl3Var), rl3Var.getResourceProvider());
                return;
            case 16:
                a14 a14Var = (a14) this.c;
                if (this.b) {
                    return;
                }
                a14Var.E.setVisibility(8);
                return;
            case 17:
                qe4 qe4Var = (qe4) this.c;
                boolean z12 = this.b;
                Iterator it = qe4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = qe4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            gg4 gg4Var = (gg4) ((Map.Entry) it2.next()).getValue();
                            if (gg4Var.m == 1) {
                                Utilities.d.c(new xgc(b3, gg4Var, z12));
                                ol.d3(new cg4(gg4Var, b2));
                            }
                        }
                        return;
                    }
                    gg4 gg4Var2 = (gg4) ((Map.Entry) it.next()).getValue();
                    if (gg4Var2.m == 1) {
                        Utilities.d.c(new xgc(b3, gg4Var2, z12));
                        ol.d3(new cg4(gg4Var2, b2));
                    }
                }
            case 18:
                gg4 gg4Var3 = (gg4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = gg4Var3.p;
                if (gg4Var3.i != z13) {
                    gg4Var3.i = z13;
                    if (d21.a) {
                        ve4.b("network changed to slow = " + gg4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(gg4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    gg4Var3.b();
                    gg4Var3.b = false;
                    gg4Var3.c = false;
                    gg4Var3.k = 0;
                    gg4Var3.r = 0;
                    gg4Var3.v = 0L;
                    gg4Var3.w = 0L;
                    gg4Var3.x = 0;
                    gg4Var3.y = null;
                    gg4Var3.z = null;
                    gg4Var3.A = null;
                    gg4Var3.K = 0;
                    Arrays.fill(gg4Var3.g, 0);
                    gg4Var3.N = 0;
                    gg4Var3.P = false;
                    gg4Var3.Q.clear();
                    gg4Var3.d++;
                    r3 = gg4Var3.i ? (byte) 1 : (byte) 8;
                    for (int i2 = 0; i2 < r3; i2++) {
                        gg4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                dh4 dh4Var = (dh4) this.c;
                dh4Var.c0(dh4Var.P, this.b);
                return;
            case 20:
                iq4 iq4Var = (iq4) this.c;
                iq4Var.U0(iq4Var.p2, this.b);
                return;
            case 21:
                ow4 ow4Var = (ow4) this.c;
                if (this.b) {
                    return;
                }
                ow4Var.J.setVisibility(8);
                return;
            case 22:
                oi5 oi5Var = (oi5) this.c;
                if (this.b) {
                    return;
                }
                oi5Var.r.setVisibility(8);
                return;
            case 23:
                ((yd6) this.c).b.setVisibility(this.b ? (byte) 0 : (byte) 8);
                return;
            case 24:
                vg6 vg6Var = (vg6) this.c;
                if (this.b) {
                    return;
                }
                vg6Var.b.setVisibility(8);
                return;
            case 25:
                jh6 jh6Var = (jh6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    jh6Var.L = Boolean.FALSE;
                }
                if (jh6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    jh6Var.p();
                    return;
                }
                try {
                    ((no3) a.i()).getLastLocation(new ch6(jh6Var, b));
                    ((no3) a.i()).requestLocationUpdates(jh6Var.O, jh6Var.r);
                    return;
                } catch (Throwable th) {
                    ve4.g(th, true);
                    return;
                }
            case 26:
                sl6 sl6Var = (sl6) this.c;
                if (this.b) {
                    return;
                }
                sl6Var.X.setVisibility(8);
                return;
            case 27:
                c57 c57Var = (c57) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = c57Var.c;
                boolean isEmpty = TextUtils.isEmpty(c57Var.t);
                String str2 = c57Var.t;
                c57Var.w = true;
                c57Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) z00.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    t47Var = new t47(c57Var, r5 ? (byte) 1 : (byte) 0);
                }
                t47 t47Var2 = t47Var;
                if (isEmpty) {
                    ol.e3(t47Var2, 300L);
                }
                s47 s47Var = c57Var.i;
                long j = c57Var.j;
                LongSparseArray longSparseArray = c57Var.d;
                u47 u47Var = new u47(c57Var, isEmpty, t47Var2, str2, z16);
                s47Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                TLRPC.TL_messages_getChatInviteImporters tL_messages_getChatInviteImporters = new TLRPC.TL_messages_getChatInviteImporters();
                tL_messages_getChatInviteImporters.peer = zg7.s1(s47Var.currentAccount).j1(-j);
                tL_messages_getChatInviteImporters.requested = true;
                tL_messages_getChatInviteImporters.limit = 30;
                if (!isEmpty2) {
                    tL_messages_getChatInviteImporters.q = str2;
                    tL_messages_getChatInviteImporters.flags |= 4;
                }
                if (tL_chatInviteImporter == null) {
                    tL_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    tL_messages_getChatInviteImporters.offset_user = s47Var.getMessagesController().q1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    tL_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
                }
                c57Var.v = s47Var.getConnectionsManager().sendRequest(tL_messages_getChatInviteImporters, new pt0((og0) s47Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) u47Var, (byte) 2));
                return;
            default:
                zg7 zg7Var = (zg7) this.c;
                boolean z17 = this.b;
                zg7Var.H0 = null;
                zg7Var.I0.clear();
                zg7Var.getNotificationCenter().k(es7.N2, new Object[0]);
                if (z17) {
                    zg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

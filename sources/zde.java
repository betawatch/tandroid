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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class zde implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ zde(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        eqd z0;
        r2 = null;
        r2 = null;
        kd7 kd7Var = null;
        byte b = 0;
        switch (this.a) {
            case 0:
                aee aeeVar = (aee) this.c;
                boolean z = this.b;
                if (aeeVar.b) {
                    synchronized (aeeVar.a) {
                        try {
                            SharedPreferences.Editor edit = aeeVar.j().edit();
                            if (aeeVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", aee.w0);
                            }
                            edit.putBoolean("registeredForPush", aeeVar.d);
                            edit.putInt("lastSendMessageId", aeeVar.e);
                            edit.putInt("contactsSavedCount", aeeVar.h);
                            edit.putInt("lastBroadcastId", aeeVar.f);
                            edit.putInt("lastContactsSyncTime", aeeVar.r);
                            edit.putInt("lastHintsSyncTime", aeeVar.s);
                            edit.putBoolean("draftsLoaded", aeeVar.w);
                            edit.putBoolean("unreadDialogsLoaded", aeeVar.x);
                            edit.putInt("ratingLoadTime", aeeVar.H);
                            edit.putInt("botRatingLoadTime", aeeVar.I);
                            edit.putInt("botGuestRatingLoadTime", aeeVar.J);
                            edit.putInt("webappRatingLoadTime", aeeVar.K);
                            edit.putBoolean("contactsReimported", aeeVar.L);
                            edit.putInt("loginTime", aeeVar.c0);
                            edit.putBoolean("syncContacts", aeeVar.Y);
                            edit.putBoolean("showCallsTab", aeeVar.a0);
                            edit.putBoolean("suggestContacts", aeeVar.Z);
                            edit.putBoolean("hasSecureData", aeeVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", aeeVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", aeeVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", aeeVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", aeeVar.M);
                            edit.putInt("sharingMyLocationUntil", aeeVar.U);
                            edit.putInt("lastMyLocationShareTime", aeeVar.V);
                            edit.putBoolean("filtersLoaded", aeeVar.T);
                            edit.putString("premiumGiftsStickerPack", aeeVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", aeeVar.j0);
                            edit.putString("genericAnimationsStickerPack", aeeVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", aeeVar.l0);
                            edit.putInt("6migrateOffsetId", aeeVar.N);
                            if (aeeVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", aeeVar.O);
                                edit.putLong("6migrateOffsetUserId", aeeVar.P);
                                edit.putLong("6migrateOffsetChatId", aeeVar.Q);
                                edit.putLong("6migrateOffsetChannelId", aeeVar.R);
                                edit.putLong("6migrateOffsetAccess", aeeVar.S);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = aeeVar.d0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    aeeVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            pwa.z();
                            if (aeeVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                aeeVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (aeeVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                aeeVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            lk4.g(e, true);
                        }
                    }
                    return;
                }
                return;
            case 1:
                a1 a1Var = (a1) this.c;
                boolean z2 = this.b;
                a1Var.K2 = null;
                a1Var.I2 = z2;
                if (z2) {
                    a1Var.J2 = SystemClock.uptimeMillis();
                }
                a1Var.A2.setLoading(z2);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z3 = this.b;
                t7Var.P = null;
                if (t7Var.getParent() != null) {
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                }
                if (z3) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.u0 = true;
                return;
            case 3:
                ea7 ea7Var = (ea7) this.c;
                boolean z4 = this.b;
                f60 f60Var = (f60) ea7Var.c;
                String str = ufe.a;
                sd4 sd4Var = ((md4) f60Var).a;
                if (sd4Var.d0 != z4) {
                    sd4Var.d0 = z4;
                    sd4Var.m.e(23, new jd4(r4 ? (byte) 1 : (byte) 0, z4));
                    return;
                }
                return;
            case 4:
                yt0 yt0Var = (yt0) this.c;
                boolean z5 = this.b;
                uxa uxaVar = yt0Var.J;
                if (z5) {
                    new bu0(uxaVar.a, oo6.M0(2131746257, null), new xi2(uxaVar, (byte) 7)).show();
                    return;
                } else {
                    uxaVar.b(yt0Var.a.E);
                    return;
                }
            case 5:
                nz0 nz0Var = (nz0) this.c;
                boolean z6 = this.b;
                lz0 lz0Var = nz0Var.I;
                fz0 fz0Var = nz0Var.H;
                if (fz0Var.getWebView() != null) {
                    fz0Var.getWebView().animate().cancel();
                    fz0Var.getWebView().animate().alpha(0.0f).start();
                }
                lz0Var.setLoadProgress(0.0f);
                lz0Var.setAlpha(1.0f);
                lz0Var.setVisibility(0);
                fz0Var.setBotUser(z6 ? null : wp7.w1(nz0Var.L).b2(Long.valueOf(nz0Var.M)));
                if (!z6) {
                    fz0Var.p(nz0Var.L, nz0Var.M);
                }
                q28.f(fz0Var.Q).d(new sw0(fz0Var, r4 ? (byte) 1 : (byte) 0));
                return;
            case 6:
                y21 y21Var = (y21) this.c;
                boolean z7 = this.b;
                p21 p21Var = y21Var.d;
                boolean z8 = !z7;
                p21Var.getClass();
                p21Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                f31.u((Context) this.c, oo6.M0(this.b ? 2131752984 : 2131748026, null));
                return;
            case 9:
                aw1 aw1Var = (aw1) this.c;
                boolean z9 = this.b;
                vxb vxbVar = aw1Var.b.w1;
                if (vxbVar == null || !z9) {
                    return;
                }
                vxbVar.setVisibility(8);
                return;
            case 10:
                ic2 ic2Var = (ic2) this.c;
                if (this.b) {
                    ((mc2) ic2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                bd2 bd2Var = (bd2) this.c;
                bd2Var.B0.autotranslation = this.b;
                bd2Var.getMessagesController().h4(bd2Var.B0, false);
                return;
            case 12:
                si2 si2Var = (si2) this.c;
                boolean z10 = this.b;
                qi2 qi2Var = si2Var.p1;
                if (qi2Var == null || qi2Var.d == null || si2Var.L) {
                    return;
                }
                si2Var.K0(z10, true);
                if (si2Var.E1 != null) {
                    si2Var.H1 = true;
                    TLRPC.WallPaper wallPaper = si2Var.F0() ? null : si2Var.q1.g;
                    a64 a64Var = si2Var.E1.a;
                    boolean z11 = a64Var.a;
                    ox1 ox1Var = si2Var.q1;
                    if (z11) {
                        ox1Var.s(null, wallPaper, false, Boolean.valueOf(z10), false);
                    } else {
                        ox1Var.s(a64Var, wallPaper, false, Boolean.valueOf(z10), false);
                    }
                }
                if (an.S1() && (z0 = si2.z0(z10)) != null && z0 != fqd.I) {
                    si2Var.b2 = z10 != si2Var.s1;
                    si2Var.O0(z0);
                }
                if (qi2Var.d != null) {
                    while (b < qi2Var.d.size()) {
                        ((ri2) qi2Var.d.get(b)).c = z10 ? 1 : 0;
                        b++;
                    }
                    qi2Var.f();
                    return;
                }
                return;
            case 13:
                ((pt2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                yp3 yp3Var = (yp3) this.c;
                dl.I(yp3Var.getParentActivity(), this.b ? yp3Var.getUserConfig().e() : -1L, new cp3(yp3Var), yp3Var.getResourceProvider());
                return;
            case 16:
                t54 t54Var = (t54) this.c;
                if (this.b) {
                    return;
                }
                t54Var.H.setVisibility(8);
                return;
            case 17:
                gk4 gk4Var = (gk4) this.c;
                boolean z12 = this.b;
                Iterator it = gk4Var.h.entrySet().iterator();
                while (true) {
                    byte b2 = 2;
                    byte b3 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = gk4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            zl4 zl4Var = (zl4) ((Map.Entry) it2.next()).getValue();
                            if (zl4Var.m == 1) {
                                Utilities.d.b(new zde(b3, zl4Var, z12));
                                an.h3(new vl4(zl4Var, b2));
                            }
                        }
                        return;
                    }
                    zl4 zl4Var2 = (zl4) ((Map.Entry) it.next()).getValue();
                    if (zl4Var2.m == 1) {
                        Utilities.d.b(new zde(b3, zl4Var2, z12));
                        an.h3(new vl4(zl4Var2, b2));
                    }
                }
            case 18:
                zl4 zl4Var3 = (zl4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = zl4Var3.p;
                if (zl4Var3.i != z13) {
                    zl4Var3.i = z13;
                    if (z31.a) {
                        lk4.b("network changed to slow = " + zl4Var3.i);
                    }
                    for (int i = 0; i < sparseIntArray.size(); i++) {
                        ConnectionsManager.getInstance(zl4Var3.a).cancelRequest(sparseIntArray.valueAt(i), true);
                    }
                    sparseIntArray.clear();
                    zl4Var3.b();
                    zl4Var3.b = false;
                    zl4Var3.c = false;
                    zl4Var3.k = 0;
                    zl4Var3.r = 0;
                    zl4Var3.v = 0L;
                    zl4Var3.w = 0L;
                    zl4Var3.x = 0;
                    zl4Var3.y = null;
                    zl4Var3.z = null;
                    zl4Var3.A = null;
                    zl4Var3.K = 0;
                    Arrays.fill(zl4Var3.g, 0);
                    zl4Var3.N = 0;
                    zl4Var3.P = false;
                    zl4Var3.Q.clear();
                    zl4Var3.d++;
                    int i2 = zl4Var3.i ? 1 : 8;
                    for (int i3 = 0; i3 < i2; i3++) {
                        zl4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                vm4 vm4Var = (vm4) this.c;
                vm4Var.k0(vm4Var.S, this.b);
                return;
            case 20:
                gw4 gw4Var = (gw4) this.c;
                gw4Var.V0(gw4Var.s2, this.b);
                return;
            case 21:
                x25 x25Var = (x25) this.c;
                if (this.b) {
                    return;
                }
                x25Var.M.setVisibility(8);
                return;
            case 22:
                uq5 uq5Var = (uq5) this.c;
                if (this.b) {
                    return;
                }
                uq5Var.r.setVisibility(8);
                return;
            case 23:
                ((xm6) this.c).b.setVisibility(this.b ? 0 : 8);
                return;
            case 24:
                vp6 vp6Var = (vp6) this.c;
                if (this.b) {
                    return;
                }
                vp6Var.b.setVisibility(8);
                return;
            case 25:
                jq6 jq6Var = (jq6) this.c;
                boolean z14 = this.b;
                if (!z14) {
                    jq6Var.O = Boolean.FALSE;
                }
                if (jq6Var.b.isEmpty()) {
                    return;
                }
                if (!z14) {
                    jq6Var.p();
                    return;
                }
                try {
                    ((s63) a.i()).getLastLocation(new cq6(jq6Var, b));
                    ((s63) a.i()).requestLocationUpdates(jq6Var.R, jq6Var.r);
                    return;
                } catch (Throwable th) {
                    lk4.g(th, true);
                    return;
                }
            case 26:
                vu6 vu6Var = (vu6) this.c;
                if (this.b) {
                    return;
                }
                vu6Var.a0.setVisibility(8);
                return;
            case 27:
                ud7 ud7Var = (ud7) this.c;
                boolean z15 = this.b;
                ArrayList arrayList = ud7Var.c;
                boolean isEmpty = TextUtils.isEmpty(ud7Var.t);
                String str2 = ud7Var.t;
                ud7Var.w = true;
                ud7Var.A = false;
                TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) w50.g(1, arrayList);
                boolean z16 = tL_chatInviteImporter == null;
                if (isEmpty && z16 && z15) {
                    kd7Var = new kd7(ud7Var, r4 ? (byte) 1 : (byte) 0);
                }
                kd7 kd7Var2 = kd7Var;
                if (isEmpty) {
                    an.i3(kd7Var2, 300L);
                }
                jd7 jd7Var = ud7Var.i;
                long j = ud7Var.j;
                LongSparseArray longSparseArray = ud7Var.d;
                ld7 ld7Var = new ld7(ud7Var, isEmpty, kd7Var2, str2, z16);
                jd7Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str2);
                j4d j4dVar = new j4d();
                j4dVar.peer = wp7.w1(jd7Var.currentAccount).n1(-j);
                j4dVar.requested = true;
                j4dVar.limit = 30;
                if (!isEmpty2) {
                    j4dVar.q = str2;
                }
                if (tL_chatInviteImporter == null) {
                    j4dVar.offset_user = new TLRPC.TL_inputUserEmpty();
                } else {
                    j4dVar.offset_user = jd7Var.getMessagesController().u1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
                    j4dVar.offset_date = tL_chatInviteImporter.date;
                }
                ud7Var.v = jd7Var.getConnectionsManager().sendRequest(j4dVar, new jv0((ii0) jd7Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) ld7Var, (byte) 2));
                return;
            case 28:
                wp7 wp7Var = (wp7) this.c;
                boolean z17 = this.b;
                wp7Var.M0 = null;
                wp7Var.N0.clear();
                wp7Var.getNotificationCenter().k(q28.P2, new Object[0]);
                if (z17) {
                    wp7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
            default:
                sc8 sc8Var = (sc8) this.c;
                if (this.b) {
                    return;
                }
                sc8Var.B0.setVisibility(8);
                return;
        }
    }
}

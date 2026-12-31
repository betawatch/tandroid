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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class yhf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yhf(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zue y0;
        r3 = null;
        r3 = null;
        k47 k47Var = null;
        int i = 0;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        switch (this.a) {
            case 0:
                zhf zhfVar = (zhf) this.c;
                boolean z = this.b;
                if (zhfVar.b) {
                    synchronized (zhfVar.a) {
                        try {
                            SharedPreferences.Editor edit = zhfVar.j().edit();
                            if (zhfVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", zhf.w0);
                            }
                            edit.putBoolean("registeredForPush", zhfVar.d);
                            edit.putInt("lastSendMessageId", zhfVar.e);
                            edit.putInt("contactsSavedCount", zhfVar.h);
                            edit.putInt("lastBroadcastId", zhfVar.f);
                            edit.putInt("lastContactsSyncTime", zhfVar.r);
                            edit.putInt("lastHintsSyncTime", zhfVar.s);
                            edit.putBoolean("draftsLoaded", zhfVar.w);
                            edit.putBoolean("unreadDialogsLoaded", zhfVar.x);
                            edit.putInt("ratingLoadTime", zhfVar.H);
                            edit.putInt("botRatingLoadTime", zhfVar.I);
                            edit.putInt("botGuestRatingLoadTime", zhfVar.J);
                            edit.putInt("webappRatingLoadTime", zhfVar.K);
                            edit.putBoolean("contactsReimported", zhfVar.L);
                            edit.putInt("loginTime", zhfVar.c0);
                            edit.putBoolean("syncContacts", zhfVar.Y);
                            edit.putBoolean("showCallsTab", zhfVar.a0);
                            edit.putBoolean("suggestContacts", zhfVar.Z);
                            edit.putBoolean("hasSecureData", zhfVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", zhfVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", zhfVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", zhfVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", zhfVar.M);
                            edit.putInt("sharingMyLocationUntil", zhfVar.U);
                            edit.putInt("lastMyLocationShareTime", zhfVar.V);
                            edit.putBoolean("filtersLoaded", zhfVar.T);
                            edit.putString("premiumGiftsStickerPack", zhfVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", zhfVar.j0);
                            edit.putString("genericAnimationsStickerPack", zhfVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", zhfVar.l0);
                            edit.putInt("6migrateOffsetId", zhfVar.N);
                            if (zhfVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", zhfVar.O);
                                edit.putLong("6migrateOffsetUserId", zhfVar.P);
                                edit.putLong("6migrateOffsetChatId", zhfVar.Q);
                                edit.putLong("6migrateOffsetChannelId", zhfVar.R);
                                edit.putLong("6migrateOffsetAccess", zhfVar.S);
                            }
                            okd okdVar = zhfVar.d0;
                            if (okdVar != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(okdVar.getObjectSize());
                                    zhfVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            oia.z();
                            if (zhfVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                zhfVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (zhfVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                zhfVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            qe4.g(e, true);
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
                t7Var.V(null, null);
                t7Var.u0 = true;
                return;
            case 3:
                e17 e17Var = (e17) this.c;
                boolean z4 = this.b;
                l50 l50Var = (l50) e17Var.c;
                String str = pjf.a;
                e84 e84Var = ((y74) l50Var).a;
                if (e84Var.d0 != z4) {
                    e84Var.d0 = z4;
                    e84Var.m.e(23, new v74(c == true ? 1 : 0, z4));
                    return;
                }
                return;
            case 4:
                qs0 qs0Var = (qs0) this.c;
                boolean z5 = this.b;
                rja rjaVar = qs0Var.J;
                if (z5) {
                    new ts0(rjaVar.a, rf6.M0(2131746224, null), new af2(rjaVar, (byte) 7)).show();
                    return;
                } else {
                    rjaVar.b(qs0Var.a.E);
                    return;
                }
            case 5:
                cy0 cy0Var = (cy0) this.c;
                boolean z6 = this.b;
                ay0 ay0Var = cy0Var.I;
                ux0 ux0Var = cy0Var.H;
                if (ux0Var.getWebView() != null) {
                    ux0Var.getWebView().animate().cancel();
                    ux0Var.getWebView().animate().alpha(0.0f).start();
                }
                ay0Var.setLoadProgress(0.0f);
                ay0Var.setAlpha(1.0f);
                ay0Var.setVisibility(0);
                ux0Var.setBotUser(z6 ? null : gg7.w1(cy0Var.L).b2(Long.valueOf(cy0Var.M)));
                if (!z6) {
                    ux0Var.p(cy0Var.L, cy0Var.M);
                }
                ws7.f(ux0Var.Q).d(new hv0(ux0Var, c2 == true ? 1 : 0));
                return;
            case 6:
                n11 n11Var = (n11) this.c;
                boolean z7 = this.b;
                e11 e11Var = n11Var.d;
                boolean z8 = !z7;
                e11Var.getClass();
                e11Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                j4h.u((Context) this.c, rf6.M0(this.b ? 2131752984 : 2131747993, null));
                return;
            case 9:
                pt1 pt1Var = (pt1) this.c;
                boolean z9 = this.b;
                bib bibVar = pt1Var.b.w1;
                if (bibVar == null || !z9) {
                    return;
                }
                bibVar.setVisibility(8);
                return;
            case 10:
                b92 b92Var = (b92) this.c;
                if (this.b) {
                    ((f92) b92Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                u92 u92Var = (u92) this.c;
                u92Var.B0.autotranslation = this.b;
                u92Var.getMessagesController().f4(false, u92Var.B0);
                return;
            case 12:
                we2 we2Var = (we2) this.c;
                boolean z10 = this.b;
                ue2 ue2Var = we2Var.p1;
                if (ue2Var == null || ue2Var.d == null || we2Var.L) {
                    return;
                }
                we2Var.K0(z10, true);
                if (we2Var.E1 != null) {
                    we2Var.H1 = true;
                    ibd ibdVar = we2Var.E0() ? null : we2Var.q1.g;
                    e14 e14Var = we2Var.E1.a;
                    boolean z11 = e14Var.a;
                    uu1 uu1Var = we2Var.q1;
                    if (z11) {
                        uu1Var.s(null, ibdVar, false, Boolean.valueOf(z10), false);
                    } else {
                        uu1Var.s(e14Var, ibdVar, false, Boolean.valueOf(z10), false);
                    }
                }
                if (pm.S1() && (y0 = we2.y0(z10)) != null && y0 != ave.I) {
                    we2Var.b2 = z10 != we2Var.s1;
                    we2Var.O0(y0);
                }
                if (ue2Var.d != null) {
                    for (int i2 = 0; i2 < ue2Var.d.size(); i2++) {
                        ((ve2) ue2Var.d.get(i2)).c = z10 ? 1 : 0;
                    }
                    ue2Var.f();
                    return;
                }
                return;
            case 13:
                ((np2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                jl3 jl3Var = (jl3) this.c;
                sk.I(jl3Var.getParentActivity(), this.b ? jl3Var.getUserConfig().e() : -1L, new pk3(jl3Var), jl3Var.getResourceProvider());
                return;
            case 16:
                x04 x04Var = (x04) this.c;
                if (this.b) {
                    return;
                }
                x04Var.H.setVisibility(8);
                return;
            case 17:
                le4 le4Var = (le4) this.c;
                boolean z12 = this.b;
                Iterator it = le4Var.h.entrySet().iterator();
                while (true) {
                    byte b = 2;
                    byte b2 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = le4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            eg4 eg4Var = (eg4) ((Map.Entry) it2.next()).getValue();
                            if (eg4Var.m == 1) {
                                Utilities.d.b(new yhf(eg4Var, z12, b2));
                                pm.h3(new ag4(eg4Var, b));
                            }
                        }
                        return;
                    }
                    eg4 eg4Var2 = (eg4) ((Map.Entry) it.next()).getValue();
                    if (eg4Var2.m == 1) {
                        Utilities.d.b(new yhf(eg4Var2, z12, b2));
                        pm.h3(new ag4(eg4Var2, b));
                    }
                }
            case 18:
                eg4 eg4Var3 = (eg4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = eg4Var3.p;
                if (eg4Var3.i != z13) {
                    eg4Var3.i = z13;
                    if (n21.a) {
                        qe4.b("network changed to slow = " + eg4Var3.i);
                    }
                    for (int i3 = 0; i3 < sparseIntArray.size(); i3++) {
                        ConnectionsManager.getInstance(eg4Var3.a).cancelRequest(sparseIntArray.valueAt(i3), true);
                    }
                    sparseIntArray.clear();
                    eg4Var3.b();
                    eg4Var3.b = false;
                    eg4Var3.c = false;
                    eg4Var3.k = 0;
                    eg4Var3.r = 0;
                    eg4Var3.v = 0L;
                    eg4Var3.w = 0L;
                    eg4Var3.x = 0;
                    eg4Var3.y = null;
                    eg4Var3.z = null;
                    eg4Var3.A = null;
                    eg4Var3.K = 0;
                    Arrays.fill(eg4Var3.g, 0);
                    eg4Var3.N = 0;
                    eg4Var3.P = false;
                    eg4Var3.Q.clear();
                    eg4Var3.d++;
                    int i4 = eg4Var3.i ? 1 : 8;
                    for (int i5 = 0; i5 < i4; i5++) {
                        eg4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                zg4 zg4Var = (zg4) this.c;
                zg4Var.j0(zg4Var.S, this.b);
                return;
            case 20:
                vp4 vp4Var = (vp4) this.c;
                vp4Var.V0(vp4Var.s2, this.b);
                return;
            case 21:
                jw4 jw4Var = (jw4) this.c;
                if (this.b) {
                    return;
                }
                jw4Var.M.setVisibility(8);
                return;
            case 22:
                hi5 hi5Var = (hi5) this.c;
                if (this.b) {
                    return;
                }
                hi5Var.r.setVisibility(8);
                return;
            case 23:
                ((jd6) this.c).b.setVisibility(this.b ? 0 : 8);
                return;
            case 24:
                String str2 = (String) this.c;
                boolean z14 = this.b;
                cf6.j.remove(str2);
                ArrayList arrayList = (ArrayList) cf6.k.remove(str2);
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((yjf) obj).a(Boolean.valueOf(z14));
                    }
                }
                cf6.n();
                return;
            case 25:
                vg6 vg6Var = (vg6) this.c;
                if (this.b) {
                    return;
                }
                vg6Var.b.setVisibility(8);
                return;
            case 26:
                ih6 ih6Var = (ih6) this.c;
                boolean z15 = this.b;
                if (!z15) {
                    ih6Var.O = Boolean.FALSE;
                }
                if (ih6Var.b.isEmpty()) {
                    return;
                }
                if (!z15) {
                    ih6Var.p();
                    return;
                }
                try {
                    ((oh2) a.i()).getLastLocation(new zg6(ih6Var, c3 == true ? 1 : 0));
                    ((oh2) a.i()).requestLocationUpdates(ih6Var.R, ih6Var.r);
                    return;
                } catch (Throwable th) {
                    qe4.g(th, true);
                    return;
                }
            case 27:
                tl6 tl6Var = (tl6) this.c;
                if (this.b) {
                    return;
                }
                tl6Var.a0.setVisibility(8);
                return;
            case 28:
                i47 i47Var = (i47) this.c;
                boolean z16 = this.b;
                ArrayList arrayList2 = i47Var.c;
                boolean isEmpty = TextUtils.isEmpty(i47Var.t);
                String str3 = i47Var.t;
                i47Var.w = true;
                i47Var.A = false;
                csb csbVar = (!isEmpty || arrayList2.isEmpty()) ? null : (csb) c50.g(1, arrayList2);
                boolean z17 = csbVar == null;
                if (isEmpty && z17 && z16) {
                    k47Var = new k47(i47Var, c4 == true ? 1 : 0);
                }
                k47 k47Var2 = k47Var;
                if (isEmpty) {
                    pm.i3(k47Var2, 300L);
                }
                j47 j47Var = i47Var.i;
                long j = i47Var.j;
                LongSparseArray longSparseArray = i47Var.d;
                l47 l47Var = new l47(i47Var, isEmpty, k47Var2, str3, z17);
                j47Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str3);
                p9e p9eVar = new p9e();
                p9eVar.peer = gg7.w1(j47Var.currentAccount).n1(-j);
                p9eVar.requested = true;
                p9eVar.limit = 30;
                if (!isEmpty2) {
                    p9eVar.q = str3;
                }
                if (csbVar == null) {
                    p9eVar.offset_user = new y7c();
                } else {
                    p9eVar.offset_user = j47Var.getMessagesController().u1((s8d) longSparseArray.get(csbVar.user_id));
                    p9eVar.offset_date = csbVar.date;
                }
                i47Var.v = j47Var.getConnectionsManager().sendRequest(p9eVar, new yt0((jh0) j47Var, (Object) csbVar, isEmpty2, j, (Object) l47Var, (byte) 2));
                return;
            default:
                gg7 gg7Var = (gg7) this.c;
                boolean z18 = this.b;
                gg7Var.M0 = null;
                gg7Var.N0.clear();
                gg7Var.getNotificationCenter().k(ws7.P2, new Object[0]);
                if (z18) {
                    gg7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class xhf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xhf(Object obj, boolean z, byte b) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dve z0;
        r3 = null;
        r3 = null;
        c27 c27Var = null;
        int i = 0;
        char c = 1;
        char c2 = 1;
        char c3 = 1;
        char c4 = 1;
        switch (this.a) {
            case 0:
                yhf yhfVar = (yhf) this.c;
                boolean z = this.b;
                if (yhfVar.b) {
                    synchronized (yhfVar.a) {
                        try {
                            SharedPreferences.Editor edit = yhfVar.j().edit();
                            if (yhfVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", yhf.w0);
                            }
                            edit.putBoolean("registeredForPush", yhfVar.d);
                            edit.putInt("lastSendMessageId", yhfVar.e);
                            edit.putInt("contactsSavedCount", yhfVar.h);
                            edit.putInt("lastBroadcastId", yhfVar.f);
                            edit.putInt("lastContactsSyncTime", yhfVar.r);
                            edit.putInt("lastHintsSyncTime", yhfVar.s);
                            edit.putBoolean("draftsLoaded", yhfVar.w);
                            edit.putBoolean("unreadDialogsLoaded", yhfVar.x);
                            edit.putInt("ratingLoadTime", yhfVar.H);
                            edit.putInt("botRatingLoadTime", yhfVar.I);
                            edit.putInt("botGuestRatingLoadTime", yhfVar.J);
                            edit.putInt("webappRatingLoadTime", yhfVar.K);
                            edit.putBoolean("contactsReimported", yhfVar.L);
                            edit.putInt("loginTime", yhfVar.c0);
                            edit.putBoolean("syncContacts", yhfVar.Y);
                            edit.putBoolean("showCallsTab", yhfVar.a0);
                            edit.putBoolean("suggestContacts", yhfVar.Z);
                            edit.putBoolean("hasSecureData", yhfVar.b0);
                            edit.putBoolean("notificationsSettingsLoaded4", yhfVar.W);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", yhfVar.X);
                            edit.putLong("autoDownloadConfigLoadTime", yhfVar.e0);
                            edit.putBoolean("hasValidDialogLoadIds", yhfVar.M);
                            edit.putInt("sharingMyLocationUntil", yhfVar.U);
                            edit.putInt("lastMyLocationShareTime", yhfVar.V);
                            edit.putBoolean("filtersLoaded", yhfVar.T);
                            edit.putString("premiumGiftsStickerPack", yhfVar.f0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", yhfVar.j0);
                            edit.putString("genericAnimationsStickerPack", yhfVar.h0);
                            edit.putLong("lastUpdatedGenericAnimations", yhfVar.l0);
                            edit.putInt("6migrateOffsetId", yhfVar.N);
                            if (yhfVar.N != -1) {
                                edit.putInt("6migrateOffsetDate", yhfVar.O);
                                edit.putLong("6migrateOffsetUserId", yhfVar.P);
                                edit.putLong("6migrateOffsetChatId", yhfVar.Q);
                                edit.putLong("6migrateOffsetChannelId", yhfVar.R);
                                edit.putLong("6migrateOffsetAccess", yhfVar.S);
                            }
                            skd skdVar = yhfVar.d0;
                            if (skdVar != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(skdVar.getObjectSize());
                                    yhfVar.d0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            yda.z();
                            if (yhfVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                yhfVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (yhfVar.c == null) {
                                edit.remove("user");
                            } else if (z) {
                                SerializedData serializedData3 = new SerializedData();
                                yhfVar.c.serializeToStream(serializedData3);
                                edit.putString("user", Base64.encodeToString(serializedData3.toByteArray(), 0));
                                serializedData3.cleanup();
                            }
                            edit.apply();
                        } catch (Exception e) {
                            xc4.g(e, true);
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
                xy6 xy6Var = (xy6) this.c;
                boolean z4 = this.b;
                k50 k50Var = (k50) xy6Var.c;
                String str = ojf.a;
                m64 m64Var = ((g64) k50Var).a;
                if (m64Var.d0 != z4) {
                    m64Var.d0 = z4;
                    m64Var.m.e(23, new d64(c == true ? 1 : 0, z4));
                    return;
                }
                return;
            case 4:
                ns0 ns0Var = (ns0) this.c;
                boolean z5 = this.b;
                bfa bfaVar = ns0Var.J;
                if (z5) {
                    new qs0(bfaVar.a, md6.M0(2131746224, null), new fe2(bfaVar, (byte) 7)).show();
                    return;
                } else {
                    bfaVar.b(ns0Var.a.E);
                    return;
                }
            case 5:
                xx0 xx0Var = (xx0) this.c;
                boolean z6 = this.b;
                vx0 vx0Var = xx0Var.I;
                qx0 qx0Var = xx0Var.H;
                if (qx0Var.getWebView() != null) {
                    qx0Var.getWebView().animate().cancel();
                    qx0Var.getWebView().animate().alpha(0.0f).start();
                }
                vx0Var.setLoadProgress(0.0f);
                vx0Var.setAlpha(1.0f);
                vx0Var.setVisibility(0);
                qx0Var.setBotUser(z6 ? null : rd7.w1(xx0Var.L).b2(Long.valueOf(xx0Var.M)));
                if (!z6) {
                    qx0Var.p(xx0Var.L, xx0Var.M);
                }
                jq7.f(qx0Var.Q).d(new dv0(qx0Var, c2 == true ? 1 : 0));
                return;
            case 6:
                i11 i11Var = (i11) this.c;
                boolean z7 = this.b;
                z01 z01Var = i11Var.d;
                boolean z8 = !z7;
                z01Var.getClass();
                z01Var.y = z8;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                i4h.u((Context) this.c, md6.M0(this.b ? 2131752984 : 2131747993, null));
                return;
            case 9:
                pe peVar = (pe) this.c;
                boolean z9 = this.b;
                tcb tcbVar = ((ku1) peVar.c).w1;
                if (tcbVar == null || !z9) {
                    return;
                }
                tcbVar.setVisibility(8);
                return;
            case 10:
                k82 k82Var = (k82) this.c;
                if (this.b) {
                    ((m82) k82Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                b92 b92Var = (b92) this.c;
                b92Var.B0.autotranslation = this.b;
                b92Var.getMessagesController().f4(false, b92Var.B0);
                return;
            case 12:
                be2 be2Var = (be2) this.c;
                boolean z10 = this.b;
                zd2 zd2Var = be2Var.p1;
                if (zd2Var == null || zd2Var.d == null || be2Var.L) {
                    return;
                }
                be2Var.K0(z10, true);
                if (be2Var.E1 != null) {
                    be2Var.H1 = true;
                    mbd mbdVar = be2Var.F0() ? null : be2Var.q1.g;
                    oz3 oz3Var = be2Var.E1.a;
                    boolean z11 = oz3Var.a;
                    iu1 iu1Var = be2Var.q1;
                    if (z11) {
                        iu1Var.s(null, mbdVar, false, Boolean.valueOf(z10), false);
                    } else {
                        iu1Var.s(oz3Var, mbdVar, false, Boolean.valueOf(z10), false);
                    }
                }
                if (pm.S1() && (z0 = be2.z0(z10)) != null && z0 != eve.I) {
                    be2Var.b2 = z10 != be2Var.s1;
                    be2Var.O0(z0);
                }
                if (zd2Var.d != null) {
                    for (int i2 = 0; i2 < zd2Var.d.size(); i2++) {
                        ((ae2) zd2Var.d.get(i2)).c = z10 ? 1 : 0;
                    }
                    zd2Var.f();
                    return;
                }
                return;
            case 13:
                ((ro2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$19(this.b);
                return;
            case 15:
                dk3 dk3Var = (dk3) this.c;
                sk.I(dk3Var.getParentActivity(), this.b ? dk3Var.getUserConfig().e() : -1L, new jj3(dk3Var), dk3Var.getResourceProvider());
                return;
            case 16:
                hz3 hz3Var = (hz3) this.c;
                if (this.b) {
                    return;
                }
                hz3Var.H.setVisibility(8);
                return;
            case 17:
                sc4 sc4Var = (sc4) this.c;
                boolean z12 = this.b;
                Iterator it = sc4Var.h.entrySet().iterator();
                while (true) {
                    byte b = 2;
                    byte b2 = 18;
                    if (!it.hasNext()) {
                        Iterator it2 = sc4Var.n.entrySet().iterator();
                        while (it2.hasNext()) {
                            le4 le4Var = (le4) ((Map.Entry) it2.next()).getValue();
                            if (le4Var.m == 1) {
                                Utilities.d.b(new xhf(le4Var, z12, b2));
                                pm.h3(new he4(le4Var, b));
                            }
                        }
                        return;
                    }
                    le4 le4Var2 = (le4) ((Map.Entry) it.next()).getValue();
                    if (le4Var2.m == 1) {
                        Utilities.d.b(new xhf(le4Var2, z12, b2));
                        pm.h3(new he4(le4Var2, b));
                    }
                }
            case 18:
                le4 le4Var3 = (le4) this.c;
                boolean z13 = this.b;
                SparseIntArray sparseIntArray = le4Var3.p;
                if (le4Var3.i != z13) {
                    le4Var3.i = z13;
                    if (i21.a) {
                        xc4.b("network changed to slow = " + le4Var3.i);
                    }
                    for (int i3 = 0; i3 < sparseIntArray.size(); i3++) {
                        ConnectionsManager.getInstance(le4Var3.a).cancelRequest(sparseIntArray.valueAt(i3), true);
                    }
                    sparseIntArray.clear();
                    le4Var3.b();
                    le4Var3.b = false;
                    le4Var3.c = false;
                    le4Var3.k = 0;
                    le4Var3.r = 0;
                    le4Var3.v = 0L;
                    le4Var3.w = 0L;
                    le4Var3.x = 0;
                    le4Var3.y = null;
                    le4Var3.z = null;
                    le4Var3.A = null;
                    le4Var3.K = 0;
                    Arrays.fill(le4Var3.g, 0);
                    le4Var3.N = 0;
                    le4Var3.P = false;
                    le4Var3.Q.clear();
                    le4Var3.d++;
                    int i4 = le4Var3.i ? 1 : 8;
                    for (int i5 = 0; i5 < i4; i5++) {
                        le4Var3.d();
                    }
                    return;
                }
                return;
            case 19:
                gf4 gf4Var = (gf4) this.c;
                gf4Var.i0(gf4Var.S, this.b);
                return;
            case 20:
                bo4 bo4Var = (bo4) this.c;
                bo4Var.V0(bo4Var.s2, this.b);
                return;
            case 21:
                pu4 pu4Var = (pu4) this.c;
                if (this.b) {
                    return;
                }
                pu4Var.M.setVisibility(8);
                return;
            case 22:
                lg5 lg5Var = (lg5) this.c;
                if (this.b) {
                    return;
                }
                lg5Var.r.setVisibility(8);
                return;
            case 23:
                ((hb6) this.c).b.setVisibility(this.b ? 0 : 8);
                return;
            case 24:
                String str2 = (String) this.c;
                boolean z14 = this.b;
                xc6.j.remove(str2);
                ArrayList arrayList = (ArrayList) xc6.k.remove(str2);
                if (arrayList != null) {
                    int size = arrayList.size();
                    while (i < size) {
                        Object obj = arrayList.get(i);
                        i++;
                        ((xjf) obj).a(Boolean.valueOf(z14));
                    }
                }
                xc6.n();
                return;
            case 25:
                qe6 qe6Var = (qe6) this.c;
                if (this.b) {
                    return;
                }
                qe6Var.b.setVisibility(8);
                return;
            case 26:
                df6 df6Var = (df6) this.c;
                boolean z15 = this.b;
                if (!z15) {
                    df6Var.O = Boolean.FALSE;
                }
                if (df6Var.b.isEmpty()) {
                    return;
                }
                if (!z15) {
                    df6Var.p();
                    return;
                }
                try {
                    ((qg2) a.i()).getLastLocation(new ue6(df6Var, c3 == true ? 1 : 0));
                    ((qg2) a.i()).requestLocationUpdates(df6Var.R, df6Var.r);
                    return;
                } catch (Throwable th) {
                    xc4.g(th, true);
                    return;
                }
            case 27:
                pj6 pj6Var = (pj6) this.c;
                if (this.b) {
                    return;
                }
                pj6Var.a0.setVisibility(8);
                return;
            case 28:
                a27 a27Var = (a27) this.c;
                boolean z16 = this.b;
                ArrayList arrayList2 = a27Var.c;
                boolean isEmpty = TextUtils.isEmpty(a27Var.t);
                String str3 = a27Var.t;
                a27Var.w = true;
                a27Var.A = false;
                inb inbVar = (!isEmpty || arrayList2.isEmpty()) ? null : (inb) b50.g(1, arrayList2);
                boolean z17 = inbVar == null;
                if (isEmpty && z17 && z16) {
                    c27Var = new c27(a27Var, c4 == true ? 1 : 0);
                }
                c27 c27Var2 = c27Var;
                if (isEmpty) {
                    pm.i3(c27Var2, 300L);
                }
                b27 b27Var = a27Var.i;
                long j = a27Var.j;
                LongSparseArray longSparseArray = a27Var.d;
                d27 d27Var = new d27(a27Var, isEmpty, c27Var2, str3, z17);
                b27Var.getClass();
                boolean isEmpty2 = TextUtils.isEmpty(str3);
                u9e u9eVar = new u9e();
                u9eVar.peer = rd7.w1(b27Var.currentAccount).n1(-j);
                u9eVar.requested = true;
                u9eVar.limit = 30;
                if (!isEmpty2) {
                    u9eVar.q = str3;
                }
                if (inbVar == null) {
                    u9eVar.offset_user = new i6c();
                } else {
                    u9eVar.offset_user = b27Var.getMessagesController().u1((w8d) longSparseArray.get(inbVar.user_id));
                    u9eVar.offset_date = inbVar.date;
                }
                a27Var.v = b27Var.getConnectionsManager().sendRequest(u9eVar, new vt0((ih0) b27Var, (Object) inbVar, isEmpty2, j, (Object) d27Var, (byte) 2));
                return;
            default:
                rd7 rd7Var = (rd7) this.c;
                boolean z18 = this.b;
                rd7Var.M0 = null;
                rd7Var.N0.clear();
                rd7Var.getNotificationCenter().k(jq7.P2, new Object[0]);
                if (z18) {
                    rd7Var.getNotificationCenter().k(3, new Object[0]);
                    return;
                }
                return;
        }
    }
}

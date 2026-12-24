// default package

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.messenger.camera.CameraController;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_messages_getChatInviteImporters;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ync implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ync(byte b, Object obj, boolean z) {
        this.a = b;
        this.c = obj;
        this.b = z;
    }

    private final void a() {
        byte b;
        byte b2;
        uf4 uf4Var = (uf4) this.c;
        boolean z = this.b;
        Iterator it = uf4Var.h.entrySet().iterator();
        while (true) {
            b = 2;
            b2 = 18;
            if (!it.hasNext()) {
                break;
            }
            lh4 lh4Var = (lh4) ((Map.Entry) it.next()).getValue();
            if (lh4Var.m == 1) {
                Utilities.d.b(new ync(b2, lh4Var, z));
                bm.g3(new hh4(lh4Var, b));
            }
        }
        Iterator it2 = uf4Var.n.entrySet().iterator();
        while (it2.hasNext()) {
            lh4 lh4Var2 = (lh4) ((Map.Entry) it2.next()).getValue();
            if (lh4Var2.m == 1) {
                Utilities.d.b(new ync(b2, lh4Var2, z));
                bm.g3(new hh4(lh4Var2, b));
            }
        }
    }

    private final void b() {
        lh4 lh4Var = (lh4) this.c;
        SparseIntArray sparseIntArray = lh4Var.p;
        boolean z = lh4Var.i;
        boolean z2 = this.b;
        if (z != z2) {
            lh4Var.i = z2;
            if (l21.a) {
                zf4.b("network changed to slow = " + lh4Var.i);
            }
            int i = 0;
            while (true) {
                if (i >= sparseIntArray.size()) {
                    break;
                }
                ConnectionsManager.getInstance(lh4Var.a).cancelRequest(sparseIntArray.valueAt(i), true);
                i++;
            }
            sparseIntArray.clear();
            lh4Var.b();
            lh4Var.b = false;
            lh4Var.c = false;
            lh4Var.k = 0;
            lh4Var.r = 0;
            lh4Var.v = 0L;
            lh4Var.w = 0L;
            lh4Var.x = 0;
            lh4Var.y = null;
            lh4Var.z = null;
            lh4Var.A = null;
            lh4Var.K = 0;
            Arrays.fill(lh4Var.g, 0);
            lh4Var.N = 0;
            lh4Var.P = false;
            lh4Var.Q.clear();
            lh4Var.d++;
            int i2 = lh4Var.i ? 1 : 8;
            for (int i3 = 0; i3 < i2; i3++) {
                lh4Var.d();
            }
        }
    }

    private final void c() {
        qk6 qk6Var = (qk6) this.c;
        boolean z = this.b;
        if (!z) {
            qk6Var.L = Boolean.FALSE;
        }
        if (qk6Var.b.isEmpty()) {
            return;
        }
        if (!z) {
            qk6Var.p();
            return;
        }
        try {
            ((ue3) a.i()).getLastLocation(new jk6(qk6Var, (byte) 0));
            ((ue3) a.i()).requestLocationUpdates(qk6Var.O, qk6Var.r);
        } catch (Throwable th) {
            zf4.g(th, true);
        }
    }

    private final void d() {
        cp6 cp6Var = (cp6) this.c;
        if (this.b) {
            return;
        }
        cp6Var.X.setVisibility(8);
    }

    private final void e() {
        p87 p87Var = (p87) this.c;
        ArrayList arrayList = p87Var.c;
        boolean isEmpty = TextUtils.isEmpty(p87Var.t);
        String str = p87Var.t;
        byte b = 1;
        p87Var.w = true;
        p87Var.A = false;
        g87 g87Var = null;
        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = (!isEmpty || arrayList.isEmpty()) ? null : (TLRPC.TL_chatInviteImporter) o40.h(1, arrayList);
        boolean z = tL_chatInviteImporter == null;
        if (isEmpty && z && this.b) {
            g87Var = new g87(p87Var, b);
        }
        if (isEmpty) {
            bm.h3(g87Var, 300L);
        }
        f87 f87Var = p87Var.i;
        long j = p87Var.j;
        LongSparseArray longSparseArray = p87Var.d;
        h87 h87Var = new h87(p87Var, isEmpty, g87Var, str, z);
        f87Var.getClass();
        boolean isEmpty2 = TextUtils.isEmpty(str);
        TLMethod_messages_getChatInviteImporters tLMethod_messages_getChatInviteImporters = new TLMethod_messages_getChatInviteImporters();
        tLMethod_messages_getChatInviteImporters.peer = pk7.u1(f87Var.currentAccount).l1(-j);
        tLMethod_messages_getChatInviteImporters.requested = true;
        tLMethod_messages_getChatInviteImporters.limit = 30;
        if (!isEmpty2) {
            tLMethod_messages_getChatInviteImporters.q = str;
        }
        if (tL_chatInviteImporter == null) {
            tLMethod_messages_getChatInviteImporters.offset_user = new TLRPC.TL_inputUserEmpty();
        } else {
            tLMethod_messages_getChatInviteImporters.offset_user = f87Var.getMessagesController().s1((TLRPC.User) longSparseArray.get(tL_chatInviteImporter.user_id));
            tLMethod_messages_getChatInviteImporters.offset_date = tL_chatInviteImporter.date;
        }
        p87Var.v = f87Var.getConnectionsManager().sendRequest(tLMethod_messages_getChatInviteImporters, new wt0((zg0) f87Var, (Object) tL_chatInviteImporter, isEmpty2, j, (Object) h87Var, (byte) 2));
    }

    private final void f() {
        pk7 pk7Var = (pk7) this.c;
        pk7Var.J0 = null;
        pk7Var.K0.clear();
        pk7Var.getNotificationCenter().k(xw7.P2, new Object[0]);
        if (this.b) {
            pk7Var.getNotificationCenter().k(xw7.r, new Object[0]);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v8 */
    /* JADX WARN: Type inference failed for: r14v9, types: [boolean, byte] */
    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        o0c z0;
        Object[] objArr;
        ?? r14;
        char c = 4;
        Bitmap bitmap = null;
        switch (this.a) {
            case 0:
                znc zncVar = (znc) this.c;
                boolean z2 = this.b;
                if (zncVar.b) {
                    synchronized (zncVar.a) {
                        try {
                            SharedPreferences.Editor edit = zncVar.j().edit();
                            if (zncVar.currentAccount == 0) {
                                edit.putInt("selectedAccount", znc.t0);
                            }
                            edit.putBoolean("registeredForPush", zncVar.d);
                            edit.putInt("lastSendMessageId", zncVar.e);
                            edit.putInt("contactsSavedCount", zncVar.h);
                            edit.putInt("lastBroadcastId", zncVar.f);
                            edit.putInt("lastContactsSyncTime", zncVar.r);
                            edit.putInt("lastHintsSyncTime", zncVar.s);
                            edit.putBoolean("draftsLoaded", zncVar.w);
                            edit.putBoolean("unreadDialogsLoaded", zncVar.x);
                            edit.putInt("ratingLoadTime", zncVar.E);
                            edit.putInt("botRatingLoadTime", zncVar.F);
                            edit.putInt("botGuestRatingLoadTime", zncVar.G);
                            edit.putInt("webappRatingLoadTime", zncVar.H);
                            edit.putBoolean("contactsReimported", zncVar.I);
                            edit.putInt("loginTime", zncVar.Z);
                            edit.putBoolean("syncContacts", zncVar.V);
                            edit.putBoolean("showCallsTab", zncVar.X);
                            edit.putBoolean("suggestContacts", zncVar.W);
                            edit.putBoolean("hasSecureData", zncVar.Y);
                            edit.putBoolean("notificationsSettingsLoaded4", zncVar.T);
                            edit.putBoolean("notificationsSignUpSettingsLoaded", zncVar.U);
                            edit.putLong("autoDownloadConfigLoadTime", zncVar.b0);
                            edit.putBoolean("hasValidDialogLoadIds", zncVar.J);
                            edit.putInt("sharingMyLocationUntil", zncVar.R);
                            edit.putInt("lastMyLocationShareTime", zncVar.S);
                            edit.putBoolean("filtersLoaded", zncVar.Q);
                            edit.putString("premiumGiftsStickerPack", zncVar.c0);
                            edit.putLong("lastUpdatedPremiumGiftsStickerPack", zncVar.g0);
                            edit.putString("genericAnimationsStickerPack", zncVar.e0);
                            edit.putLong("lastUpdatedGenericAnimations", zncVar.i0);
                            edit.putInt("6migrateOffsetId", zncVar.K);
                            if (zncVar.K != -1) {
                                edit.putInt("6migrateOffsetDate", zncVar.L);
                                edit.putLong("6migrateOffsetUserId", zncVar.M);
                                edit.putLong("6migrateOffsetChatId", zncVar.N);
                                edit.putLong("6migrateOffsetChannelId", zncVar.O);
                                edit.putLong("6migrateOffsetAccess", zncVar.P);
                            }
                            TLRPC.TL_help_termsOfService tL_help_termsOfService = zncVar.a0;
                            if (tL_help_termsOfService != null) {
                                try {
                                    SerializedData serializedData = new SerializedData(tL_help_termsOfService.getObjectSize());
                                    zncVar.a0.serializeToStream(serializedData);
                                    edit.putString("terms", Base64.encodeToString(serializedData.toByteArray(), 0));
                                    serializedData.cleanup();
                                } catch (Exception unused) {
                                }
                            } else {
                                edit.remove("terms");
                            }
                            hqa.z();
                            if (zncVar.y != null) {
                                SerializedData serializedData2 = new SerializedData();
                                zncVar.y.serializeToStream(serializedData2);
                                edit.putString("tmpPassword", Base64.encodeToString(serializedData2.toByteArray(), 0));
                                serializedData2.cleanup();
                            } else {
                                edit.remove("tmpPassword");
                            }
                            if (zncVar.c == null) {
                                edit.remove("user");
                            } else if (z2) {
                                SerializedData serializedData3 = new SerializedData();
                                zncVar.c.serializeToStream(serializedData3);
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
                boolean z3 = this.b;
                b1Var.H2 = null;
                b1Var.F2 = z3;
                if (z3) {
                    b1Var.G2 = SystemClock.uptimeMillis();
                }
                b1Var.x2.setLoading(z3);
                return;
            case 2:
                t7 t7Var = (t7) this.c;
                boolean z4 = this.b;
                t7Var.M = null;
                if (t7Var.getParent() != null) {
                    z = true;
                    t7Var.getParent().requestDisallowInterceptTouchEvent(true);
                } else {
                    z = true;
                }
                if (z4) {
                    t7Var.performHapticFeedback(0);
                }
                t7Var.U(null, null);
                t7Var.r0 = z;
                return;
            case 3:
                vj2 vj2Var = (vj2) this.c;
                boolean z5 = this.b;
                x40 x40Var = (x40) vj2Var.c;
                String str = spc.a;
                o94 o94Var = ((j94) x40Var).a;
                if (o94Var.d0 != z5) {
                    o94Var.d0 = z5;
                    o94Var.m.e(23, new g94((byte) 1, z5));
                    return;
                }
                return;
            case 4:
                ls0 ls0Var = (ls0) this.c;
                boolean z6 = this.b;
                lra lraVar = ls0Var.G;
                if (z6) {
                    new os0(lraVar.a, wi6.M0(2131746285, null), new ah2(lraVar, (byte) 8)).show();
                    return;
                } else {
                    lraVar.b(ls0Var.a.E);
                    return;
                }
            case 5:
                by0 by0Var = (by0) this.c;
                boolean z7 = this.b;
                zx0 zx0Var = by0Var.F;
                tx0 tx0Var = by0Var.E;
                if (tx0Var.getWebView() != null) {
                    tx0Var.getWebView().animate().cancel();
                    tx0Var.getWebView().animate().alpha(0.0f).start();
                }
                zx0Var.setLoadProgress(0.0f);
                zx0Var.setAlpha(1.0f);
                zx0Var.setVisibility(0);
                tx0Var.setBotUser(z7 ? null : pk7.u1(by0Var.I).Z1(Long.valueOf(by0Var.J)));
                if (!z7) {
                    tx0Var.p(by0Var.I, by0Var.J);
                }
                xw7.f(tx0Var.N).d(new gv0(tx0Var, (byte) 1));
                return;
            case 6:
                m11 m11Var = (m11) this.c;
                boolean z8 = this.b;
                d11 d11Var = m11Var.d;
                boolean z9 = !z8;
                d11Var.getClass();
                d11Var.y = z9;
                return;
            case 7:
                ((CameraController) this.c).lambda$recordVideo$11(this.b);
                return;
            case 8:
                s11.u((Context) this.c, wi6.M0(this.b ? 2131753016 : 2131748054, null));
                return;
            case 9:
                ku1 ku1Var = (ku1) this.c;
                boolean z10 = this.b;
                nrb nrbVar = ku1Var.b.t1;
                if (nrbVar == null || !z10) {
                    return;
                }
                nrbVar.setVisibility(8);
                return;
            case 10:
                ma2 ma2Var = (ma2) this.c;
                if (this.b) {
                    ((qa2) ma2Var.x.c).w.setVisibility(4);
                    return;
                }
                return;
            case 11:
                eb2 eb2Var = (eb2) this.c;
                eb2Var.y0.autotranslation = this.b;
                eb2Var.getMessagesController().d4(eb2Var.y0, false);
                return;
            case 12:
                vg2 vg2Var = (vg2) this.c;
                boolean z11 = this.b;
                tg2 tg2Var = vg2Var.m1;
                if (tg2Var == null || tg2Var.d == null || vg2Var.I) {
                    return;
                }
                vg2Var.K0(z11, true);
                if (vg2Var.B1 != null) {
                    vg2Var.E1 = true;
                    TLRPC.WallPaper wallPaper = vg2Var.F0() ? null : vg2Var.n1.g;
                    e24 e24Var = vg2Var.B1.a;
                    boolean z12 = e24Var.a;
                    xv1 xv1Var = vg2Var.n1;
                    if (z12) {
                        xv1Var.q(null, wallPaper, false, Boolean.valueOf(z11), false);
                    } else {
                        xv1Var.q(e24Var, wallPaper, false, Boolean.valueOf(z11), false);
                    }
                }
                if (bm.S1() && (z0 = vg2.z0(z11)) != null && z0 != p0c.I) {
                    vg2Var.Y1 = z11 != vg2Var.p1;
                    vg2Var.O0(z0);
                }
                if (tg2Var.d != null) {
                    for (int i = 0; i < tg2Var.d.size(); i++) {
                        ((ug2) tg2Var.d.get(i)).c = z11 ? 1 : 0;
                    }
                    tg2Var.f();
                    return;
                }
                return;
            case 13:
                ((or2) this.c).f(this.b, false);
                return;
            case 14:
                ((ConnectionsManager) this.c).lambda$setIsUpdating$22(this.b);
                return;
            case 15:
                om3 om3Var = (om3) this.c;
                dk.I(om3Var.getParentActivity(), this.b ? om3Var.getUserConfig().e() : -1L, new rl3(om3Var), om3Var.getResourceProvider());
                return;
            case 16:
                x14 x14Var = (x14) this.c;
                if (this.b) {
                    return;
                }
                x14Var.E.setVisibility(8);
                return;
            case 17:
                a();
                return;
            case 18:
                b();
                return;
            case 19:
                hi4 hi4Var = (hi4) this.c;
                hi4Var.c0(hi4Var.P, this.b);
                return;
            case 20:
                mr4 mr4Var = (mr4) this.c;
                mr4Var.V0(mr4Var.p2, this.b);
                return;
            case 21:
                dy4 dy4Var = (dy4) this.c;
                if (this.b) {
                    return;
                }
                dy4Var.J.setVisibility(8);
                return;
            case 22:
                rl5 rl5Var = (rl5) this.c;
                if (this.b) {
                    return;
                }
                rl5Var.r.setVisibility(8);
                return;
            case 23:
                ((fh6) this.c).b.setVisibility(this.b ? 0 : 8);
                return;
            case 24:
                ck6 ck6Var = (ck6) this.c;
                if (this.b) {
                    return;
                }
                ck6Var.b.setVisibility(8);
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                y08 y08Var = (y08) this.c;
                boolean z13 = this.b;
                try {
                    HashMap hashMap = (HashMap) y08Var.c.e;
                    String str2 = (String) hashMap.get(z13 ? "style-dark.json" : "style.json");
                    if (str2 == null) {
                        str2 = (String) hashMap.get("style.json");
                    }
                    hs6 hs6Var = new hs6(str2);
                    int M = bm.M(277.0f);
                    int M2 = bm.M(195.0f);
                    long[] jArr = new long[4];
                    char c2 = 2;
                    long[] jArr2 = new long[2];
                    double[][][] dArr = y08.h;
                    int i2 = y08.n;
                    y08.n = i2 + 1;
                    double[][] dArr2 = dArr[i2 % 3];
                    int length = dArr2.length;
                    int i3 = 0;
                    while (i3 < length) {
                        try {
                            double[] dArr3 = dArr2[i3];
                            AtomicLong atomicLong = zr6.r;
                            long j = atomicLong.get();
                            long nanoTime = System.nanoTime();
                            long[] jArr3 = jArr2;
                            char c3 = c2;
                            char c4 = c;
                            double[][] dArr4 = dArr2;
                            int i4 = length;
                            int i5 = i3;
                            ds6.a(new j4c(y08Var.c, hs6Var, bm.p), dArr3[0], dArr3[1], M, M2);
                            jArr[0] = (System.nanoTime() - nanoTime) + jArr[0];
                            jArr3[0] = (atomicLong.get() - j) + jArr3[0];
                            j4c j4cVar = new j4c(y08Var.c, hs6Var, bm.p);
                            long nanoTime2 = System.nanoTime();
                            ds6.a(j4cVar, dArr3[0], dArr3[1], M, M2);
                            jArr[1] = (System.nanoTime() - nanoTime2) + jArr[1];
                            long nanoTime3 = System.nanoTime();
                            ds6.a(j4cVar, dArr3[0], dArr3[1], M, M2);
                            jArr[c3] = (System.nanoTime() - nanoTime3) + jArr[c3];
                            long j2 = atomicLong.get();
                            long nanoTime4 = System.nanoTime();
                            bitmap = ds6.a(new j4c(y08Var.c, hs6Var, bm.p), dArr3[0] + 0.0054d, dArr3[1], M, M2);
                            jArr[3] = (System.nanoTime() - nanoTime4) + jArr[3];
                            jArr3[1] = (atomicLong.get() - j2) + jArr3[1];
                            i3 = i5 + 1;
                            jArr2 = jArr3;
                            dArr2 = dArr4;
                            c = c4;
                            length = i4;
                            c2 = c3;
                        } catch (Throwable th) {
                            th = th;
                            r14 = 1;
                            zf4.g(th, r14);
                            bm.g3(new x08(y08Var, th, r14));
                            return;
                        }
                    }
                    char c5 = c;
                    long[] jArr4 = jArr2;
                    char c6 = c2;
                    int length2 = dArr2.length;
                    Locale locale = Locale.US;
                    Integer valueOf = Integer.valueOf(M);
                    Integer valueOf2 = Integer.valueOf(M2);
                    Integer valueOf3 = Integer.valueOf(length2);
                    double d = length2;
                    Double valueOf4 = Double.valueOf((jArr[0] / 1000000.0d) / d);
                    r14 = 1;
                    try {
                        Double valueOf5 = Double.valueOf((jArr4[0] / 1024.0d) / d);
                        objArr = true;
                        try {
                            Double valueOf6 = Double.valueOf((jArr[1] / 1000000.0d) / d);
                            Double valueOf7 = Double.valueOf((jArr[c6] / 1000000.0d) / d);
                            Double valueOf8 = Double.valueOf((jArr[3] / 1000000.0d) / d);
                            Double valueOf9 = Double.valueOf((jArr4[1] / 1024.0d) / d);
                            Object[] objArr2 = new Object[9];
                            objArr2[0] = valueOf;
                            objArr2[1] = valueOf2;
                            objArr2[c6] = valueOf3;
                            objArr2[3] = valueOf4;
                            objArr2[c5] = valueOf5;
                            objArr2[5] = valueOf6;
                            objArr2[6] = valueOf7;
                            objArr2[7] = valueOf8;
                            objArr2[8] = valueOf9;
                            String format = String.format(locale, "preview %dx%d, %d places:%n cold %.0f ms, %.0f KB%n disk %.0f ms, memory %.0f ms%n 600m away %.0f ms, %.0f KB", objArr2);
                            Log.i("OfflineMap", format.replace('\n', ' '));
                            bm.g3(new ki7((Object) y08Var, (Object) format, (Object) bitmap, (byte) 26));
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            r14 = objArr;
                            zf4.g(th, r14);
                            bm.g3(new x08(y08Var, th, r14));
                            return;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        zf4.g(th, r14);
                        bm.g3(new x08(y08Var, th, r14));
                        return;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    objArr = true;
                }
        }
    }
}

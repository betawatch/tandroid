// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.camera.CameraSession;
import org.telegram.messenger.camera.CameraView;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ww6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ww6(int i, ArrayList arrayList, HashMap hashMap, ubf ubfVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = ubfVar;
    }

    private final void a() {
        bf4 bf4Var = (bf4) this.c;
        qe4 qe4Var = (qe4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = bf4Var.k;
        int i2 = this.b;
        if (i2 == i && bf4Var.f && qe4Var != null) {
            qe4Var.run();
        }
        bf4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        js4 js4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        ubf ubfVar = (ubf) this.d;
        if (eVar.getParentActivity() == null) {
            return;
        }
        boolean z = tLObject instanceof Vector;
        int i = this.b;
        if (z) {
            Vector vector = (Vector) tLObject;
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < vector.objects.size(); i2++) {
                try {
                    arrayList.add(Long.valueOf(gj3.n((ukc) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            js4Var = new js4(eVar, i, arrayList);
        } else {
            js4Var = new js4(eVar, i, null);
        }
        js4Var.v2 = ubfVar;
        eVar.showDialog(js4Var);
    }

    private final void c() {
        pb5 pb5Var = (pb5) this.c;
        e0g e0gVar = (e0g) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (pb5Var.c(e0gVar, i)) {
            pb5Var.f(str);
            return;
        }
        pb5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        ob5 ob5Var = (ob5) this.c;
        e0g e0gVar = (e0g) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        pb5 pb5Var = ob5Var.c;
        if (pb5Var.c(e0gVar, this.b)) {
            c cVar = pb5Var.c;
            String str = pb5Var.b;
            ru3 ru3Var = pb5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                nu8.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                pb5Var.d(sb.toString());
                pb5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                pb5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(pb5Var.f, jSONObject.optString("id"))) {
                    pb5Var.e = true;
                    pb5Var.j = 0;
                    pb5Var.l = SystemClock.elapsedRealtime();
                    nm.r(pb5Var.o);
                    nm.r(ru3Var);
                    nm.i3(ru3Var, 15000L);
                    pb5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                pb5Var.d("received pong");
                pb5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!pb5Var.e) {
                pb5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    pb5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = nu8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                pb5Var.d(p.toString());
                if (!"transactions".equals(optString2)) {
                    cVar.a0(jSONObject);
                    return;
                }
                if (str == null || (optJSONArray = jSONObject.optJSONArray("transactions")) == null) {
                    return;
                }
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < optJSONArray.length(); i++) {
                    JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                    if (optJSONObject2 != null && c.b(str, optJSONObject2.optString("account"))) {
                        jSONArray.put(optJSONObject2);
                    }
                }
                if (jSONArray.length() != 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
                        jSONObject2.put("transactions", jSONArray);
                        cVar.a0(jSONObject2);
                    } catch (JSONException unused) {
                        pb5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long G1;
        hk5 hk5Var = (hk5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        hk5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            nm.h3(new nb5(hk5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = fj6.D0().S0(lowerCase, true, false);
        if (lowerCase.equals(S0) || S0.length() == 0) {
            S0 = null;
        }
        int i2 = (S0 != null ? 1 : 0) + 1;
        String[] strArr = new String[i2];
        strArr[0] = lowerCase;
        if (S0 != null) {
            strArr[1] = S0;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            TLObject tLObject = (TLObject) arrayList.get(i3);
            if (tLObject instanceof TLRPC.ChatParticipant) {
                G1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                G1 = dc7.G1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            k2d b2 = mk7.w1(hk5Var.x.a).b2(Long.valueOf(G1));
            if (!faf.D(b2)) {
                String lowerCase2 = faf.r(b2).toLowerCase();
                String S02 = fj6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || y69.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || y69.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = faf.p(b2);
                            if (p != null && p.startsWith(str2)) {
                                i5 = 2;
                            }
                        }
                        if (i5 != 0) {
                            arrayList2.add(tLObject);
                            break;
                        }
                        i4++;
                    }
                }
            }
            i3++;
            z = true;
            z2 = 0;
        }
        nm.h3(new nb5(hk5Var, i, arrayList2, b));
    }

    private final void f() {
        ul5 ul5Var = (ul5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = ul5Var.T;
        ArrayList arrayList = ul5Var.U;
        if (this.b == ul5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            ul5Var.Y = false;
            if (tLObject instanceof ifd) {
                ifd ifdVar = (ifd) tLObject;
                if (ifdVar instanceof kfd) {
                    ul5Var.c0 = ((kfd) ifdVar).messages.size();
                } else if (ifdVar instanceof mfd) {
                    ul5Var.c0 = ((mfd) ifdVar).count;
                }
                ul5Var.f0 = ifdVar.next_rate;
                mk7.w1(i).o4(ifdVar.users, false);
                mk7.w1(i).h4(ifdVar.chats, false);
                for (int i2 = 0; i2 < ifdVar.messages.size(); i2++) {
                    dc7 dc7Var = new dc7(i, ifdVar.messages.get(i2), false, true);
                    dc7Var.a6(str, true);
                    arrayList.add(dc7Var);
                }
                ul5Var.b0 = arrayList.size() >= ul5Var.c0;
                ul5Var.X();
            } else {
                ul5Var.b0 = true;
                ul5Var.c0 = arrayList.size();
            }
            ul5Var.O(true);
            if (isEmpty) {
                ((c7a) ul5Var).i0.z0.g1(0, 0);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:440:0x09e0  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a15  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0a52  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0a69  */
    /* JADX WARN: Removed duplicated region for block: B:467:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0a39  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x09f3  */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r13v23, types: [int, short] */
    /* JADX WARN: Type inference failed for: r13v26, types: [int, short] */
    /* JADX WARN: Type inference failed for: r13v29, types: [int, short] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        String str;
        int i;
        TLRPC.UserProfilePhoto userProfilePhoto;
        wsb wsbVar;
        int i2;
        int i3;
        g0c g0cVar;
        e eVar;
        int[] iArr;
        ts1 ts1Var;
        TLRPC.Document document;
        byte b = 5;
        int i4 = 2;
        l2d l2dVar = null;
        r10 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b2 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                zz6 zz6Var = (zz6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    vcd vcdVar = (vcd) tLObject;
                    zz6Var.f0[i5] = vcdVar.count;
                    mk7.w1(zz6Var.currentAccount).c4.edit().putInt(mob.j(i5, "archivedStickersCount"), vcdVar.count).commit();
                    zz6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                mk7 mk7Var = (mk7) this.c;
                l2d l2dVar2 = (l2d) this.d;
                k2d k2dVar = (k2d) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = mk7Var.C0;
                mk7Var.K4(l2dVar2.user.id, l2dVar2.settings);
                long j = k2dVar.id;
                zkc zkcVar = l2dVar2.notify_settings;
                rz7 rz7Var = mk7Var.getNotificationsController().k0;
                rz7Var.getClass();
                if (zkcVar != null) {
                    Utilities.e.b(new p50((Object) rz7Var, j, 0L, (Object) zkcVar, (byte) 12));
                }
                wsb wsbVar2 = l2dVar2.bot_info;
                if (wsbVar2 instanceof xsb) {
                    wsbVar2.user_id = k2dVar.id;
                    mk7Var.getMediaDataController().I1(k2dVar.id, l2dVar2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(k2dVar.id);
                if (l2dVar2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(k2dVar.id, 1);
                        mk7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    mk7Var.getNotificationCenter().k(46, new Object[0]);
                }
                mk7Var.g1.k(k2dVar.id, l2dVar2);
                long j2 = k2dVar.id;
                sp6 sp6Var = mk7Var.b5;
                koc kocVar = (koc) sp6Var.f(j2);
                if (kocVar != null) {
                    koc q = faf.q(l2dVar2);
                    if (!faf.d(kocVar, q)) {
                        if (q == null) {
                            sp6Var.l(j2);
                        } else {
                            sp6Var.k(j2, q);
                        }
                        z = true;
                        mk7Var.o4.X(k2dVar.id);
                        h7b.v(mk7Var.currentAccount, false).N(l2dVar2);
                        mk7Var.m1.remove(Long.valueOf(k2dVar.id));
                        mk7Var.n1.put(k2dVar.id, System.currentTimeMillis());
                        str = k2dVar.first_name + k2dVar.last_name + faf.p(k2dVar);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(l2dVar2.user);
                        mk7Var.o4(arrayList, false);
                        mk7Var.getMessagesStorage().s1(arrayList, null, false, true);
                        if (str.equals(l2dVar2.user.first_name + l2dVar2.user.last_name + faf.p(l2dVar2.user))) {
                            i = 2;
                            mk7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = l2dVar2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            mk7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        wsbVar = l2dVar2.bot_info;
                        if (wsbVar instanceof xsb) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            wsbVar.user_id = l2dVar2.id;
                            i3 = 0;
                            i2 = 2;
                            mk7Var.getNotificationCenter().k(69, l2dVar2.bot_info, Integer.valueOf(i6), Long.valueOf(k2dVar.id));
                        }
                        ex7 notificationCenter = mk7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(k2dVar.id);
                        objArr[1] = l2dVar2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            mk7Var.getNotificationCenter().k(ex7.o3, new Object[i3]);
                        }
                        g0cVar = (g0c) mk7Var.W.f(k2dVar.id);
                        if (g0cVar == null) {
                            if ((l2dVar2.flags & 2048) != 0) {
                                int i7 = g0cVar.folder_id;
                                int i8 = l2dVar2.folder_id;
                                if (i7 != i8) {
                                    g0cVar.folder_id = i8;
                                    mk7Var.m5(null);
                                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((l2dVar2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = g0cVar.ttl_period;
                                int i10 = l2dVar2.ttl_period;
                                if (i9 != i10) {
                                    g0cVar.ttl_period = i10;
                                    mk7Var.getNotificationCenter().k(3, new Object[0]);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                }
                z = false;
                mk7Var.o4.X(k2dVar.id);
                h7b.v(mk7Var.currentAccount, false).N(l2dVar2);
                mk7Var.m1.remove(Long.valueOf(k2dVar.id));
                mk7Var.n1.put(k2dVar.id, System.currentTimeMillis());
                str = k2dVar.first_name + k2dVar.last_name + faf.p(k2dVar);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(l2dVar2.user);
                mk7Var.o4(arrayList2, false);
                mk7Var.getMessagesStorage().s1(arrayList2, null, false, true);
                if (str.equals(l2dVar2.user.first_name + l2dVar2.user.last_name + faf.p(l2dVar2.user))) {
                }
                userProfilePhoto = l2dVar2.user.photo;
                if (userProfilePhoto != null) {
                    mk7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                wsbVar = l2dVar2.bot_info;
                if (wsbVar instanceof xsb) {
                }
                ex7 notificationCenter2 = mk7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(k2dVar.id);
                objArr2[1] = l2dVar2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                g0cVar = (g0c) mk7Var.W.f(k2dVar.id);
                if (g0cVar == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                kr5 kr5Var = (kr5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                jr5 jr5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) oq1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (kr5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                db7 db7Var = new db7(r12, true, r12, jr5Var);
                                actionBarLayout.i0 = db7Var;
                                db7Var.L = true;
                                db7 db7Var2 = new db7(1, true, r12, jr5Var);
                                actionBarLayout.j0 = db7Var2;
                                db7Var2.L = true;
                            }
                            wv1 wv1Var = kr5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) jr5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) jr5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, wv1Var.k(i14, r12));
                            }
                        }
                        ArrayList<cne> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog = eVar.visibleDialog;
                        if (dialog instanceof dz0) {
                            actionBarLayout.c(((dz0) dialog).O());
                        } else if (dialog instanceof xz) {
                            actionBarLayout.c(((xz) dialog).h());
                        }
                        if (i12 == 0) {
                            if (kr5Var.h != null) {
                                wv1 wv1Var2 = kr5Var.m;
                                if (wv1Var2 != null) {
                                    actionBarLayout.f0(wv1Var2);
                                }
                                kr5Var.h.run();
                            }
                            wv1 wv1Var3 = kr5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = wv1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(yle.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = wv1Var3 != null ? wv1Var3.h(i15) : yle.v0(null, i15, true);
                                            int i16 = actionBarLayout.o0[i15];
                                            if (h != i16 && ActionBarLayout.x(i15, i16, h)) {
                                                int[] iArr5 = actionBarLayout.p0;
                                                int i17 = actionBarLayout.s0;
                                                iArr5[i17] = i15;
                                                actionBarLayout.q0[i17] = actionBarLayout.o0[i15];
                                                actionBarLayout.r0[i17] = h;
                                                actionBarLayout.s0 = i17 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Exception e) {
                                        ug4.g(e, true);
                                        actionBarLayout.s0 = 0;
                                        iArr = null;
                                    }
                                    actionBarLayout.o0 = iArr;
                                } catch (Throwable th) {
                                    actionBarLayout.o0 = null;
                                    throw th;
                                }
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof dz0) {
                            actionBarLayout.a(((dz0) dialog2).O());
                        } else if (dialog2 instanceof xz) {
                            actionBarLayout.a(((xz) dialog2).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!kr5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (kr5Var.d) {
                        actionBarLayout.setThemeAnimationValue(1.0f);
                        actionBarLayout.l0.clear();
                        actionBarLayout.f0.clear();
                        actionBarLayout.g0.clear();
                        actionBarLayout.n0.clear();
                        actionBarLayout.s0 = 0;
                        actionBarLayout.t0 = null;
                        actionBarLayout.o0 = null;
                        actionBarLayout.m0 = null;
                        actionBarLayout.k0 = null;
                        tv1 tv1Var = kr5Var.j;
                        if (tv1Var != null) {
                            tv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = yle.a;
                    yle.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    tv1 tv1Var2 = kr5Var.i;
                    if (tv1Var2 != null) {
                        tv1Var2.run();
                    }
                    sw9 sw9Var = kr5Var.k;
                    actionBarLayout.k0 = sw9Var;
                    if (sw9Var != null) {
                        wv1 wv1Var4 = (wv1) sw9Var.b;
                        wv1Var4.B.E0.invalidate();
                        wv1Var4.o.K = 0.0f;
                        wv1Var4.p.K = 0.0f;
                        wv1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new u5(actionBarLayout, kr5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(kr5Var.l);
                    actionBarLayout.u0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                nv nvVar = (nv) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                xtd xtdVar = (xtd) this.e;
                nvVar.a(0, false);
                qk.c0(i20, tL_error2, null, xtdVar, Boolean.TRUE);
                return;
            case 4:
                l lVar = (l) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i21 == lVar.b1) {
                    lVar.b0(true);
                    lVar.I = arrayList3;
                    lVar.J = str2;
                    lVar.y0[0].c.H.clear();
                    lVar.y0[0].b.n1();
                    lVar.U(0);
                    return;
                }
                return;
            case 5:
                nk6 nk6Var = (nk6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = nk6Var.f;
                if (i22 == nk6Var.s) {
                    nk6Var.w = false;
                    nk6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    ni0 ni0Var = nk6Var.n;
                    if (ni0Var != null) {
                        ni0Var.b();
                    }
                    nk6Var.f();
                    return;
                }
                return;
            case 6:
                nm.h3(new qz6(this.c, this.e, (Object) cn7.c0(this.b).m0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                nm.h3(new qz6((Object) cn7.c0(this.b).m0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                hx0 hx0Var = (hx0) this.c;
                int i23 = this.b;
                dx0 dx0Var = (dx0) this.d;
                fx0 fx0Var = (fx0) this.e;
                oha.B(hx0Var.Q).q0(mha.b(t9f.h(hx0Var.Q).f(), hx0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    hx0.t(i23, dx0Var, fx0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 9:
                ua1 ua1Var = (ua1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                k2d k2dVar2 = (k2d) this.d;
                if (tLObject2 instanceof pld) {
                    pld pldVar = (pld) tLObject2;
                    mk7.w1(i24).o4(pldVar.users, false);
                    mk7.w1(i24).h4(pldVar.chats, false);
                    l2dVar = pldVar.full_user;
                }
                l2d l2dVar3 = l2dVar;
                ulf.m(k2dVar2, false, l2dVar3 != null && l2dVar3.video_calls_available, ua1Var.getParentActivity(), l2dVar3, j5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                yv1 yv1Var = (yv1) this.c;
                yv1Var.getNotificationCenter().k(59, Long.valueOf(yv1Var.q6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(yv1Var.l5));
                yv1Var.T3 = null;
                return;
            case 12:
                yv1 yv1Var2 = (yv1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                yv1 yv1Var3 = (yv1) this.e;
                yv1Var2.getClass();
                if (zArr[0] || i25 != yv1Var2.yd || !yv1Var2.Y3 || yv1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                nm.i3(new so1(yv1Var2, (byte) 26), 200L);
                yv1Var2.presentFragment(yv1Var3);
                if (!yv1Var2.g8() || yv1Var3.hideKeyboardOnShow() || (ts1Var = yv1Var3.e0) == null || ts1Var.getEditField() == null) {
                    return;
                }
                yv1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                yv1 yv1Var4 = (yv1) this.c;
                cn7 cn7Var = (cn7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    cn7Var.X(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    cn7Var.p(e3, true);
                }
                yv1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                f42 f42Var = (f42) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                j42 j42Var = (j42) f42Var.r;
                ov ovVar = j42Var.O;
                if (i27 == f42Var.f) {
                    if (i27 != -1) {
                        gh9 adapter = ovVar.getAdapter();
                        f42 f42Var2 = j42Var.U;
                        if (adapter != f42Var2) {
                            ovVar.setAdapter(f42Var2);
                        }
                    }
                    f42Var.d = arrayList7;
                    f42Var.e = arrayList8;
                    f42Var.f();
                    return;
                }
                return;
            case 15:
                o72 o72Var = (o72) this.c;
                n72 n72Var = (n72) this.d;
                bw6 bw6Var = (bw6) this.e;
                int i28 = this.b;
                p72 p72Var = o72Var.T;
                ValueAnimator valueAnimator = p72Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                p72Var.b0 = null;
                o72Var.K = 0.0f;
                o72Var.f(n72Var, bw6Var, i28);
                o72Var.j();
                o72Var.i(p72Var.h0, false);
                return;
            case 16:
                qk.D(((h16) this.c).e, (ule) this.d, new oi(this.b, (be2) this.e, b));
                return;
            case 17:
                jx2 jx2Var = (jx2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = jx2Var.M;
                if (tL_error3 == null) {
                    o6d o6dVar = (o6d) tLObject3;
                    jx2Var.getMessagesController().o4(o6dVar.users, false);
                    jx2Var.getMessagesController().h4(o6dVar.chats, false);
                    switch (i29) {
                        case 0:
                            jx2Var.N = o6dVar.rules;
                            break;
                        case 1:
                            jx2Var.O = o6dVar.rules;
                            break;
                        case 2:
                            jx2Var.P = o6dVar.rules;
                            break;
                        case 3:
                            jx2Var.Q = o6dVar.rules;
                            break;
                        case 4:
                            jx2Var.R = o6dVar.rules;
                            break;
                        case 5:
                            jx2Var.U = o6dVar.rules;
                            break;
                        case 6:
                            jx2Var.V = o6dVar.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            jx2Var.W = o6dVar.rules;
                            break;
                        case 8:
                            jx2Var.X = o6dVar.rules;
                            break;
                        case 9:
                            jx2Var.S = o6dVar.rules;
                            break;
                        case 11:
                            jx2Var.Y = o6dVar.rules;
                            break;
                        case 12:
                            jx2Var.Z = o6dVar.rules;
                            break;
                        case 13:
                            jx2Var.a0 = o6dVar.rules;
                            break;
                        case 14:
                            jx2Var.T = o6dVar.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                jx2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                oy2 oy2Var = (oy2) this.c;
                ch9 ch9Var = (ch9) this.d;
                int i30 = this.b;
                ule uleVar = (ule) this.e;
                if (oy2Var.j != null) {
                    ch9Var.setOnItemClickListener((qg9) null);
                    ch9Var.requestDisallowInterceptTouchEvent(true);
                    oy2Var.j = null;
                    oy2Var.m(nm.X(ch9Var.getContext()));
                    oy2Var.i = false;
                    View view = oy2Var.h;
                    if (view instanceof qcb) {
                        qcb qcbVar = (qcb) view;
                        TLRPC.Document sticker = qcbVar.getSticker();
                        hha stickerPath = qcbVar.getStickerPath();
                        String W = dc7.W(qcbVar.getSticker(), null, Integer.valueOf(oy2Var.r));
                        my2 my2Var = oy2Var.l;
                        oy2Var.j(sticker, stickerPath, W, my2Var != null ? my2Var.Z0(false) : null, null, i30, qcbVar.H, qcbVar.getParentObject(), oy2Var.c0, 0);
                        qcbVar.setScaled(true);
                    } else if (view instanceof ncb) {
                        ncb ncbVar = (ncb) view;
                        TLRPC.Document sticker2 = ncbVar.getSticker();
                        my2 my2Var2 = oy2Var.l;
                        oy2Var.j(sticker2, null, null, my2Var2 != null ? my2Var2.Z0(false) : null, null, i30, false, ncbVar.getParentObject(), uleVar, 0);
                        ncbVar.setScaled(true);
                        oy2Var.i = ncbVar.h;
                    } else if (view instanceof sy2) {
                        sy2 sy2Var = (sy2) view;
                        TLRPC.Document document2 = sy2Var.getDocument();
                        my2 my2Var3 = oy2Var.l;
                        oy2Var.j(document2, null, null, my2Var3 != null ? my2Var3.Z0(true) : null, sy2Var.getBotInlineResult(), i30, false, sy2Var.getBotInlineResult() != null ? sy2Var.getInlineBot() : sy2Var.getParentObject(), uleVar, 0);
                        if (i30 != 1 || oy2Var.m) {
                            sy2Var.setScaled(true);
                        }
                    } else if (view instanceof y14) {
                        TLRPC.Document document3 = ((y14) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            oy2Var.j(document3, null, dc7.W(document3, null, Integer.valueOf(oy2Var.r)), null, null, i30, false, null, uleVar, 0);
                        }
                    } else if (view instanceof e54) {
                        nn span = ((e54) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = cn.e(oy2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            oy2Var.j(document, null, dc7.W(document, null, Integer.valueOf(oy2Var.r)), null, null, i30, false, null, uleVar, 0);
                        }
                    } else {
                        if (!(view instanceof lpb)) {
                            return;
                        }
                        Drawable drawable2 = ((lpb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof cn ? ((cn) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            oy2Var.j(document5, null, dc7.W(document5, null, Integer.valueOf(oy2Var.r)), null, null, i30, false, null, uleVar, 0);
                        }
                    }
                    try {
                        oy2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    my2 my2Var4 = oy2Var.l;
                    if (my2Var4 != null) {
                        my2Var4.U();
                        return;
                    }
                    return;
                }
                return;
            case 19:
                int[] iArr7 = (int[]) this.c;
                Runnable[] runnableArr = (Runnable[]) this.d;
                int[] iArr8 = (int[]) this.e;
                int i31 = this.b;
                iArr7[0] = iArr7[0] + 1;
                Runnable runnable2 = runnableArr[0];
                if (runnable2 != null) {
                    nm.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                yo3 yo3Var = (yo3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                kd5 kd5Var = (kd5) this.e;
                ArrayList arrayList10 = yo3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - yo3Var.r0 >= 300) {
                    yo3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = yo3Var.b();
                    boolean z3 = yo3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    re3 re3Var = yo3Var.m0;
                    if (re3Var != null) {
                        re3Var.c = (int) (z4 ? 45L : 200L);
                        re3Var.d = (int) (z4 ? 80L : 200L);
                        re3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    yo3Var.K0 = !z3;
                    kd5Var.setRightTextMargin(16);
                    String M0 = fj6.M0(yo3Var.K0 ? 2131744862 : 2131744863, null);
                    boolean z5 = yo3Var.K0;
                    ck ckVar = kd5Var.b;
                    ckVar.c(M0, true, z5);
                    ckVar.setVisibility(0);
                    yo3Var.s0 = null;
                    View view2 = (View) kd5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!yo3Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    yo3Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (yo3Var.K0) {
                        yo3Var.q(i37, max);
                        if (z4) {
                            nm.i3(new l23(yo3Var, i36, b2), 350L);
                        } else {
                            yo3Var.g(i36);
                        }
                    } else {
                        yo3Var.g(i36);
                        yo3Var.p(i37, max);
                    }
                    ah3 ah3Var = yo3Var.t0;
                    if (ah3Var != null) {
                        nm.r(ah3Var);
                    }
                    if (!z4) {
                        yo3Var.q0 = false;
                        return;
                    }
                    yo3Var.q0 = true;
                    ah3 ah3Var2 = new ah3(yo3Var, view2, (byte) 10);
                    yo3Var.t0 = ah3Var2;
                    nm.i3(ah3Var2, 400L);
                    return;
                }
                return;
            case 21:
                e7a e7aVar = (e7a) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = e7aVar.w0;
                if (i38 == e7aVar.h0 && (tLObject4 instanceof ifd)) {
                    ifd ifdVar = (ifd) tLObject4;
                    e7aVar.w = ifdVar instanceof kfd ? ((kfd) ifdVar).messages.size() : ifdVar instanceof mfd ? ((mfd) ifdVar).count : 0;
                    e7aVar.x = ifdVar.next_rate;
                    e7aVar.H = str4;
                    mk7.w1(i39).o4(ifdVar.users, false);
                    mk7.w1(i39).h4(ifdVar.chats, false);
                    for (int i40 = 0; i40 < ifdVar.messages.size(); i40++) {
                        e7aVar.y.add(new dc7(i39, ifdVar.messages.get(i40), false, true));
                    }
                    el3 el3Var = e7aVar.Y;
                    if (el3Var != null) {
                        el3Var.e(e7aVar.H0 > 0, true);
                    }
                    e7aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (yq3) this.d, (String) this.e, (byte[]) this.c);
                return;
            case 23:
                a();
                return;
            case 24:
                b();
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
                LaunchActivity launchActivity = (LaunchActivity) this.c;
                int i41 = this.b;
                bxb bxbVar = (bxb) this.d;
                an3 an3Var = (an3) this.e;
                String str5 = LaunchActivity.I1;
                ex7.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", bxbVar.id);
                if (mk7.w1(launchActivity.S).C(bundle, an3Var, null, null)) {
                    launchActivity.v0(new yv1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ww6(bh9 bh9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = bh9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ ww6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ww6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ ww6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ ww6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}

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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.ui.ActionBar.ActionBarLayout;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationLid;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
import org.telegram.ui.o;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class z17 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ z17(int i, ArrayList arrayList, HashMap hashMap, ege egeVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = egeVar;
    }

    private final void a() {
        ri4 ri4Var = (ri4) this.c;
        hi4 hi4Var = (hi4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = ri4Var.k;
        int i2 = this.b;
        if (i2 == i && ri4Var.f && hi4Var != null) {
            hi4Var.run();
        }
        ri4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        gw4 gw4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        ege egeVar = (ege) this.d;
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
                    arrayList.add(Long.valueOf(cm3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            gw4Var = new gw4(eVar, i, arrayList);
        } else {
            gw4Var = new gw4(eVar, i, null);
        }
        gw4Var.v2 = egeVar;
        eVar.showDialog(gw4Var);
    }

    private final void c() {
        pf5 pf5Var = (pf5) this.c;
        k4f k4fVar = (k4f) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (pf5Var.c(k4fVar, i)) {
            pf5Var.f(str);
            return;
        }
        pf5Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        of5 of5Var = (of5) this.c;
        k4f k4fVar = (k4f) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        pf5 pf5Var = of5Var.c;
        if (pf5Var.c(k4fVar, this.b)) {
            c cVar = pf5Var.c;
            String str = pf5Var.b;
            t04 t04Var = pf5Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                g09.A(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                pf5Var.d(sb.toString());
                pf5Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                pf5Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(pf5Var.f, jSONObject.optString("id"))) {
                    pf5Var.e = true;
                    pf5Var.j = 0;
                    pf5Var.l = SystemClock.elapsedRealtime();
                    an.r(pf5Var.o);
                    an.r(t04Var);
                    an.i3(t04Var, 15000L);
                    pf5Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                pf5Var.d("received pong");
                pf5Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!pf5Var.e) {
                pf5Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    pf5Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = g09.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                pf5Var.d(p.toString());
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
                        pf5Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long F1;
        rp5 rp5Var = (rp5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        rp5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        byte b = 2;
        int i = this.b;
        if (length == 0) {
            an.h3(new nf5(rp5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = true;
        boolean z2 = 0;
        String S0 = oo6.D0().S0(lowerCase, true, false);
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
                F1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                F1 = hh7.F1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = true;
                z2 = 0;
            }
            TLRPC.User b2 = wp7.w1(rp5Var.x.a).b2(Long.valueOf(F1));
            if (!nee.D(b2)) {
                String lowerCase2 = nee.r(b2).toLowerCase();
                String S02 = oo6.D0().S0(lowerCase2, z, z2);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z2;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || dd9.s(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || dd9.s(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = nee.p(b2);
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
        an.h3(new nf5(rp5Var, i, arrayList2, b));
    }

    private final void f() {
        er5 er5Var = (er5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = er5Var.T;
        ArrayList arrayList = er5Var.U;
        if (this.b == er5Var.Z) {
            boolean isEmpty = arrayList.isEmpty();
            er5Var.Y = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    er5Var.c0 = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    er5Var.c0 = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                er5Var.f0 = messages_messages.next_rate;
                wp7.w1(i).q4(messages_messages.users, false);
                wp7.w1(i).j4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    hh7 hh7Var = new hh7(i, messages_messages.messages.get(i2), false, true);
                    hh7Var.Y5(str, true);
                    arrayList.add(hh7Var);
                }
                er5Var.b0 = arrayList.size() >= er5Var.c0;
                er5Var.X();
            } else {
                er5Var.b0 = true;
                er5Var.c0 = arrayList.size();
            }
            er5Var.O(true);
            if (isEmpty) {
                ((cea) er5Var).i0.z0.g1(0, 0);
            }
        }
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:440:0x09dc  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0a11  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x0a4e  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:467:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:468:0x0a35  */
    /* JADX WARN: Removed duplicated region for block: B:469:0x09ef  */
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
        TL_bots.BotInfo botInfo;
        int i2;
        int i3;
        TLRPC.Dialog dialog;
        e eVar;
        int[] iArr;
        du1 du1Var;
        TLRPC.Document document;
        byte b = 5;
        int i4 = 2;
        TLRPC.UserFull userFull = null;
        r10 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b2 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                c57 c57Var = (c57) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    njc njcVar = (njc) tLObject;
                    c57Var.f0[i5] = njcVar.count;
                    wp7.w1(c57Var.currentAccount).c4.edit().putInt(uwb.i(i5, "archivedStickersCount"), njcVar.count).commit();
                    c57Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                wp7 wp7Var = (wp7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = wp7Var.C0;
                wp7Var.M4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                d58 d58Var = wp7Var.getNotificationsController().k0;
                d58Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new e60((Object) d58Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    wp7Var.getMediaDataController().I1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        wp7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    wp7Var.getNotificationCenter().k(46, new Object[0]);
                }
                wp7Var.g1.k(user.id, userFull2);
                long j2 = user.id;
                dv6 dv6Var = wp7Var.b5;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) dv6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = nee.q(userFull2);
                    if (!nee.d(requirementToContact, q)) {
                        if (q == null) {
                            dv6Var.l(j2);
                        } else {
                            dv6Var.k(j2, q);
                        }
                        z = true;
                        wp7Var.o4.O(user.id);
                        tfb.v(wp7Var.currentAccount, false).N(userFull2);
                        wp7Var.m1.remove(Long.valueOf(user.id));
                        wp7Var.n1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + nee.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        wp7Var.q4(arrayList, false);
                        wp7Var.getMessagesStorage().r1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + nee.p(userFull2.user))) {
                            i = 2;
                            wp7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            wp7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            wp7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        q28 notificationCenter = wp7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            wp7Var.getNotificationCenter().k(q28.o3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) wp7Var.W.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    wp7Var.o5(null);
                                    wp7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    wp7Var.getNotificationCenter().k(3, new Object[0]);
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
                wp7Var.o4.O(user.id);
                tfb.v(wp7Var.currentAccount, false).N(userFull2);
                wp7Var.m1.remove(Long.valueOf(user.id));
                wp7Var.n1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + nee.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                wp7Var.q4(arrayList2, false);
                wp7Var.getMessagesStorage().r1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + nee.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    wp7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                q28 notificationCenter2 = wp7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) wp7Var.W.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                vw5 vw5Var = (vw5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.z1;
                uw5 uw5Var = actionBarLayout.h0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.e0) && actionBarLayout.Y0.size() > 1) {
                            eVar = (e) wr1.n(i4, actionBarLayout.Y0);
                        }
                        i12++;
                        i4 = 2;
                        r12 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (vw5Var.m != null) {
                            if (actionBarLayout.i0 == null) {
                                hg7 hg7Var = new hg7(r12, true, r12, uw5Var);
                                actionBarLayout.i0 = hg7Var;
                                hg7Var.L = true;
                                hg7 hg7Var2 = new hg7(1, true, r12, uw5Var);
                                actionBarLayout.j0 = hg7Var2;
                                hg7Var2.L = true;
                            }
                            ox1 ox1Var = vw5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) uw5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) uw5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r12; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, ox1Var.k(i14, r12));
                            }
                        }
                        ArrayList<jrd> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof d01) {
                            actionBarLayout.c(((d01) dialog2).N());
                        } else if (dialog2 instanceof m00) {
                            actionBarLayout.c(((m00) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (vw5Var.h != null) {
                                ox1 ox1Var2 = vw5Var.m;
                                if (ox1Var2 != null) {
                                    actionBarLayout.f0(ox1Var2);
                                }
                                vw5Var.h.run();
                            }
                            ox1 ox1Var3 = vw5Var.m;
                            actionBarLayout.s0 = r12;
                            actionBarLayout.t0 = ox1Var3;
                            int[] iArr3 = actionBarLayout.o0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(fqd.Z4, iArr3.length);
                                        int[] iArr4 = actionBarLayout.p0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.p0 = new int[min];
                                            actionBarLayout.q0 = new int[min];
                                            actionBarLayout.r0 = new int[min];
                                        }
                                        for (int i15 = r12; i15 < min; i15++) {
                                            int h = ox1Var3 != null ? ox1Var3.h(i15) : fqd.v0(null, i15, true);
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
                                    } catch (Throwable th) {
                                        actionBarLayout.o0 = null;
                                        throw th;
                                    }
                                } catch (Exception e) {
                                    lk4.g(e, true);
                                    actionBarLayout.s0 = 0;
                                    iArr = null;
                                }
                                actionBarLayout.o0 = iArr;
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof d01) {
                            actionBarLayout.a(((d01) dialog3).N());
                        } else if (dialog3 instanceof m00) {
                            actionBarLayout.a(((m00) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r12 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!vw5Var.e) {
                        int size = actionBarLayout.Y0.size() - ((actionBarLayout.h || actionBarLayout.e0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.Y0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (vw5Var.d) {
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
                        ix1 ix1Var = vw5Var.j;
                        if (ix1Var != null) {
                            ix1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = fqd.a;
                    fqd.em = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    ix1 ix1Var2 = vw5Var.i;
                    if (ix1Var2 != null) {
                        ix1Var2.run();
                    }
                    lx1 lx1Var = vw5Var.k;
                    actionBarLayout.k0 = lx1Var;
                    if (lx1Var != null) {
                        ox1 ox1Var4 = lx1Var.a;
                        ox1Var4.B.E0.invalidate();
                        ox1Var4.o.K = 0.0f;
                        ox1Var4.p.K = 0.0f;
                        ox1Var4.v(0.0f);
                    }
                    actionBarLayout.v0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.u0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, vw5Var, b2));
                    actionBarLayout.u0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.u0.setDuration(vw5Var.l);
                    actionBarLayout.u0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                bw bwVar = (bw) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                rxc rxcVar = (rxc) this.e;
                bwVar.a(0, false);
                dl.c0(i20, tL_error2, null, rxcVar, Boolean.TRUE);
                return;
            case 4:
                o oVar = (o) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i21 == oVar.b1) {
                    oVar.b0(true);
                    oVar.I = arrayList3;
                    oVar.J = str2;
                    oVar.y0[0].c.H.clear();
                    oVar.y0[0].b.n1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                xp6 xp6Var = (xp6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = xp6Var.f;
                if (i22 == xp6Var.s) {
                    xp6Var.w = false;
                    xp6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    gj0 gj0Var = xp6Var.n;
                    if (gj0Var != null) {
                        gj0Var.b();
                    }
                    xp6Var.f();
                    return;
                }
                return;
            case 6:
                an.h3(new t47(this.c, this.e, (Object) ms7.b0(this.b).l0((ArrayList) this.d), (byte) 18));
                return;
            case 7:
                an.h3(new t47((Object) ms7.b0(this.b).l0((ArrayList) this.c), this.d, this.e, (byte) 23));
                return;
            case 8:
                hy0 hy0Var = (hy0) this.c;
                int i23 = this.b;
                cy0 cy0Var = (cy0) this.d;
                ey0 ey0Var = (ey0) this.e;
                xoa.B(hy0Var.Q).q0(voa.g(aee.h(hy0Var.Q).f(), hy0Var.b0.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    hy0.t(i23, cy0Var, ey0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    lk4.g(e2, true);
                    return;
                }
            case 9:
                zb1 zb1Var = (zb1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof epc) {
                    epc epcVar = (epc) tLObject2;
                    wp7.w1(i24).q4(epcVar.users, false);
                    wp7.w1(i24).j4(epcVar.chats, false);
                    userFull = epcVar.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                wpe.m(user2, false, userFull3 != null && userFull3.video_calls_available, zb1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                qx1 qx1Var = (qx1) this.c;
                qx1Var.getNotificationCenter().k(59, Long.valueOf(qx1Var.q6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(qx1Var.l5));
                qx1Var.T3 = null;
                return;
            case 12:
                qx1 qx1Var2 = (qx1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                qx1 qx1Var3 = (qx1) this.e;
                qx1Var2.getClass();
                if (zArr[0] || i25 != qx1Var2.yd || !qx1Var2.Y3 || qx1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                an.i3(new aq1(qx1Var2, (byte) 26), 200L);
                qx1Var2.presentFragment(qx1Var3);
                if (!qx1Var2.g8() || qx1Var3.hideKeyboardOnShow() || (du1Var = qx1Var3.e0) == null || du1Var.getEditField() == null) {
                    return;
                }
                qx1Var3.e0.getEditField().requestFocus();
                return;
            case 13:
                qx1 qx1Var4 = (qx1) this.c;
                ms7 ms7Var = (ms7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j3 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ms7Var.W(String.valueOf(j3), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    ms7Var.p(e3, true);
                }
                qx1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                b62 b62Var = (b62) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                f62 f62Var = b62Var.n;
                cw cwVar = f62Var.O;
                if (i27 == b62Var.h) {
                    if (i27 != -1) {
                        un9 adapter = cwVar.getAdapter();
                        b62 b62Var2 = f62Var.U;
                        if (adapter != b62Var2) {
                            cwVar.setAdapter(b62Var2);
                        }
                    }
                    b62Var.d = arrayList7;
                    b62Var.e = arrayList8;
                    b62Var.f();
                    return;
                }
                return;
            case 15:
                m92 m92Var = (m92) this.c;
                l92 l92Var = (l92) this.d;
                f17 f17Var = (f17) this.e;
                int i28 = this.b;
                n92 n92Var = m92Var.T;
                ValueAnimator valueAnimator = n92Var.d0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                n92Var.b0 = null;
                m92Var.K = 0.0f;
                m92Var.f(l92Var, f17Var, i28);
                m92Var.j();
                m92Var.i(n92Var.h0, false);
                return;
            case 16:
                dl.D(((w66) this.c).e, (bqd) this.d, new qi(this.b, (hg2) this.e, b));
                return;
            case 17:
                a03 a03Var = (a03) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = a03Var.M;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    a03Var.getMessagesController().q4(privacyrules.users, false);
                    a03Var.getMessagesController().j4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            a03Var.N = privacyrules.rules;
                            break;
                        case 1:
                            a03Var.O = privacyrules.rules;
                            break;
                        case 2:
                            a03Var.P = privacyrules.rules;
                            break;
                        case 3:
                            a03Var.Q = privacyrules.rules;
                            break;
                        case 4:
                            a03Var.R = privacyrules.rules;
                            break;
                        case 5:
                            a03Var.U = privacyrules.rules;
                            break;
                        case 6:
                            a03Var.V = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            a03Var.W = privacyrules.rules;
                            break;
                        case 8:
                            a03Var.X = privacyrules.rules;
                            break;
                        case 9:
                            a03Var.S = privacyrules.rules;
                            break;
                        case 11:
                            a03Var.Y = privacyrules.rules;
                            break;
                        case 12:
                            a03Var.Z = privacyrules.rules;
                            break;
                        case 13:
                            a03Var.a0 = privacyrules.rules;
                            break;
                        case 14:
                            a03Var.T = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                a03Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                g13 g13Var = (g13) this.c;
                pn9 pn9Var = (pn9) this.d;
                int i30 = this.b;
                bqd bqdVar = (bqd) this.e;
                if (g13Var.j != null) {
                    pn9Var.setOnItemClickListener((dn9) null);
                    pn9Var.requestDisallowInterceptTouchEvent(true);
                    g13Var.j = null;
                    g13Var.m(an.X(pn9Var.getContext()));
                    g13Var.i = false;
                    View view = g13Var.h;
                    if (view instanceof glb) {
                        glb glbVar = (glb) view;
                        TLRPC.Document sticker = glbVar.getSticker();
                        qoa stickerPath = glbVar.getStickerPath();
                        String W = hh7.W(glbVar.getSticker(), null, Integer.valueOf(g13Var.r));
                        e13 e13Var = g13Var.l;
                        g13Var.j(sticker, stickerPath, W, e13Var != null ? e13Var.J(false) : null, null, i30, glbVar.H, glbVar.getParentObject(), g13Var.c0, 0);
                        glbVar.setScaled(true);
                    } else if (view instanceof dlb) {
                        dlb dlbVar = (dlb) view;
                        TLRPC.Document sticker2 = dlbVar.getSticker();
                        e13 e13Var2 = g13Var.l;
                        g13Var.j(sticker2, null, null, e13Var2 != null ? e13Var2.J(false) : null, null, i30, false, dlbVar.getParentObject(), bqdVar, 0);
                        dlbVar.setScaled(true);
                        g13Var.i = dlbVar.h;
                    } else if (view instanceof k13) {
                        k13 k13Var = (k13) view;
                        TLRPC.Document document2 = k13Var.getDocument();
                        e13 e13Var3 = g13Var.l;
                        g13Var.j(document2, null, null, e13Var3 != null ? e13Var3.J(true) : null, k13Var.getBotInlineResult(), i30, false, k13Var.getBotInlineResult() != null ? k13Var.getInlineBot() : k13Var.getParentObject(), bqdVar, 0);
                        if (i30 != 1 || g13Var.m) {
                            k13Var.setScaled(true);
                        }
                    } else if (view instanceof a54) {
                        TLRPC.Document document3 = ((a54) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            g13Var.j(document3, null, hh7.W(document3, null, Integer.valueOf(g13Var.r)), null, null, i30, false, null, bqdVar, 0);
                        }
                    } else if (view instanceof r84) {
                        ao span = ((r84) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = pn.e(g13Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            g13Var.j(document, null, hh7.W(document, null, Integer.valueOf(g13Var.r)), null, null, i30, false, null, bqdVar, 0);
                        }
                    } else {
                        if (!(view instanceof uxb)) {
                            return;
                        }
                        Drawable drawable2 = ((uxb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof pn ? ((pn) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            g13Var.j(document5, null, hh7.W(document5, null, Integer.valueOf(g13Var.r)), null, null, i30, false, null, bqdVar, 0);
                        }
                    }
                    try {
                        g13Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    e13 e13Var4 = g13Var.l;
                    if (e13Var4 != null) {
                        e13Var4.w();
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
                    an.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                xr3 xr3Var = (xr3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                kh5 kh5Var = (kh5) this.e;
                ArrayList arrayList10 = xr3Var.O;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - xr3Var.r0 >= 300) {
                    xr3Var.r0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b3 = xr3Var.b();
                    boolean z3 = xr3Var.K0;
                    boolean z4 = b3 > ((z3 ? min2 : i33) + i32) + 1;
                    kh3 kh3Var = xr3Var.m0;
                    if (kh3Var != null) {
                        kh3Var.c = (int) (z4 ? 45L : 200L);
                        kh3Var.d = (int) (z4 ? 80L : 200L);
                        kh3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    xr3Var.K0 = !z3;
                    kh5Var.setRightTextMargin(16);
                    String M0 = oo6.M0(xr3Var.K0 ? 2131744895 : 2131744896, null);
                    boolean z5 = xr3Var.K0;
                    mk mkVar = kh5Var.b;
                    mkVar.c(M0, true, z5);
                    mkVar.setVisibility(0);
                    xr3Var.s0 = null;
                    View view2 = (View) kh5Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!xr3Var.K0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.U(childAt) == i34) {
                                    xr3Var.s0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (xr3Var.K0) {
                        xr3Var.q(i37, max);
                        if (z4) {
                            an.i3(new e53(xr3Var, i36, b2), 350L);
                        } else {
                            xr3Var.g(i36);
                        }
                    } else {
                        xr3Var.g(i36);
                        xr3Var.p(i37, max);
                    }
                    tj3 tj3Var = xr3Var.t0;
                    if (tj3Var != null) {
                        an.r(tj3Var);
                    }
                    if (!z4) {
                        xr3Var.q0 = false;
                        return;
                    }
                    xr3Var.q0 = true;
                    tj3 tj3Var2 = new tj3(xr3Var, view2, (byte) 10);
                    xr3Var.t0 = tj3Var2;
                    an.i3(tj3Var2, 400L);
                    return;
                }
                return;
            case 21:
                xr3 xr3Var2 = (xr3) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = xr3Var2.w0;
                if (i38 == xr3Var2.h0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    xr3Var2.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    xr3Var2.x = messages_messages.next_rate;
                    xr3Var2.H = str4;
                    wp7.w1(i39).q4(messages_messages.users, false);
                    wp7.w1(i39).j4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        xr3Var2.y.add(new hh7(i39, messages_messages.messages.get(i40), false, true));
                    }
                    hp3 hp3Var = xr3Var2.Y;
                    if (hp3Var != null) {
                        hp3Var.d(xr3Var2.H0 > 0, true);
                    }
                    xr3Var2.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (xt3) this.d, (String) this.e, (byte[]) this.c);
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
                TLRPC.Chat chat = (TLRPC.Chat) this.d;
                yp3 yp3Var = (yp3) this.e;
                String str5 = LaunchActivity.I1;
                q28.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (wp7.w1(launchActivity.S).C(bundle, yp3Var, null, null)) {
                    launchActivity.v0(new qx1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ z17(on9 on9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = on9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ z17(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ z17(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ z17(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ z17(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}

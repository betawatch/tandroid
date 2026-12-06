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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vt6(int i, ArrayList arrayList, HashMap hashMap, mkc mkcVar) {
        this.a = (byte) 7;
        this.b = i;
        this.c = arrayList;
        this.d = hashMap;
        this.e = mkcVar;
    }

    private final void a() {
        pd4 pd4Var = (pd4) this.c;
        fd4 fd4Var = (fd4) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        int i = pd4Var.k;
        int i2 = this.b;
        if (i2 == i && pd4Var.f && fd4Var != null) {
            fd4Var.run();
        }
        pd4Var.a(i2, -5, arrayList);
    }

    private final void b() {
        tq4 tq4Var;
        e eVar = (e) this.c;
        TLObject tLObject = (TLObject) this.e;
        mkc mkcVar = (mkc) this.d;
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
                    arrayList.add(Long.valueOf(ai3.n((TLRPC.Peer) vector.objects.get(i2))));
                } catch (Exception unused) {
                }
            }
            tq4Var = new tq4(eVar, i, arrayList);
        } else {
            tq4Var = new tq4(eVar, i, null);
        }
        tq4Var.s2 = mkcVar;
        eVar.showDialog(tq4Var);
    }

    private final void c() {
        b85 b85Var = (b85) this.c;
        e7d e7dVar = (e7d) this.d;
        String str = (String) this.e;
        int i = this.b;
        if (b85Var.c(e7dVar, i)) {
            b85Var.f(str);
            return;
        }
        b85Var.d("ignoring stale socket callback; attempt=" + i + ", " + str);
    }

    private final void d() {
        JSONArray optJSONArray;
        a85 a85Var = (a85) this.c;
        e7d e7dVar = (e7d) this.d;
        JSONObject jSONObject = (JSONObject) this.e;
        b85 b85Var = a85Var.c;
        if (b85Var.c(e7dVar, this.b)) {
            c cVar = b85Var.c;
            String str = b85Var.b;
            lw3 lw3Var = b85Var.p;
            String optString = jSONObject.optString("status");
            if ((jSONObject.has("error") && !jSONObject.isNull("error")) || "error".equals(optString)) {
                StringBuilder sb = new StringBuilder("subscription error; id=");
                sb.append(jSONObject.optString("id"));
                sb.append(", code=");
                sb.append(jSONObject.optString("code"));
                er8.z(", status=", optString, ", error=", sb);
                sb.append(jSONObject.opt("error"));
                sb.append(", message=");
                sb.append(jSONObject.optString("message"));
                b85Var.d(sb.toString());
                b85Var.f("subscription rejected");
                return;
            }
            if ("subscribed".equals(optString)) {
                b85Var.d("subscription acknowledgement: " + jSONObject);
                if (TextUtils.equals(b85Var.f, jSONObject.optString("id"))) {
                    b85Var.e = true;
                    b85Var.j = 0;
                    b85Var.l = SystemClock.elapsedRealtime();
                    ul.r(b85Var.o);
                    ul.r(lw3Var);
                    ul.f3(lw3Var, 15000L);
                    b85Var.d("subscription acknowledged; requested transactions and account state");
                    return;
                }
                return;
            }
            if ("pong".equals(optString) && "heartbeat".equals(jSONObject.optString("id"))) {
                b85Var.d("received pong");
                b85Var.l = SystemClock.elapsedRealtime();
                return;
            }
            if (!b85Var.e) {
                b85Var.d("ignoring message before subscription; type=" + jSONObject.optString(TeXSymbolParser.TYPE_ATTR) + ", status=" + optString);
                return;
            }
            String optString2 = jSONObject.optString(TeXSymbolParser.TYPE_ATTR);
            if (!"account_state_change".equals(optString2) || c.b(str, jSONObject.optString("account"))) {
                if (!"transactions".equals(optString2) && !"account_state_change".equals(optString2) && !"trace_invalidated".equals(optString2)) {
                    b85Var.d("ignoring message; type=" + optString2 + ", status=" + optString);
                    return;
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("transactions");
                JSONObject optJSONObject = jSONObject.optJSONObject("state");
                StringBuilder p = er8.p("event type=", optString2, ", finality=");
                p.append(jSONObject.optString("finality"));
                p.append(", trace=");
                p.append(jSONObject.optString("trace_external_hash_norm"));
                p.append(optJSONArray2 == null ? "" : ", transactions=" + optJSONArray2.length());
                p.append(optJSONObject != null ? ", balance=" + optJSONObject.optString("balance") : "");
                b85Var.d(p.toString());
                if (!"transactions".equals(optString2)) {
                    cVar.X(jSONObject);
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
                        cVar.X(jSONObject2);
                    } catch (JSONException unused) {
                        b85Var.d("could not filter streaming transactions");
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void e() {
        long C1;
        ai5 ai5Var = (ai5) this.c;
        String str = (String) this.d;
        ArrayList arrayList = (ArrayList) this.e;
        ai5Var.getClass();
        String lowerCase = str.trim().toLowerCase();
        int length = lowerCase.length();
        int i = this.b;
        byte b = 1;
        if (length == 0) {
            ul.e3(new ta5(ai5Var, i, new ArrayList(), b));
            return;
        }
        boolean z = 0;
        String S0 = fg6.D0().S0(lowerCase, true, false);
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
                C1 = ((TLRPC.ChatParticipant) tLObject).user_id;
            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                C1 = k97.C1(((TLRPC.ChannelParticipant) tLObject).peer);
            } else {
                i3++;
                z = 0;
            }
            TLRPC.User X1 = qh7.s1(ai5Var.x.a).X1(Long.valueOf(C1));
            if (!ijc.D(X1)) {
                String lowerCase2 = ijc.r(X1).toLowerCase();
                String S02 = fg6.D0().S0(lowerCase2, true, z);
                if (lowerCase2.equals(S02)) {
                    S02 = null;
                }
                int i4 = z;
                int i5 = i4;
                while (true) {
                    if (i4 < i2) {
                        String str2 = strArr[i4];
                        if (lowerCase2.startsWith(str2) || to9.t(" ", str2, lowerCase2) || (S02 != null && (S02.startsWith(str2) || to9.t(" ", str2, S02)))) {
                            i5 = 1;
                        } else {
                            String p = ijc.p(X1);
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
            z = 0;
        }
        ul.e3(new ta5(ai5Var, i, arrayList2, b));
    }

    private final void f() {
        nj5 nj5Var = (nj5) this.c;
        TLObject tLObject = (TLObject) this.e;
        String str = (String) this.d;
        int i = nj5Var.Q;
        ArrayList arrayList = nj5Var.R;
        if (this.b == nj5Var.W) {
            boolean isEmpty = arrayList.isEmpty();
            nj5Var.V = false;
            if (tLObject instanceof TLRPC.messages_Messages) {
                TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                if (messages_messages instanceof TLRPC.TL_messages_messages) {
                    nj5Var.Z = ((TLRPC.TL_messages_messages) messages_messages).messages.size();
                } else if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                    nj5Var.Z = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
                }
                nj5Var.c0 = messages_messages.next_rate;
                qh7.s1(i).k4(messages_messages.users, false);
                qh7.s1(i).d4(messages_messages.chats, false);
                for (int i2 = 0; i2 < messages_messages.messages.size(); i2++) {
                    k97 k97Var = new k97(i, messages_messages.messages.get(i2), false, true);
                    k97Var.L5(str, true);
                    arrayList.add(k97Var);
                }
                nj5Var.Y = arrayList.size() >= nj5Var.Z;
                nj5Var.X();
            } else {
                nj5Var.Y = true;
                nj5Var.Z = arrayList.size();
            }
            nj5Var.O(true);
            if (isEmpty) {
                ((h4a) nj5Var).f0.w0.g1(0, 0);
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
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r14v18, types: [int, short] */
    /* JADX WARN: Type inference failed for: r14v21, types: [int, short] */
    /* JADX WARN: Type inference failed for: r14v24, types: [int, short] */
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
        ts1 ts1Var;
        TLRPC.Document document;
        byte b = 5;
        byte b2 = 8;
        int i4 = 2;
        TLRPC.UserFull userFull = null;
        r11 = null;
        TLRPC.EncryptedChat encryptedChat = null;
        byte b3 = 1;
        ?? r13 = 0;
        switch (this.a) {
            case 0:
                yw6 yw6Var = (yw6) this.c;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i5 = this.b;
                if (tL_error == null) {
                    TLRPC.TL_messages_archivedStickers tL_messages_archivedStickers = (TLRPC.TL_messages_archivedStickers) tLObject;
                    yw6Var.c0[i5] = tL_messages_archivedStickers.count;
                    qh7.s1(yw6Var.currentAccount).Z3.edit().putInt(to9.k(i5, "archivedStickersCount"), tL_messages_archivedStickers.count).commit();
                    yw6Var.getNotificationCenter().k(91, Integer.valueOf(i5));
                    return;
                }
                return;
            case 1:
                qh7 qh7Var = (qh7) this.c;
                TLRPC.UserFull userFull2 = (TLRPC.UserFull) this.d;
                TLRPC.User user = (TLRPC.User) this.e;
                int i6 = this.b;
                LongSparseIntArray longSparseIntArray = qh7Var.z0;
                qh7Var.G4(userFull2.user.id, userFull2.settings);
                long j = user.id;
                TLRPC.PeerNotifySettings peerNotifySettings = userFull2.notify_settings;
                lw7 lw7Var = qh7Var.getNotificationsController().h0;
                lw7Var.getClass();
                if (peerNotifySettings != null) {
                    Utilities.e.b(new q40((Object) lw7Var, j, 0L, (Object) peerNotifySettings, (byte) 12));
                }
                TL_bots.BotInfo botInfo2 = userFull2.bot_info;
                if (botInfo2 instanceof TL_bots.TL_botInfo) {
                    botInfo2.user_id = user.id;
                    qh7Var.getMediaDataController().H1(user.id, userFull2.bot_info);
                }
                int indexOfKey = longSparseIntArray.indexOfKey(user.id);
                if (userFull2.blocked) {
                    if (indexOfKey < 0) {
                        longSparseIntArray.put(user.id, 1);
                        qh7Var.getNotificationCenter().k(46, new Object[0]);
                    }
                } else if (indexOfKey >= 0) {
                    longSparseIntArray.removeAt(indexOfKey);
                    qh7Var.getNotificationCenter().k(46, new Object[0]);
                }
                qh7Var.d1.k(user.id, userFull2);
                long j2 = user.id;
                qm6 qm6Var = qh7Var.X4;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) qm6Var.f(j2);
                if (requirementToContact != null) {
                    TL_account.RequirementToContact q = ijc.q(userFull2);
                    if (!ijc.d(requirementToContact, q)) {
                        if (q == null) {
                            qm6Var.l(j2);
                        } else {
                            qm6Var.k(j2, q);
                        }
                        z = true;
                        qh7Var.l4.N(user.id);
                        x4b.v(qh7Var.currentAccount, false).N(userFull2);
                        qh7Var.j1.remove(Long.valueOf(user.id));
                        qh7Var.k1.put(user.id, System.currentTimeMillis());
                        str = user.first_name + user.last_name + ijc.p(user);
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(userFull2.user);
                        qh7Var.k4(arrayList, false);
                        qh7Var.getMessagesStorage().o1(arrayList, null, false, true);
                        if (str.equals(userFull2.user.first_name + userFull2.user.last_name + ijc.p(userFull2.user))) {
                            i = 2;
                            qh7Var.getNotificationCenter().k(2, 1);
                        } else {
                            i = 2;
                        }
                        userProfilePhoto = userFull2.user.photo;
                        if (userProfilePhoto != null && userProfilePhoto.has_video) {
                            qh7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                        }
                        botInfo = userFull2.bot_info;
                        if (botInfo instanceof TL_bots.TL_botInfo) {
                            i2 = 2;
                            i3 = 0;
                        } else {
                            botInfo.user_id = userFull2.id;
                            i3 = 0;
                            i2 = 2;
                            qh7Var.getNotificationCenter().k(69, userFull2.bot_info, Integer.valueOf(i6), Long.valueOf(user.id));
                        }
                        yt7 notificationCenter = qh7Var.getNotificationCenter();
                        Object[] objArr = new Object[i2];
                        objArr[i3] = Long.valueOf(user.id);
                        objArr[1] = userFull2;
                        notificationCenter.k(70, objArr);
                        if (z) {
                            qh7Var.getNotificationCenter().k(yt7.l3, new Object[i3]);
                        }
                        dialog = (TLRPC.Dialog) qh7Var.T.f(user.id);
                        if (dialog == null) {
                            if ((userFull2.flags & 2048) != 0) {
                                int i7 = dialog.folder_id;
                                int i8 = userFull2.folder_id;
                                if (i7 != i8) {
                                    dialog.folder_id = i8;
                                    qh7Var.i5(null);
                                    qh7Var.getNotificationCenter().k(3, new Object[0]);
                                }
                            }
                            if ((userFull2.flags & TLObject.FLAG_14) != 0) {
                                int i9 = dialog.ttl_period;
                                int i10 = userFull2.ttl_period;
                                if (i9 != i10) {
                                    dialog.ttl_period = i10;
                                    qh7Var.getNotificationCenter().k(3, new Object[0]);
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
                qh7Var.l4.N(user.id);
                x4b.v(qh7Var.currentAccount, false).N(userFull2);
                qh7Var.j1.remove(Long.valueOf(user.id));
                qh7Var.k1.put(user.id, System.currentTimeMillis());
                str = user.first_name + user.last_name + ijc.p(user);
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(userFull2.user);
                qh7Var.k4(arrayList2, false);
                qh7Var.getMessagesStorage().o1(arrayList2, null, false, true);
                if (str.equals(userFull2.user.first_name + userFull2.user.last_name + ijc.p(userFull2.user))) {
                }
                userProfilePhoto = userFull2.user.photo;
                if (userProfilePhoto != null) {
                    qh7Var.getNotificationCenter().k(i, Integer.valueOf(i));
                }
                botInfo = userFull2.bot_info;
                if (botInfo instanceof TL_bots.TL_botInfo) {
                }
                yt7 notificationCenter2 = qh7Var.getNotificationCenter();
                Object[] objArr2 = new Object[i2];
                objArr2[i3] = Long.valueOf(user.id);
                objArr2[1] = userFull2;
                notificationCenter2.k(70, objArr2);
                if (z) {
                }
                dialog = (TLRPC.Dialog) qh7Var.T.f(user.id);
                if (dialog == null) {
                }
            case 2:
                ActionBarLayout actionBarLayout = (ActionBarLayout) this.c;
                int i11 = this.b;
                ep5 ep5Var = (ep5) this.d;
                Runnable runnable = (Runnable) this.e;
                Drawable drawable = ActionBarLayout.w1;
                dp5 dp5Var = actionBarLayout.e0;
                boolean z2 = false;
                int i12 = 0;
                while (i12 < i11) {
                    if (i12 == 0) {
                        eVar = actionBarLayout.getLastFragment();
                    } else {
                        if ((actionBarLayout.h || actionBarLayout.b0) && actionBarLayout.V0.size() > 1) {
                            eVar = (e) iq1.o(i4, actionBarLayout.V0);
                        }
                        i12++;
                        i4 = 2;
                        r13 = 0;
                        z2 = z2;
                    }
                    if (eVar != null) {
                        if (ep5Var.m != null) {
                            if (actionBarLayout.f0 == null) {
                                j87 j87Var = new j87(r13, true, r13, dp5Var);
                                actionBarLayout.f0 = j87Var;
                                j87Var.L = true;
                                j87 j87Var2 = new j87(1, true, r13, dp5Var);
                                actionBarLayout.g0 = j87Var2;
                                j87Var2.L = true;
                            }
                            ew1 ew1Var = ep5Var.m;
                            SparseIntArray sparseIntArray = (SparseIntArray) dp5Var.b;
                            sparseIntArray.clear();
                            int[] iArr2 = (int[]) dp5Var.c;
                            int length = iArr2.length;
                            for (int i13 = r13; i13 < length; i13++) {
                                int i14 = iArr2[i13];
                                sparseIntArray.put(i14, ew1Var.a(i14, r13));
                            }
                        }
                        ArrayList<swb> themeDescriptions = eVar.getThemeDescriptions();
                        actionBarLayout.c(themeDescriptions);
                        Dialog dialog2 = eVar.visibleDialog;
                        if (dialog2 instanceof qy0) {
                            actionBarLayout.c(((qy0) dialog2).P());
                        } else if (dialog2 instanceof cz) {
                            actionBarLayout.c(((cz) dialog2).h());
                        }
                        if (i12 == 0) {
                            if (ep5Var.h != null) {
                                ew1 ew1Var2 = ep5Var.m;
                                if (ew1Var2 != null) {
                                    actionBarLayout.f0(ew1Var2);
                                }
                                ep5Var.h.run();
                            }
                            ew1 ew1Var3 = ep5Var.m;
                            actionBarLayout.p0 = r13;
                            actionBarLayout.q0 = ew1Var3;
                            int[] iArr3 = actionBarLayout.l0;
                            if (iArr3 != null) {
                                try {
                                    try {
                                        int min = Math.min(svb.f5, iArr3.length);
                                        int[] iArr4 = actionBarLayout.m0;
                                        if (iArr4 == null || iArr4.length < min) {
                                            actionBarLayout.m0 = new int[min];
                                            actionBarLayout.n0 = new int[min];
                                            actionBarLayout.o0 = new int[min];
                                        }
                                        for (int i15 = r13; i15 < min; i15++) {
                                            int j3 = ew1Var3 != null ? ew1Var3.j(i15) : svb.x0(null, i15, true);
                                            int i16 = actionBarLayout.l0[i15];
                                            if (j3 != i16 && ActionBarLayout.x(i15, i16, j3)) {
                                                int[] iArr5 = actionBarLayout.m0;
                                                int i17 = actionBarLayout.p0;
                                                iArr5[i17] = i15;
                                                actionBarLayout.n0[i17] = actionBarLayout.l0[i15];
                                                actionBarLayout.o0[i17] = j3;
                                                actionBarLayout.p0 = i17 + 1;
                                            }
                                        }
                                        iArr = null;
                                    } catch (Exception e) {
                                        if4.g(e, true);
                                        actionBarLayout.p0 = 0;
                                        iArr = null;
                                    }
                                    actionBarLayout.l0 = iArr;
                                } catch (Throwable th) {
                                    actionBarLayout.l0 = null;
                                    throw th;
                                }
                            }
                        }
                        actionBarLayout.a(themeDescriptions);
                        Dialog dialog3 = eVar.visibleDialog;
                        if (dialog3 instanceof qy0) {
                            actionBarLayout.a(((qy0) dialog3).P());
                        } else if (dialog3 instanceof cz) {
                            actionBarLayout.a(((cz) dialog3).h());
                        }
                        z2 = true;
                    }
                    i12++;
                    i4 = 2;
                    r13 = 0;
                    z2 = z2;
                }
                if (z2) {
                    if (!ep5Var.e) {
                        int size = actionBarLayout.V0.size() - ((actionBarLayout.h || actionBarLayout.b0) ? 2 : 1);
                        for (int i18 = 0; i18 < size; i18++) {
                            e eVar2 = (e) actionBarLayout.V0.get(i18);
                            eVar2.clearViews();
                            eVar2.setParentLayout(actionBarLayout);
                        }
                    }
                    if (ep5Var.d) {
                        actionBarLayout.setThemeAnimationValue(1.0f);
                        actionBarLayout.i0.clear();
                        actionBarLayout.c0.clear();
                        actionBarLayout.d0.clear();
                        actionBarLayout.k0.clear();
                        actionBarLayout.p0 = 0;
                        actionBarLayout.q0 = null;
                        actionBarLayout.l0 = null;
                        actionBarLayout.j0 = null;
                        actionBarLayout.h0 = null;
                        yv1 yv1Var = ep5Var.j;
                        if (yv1Var != null) {
                            yv1Var.run();
                        }
                        if (runnable != null) {
                            runnable.run();
                            return;
                        }
                        return;
                    }
                    int i19 = svb.a;
                    svb.km = new SparseIntArray();
                    actionBarLayout.setThemeAnimationValue(0.0f);
                    yv1 yv1Var2 = ep5Var.i;
                    if (yv1Var2 != null) {
                        yv1Var2.run();
                    }
                    bw1 bw1Var = ep5Var.k;
                    actionBarLayout.h0 = bw1Var;
                    if (bw1Var != null) {
                        ew1 ew1Var4 = bw1Var.a;
                        ew1Var4.G.A0.invalidate();
                        ew1Var4.t.K = 0.0f;
                        ew1Var4.u.K = 0.0f;
                        ew1Var4.u(0.0f);
                    }
                    actionBarLayout.s0.d();
                    AnimatorSet animatorSet = new AnimatorSet();
                    actionBarLayout.r0 = animatorSet;
                    animatorSet.addListener(new v5(actionBarLayout, ep5Var, b3));
                    actionBarLayout.r0.playTogether(ObjectAnimator.ofFloat(actionBarLayout, "themeAnimationValue", 0.0f, 1.0f));
                    actionBarLayout.r0.setDuration(ep5Var.l);
                    actionBarLayout.r0.start();
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                wu wuVar = (wu) this.c;
                int i20 = this.b;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) this.d;
                TLRPC.TL_channels_joinChannel tL_channels_joinChannel = (TLRPC.TL_channels_joinChannel) this.e;
                wuVar.a(0, false);
                xj.c0(i20, tL_error2, null, tL_channels_joinChannel, Boolean.TRUE);
                return;
            case 4:
                o oVar = (o) this.c;
                int i21 = this.b;
                ArrayList arrayList3 = (ArrayList) this.d;
                String str2 = (String) this.e;
                if (i21 == oVar.Y0) {
                    oVar.b0(true);
                    oVar.F = arrayList3;
                    oVar.G = str2;
                    oVar.v0[0].c.E.clear();
                    oVar.v0[0].b.m1();
                    oVar.U(0);
                    return;
                }
                return;
            case 5:
                nh6 nh6Var = (nh6) this.c;
                int i22 = this.b;
                String str3 = (String) this.d;
                ArrayList arrayList4 = (ArrayList) this.e;
                ArrayList arrayList5 = nh6Var.f;
                if (i22 == nh6Var.s) {
                    nh6Var.w = false;
                    nh6Var.h = str3;
                    arrayList5.clear();
                    arrayList5.addAll(arrayList4);
                    qh0 qh0Var = nh6Var.n;
                    if (qh0Var != null) {
                        qh0Var.b();
                    }
                    nh6Var.f();
                    return;
                }
                return;
            case 6:
                ul.e3(new rw6(this.c, this.e, (Object) gk7.a0(this.b).k0((ArrayList) this.d), (byte) 19));
                return;
            case 7:
                ul.e3(new rw6((Object) gk7.a0(this.b).k0((ArrayList) this.c), this.d, this.e, (byte) 24));
                return;
            case 8:
                uw0 uw0Var = (uw0) this.c;
                int i23 = this.b;
                qw0 qw0Var = (qw0) this.d;
                sw0 sw0Var = (sw0) this.e;
                vea.B(uw0Var.N).q0(tea.g(uic.h(uw0Var.N).f(), uw0Var.V.id, null, null, null, null, true, 0, 0));
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("status", "sent");
                    uw0.t(i23, qw0Var, sw0Var, "phone_requested", jSONObject);
                    return;
                } catch (Exception e2) {
                    if4.g(e2, true);
                    return;
                }
            case 9:
                ia1 ia1Var = (ia1) this.c;
                TLObject tLObject2 = (TLObject) this.e;
                int i24 = this.b;
                TLRPC.User user2 = (TLRPC.User) this.d;
                if (tLObject2 instanceof TLRPC.TL_users_userFull) {
                    TLRPC.TL_users_userFull tL_users_userFull = (TLRPC.TL_users_userFull) tLObject2;
                    qh7.s1(i24).k4(tL_users_userFull.users, false);
                    qh7.s1(i24).d4(tL_users_userFull.chats, false);
                    userFull = tL_users_userFull.full_user;
                }
                TLRPC.UserFull userFull3 = userFull;
                xsc.m(user2, false, userFull3 != null && userFull3.video_calls_available, ia1Var.getParentActivity(), userFull3, k5.a(i24));
                return;
            case 10:
                ((CameraView) this.c).lambda$createCamera$9(this.b, (CameraSession) this.d, (CameraView.CameraGLThread) this.e);
                return;
            case 11:
                gw1 gw1Var = (gw1) this.c;
                gw1Var.getNotificationCenter().k(59, Long.valueOf(gw1Var.l6), (ArrayList) this.d, Boolean.TRUE, (ArrayList) this.e, null, 0, Integer.valueOf(this.b), Boolean.valueOf(gw1Var.g5));
                gw1Var.P3 = null;
                return;
            case 12:
                gw1 gw1Var2 = (gw1) this.c;
                boolean[] zArr = (boolean[]) this.d;
                int i25 = this.b;
                gw1 gw1Var3 = (gw1) this.e;
                gw1Var2.getClass();
                if (zArr[0] || i25 != gw1Var2.md || !gw1Var2.U3 || gw1Var2.isFinishing()) {
                    return;
                }
                zArr[0] = true;
                ul.f3(new no1(gw1Var2, (byte) 25), 200L);
                gw1Var2.presentFragment(gw1Var3);
                if (!gw1Var2.X7() || gw1Var3.hideKeyboardOnShow() || (ts1Var = gw1Var3.a0) == null || ts1Var.getEditField() == null) {
                    return;
                }
                gw1Var3.a0.getEditField().requestFocus();
                return;
            case 13:
                gw1 gw1Var4 = (gw1) this.c;
                gk7 gk7Var = (gk7) this.d;
                int i26 = this.b;
                CountDownLatch countDownLatch = (CountDownLatch) this.e;
                long j4 = i26;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    gk7Var.V(String.valueOf(j4), arrayList6, null);
                    if (!arrayList6.isEmpty()) {
                        encryptedChat = (TLRPC.EncryptedChat) arrayList6.get(0);
                    }
                } catch (Exception e3) {
                    gk7Var.p(e3, true);
                }
                gw1Var4.h = encryptedChat;
                countDownLatch.countDown();
                return;
            case 14:
                k42 k42Var = (k42) this.c;
                int i27 = this.b;
                ArrayList arrayList7 = (ArrayList) this.d;
                ArrayList arrayList8 = (ArrayList) this.e;
                o42 o42Var = k42Var.n;
                xu xuVar = o42Var.L;
                if (i27 == k42Var.h) {
                    if (i27 != -1) {
                        ie9 adapter = xuVar.getAdapter();
                        k42 k42Var2 = o42Var.R;
                        if (adapter != k42Var2) {
                            xuVar.setAdapter(k42Var2);
                        }
                    }
                    k42Var.d = arrayList7;
                    k42Var.e = arrayList8;
                    k42Var.f();
                    return;
                }
                return;
            case 15:
                t72 t72Var = (t72) this.c;
                s72 s72Var = (s72) this.d;
                ct6 ct6Var = (ct6) this.e;
                int i28 = this.b;
                u72 u72Var = t72Var.Q;
                ValueAnimator valueAnimator = u72Var.a0;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                u72Var.V = null;
                t72Var.H = 0.0f;
                t72Var.f(s72Var, ct6Var, i28);
                t72Var.j();
                t72Var.i(u72Var.e0, false);
                return;
            case 16:
                xj.D(((sy5) this.c).e, (nvb) this.d, new kh(this.b, (be2) this.e, b));
                return;
            case 17:
                nx2 nx2Var = (nx2) this.c;
                TLRPC.TL_error tL_error3 = (TLRPC.TL_error) this.d;
                TLObject tLObject3 = (TLObject) this.e;
                int i29 = this.b;
                int[] iArr6 = nx2Var.J;
                if (tL_error3 == null) {
                    TL_account.privacyRules privacyrules = (TL_account.privacyRules) tLObject3;
                    nx2Var.getMessagesController().k4(privacyrules.users, false);
                    nx2Var.getMessagesController().d4(privacyrules.chats, false);
                    switch (i29) {
                        case 0:
                            nx2Var.K = privacyrules.rules;
                            break;
                        case 1:
                            nx2Var.L = privacyrules.rules;
                            break;
                        case 2:
                            nx2Var.M = privacyrules.rules;
                            break;
                        case 3:
                            nx2Var.N = privacyrules.rules;
                            break;
                        case 4:
                            nx2Var.O = privacyrules.rules;
                            break;
                        case 5:
                            nx2Var.R = privacyrules.rules;
                            break;
                        case 6:
                            nx2Var.S = privacyrules.rules;
                            break;
                        case 7:
                        case 10:
                        default:
                            nx2Var.T = privacyrules.rules;
                            break;
                        case 8:
                            nx2Var.U = privacyrules.rules;
                            break;
                        case 9:
                            nx2Var.P = privacyrules.rules;
                            break;
                        case 11:
                            nx2Var.V = privacyrules.rules;
                            break;
                        case 12:
                            nx2Var.W = privacyrules.rules;
                            break;
                        case 13:
                            nx2Var.X = privacyrules.rules;
                            break;
                        case 14:
                            nx2Var.Q = privacyrules.rules;
                            break;
                    }
                    iArr6[i29] = 2;
                } else {
                    iArr6[i29] = 0;
                }
                nx2Var.getNotificationCenter().k(50, new Object[0]);
                return;
            case 18:
                ty2 ty2Var = (ty2) this.c;
                ce9 ce9Var = (ce9) this.d;
                int i30 = this.b;
                nvb nvbVar = (nvb) this.e;
                if (ty2Var.j != null) {
                    ce9Var.setOnItemClickListener((qd9) null);
                    ce9Var.requestDisallowInterceptTouchEvent(true);
                    ty2Var.j = null;
                    ty2Var.m(ul.X(ce9Var.getContext()));
                    ty2Var.i = false;
                    View view = ty2Var.h;
                    if (view instanceof nab) {
                        nab nabVar = (nab) view;
                        TLRPC.Document sticker = nabVar.getSticker();
                        oea stickerPath = nabVar.getStickerPath();
                        String V = k97.V(nabVar.getSticker(), null, Integer.valueOf(ty2Var.r));
                        ry2 ry2Var = ty2Var.l;
                        ty2Var.j(sticker, stickerPath, V, ry2Var != null ? ry2Var.D(false) : null, null, i30, nabVar.E, nabVar.getParentObject(), ty2Var.c0, 0);
                        nabVar.setScaled(true);
                    } else if (view instanceof kab) {
                        kab kabVar = (kab) view;
                        TLRPC.Document sticker2 = kabVar.getSticker();
                        ry2 ry2Var2 = ty2Var.l;
                        ty2Var.j(sticker2, null, null, ry2Var2 != null ? ry2Var2.D(false) : null, null, i30, false, kabVar.getParentObject(), nvbVar, 0);
                        kabVar.setScaled(true);
                        ty2Var.i = kabVar.h;
                    } else if (view instanceof xy2) {
                        xy2 xy2Var = (xy2) view;
                        TLRPC.Document document2 = xy2Var.getDocument();
                        ry2 ry2Var3 = ty2Var.l;
                        ty2Var.j(document2, null, null, ry2Var3 != null ? ry2Var3.D(true) : null, xy2Var.getBotInlineResult(), i30, false, xy2Var.getBotInlineResult() != null ? xy2Var.getInlineBot() : xy2Var.getParentObject(), nvbVar, 0);
                        if (i30 != 1 || ty2Var.m) {
                            xy2Var.setScaled(true);
                        }
                    } else if (view instanceof m04) {
                        TLRPC.Document document3 = ((m04) view).getDocument();
                        if (document3 == null) {
                            return;
                        } else {
                            ty2Var.j(document3, null, k97.V(document3, null, Integer.valueOf(ty2Var.r)), null, null, i30, false, null, nvbVar, 0);
                        }
                    } else if (view instanceof f44) {
                        um span = ((f44) view).getSpan();
                        if (span != null) {
                            TLRPC.Document document4 = span.document;
                            if (document4 == null) {
                                document4 = jm.e(ty2Var.r, span.getDocumentId());
                            }
                            document = document4;
                        } else {
                            document = null;
                        }
                        if (document == null) {
                            return;
                        } else {
                            ty2Var.j(document, null, k97.V(document, null, Integer.valueOf(ty2Var.r)), null, null, i30, false, null, nvbVar, 0);
                        }
                    } else {
                        if (!(view instanceof qmb)) {
                            return;
                        }
                        Drawable drawable2 = ((qmb) view).b;
                        TLRPC.Document document5 = drawable2 instanceof jm ? ((jm) drawable2).e : null;
                        if (document5 == null) {
                            return;
                        } else {
                            ty2Var.j(document5, null, k97.V(document5, null, Integer.valueOf(ty2Var.r)), null, null, i30, false, null, nvbVar, 0);
                        }
                    }
                    try {
                        ty2Var.h.performHapticFeedback(0, 2);
                    } catch (Exception unused) {
                    }
                    ry2 ry2Var4 = ty2Var.l;
                    if (ry2Var4 != null) {
                        ry2Var4.q();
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
                    ul.r(runnable2);
                    runnableArr[0] = null;
                }
                if (iArr8[0] >= 0) {
                    ConnectionsManager.getInstance(i31).cancelRequest(iArr8[0], true);
                    iArr8[0] = -1;
                    return;
                }
                return;
            case 20:
                wn3 wn3Var = (wn3) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i32 = this.b;
                w95 w95Var = (w95) this.e;
                ArrayList arrayList10 = wn3Var.L;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                if (elapsedRealtime - wn3Var.o0 >= 300) {
                    wn3Var.o0 = elapsedRealtime;
                    int size2 = arrayList10.size();
                    int size3 = arrayList9.size();
                    int i33 = (arrayList9.isEmpty() && arrayList10.isEmpty()) ? 0 : size3 + size2;
                    int min2 = Math.min(3, size3) + size2;
                    int b4 = wn3Var.b();
                    boolean z3 = wn3Var.H0;
                    boolean z4 = b4 > ((z3 ? min2 : i33) + i32) + 1;
                    ee3 ee3Var = wn3Var.j0;
                    if (ee3Var != null) {
                        ee3Var.c = (int) (z4 ? 45L : 200L);
                        ee3Var.d = (int) (z4 ? 80L : 200L);
                        ee3Var.l = (int) (z4 ? 270L : 0L);
                    }
                    wn3Var.H0 = !z3;
                    w95Var.setRightTextMargin(16);
                    String M0 = fg6.M0(wn3Var.H0 ? 2131745012 : 2131745013, null);
                    boolean z5 = wn3Var.H0;
                    gj gjVar = w95Var.b;
                    gjVar.c(M0, true, z5);
                    gjVar.setVisibility(0);
                    wn3Var.p0 = null;
                    View view2 = (View) w95Var.getParent();
                    if (view2 instanceof RecyclerView) {
                        RecyclerView recyclerView = (RecyclerView) view2;
                        int i34 = (!wn3Var.H0 ? i32 + min2 : i33 + i32) + 1;
                        int i35 = 0;
                        while (true) {
                            if (i35 < recyclerView.getChildCount()) {
                                View childAt = recyclerView.getChildAt(i35);
                                if (RecyclerView.S(childAt) == i34) {
                                    wn3Var.p0 = childAt;
                                } else {
                                    i35++;
                                }
                            }
                        }
                    }
                    int i36 = i32 + min2;
                    int i37 = i36 + 1;
                    int max = Math.max(0, size3 - 3);
                    if (wn3Var.H0) {
                        wn3Var.q(i37, max);
                        if (z4) {
                            ul.f3(new kn3(wn3Var, i36, 0 == true ? (byte) 1 : (byte) 0), 350L);
                        } else {
                            wn3Var.g(i36);
                        }
                    } else {
                        wn3Var.g(i36);
                        wn3Var.p(i37, max);
                    }
                    aj3 aj3Var = wn3Var.q0;
                    if (aj3Var != null) {
                        ul.r(aj3Var);
                    }
                    if (!z4) {
                        wn3Var.n0 = false;
                        return;
                    }
                    wn3Var.n0 = true;
                    aj3 aj3Var2 = new aj3(wn3Var, view2, b2);
                    wn3Var.q0 = aj3Var2;
                    ul.f3(aj3Var2, 400L);
                    return;
                }
                return;
            case 21:
                j4a j4aVar = (j4a) this.c;
                int i38 = this.b;
                TLObject tLObject4 = (TLObject) this.e;
                String str4 = (String) this.d;
                int i39 = j4aVar.t0;
                if (i38 == j4aVar.e0 && (tLObject4 instanceof TLRPC.messages_Messages)) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject4;
                    j4aVar.w = messages_messages instanceof TLRPC.TL_messages_messages ? ((TLRPC.TL_messages_messages) messages_messages).messages.size() : messages_messages instanceof TLRPC.TL_messages_messagesSlice ? ((TLRPC.TL_messages_messagesSlice) messages_messages).count : 0;
                    j4aVar.x = messages_messages.next_rate;
                    j4aVar.E = str4;
                    qh7.s1(i39).k4(messages_messages.users, false);
                    qh7.s1(i39).d4(messages_messages.chats, false);
                    for (int i40 = 0; i40 < messages_messages.messages.size(); i40++) {
                        j4aVar.y.add(new k97(i39, messages_messages.messages.get(i40), false, true));
                    }
                    gl3 gl3Var = j4aVar.V;
                    if (gl3Var != null) {
                        gl3Var.d(j4aVar.E0 > 0, true);
                    }
                    j4aVar.f();
                    return;
                }
                return;
            case 22:
                DictationLid.d(this.b, (rp3) this.d, (String) this.e, (byte[]) this.c);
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
                xl3 xl3Var = (xl3) this.e;
                String str5 = LaunchActivity.C1;
                yt7.f(i41).k(4, new Object[0]);
                Bundle bundle = new Bundle();
                bundle.putBoolean("scrollToTopOnResume", true);
                bundle.putLong("chat_id", chat.id);
                if (qh7.s1(launchActivity.P).C(bundle, xl3Var, null, null)) {
                    launchActivity.u0(new gw1(bundle), true, false);
                    return;
                }
                return;
        }
    }

    public /* synthetic */ vt6(be9 be9Var, int i, TLObject tLObject, String str, byte b) {
        this.a = b;
        this.c = be9Var;
        this.b = i;
        this.e = tLObject;
        this.d = str;
    }

    public /* synthetic */ vt6(Object obj, int i, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ vt6(Object obj, Object obj2, int i, Object obj3, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    public /* synthetic */ vt6(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.e = obj3;
        this.b = i;
    }

    public /* synthetic */ vt6(e eVar, TLObject tLObject, int i, Object obj, byte b) {
        this.a = b;
        this.c = eVar;
        this.e = tLObject;
        this.b = i;
        this.d = obj;
    }
}

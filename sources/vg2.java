// default package

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.LongSparseArray;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.ResultCallback;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vg2 extends ug0 {
    public static volatile ar3 s = new ar3("chatThemeQueue");
    public static final vg2[] w = new vg2[4];
    public final HashMap a;
    public ArrayList b;
    public volatile long c;
    public volatile long d;
    public final HashMap e;
    public final ug2 f;
    public final LongSparseArray h;
    public final HashMap n;
    public final HashMap r;

    public vg2(int i) {
        super(i);
        this.a = new HashMap();
        this.e = new HashMap();
        this.f = new ug2();
        this.h = new LongSparseArray();
        this.n = new HashMap();
        this.r = new HashMap();
        i();
    }

    public static vg2 e(int i) {
        vg2 vg2Var;
        vg2[] vg2VarArr = w;
        vg2 vg2Var2 = vg2VarArr[i];
        if (vg2Var2 != null) {
            return vg2Var2;
        }
        synchronized (vg2.class) {
            vg2Var = vg2VarArr[i];
            if (vg2Var == null) {
                vg2Var = new vg2(i);
                vg2VarArr[i] = vg2Var;
            }
        }
        return vg2Var;
    }

    public static String h(TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            return null;
        }
        TLRPC.WallPaperSettings wallPaperSettings = wallPaper.settings;
        return (wallPaperSettings == null || TextUtils.isEmpty(wallPaperSettings.emoticon)) ? "" : wallPaper.settings.emoticon;
    }

    public static void l(String str) {
        new ImageReceiver(null).d0(sr5.b(yw6.d0(uic.t0).V(str)), "50_50", null, null, null, 0);
        yx3.k(str);
    }

    public static boolean t(TLRPC.WallPaper wallPaper, TLRPC.WallPaper wallPaper2) {
        if (wallPaper == null && wallPaper2 == null) {
            return true;
        }
        if ((wallPaper instanceof TLRPC.TL_wallPaper) && (wallPaper2 instanceof TLRPC.TL_wallPaper)) {
            return wallPaper.id == wallPaper2.id;
        }
        if ((wallPaper instanceof TLRPC.TL_wallPaperNoFile) && (wallPaper2 instanceof TLRPC.TL_wallPaperNoFile)) {
            if (wallPaper.settings != null && wallPaper2.settings != null) {
                return TextUtils.equals(h(wallPaper), h(wallPaper2));
            }
            if (wallPaper.id == wallPaper2.id) {
                return true;
            }
        }
        return false;
    }

    public final void a(long j, boolean z, boolean z2) {
        TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
        int i = this.currentAccount;
        byte b = 0;
        if (j >= 0) {
            tL_messages_setChatWallPaper.peer = qh7.n1(qh7.s1(i).X1(Long.valueOf(j)));
            tL_messages_setChatWallPaper.revert = z2;
            if (!z2) {
                TLRPC.UserFull Y1 = getMessagesController().Y1(j);
                if (Y1 != null) {
                    Y1.wallpaper = null;
                    Y1.flags &= -16777217;
                    getMessagesStorage().m2(Y1, false);
                }
                p(j, null);
                if (z) {
                    yt7.f(this.currentAccount).k(yt7.G0, Long.valueOf(j), Y1);
                }
            }
        } else {
            long j2 = -j;
            tL_messages_setChatWallPaper.peer = qh7.l1(qh7.s1(i).M0(Long.valueOf(j2)));
            TLRPC.ChatFull N0 = getMessagesController().N0(j2);
            if (N0 != null) {
                N0.wallpaper = null;
                N0.flags2 &= -129;
                getMessagesStorage().Q1(N0, false);
            }
            p(j, null);
            if (z) {
                yt7 f = yt7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(yt7.V, N0, 0, bool, bool);
            }
        }
        getConnectionsManager().sendRequest(tL_messages_setChatWallPaper, new sg2(b));
    }

    public final ArrayList b() {
        SharedPreferences f = f();
        int i = f.getInt("count", 0);
        ArrayList arrayList = new ArrayList(i);
        for (int i2 = 0; i2 < i; i2++) {
            SerializedData serializedData = new SerializedData(Utilities.v(f.getString("theme_" + i2, "")));
            try {
                TLRPC.TL_theme TLdeserialize = TLRPC.Theme.TLdeserialize(serializedData, serializedData.readInt32(true), true);
                if (TLdeserialize != null) {
                    arrayList.add(new m14(this.currentAccount, TLdeserialize));
                }
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        return arrayList;
    }

    public final TLRPC.WallPaper c(long j) {
        if (j >= 0) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(j);
            if (Y1 != null) {
                return Y1.wallpaper;
            }
        } else {
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null) {
                return N0.wallpaper;
            }
        }
        String string = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).getString("chatWallpaper_" + this.currentAccount + "_" + j, null);
        if (string != null) {
            SerializedData serializedData = new SerializedData(Utilities.v(string));
            try {
                return TLRPC.WallPaper.TLdeserialize(serializedData, serializedData.readInt32(true), true);
            } catch (Throwable th) {
                if4.g(th, true);
            }
        }
        return null;
    }

    public final ArrayList d(int i) {
        ArrayList arrayList;
        ArrayList arrayList2;
        boolean hasFlag = TLObject.hasFlag(i, 1);
        boolean hasFlag2 = TLObject.hasFlag(i, 2);
        boolean hasFlag3 = TLObject.hasFlag(i, 4);
        ArrayList arrayList3 = new ArrayList();
        if (hasFlag3 && (arrayList2 = (ArrayList) this.f.d) != null) {
            arrayList3.addAll(arrayList2);
        }
        if (hasFlag2 && (arrayList = this.b) != null) {
            arrayList3.addAll(arrayList);
        }
        int i2 = 0;
        if (hasFlag && (arrayList3.isEmpty() || !((m14) arrayList3.get(0)).a)) {
            m14 m14Var = new m14(this.currentAccount);
            m14Var.e = "❌";
            m14Var.c = vwb.d("❌");
            m14Var.d = TLRPC.ChatTheme.ofEmoticon("❌");
            m14Var.a = true;
            l14 l14Var = new l14();
            l14Var.a = m14.d(true);
            ArrayList arrayList4 = m14Var.f;
            arrayList4.add(l14Var);
            l14 l14Var2 = new l14();
            l14Var2.a = m14.d(false);
            arrayList4.add(l14Var2);
            arrayList3.add(0, m14Var);
        }
        int size = arrayList3.size();
        while (i2 < size) {
            Object obj = arrayList3.get(i2);
            i2++;
            ((m14) obj).k();
        }
        return arrayList3;
    }

    public final SharedPreferences f() {
        return iq1.m(new StringBuilder("chatthemeconfig_"), this.currentAccount, a.b, 0);
    }

    public final m14 g(vwb vwbVar) {
        if (vwbVar == null) {
            return null;
        }
        String str = vwbVar.b;
        if (!TextUtils.isEmpty(str)) {
            return (m14) this.e.get(str);
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m14 m14Var = (m14) obj;
            if (vwbVar.equals(m14Var.c)) {
                return m14Var;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i() {
        SharedPreferences f = f();
        this.c = 0L;
        this.d = 0L;
        long e = getUserConfig().e();
        if (e != 0 && f.getLong("userId", 0L) != e) {
            f.edit().clear().apply();
        }
        try {
            this.c = f.getLong("hash", 0L);
            this.d = f.getLong("lastReload", 0L);
        } catch (Exception e2) {
            if4.g(e2, true);
        }
        this.b = b();
        gk7 messagesStorage = getMessagesStorage();
        int i = 0;
        og2 og2Var = new og2(this, 0 == true ? 1 : 0);
        messagesStorage.getClass();
        messagesStorage.J(new od7(messagesStorage, og2Var, (byte) 16));
        l("❌");
        if (this.b.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            l(((m14) obj).e);
        }
    }

    public final void j(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m14 m14Var = (m14) obj;
            if (m14Var.h(z ? 1 : 0) != 0) {
                TLRPC.WallPaper j = m14Var.j(z ? 1 : 0);
                if (!((j == null || j.document == null) ? true : j.pattern ? x3d.b(ym5.c(v3d.b(j))).exists() : qbf.a(qbf.c(j.id)).exists())) {
                    m14Var.n(z ? 1 : 0, null);
                }
            }
        }
    }

    public final void k(boolean z) {
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            m14 m14Var = (m14) obj;
            long h = m14Var.h(z ? 1 : 0);
            if (h != 0 && !this.a.containsKey(Long.valueOf(h))) {
                m14Var.p(z ? 1 : 0, new gf1((Object) this, (byte) 24));
            }
        }
    }

    public final void m(TL_update.TL_updatePeerWallpaper tL_updatePeerWallpaper) {
        byte b = 0;
        if (!(tL_updatePeerWallpaper.peer instanceof TLRPC.TL_peerUser)) {
            TLRPC.ChatFull N0 = getMessagesController().N0(-ai3.n(tL_updatePeerWallpaper.peer));
            if (N0 == null || t(N0.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
                return;
            }
            long j = -N0.id;
            if ((tL_updatePeerWallpaper.flags & 1) != 0) {
                N0.wallpaper = tL_updatePeerWallpaper.wallpaper;
                N0.flags2 |= 128;
            } else {
                N0.wallpaper = null;
                N0.flags2 &= -129;
            }
            getMessagesStorage().Q1(N0, false);
            p(j, N0.wallpaper);
            ul.e3(new qg2(this, N0, b));
            return;
        }
        TLRPC.UserFull Y1 = getMessagesController().Y1(tL_updatePeerWallpaper.peer.user_id);
        if (Y1 == null || t(Y1.wallpaper, tL_updatePeerWallpaper.wallpaper)) {
            return;
        }
        long j2 = Y1.id;
        if ((tL_updatePeerWallpaper.flags & 1) != 0) {
            Y1.wallpaper_overridden = tL_updatePeerWallpaper.wallpaper_overridden;
            Y1.wallpaper = tL_updatePeerWallpaper.wallpaper;
            Y1.flags |= 16777216;
        } else {
            Y1.wallpaper_overridden = false;
            Y1.wallpaper = null;
            Y1.flags &= -16777217;
        }
        getMessagesStorage().m2(Y1, false);
        p(j2, Y1.wallpaper);
        ul.e3(new pg2((Object) this, j2, (Object) Y1, (byte) 0));
    }

    public final void n(TLRPC.ChatTheme chatTheme) {
        if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
            TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
            String str = tL_chatThemeUniqueGift.gift.slug;
            HashMap hashMap = this.e;
            if (hashMap.containsKey(str)) {
                return;
            }
            m14 m14Var = new m14(this.currentAccount, tL_chatThemeUniqueGift);
            m14Var.k();
            hashMap.put(tL_chatThemeUniqueGift.gift.slug, m14Var);
            gk7 messagesStorage = getMessagesStorage();
            messagesStorage.getClass();
            messagesStorage.J(new od7(messagesStorage, Collections.singletonList(chatTheme), (byte) 26));
        }
    }

    public final void o(ResultCallback resultCallback, boolean z) {
        if (this.c == 0 || this.d == 0) {
            i();
        }
        byte b = 0;
        boolean z2 = System.currentTimeMillis() - this.d > 7200000;
        ArrayList arrayList = this.b;
        if (arrayList == null || arrayList.isEmpty() || z2) {
            TL_account.getChatThemes getchatthemes = new TL_account.getChatThemes();
            getchatthemes.hash = this.c;
            ConnectionsManager connectionsManager = getConnectionsManager();
            ar3 ar3Var = s;
            Objects.requireNonNull(ar3Var);
            connectionsManager.sendRequestTyped(getchatthemes, new kg2(ar3Var, b), new ng2(this, resultCallback, z, b));
        }
        ArrayList arrayList2 = this.b;
        if (arrayList2 == null || arrayList2.isEmpty()) {
            return;
        }
        resultCallback.onComplete(d((z ? 1 : 0) | 2));
    }

    public final void p(long j, TLRPC.WallPaper wallPaper) {
        if (wallPaper == null) {
            a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().remove("chatWallpaper_" + this.currentAccount + "_" + j).apply();
            return;
        }
        if (wallPaper.document == null) {
            return;
        }
        SerializedData serializedData = new SerializedData(wallPaper.getObjectSize());
        wallPaper.serializeToStream(serializedData);
        String f = Utilities.f(serializedData.toByteArray());
        a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit().putString("chatWallpaper_" + this.currentAccount + "_" + j, f).apply();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(long j, vwb vwbVar, TLRPC.ChatTheme chatTheme, boolean z) {
        String str;
        String str2;
        TLRPC.Tl_inputChatThemeEmpty tl_inputChatThemeEmpty;
        LongSparseArray longSparseArray = this.h;
        if (vwb.a((vwb) longSparseArray.get(j), vwbVar)) {
            return;
        }
        if (vwbVar == null) {
            longSparseArray.delete(j);
            str = null;
        } else {
            longSparseArray.put(j, vwbVar);
            str = vwbVar.b;
        }
        r(j, str);
        if (j >= 0) {
            TLRPC.UserFull Y1 = getMessagesController().Y1(j);
            if (Y1 != null && (vwbVar == null || vwbVar.b() || chatTheme != null)) {
                Y1.theme = chatTheme;
                getMessagesStorage().m2(Y1, true);
            }
        } else {
            TLRPC.ChatFull N0 = getMessagesController().N0(-j);
            if (N0 != null) {
                N0.theme_emoticon = vwbVar != null ? vwbVar.a : null;
                getMessagesStorage().Q1(N0, true);
            }
        }
        SharedPreferences.Editor edit = a.b.getSharedPreferences("chatthemeconfig_emoji", 0).edit();
        String str3 = "chatTheme_" + this.currentAccount + "_" + j;
        if (vwbVar != null) {
            String str4 = vwbVar.a;
            String str5 = vwbVar.b;
            if (str5 != null) {
                str2 = "gift_".concat(str5);
            } else if (str4 != null) {
                str2 = "emoticon_".concat(str4);
            }
            edit.putString(str3, str2).apply();
            if (z) {
                return;
            }
            TLRPC.TL_messages_setChatTheme tL_messages_setChatTheme = new TLRPC.TL_messages_setChatTheme();
            if (vwbVar != null) {
                String str6 = vwbVar.a;
                if (TextUtils.isEmpty(str6)) {
                    String str7 = vwbVar.b;
                    if (!TextUtils.isEmpty(str7)) {
                        TLRPC.Tl_inputChatThemeUniqueGift tl_inputChatThemeUniqueGift = new TLRPC.Tl_inputChatThemeUniqueGift();
                        tl_inputChatThemeUniqueGift.slug = str7;
                        tl_inputChatThemeEmpty = tl_inputChatThemeUniqueGift;
                    }
                } else {
                    TLRPC.Tl_inputChatTheme tl_inputChatTheme = new TLRPC.Tl_inputChatTheme();
                    tl_inputChatTheme.emoticon = str6;
                    tl_inputChatThemeEmpty = tl_inputChatTheme;
                }
                tL_messages_setChatTheme.theme = tl_inputChatThemeEmpty;
                tL_messages_setChatTheme.peer = getMessagesController().j1(j);
                getConnectionsManager().sendRequestTyped(tL_messages_setChatTheme, null, new ga2(this, (byte) 2));
                return;
            }
            tl_inputChatThemeEmpty = new TLRPC.Tl_inputChatThemeEmpty();
            tL_messages_setChatTheme.theme = tl_inputChatThemeEmpty;
            tL_messages_setChatTheme.peer = getMessagesController().j1(j);
            getConnectionsManager().sendRequestTyped(tL_messages_setChatTheme, null, new ga2(this, (byte) 2));
            return;
        }
        str2 = null;
        edit.putString(str3, str2).apply();
        if (z) {
        }
    }

    public final void r(long j, String str) {
        boolean isEmpty = TextUtils.isEmpty(str);
        HashMap hashMap = this.r;
        HashMap hashMap2 = this.n;
        if (isEmpty) {
            String str2 = (String) hashMap2.remove(Long.valueOf(j));
            if (str2 != null) {
                hashMap.remove(str2);
                return;
            }
            return;
        }
        if (j == 0) {
            Long l = (Long) hashMap.remove(str);
            if (l != null) {
                hashMap2.remove(l);
                return;
            }
            return;
        }
        String str3 = (String) hashMap2.put(Long.valueOf(j), str);
        Long l2 = (Long) hashMap.put(str, Long.valueOf(j));
        if (str3 != null && !TextUtils.equals(str, str3)) {
            hashMap.remove(str3);
        }
        if (l2 == null || l2.longValue() == j) {
            return;
        }
        hashMap2.remove(l2);
    }

    public final int s(long j, String str, mvb mvbVar, k97 k97Var, uc ucVar) {
        boolean z;
        TLRPC.ChatFull N0;
        TLRPC.UserFull userFull;
        String str2;
        TLRPC.TL_messages_setChatWallPaper tL_messages_setChatWallPaper = new TLRPC.TL_messages_setChatWallPaper();
        int i = this.currentAccount;
        if (j >= 0) {
            tL_messages_setChatWallPaper.peer = qh7.n1(qh7.s1(i).X1(Long.valueOf(j)));
        } else {
            tL_messages_setChatWallPaper.peer = qh7.l1(qh7.s1(i).M0(Long.valueOf(-j)));
        }
        tL_messages_setChatWallPaper.for_both = mvbVar.o;
        if (k97Var == null || !(k97Var.k.action instanceof TLRPC.TL_messageActionSetChatWallPaper)) {
            tL_messages_setChatWallPaper.flags |= 1;
            tL_messages_setChatWallPaper.wallpaper = qh7.r1(mvbVar);
            z = true;
        } else {
            tL_messages_setChatWallPaper.flags |= 2;
            tL_messages_setChatWallPaper.id = k97Var.f1();
            int i2 = this.currentAccount;
            TLRPC.WallPaper wallPaper = null;
            if (j >= 0) {
                userFull = qh7.s1(i2).Y1(j);
                N0 = null;
            } else {
                N0 = qh7.s1(i2).N0(-j);
                userFull = null;
            }
            TLRPC.TL_messageActionSetChatWallPaper tL_messageActionSetChatWallPaper = (TLRPC.TL_messageActionSetChatWallPaper) k97Var.k.action;
            TLRPC.TL_wallPaper tL_wallPaper = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper2 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper.id = wallPaper2.id;
            tL_wallPaper.document = wallPaper2.document;
            TLRPC.TL_wallPaperSettings tL_wallPaperSettings = new TLRPC.TL_wallPaperSettings();
            tL_wallPaper.settings = tL_wallPaperSettings;
            tL_wallPaperSettings.intensity = (int) (mvbVar.k * 100.0f);
            tL_wallPaperSettings.motion = mvbVar.j;
            tL_wallPaperSettings.blur = mvbVar.i;
            tL_wallPaperSettings.background_color = mvbVar.d;
            tL_wallPaperSettings.second_background_color = mvbVar.e;
            tL_wallPaperSettings.third_background_color = mvbVar.f;
            tL_wallPaperSettings.fourth_background_color = mvbVar.g;
            tL_wallPaperSettings.rotation = mvbVar.h;
            tL_wallPaper.uploadingImage = str;
            if (userFull != null) {
                wallPaper = userFull.wallpaper;
            } else if (N0 != null) {
                wallPaper = N0.wallpaper;
            }
            if (wallPaper != null && (str2 = wallPaper.uploadingImage) != null && str2.equals(str)) {
                tL_wallPaper.stripedThumb = wallPaper.stripedThumb;
            }
            tL_wallPaper.settings.flags |= yt7.F1;
            TLRPC.TL_wallPaper tL_wallPaper2 = new TLRPC.TL_wallPaper();
            TLRPC.WallPaper wallPaper3 = tL_messageActionSetChatWallPaper.wallpaper;
            tL_wallPaper2.pattern = wallPaper3.pattern;
            tL_wallPaper2.id = wallPaper3.id;
            tL_wallPaper2.document = wallPaper3.document;
            int i3 = wallPaper3.flags;
            tL_wallPaper2.creator = wallPaper3.creator;
            tL_wallPaper2.dark = wallPaper3.dark;
            tL_wallPaper2.isDefault = wallPaper3.isDefault;
            tL_wallPaper2.slug = wallPaper3.slug;
            TLRPC.ChatFull chatFull = N0;
            tL_wallPaper2.access_hash = wallPaper3.access_hash;
            tL_wallPaper2.stripedThumb = wallPaper3.stripedThumb;
            tL_wallPaper2.settings = tL_wallPaper.settings;
            tL_wallPaper2.flags = i3 | 4;
            z = false;
            if (userFull != null) {
                userFull.wallpaper = tL_wallPaper2;
                userFull.flags |= 16777216;
                getMessagesStorage().m2(userFull, false);
                yt7.f(this.currentAccount).k(yt7.G0, Long.valueOf(j), userFull);
            } else if (chatFull != null) {
                chatFull.wallpaper = tL_wallPaper2;
                chatFull.flags2 |= 128;
                getMessagesStorage().Q1(chatFull, false);
                yt7 f = yt7.f(this.currentAccount);
                Boolean bool = Boolean.FALSE;
                f.k(yt7.V, chatFull, 0, bool, bool);
            }
        }
        tL_messages_setChatWallPaper.flags |= 4;
        tL_messages_setChatWallPaper.settings = qh7.d2(mvbVar);
        return ConnectionsManager.getInstance(this.currentAccount).sendRequest(tL_messages_setChatWallPaper, new vt0(this, j, z, str, ucVar));
    }
}

// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vt1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vt1(yw6 yw6Var, int i, boolean z, mkc mkcVar) {
        this.a = (byte) 8;
        this.d = yw6Var;
        this.c = i;
        this.b = z;
        this.e = mkcVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:23|(4:24|25|26|27)|(18:(3:158|159|(30:161|163|164|165|30|31|32|33|(3:36|37|34)|55|56|57|58|(5:60|62|63|(1:65)(1:141)|66)(1:147)|67|68|(3:123|124|(1:130))|70|71|(5:73|74|75|76|(3:78|(1:80)|81))|90|(1:121)(2:94|(1:96))|97|(1:99)|100|(4:104|(1:106)|107|(1:111))|112|(2:114|(1:116))|119|120))|67|68|(0)|70|71|(0)|90|(1:92)|121|97|(0)|100|(5:102|104|(0)|107|(2:109|111))|112|(0)|119|120)|29|30|31|32|33|(1:34)|55|56|57|58|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0296, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x028d, code lost:
    
        r16 = 0;
        r17 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0293, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x029c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x029d, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x0298, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:157:0x0299, code lost:
    
        r5 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0221 A[Catch: all -> 0x0278, Exception -> 0x027b, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x024b A[Catch: all -> 0x0278, Exception -> 0x027b, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:147:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x02c8  */
    /* JADX WARN: Removed duplicated region for block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x012b A[Catch: Exception -> 0x014b, all -> 0x0298, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x014b, blocks: (B:37:0x00f4, B:60:0x012b), top: B:36:0x00f4 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0191 A[Catch: all -> 0x0278, Exception -> 0x027b, TRY_LEAVE, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f8 A[Catch: all -> 0x0278, Exception -> 0x027b, TryCatch #11 {Exception -> 0x027b, blocks: (B:71:0x018b, B:73:0x0191, B:78:0x01a5, B:80:0x01ac, B:90:0x01d3, B:92:0x01da, B:94:0x01e0, B:96:0x01e8, B:97:0x01f2, B:99:0x01f8, B:100:0x0210, B:102:0x0217, B:104:0x021b, B:106:0x0221, B:107:0x0228, B:109:0x0230, B:111:0x023a, B:112:0x0245, B:114:0x024b, B:116:0x0259), top: B:70:0x018b }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        TLRPC.UserFull userFull;
        int i;
        boolean z;
        boolean z2;
        SQLiteCursor queryFinalized;
        boolean z3;
        int i2;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        TLRPC.PeerSettings peerSettings;
        long j2;
        long j3;
        SQLiteCursor sQLiteCursor = null;
        switch (this.a) {
            case 0:
                wt1 wt1Var = (wt1) this.d;
                boolean z4 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                gw1 gw1Var = wt1Var.b;
                if (!z4) {
                    if (gw1Var.x4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            gw1Var.getMessagesController().M3(gw1Var.e, gw1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        qh7 messagesController = gw1Var.getMessagesController();
                        TLRPC.Chat chat = gw1Var.e;
                        TLRPC.User user = gw1Var.f;
                        messagesController.getClass();
                        if (chat != null || user != null) {
                            TLRPC.TL_messages_unpinAllMessages tL_messages_unpinAllMessages = new TLRPC.TL_messages_unpinAllMessages();
                            tL_messages_unpinAllMessages.peer = messagesController.j1(chat != null ? -chat.id : user.id);
                            messagesController.getConnectionsManager().sendRequest(tL_messages_unpinAllMessages, new ua5(messagesController, chat, user, (byte) 21));
                        }
                    }
                }
                if (i3 == gw1Var.R3) {
                    gw1Var.P3 = null;
                    return;
                }
                return;
            case 1:
                ((b32) this.d).e0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$10((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                pm3 pm3Var = (pm3) this.d;
                int i5 = this.c;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal = (TLRPC.TL_messages_searchGlobal) this.e;
                boolean z5 = this.b;
                if (i5 == pm3Var.g0 && TextUtils.equals(tL_messages_searchGlobal.q, pm3Var.h0)) {
                    ConnectionsManager.getInstance(pm3Var.Q).sendRequest(tL_messages_searchGlobal, new lm3(pm3Var, i5, tL_messages_searchGlobal, z5, (byte) 0));
                    return;
                }
                return;
            case 4:
                rm3 rm3Var = (rm3) this.d;
                int i6 = this.c;
                TLRPC.TL_messages_searchGlobal tL_messages_searchGlobal2 = (TLRPC.TL_messages_searchGlobal) this.e;
                boolean z6 = this.b;
                if (i6 == rm3Var.d0 && TextUtils.equals(tL_messages_searchGlobal2.q, rm3Var.e0)) {
                    ConnectionsManager.getInstance(rm3Var.Q).sendRequest(tL_messages_searchGlobal2, new lm3(rm3Var, i6, tL_messages_searchGlobal2, z6, (byte) 1));
                    return;
                }
                return;
            case 5:
                td5 td5Var = (td5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z7 = this.b;
                boolean z8 = tLObject instanceof TL_phone.exportedGroupCallInvite;
                String[] strArr = td5Var.E4;
                if (z8) {
                    strArr[i7] = ((TL_phone.exportedGroupCallInvite) tLObject).link;
                } else {
                    strArr[i7] = "";
                }
                for (int i8 = 0; i8 < 2; i8++) {
                    String str = strArr[i8];
                    if (str == null) {
                        return;
                    }
                    if (str.length() == 0) {
                        strArr[i8] = null;
                    }
                }
                if (z7 || !td5Var.B0() || td5Var.P2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !se2.t0(td5Var.O2)) {
                    td5Var.j1(strArr[0], strArr[1], false, z7);
                    return;
                }
                td5Var.j1(null, qh7.s1(td5Var.j1.a).P2 + "/" + se2.K(td5Var.O2, false), true, z7);
                return;
            case 6:
                br5 br5Var = (br5) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z9 = this.b;
                br5Var.getClass();
                ul.e3(new ar5(i9, str2, z9));
                br5Var.b.u.remove(str2);
                return;
            case 7:
                fg6 fg6Var = (fg6) this.d;
                Vector vector = (Vector) this.e;
                boolean z10 = this.b;
                int i10 = this.c;
                HashMap hashMap = fg6Var.N;
                ArrayList arrayList4 = fg6Var.J;
                HashMap hashMap2 = fg6Var.M;
                fg6Var.I = false;
                ArrayList arrayList5 = fg6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((cg6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    TLRPC.TL_langPackLanguage tL_langPackLanguage = (TLRPC.TL_langPackLanguage) vector.objects.get(i12);
                    if (j21.a) {
                        to9.s(tL_langPackLanguage.name, new StringBuilder("loaded lang "));
                    }
                    cg6 cg6Var = new cg6();
                    cg6Var.b = tL_langPackLanguage.name;
                    cg6Var.a = tL_langPackLanguage.native_name;
                    cg6Var.c = tL_langPackLanguage.lang_code.replace('-', '_').toLowerCase();
                    String str3 = tL_langPackLanguage.base_lang_code;
                    if (str3 != null) {
                        cg6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        cg6Var.e = "";
                    }
                    cg6Var.f = tL_langPackLanguage.plural_code.replace('-', '_').toLowerCase();
                    cg6Var.g = tL_langPackLanguage.rtl;
                    cg6Var.d = "remote";
                    cg6Var.k = i12;
                    cg6 F0 = fg6Var.F0(cg6Var.b());
                    if (F0 == null) {
                        arrayList4.add(cg6Var);
                        hashMap.put(cg6Var.b(), cg6Var);
                    } else {
                        F0.b = cg6Var.b;
                        F0.a = cg6Var.a;
                        F0.e = cg6Var.e;
                        F0.f = cg6Var.f;
                        F0.d = cg6Var.d;
                        F0.k = cg6Var.k;
                        cg6Var = F0;
                    }
                    if (!hashMap2.containsKey(cg6Var.b())) {
                        arrayList5.add(cg6Var);
                        hashMap2.put(cg6Var.b(), cg6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    cg6 cg6Var2 = (cg6) arrayList5.get(i13);
                    if (cg6Var2.k == Integer.MAX_VALUE && cg6Var2 != fg6Var.B) {
                        if (j21.a) {
                            if4.b("remove lang " + cg6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(cg6Var2.b());
                        arrayList4.remove(cg6Var2);
                        hashMap.remove(cg6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                fg6Var.a1();
                yt7.e().k(yt7.D4, new Object[0]);
                if (z10) {
                    fg6Var.d(fg6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((yw6) this.d).d1(this.c, false, this.b, false, (mkc) this.e);
                return;
            case 9:
                gk7 gk7Var = (gk7) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                boolean z11 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = gk7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + user2.id, new Object[0]);
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                            userFull = null;
                            i = 0;
                            z = false;
                        }
                    } catch (Throwable th) {
                        th = th;
                        userFull = null;
                        i = 0;
                        z = false;
                    }
                } catch (Exception e2) {
                    e = e2;
                    userFull = null;
                    break;
                } catch (Throwable th2) {
                    th = th2;
                    userFull = null;
                }
                try {
                    try {
                        if (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TLRPC.UserFull TLdeserialize = TLRPC.UserFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    try {
                                        TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                                        byteBufferValue.reuse();
                                        userFull = TLdeserialize;
                                        queryFinalized.dispose();
                                        SQLiteDatabase sQLiteDatabase = gk7Var.getMessagesStorage().b;
                                        Locale locale = Locale.US;
                                        queryFinalized = sQLiteDatabase.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                                        while (queryFinalized.next()) {
                                            try {
                                                int intValue = queryFinalized.intValue(0);
                                                arrayList6.add(Integer.valueOf(intValue));
                                                hashMap3.put(Integer.valueOf(intValue), null);
                                            } catch (Exception e3) {
                                                e = e3;
                                                sQLiteCursor = queryFinalized;
                                                i = 0;
                                                z = false;
                                                z2 = true;
                                                try {
                                                    gk7Var.p(e, z2);
                                                    qh7 messagesController2 = gk7Var.getMessagesController();
                                                    messagesController2.getClass();
                                                    ul.e3(new yca(messagesController2, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor == null) {
                                                        sQLiteCursor.dispose();
                                                        return;
                                                    }
                                                    return;
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    qh7 messagesController3 = gk7Var.getMessagesController();
                                                    messagesController3.getClass();
                                                    ul.e3(new yca(messagesController3, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                        sQLiteCursor.dispose();
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                        queryFinalized.dispose();
                                        queryFinalized = gk7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                                        if (queryFinalized.next()) {
                                            z3 = false;
                                            i2 = 0;
                                        } else {
                                            int intValue2 = queryFinalized.intValue(0);
                                            try {
                                                i2 = intValue2;
                                                z3 = queryFinalized.intValue(1) != 0;
                                            } catch (Exception e4) {
                                                e = e4;
                                                sQLiteCursor = queryFinalized;
                                                i = intValue2;
                                                z = false;
                                                z2 = true;
                                                gk7Var.p(e, z2);
                                                qh7 messagesController22 = gk7Var.getMessagesController();
                                                messagesController22.getClass();
                                                ul.e3(new yca(messagesController22, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor = queryFinalized;
                                                i = intValue2;
                                                z = false;
                                                qh7 messagesController32 = gk7Var.getMessagesController();
                                                messagesController32.getClass();
                                                ul.e3(new yca(messagesController32, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        queryFinalized.dispose();
                                        if (userFull != null) {
                                            try {
                                                try {
                                                    if (userFull.pinned_msg_id != 0 && (arrayList6.isEmpty() || userFull.pinned_msg_id > ((Integer) arrayList6.get(0)).intValue())) {
                                                        arrayList6.clear();
                                                        arrayList6.add(Integer.valueOf(userFull.pinned_msg_id));
                                                        hashMap3.put(Integer.valueOf(userFull.pinned_msg_id), null);
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    z = z3;
                                                    i = i2;
                                                    qh7 messagesController322 = gk7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    ul.e3(new yca(messagesController322, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e5) {
                                                e = e5;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                gk7Var.p(e, z2);
                                                qh7 messagesController222 = gk7Var.getMessagesController();
                                                messagesController222.getClass();
                                                ul.e3(new yca(messagesController222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            }
                                        }
                                        if (!arrayList6.isEmpty()) {
                                            try {
                                                ArrayList S0 = gk7Var.getMediaDataController().S0(user2.id, 0L, arrayList6, true);
                                                if (S0 != null) {
                                                    int size3 = S0.size();
                                                    for (int i15 = 0; i15 < size3; i15++) {
                                                        k97 k97Var = (k97) S0.get(i15);
                                                        hashMap3.put(Integer.valueOf(k97Var.f1()), k97Var);
                                                    }
                                                }
                                            } catch (Exception e6) {
                                                e = e6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                z2 = true;
                                                gk7Var.p(e, z2);
                                                qh7 messagesController2222 = gk7Var.getMessagesController();
                                                messagesController2222.getClass();
                                                ul.e3(new yca(messagesController2222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor == null) {
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                                arrayList6 = arrayList6;
                                                z = z3;
                                                i = i2;
                                                qh7 messagesController3222 = gk7Var.getMessagesController();
                                                messagesController3222.getClass();
                                                ul.e3(new yca(messagesController3222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                                if (sQLiteCursor != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                        arrayList = new ArrayList();
                                        if (userFull != null || (userFull.flags2 & 64) == 0) {
                                            j = 0;
                                        } else {
                                            j = 0;
                                            long j4 = userFull.personal_channel_id;
                                            if (j4 != 0) {
                                                arrayList.add(Long.valueOf(j4));
                                            }
                                        }
                                        if (!arrayList.isEmpty()) {
                                            ArrayList arrayList7 = new ArrayList();
                                            gk7Var.R(TextUtils.join(",", arrayList), arrayList7);
                                            ul.e3(new u51(gk7Var, arrayList7, (byte) 21));
                                        }
                                        arrayList2 = new ArrayList();
                                        if (userFull != null && (peerSettings = userFull.settings) != null) {
                                            j2 = peerSettings.bot_inviter_id;
                                            if (j2 != j) {
                                                arrayList2.add(Long.valueOf(j2));
                                            }
                                            j3 = userFull.settings.bot_owner_id;
                                            if (j3 != j && !arrayList2.contains(Long.valueOf(j3))) {
                                                arrayList2.add(Long.valueOf(userFull.settings.bot_owner_id));
                                            }
                                        }
                                        if (!arrayList2.isEmpty()) {
                                            ArrayList arrayList8 = new ArrayList();
                                            gk7Var.m0(arrayList2, arrayList8, false);
                                            if (!arrayList8.isEmpty()) {
                                                ul.e3(new u51(gk7Var, arrayList8, (byte) 22));
                                            }
                                        }
                                        qh7 messagesController4 = gk7Var.getMessagesController();
                                        messagesController4.getClass();
                                        ul.e3(new yca(messagesController4, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
                                        return;
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        z2 = true;
                                        gk7Var.p(e, z2);
                                        qh7 messagesController22222 = gk7Var.getMessagesController();
                                        messagesController22222.getClass();
                                        ul.e3(new yca(messagesController22222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                        if (sQLiteCursor == null) {
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor = queryFinalized;
                                        userFull = TLdeserialize;
                                        i = 0;
                                        z = false;
                                        qh7 messagesController32222 = gk7Var.getMessagesController();
                                        messagesController32222.getClass();
                                        ul.e3(new yca(messagesController32222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e8) {
                                e = e8;
                                userFull = null;
                                i = 0;
                                z = false;
                                sQLiteCursor = queryFinalized;
                                z2 = true;
                                gk7Var.p(e, z2);
                                qh7 messagesController222222 = gk7Var.getMessagesController();
                                messagesController222222.getClass();
                                ul.e3(new yca(messagesController222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                                if (sQLiteCursor == null) {
                                }
                            }
                        }
                        if (!arrayList6.isEmpty()) {
                        }
                        arrayList = new ArrayList();
                        if (userFull != null) {
                        }
                        j = 0;
                        if (!arrayList.isEmpty()) {
                        }
                        arrayList2 = new ArrayList();
                        if (userFull != null) {
                            j2 = peerSettings.bot_inviter_id;
                            if (j2 != j) {
                            }
                            j3 = userFull.settings.bot_owner_id;
                            if (j3 != j) {
                                arrayList2.add(Long.valueOf(userFull.settings.bot_owner_id));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                        }
                        qh7 messagesController42 = gk7Var.getMessagesController();
                        messagesController42.getClass();
                        ul.e3(new yca(messagesController42, user2, i14, z11, userFull, arrayList6, hashMap3, i2, z3));
                        return;
                    } catch (Exception e9) {
                        e = e9;
                    }
                    queryFinalized.dispose();
                    if (userFull != null) {
                    }
                } catch (Exception e10) {
                    e = e10;
                    z = z3;
                    i = i2;
                    sQLiteCursor = queryFinalized;
                    z2 = true;
                    gk7Var.p(e, z2);
                    qh7 messagesController2222222 = gk7Var.getMessagesController();
                    messagesController2222222.getClass();
                    ul.e3(new yca(messagesController2222222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor == null) {
                    }
                } catch (Throwable th8) {
                    th = th8;
                    z = z3;
                    i = i2;
                    sQLiteCursor = queryFinalized;
                    qh7 messagesController322222 = gk7Var.getMessagesController();
                    messagesController322222.getClass();
                    ul.e3(new yca(messagesController322222, user2, i14, z11, userFull, arrayList6, hashMap3, i, z));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                userFull = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = gk7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + user2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized.next()) {
                }
                queryFinalized.dispose();
                queryFinalized = gk7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + user2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                yua yuaVar = (yua) this.d;
                boolean z12 = this.b;
                int i16 = this.c;
                qd2 qd2Var = (qd2) this.e;
                if (z12 && yuaVar.R == null && yuaVar.S == null && yuaVar.Q == null) {
                    yuaVar.K = (byte) 2;
                    yuaVar.Y0 = true;
                }
                yuaVar.W0 = false;
                if (!yuaVar.Z0 && yuaVar.X0) {
                    yuaVar.y(true);
                    return;
                }
                yuaVar.V0 = yuaVar.j1[0];
                ss3.q(i16).v(qd2Var);
                yuaVar.E();
                yuaVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ vt1(wt1 wt1Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = wt1Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ vt1(yua yuaVar, boolean z, int i, qd2 qd2Var) {
        this.a = (byte) 10;
        this.d = yuaVar;
        this.b = z;
        this.c = i;
        this.e = qd2Var;
    }

    public /* synthetic */ vt1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ vt1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ vt1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}

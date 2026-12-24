// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import org.json.JSONException;
import org.json.JSONObject;
import org.scilab.forge.jlatexmath.TeXSymbolParser;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.OpusDred;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_feed;
import org.telegram.tlgen.TLMethod_channels_searchPosts;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xf5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ xf5(int i, int[] iArr, pc6 pc6Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = pc6Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0348 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0388 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        int i;
        TLRPC.Message message;
        long j;
        int i2;
        long j2;
        mv6 mv6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        pq7 pq7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        pq7 pq7Var2;
        xf5 xf5Var = this;
        pq7 pq7Var3 = (pq7) xf5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) xf5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            pq7Var3.getUserConfig().y(0, pq7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (g41.a) {
                    tk4.b("search migrate id " + message2.id + " date " + xo6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (g41.a) {
                tk4.b("migrate step with id " + message.id + " date " + xo6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (g41.a) {
                    tk4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    pq7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, pq7Var3.getUserConfig().O, pq7Var3.getUserConfig().P, pq7Var3.getUserConfig().Q, pq7Var3.getUserConfig().R, pq7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            mv6Var = new mv6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                km3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                mv6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = pq7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) mv6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (fi7.E0(message3) == longValue) {
                                    messages_dialogs.messages.remove(i9);
                                    i9--;
                                    if (message3.id == dialog2.top_message) {
                                        dialog2.top_message = 0;
                                        break;
                                    }
                                }
                                i9++;
                            }
                        }
                    }
                    mv6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (g41.a) {
                    tk4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = pq7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
            } catch (Exception e) {
                e = e;
                z = true;
            }
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (queryFinalized.next()) {
                int max = Math.max(1441062000, queryFinalized.intValue(0));
                int i10 = 0;
                while (true) {
                    int size = messages_dialogs.messages.size();
                    i4 = xf5Var.b;
                    str = "migrate stop due to reached loaded dialogs ";
                    if (i10 >= size) {
                        break;
                    }
                    TLRPC.Message message4 = messages_dialogs.messages.get(i10);
                    if (message4.date < max) {
                        if (i4 != -1) {
                            int i11 = i;
                            while (i11 < 2) {
                                int i12 = i11;
                                z = z3;
                                pq7 pq7Var4 = pq7Var3;
                                try {
                                    pq7Var3.getUserConfig().w(i12, pq7Var3.getUserConfig().N, pq7Var3.getUserConfig().O, pq7Var3.getUserConfig().P, pq7Var3.getUserConfig().Q, pq7Var4.getUserConfig().R, pq7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    pq7Var3 = pq7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    pq7Var3 = pq7Var4;
                                    z3 = z;
                                    tk4.g(e, z3);
                                    cn.g3(new co7(pq7Var3, (byte) 11));
                                    return;
                                }
                            }
                            z2 = z3;
                            pq7Var2 = pq7Var3;
                            if (g41.a) {
                                tk4.b("migrate stop due to reached loaded dialogs " + xo6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            pq7Var2 = pq7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long E0 = fi7.E0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) mv6Var.f(E0);
                        mv6Var.l(E0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        pq7Var2 = pq7Var3;
                    }
                    i10++;
                    xf5Var = this;
                    pq7Var3 = pq7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                pq7Var = pq7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        pq7Var.getUserConfig().w(i14, pq7Var.getUserConfig().N, pq7Var.getUserConfig().O, pq7Var.getUserConfig().P, pq7Var.getUserConfig().Q, pq7Var.getUserConfig().R, pq7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (g41.a) {
                        tk4.b(str2 + xo6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    pq7Var.getUserConfig().O = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        pq7Var.getUserConfig().R = message.peer_id.channel_id;
                        pq7Var.getUserConfig().Q = 0L;
                        pq7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == pq7Var.getUserConfig().R) {
                                pq7Var.getUserConfig().S = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        pq7Var.getUserConfig().Q = message.peer_id.chat_id;
                        pq7Var.getUserConfig().R = 0L;
                        pq7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == pq7Var.getUserConfig().Q) {
                                pq7Var.getUserConfig().S = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        pq7Var.getUserConfig().P = message.peer_id.user_id;
                        pq7Var.getUserConfig().Q = 0L;
                        pq7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == pq7Var.getUserConfig().P) {
                                pq7Var.getUserConfig().S = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    pq7Var3 = pq7Var;
                    pq7Var3.Y3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                pq7Var = pq7Var3;
            }
            pq7Var3.Y3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            tk4.g(e, z3);
            cn.g3(new co7(pq7Var3, (byte) 11));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        pq7Var.getUserConfig().O = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        pq7Var3 = pq7Var;
    }

    private final void b() {
        kz8 kz8Var = (kz8) this.c;
        yx1 yx1Var = ((io1) this.d).b;
        int i = yx1.Xd;
        int i2 = this.b;
        yx1Var.ab(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        kz8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:269:0x0626, code lost:
    
        if (r9 == null) goto L220;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        byte b = 10;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                yf5 yf5Var = (yf5) this.c;
                tmd tmdVar = (tmd) this.d;
                int i2 = this.b;
                zf5 zf5Var = yf5Var.c;
                if (zf5Var.c(tmdVar, i2)) {
                    zf5Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                yl5 yl5Var = (yl5) this.c;
                ef[] efVarArr = (ef[]) this.d;
                int i3 = this.b;
                ef efVar = efVarArr[0];
                if (efVar != null) {
                    efVar.setOnCancelListener(new cw0(yl5Var, i3, (byte) 6));
                    efVarArr[0].show();
                    return;
                }
                return;
            case 2:
                cq5 cq5Var = (cq5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                wda wdaVar = cq5Var.d;
                dq5 dq5Var = cq5Var.x;
                if (i4 == cq5Var.n) {
                    cq5Var.h = false;
                    TLRPC.Chat chat = dq5Var.O1;
                    omb ombVar = dq5Var.s1;
                    if (!hh2.T(chat)) {
                        mv6 mv6Var = wdaVar.h;
                        ArrayList arrayList2 = wdaVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                mv6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                mv6Var.k(fi7.F1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        wdaVar.i();
                    }
                    int i6 = cq5Var.f - 1;
                    boolean z = ombVar.getVisibility() == 0;
                    cq5Var.f();
                    if (cq5Var.f > i6) {
                        dq5Var.F0(i6);
                    }
                    if (cq5Var.h || wdaVar.e() || !dq5Var.m1.Z0()) {
                        return;
                    }
                    ombVar.e(false, z);
                    return;
                }
                return;
            case 3:
                pr5 pr5Var = (pr5) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = pr5Var.U;
                int i8 = pr5Var.T;
                if (i7 == pr5Var.Z) {
                    String str3 = (pr5Var.h0[0] ? "$" : "#") + pr5Var.e0;
                    hpb hpbVar = pr5Var.W;
                    if (hpbVar == null || !TextUtils.equals(hpbVar.C, str3)) {
                        pr5Var.W = new hpb(i8, null, str3);
                    }
                    if (pr5Var.W.i.size() <= 0) {
                        pr5Var.W.p(4, true);
                    }
                    pr5Var.V = true;
                    TLMethod_channels_searchPosts tLMethod_channels_searchPosts = new TLMethod_channels_searchPosts();
                    tLMethod_channels_searchPosts.flags |= 1;
                    pr5Var.e0 = str2;
                    tLMethod_channels_searchPosts.hashtag = str2;
                    tLMethod_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tLMethod_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        fi7 fi7Var = (fi7) y50.g(1, arrayList3);
                        tLMethod_channels_searchPosts.offset_rate = pr5Var.f0;
                        tLMethod_channels_searchPosts.offset_peer = pq7.v1(i8).p1(fi7Var.k.peer_id);
                    }
                    pr5Var.a0 = ConnectionsManager.getInstance(i8).sendRequest(tLMethod_channels_searchPosts, new ap7((Object) pr5Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                zb6 zb6Var = (zb6) this.c;
                u31 u31Var = (u31) this.d;
                int i9 = this.b;
                if (zb6Var.A0.getCurrentBrush() instanceof u31) {
                    zb6Var.O0 = true;
                }
                zb6Var.s(u31Var);
                hc8 hc8Var = zb6Var.X0;
                int i10 = hc8Var.d + 1;
                hc8Var.a(i10);
                cn.P3(hc8Var.a[i10], i9);
                hc8Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                pc6 pc6Var = (pc6) this.d;
                String str4 = LaunchActivity.J1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (pc6Var != null) {
                    pc6Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                hl6 hl6Var = (hl6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    jl6 jl6Var = (jl6) it.next();
                    if (!jl6Var.d) {
                        if (i12 != -1) {
                            jl6Var.b.b(i12);
                        }
                        jl6Var.c = true;
                        hl6Var.invoke(jl6Var.a);
                    }
                }
                return;
            case 7:
                y17 y17Var = (y17) this.c;
                cqa cqaVar = (cqa) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = y17Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    cqaVar.b = y17Var.b;
                    cqaVar.M = true;
                    if (y17Var.c != null) {
                        cqaVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < y17Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = y17Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i14];
                                cqaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                eqa.B(i13).q0(cqaVar);
                return;
            case 8:
                x57 x57Var = (x57) this.c;
                int i15 = this.b;
                kyc kycVar = (kyc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = x57Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i16 = 0; i16 < readInt32; i16++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = x57.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        tk4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                x57Var.C1(i15, arrayList4, true, i, j, new ux3(kycVar, arrayList4, (byte) 1));
                return;
            case 9:
                x57 x57Var2 = (x57) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i17 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        x57Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = x57Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = x57Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 10:
                r57 r57Var = (r57) this.c;
                r57 r57Var2 = (r57) this.d;
                int i18 = this.b;
                SparseArray sparseArray = r57Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(r57Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                ss1 ss1Var = (ss1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    ss1Var.a = (TLRPC.User) tLObject2;
                    pq7.v1(i19).n4(ss1Var.a, false, false);
                }
                pt4 pt4Var = ss1Var.c;
                vj6 vj6Var = ss1Var.b;
                ss1Var.setEnabled(ss1Var.a != null);
                TLRPC.User user = ss1Var.a;
                if (user != null) {
                    vj6Var.setText(cn.R2(xo6.a0(null, null, 2131748235, uwc.r(user)), -1, 2, new jv((Object) ss1Var, user.id, (byte) 21), null));
                }
                vj6Var.animate().alpha(1.0f).setDuration(220L).start();
                pt4Var.animate().alpha(0.0f).setDuration(220L).setListener(new yp4(pt4Var)).start();
                return;
            case 12:
                pq7 pq7Var = (pq7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    pq7Var.p2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = pq7Var.c4.edit();
                    int i21 = tL_peerNotifySettings.flags & 1;
                    if (i20 == 0) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i20 == 1) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewAll", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !tL_peerNotifySettings.stories_muted);
                        }
                        if ((tL_peerNotifySettings.flags & 128) != 0) {
                            edit.putBoolean("EnableHideStoriesSenders", tL_peerNotifySettings.stories_hide_sender);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableAll2", tL_peerNotifySettings.mute_until);
                        }
                        if ((tL_peerNotifySettings.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !tL_peerNotifySettings.stories_muted);
                        }
                    } else {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    pq7Var.getNotificationsController().k0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (pq7Var.p2 == 0) {
                        pq7Var.getUserConfig().W = true;
                        pq7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                pq7 pq7Var2 = (pq7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                pq7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                yp7 yp7Var = (yp7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = yp7Var.b;
                arrayList6.clear();
                yp7Var.f = -1;
                yp7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                yp7Var.h.getNotificationCenter().k(j38.k3, yp7Var);
                yp7Var.a(0, 80);
                return;
            case 16:
                ((et7) this.c).getNotificationCenter().k(j38.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                et7 et7Var = (et7) this.c;
                int i25 = this.b;
                l91 l91Var = (l91) this.d;
                zs7 zs7Var = new zs7();
                try {
                    try {
                        SQLiteCursor queryFinalized = et7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    zs7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    zs7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                zs7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = et7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            zs7Var.a.add(TLdeserialize);
                                            et7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            et7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    et7Var.p(e, true);
                                    cn.g3(new ar7(l91Var, zs7Var, (byte) 11));
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteCursor2 = queryFinalized2;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    throw th;
                                }
                            }
                            queryFinalized2.dispose();
                            if (!arrayList8.isEmpty()) {
                                et7Var.R(TextUtils.join(",", arrayList8), zs7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                et7Var.m0(arrayList7, zs7Var.b, false);
                            }
                        } catch (Exception e3) {
                            e = e3;
                            sQLiteCursor3 = queryFinalized;
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor2 = queryFinalized;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                } catch (Exception e4) {
                    e = e4;
                }
                cn.g3(new ar7(l91Var, zs7Var, (byte) 11));
                return;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((j38) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                h58 h58Var = (h58) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                h58Var.w.addAll(0, arrayList9);
                if (a.x || !a.w) {
                    if (i26 == 3 || ((i26 == 1 && a.w) || (i26 == 2 && !a.w))) {
                        Intent intent = new Intent(a.b, (Class<?>) PopupNotificationActivity.class);
                        intent.setFlags(268763140);
                        try {
                            a.b.startActivity(intent);
                            return;
                        } catch (Throwable unused) {
                            return;
                        }
                    }
                    return;
                }
                return;
            case 21:
                ca8 ca8Var = (ca8) this.c;
                we5 we5Var = (we5) this.d;
                int i27 = this.b;
                ca8Var.run();
                cn.g3(new op0(cn.W2(xo6.a0(null, null, 2131749425, z98.n(we5Var.b), xo6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                xd8 xd8Var = (xd8) this.c;
                u31 u31Var2 = (u31) this.d;
                int i28 = this.b;
                if (xd8Var.s0.getCurrentBrush() instanceof u31) {
                    xd8Var.G0 = true;
                }
                xd8Var.s(u31Var2);
                hc8 hc8Var2 = xd8Var.O0;
                int i29 = hc8Var2.d + 1;
                hc8Var2.a(i29);
                cn.P3(hc8Var2.a[i29], i28);
                hc8Var2.e = true;
                return;
            case 24:
                he8 he8Var = (he8) this.c;
                he8Var.e((sva) this.d, this.b, he8Var.h);
                he8Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<qi8> creator = qi8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    qi8 qi8Var = (qi8) (byteArrayExtra != null ? wmf.a(byteArrayExtra, creator) : null);
                    if (qi8Var == null || (str = qi8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.O0 == null && pVar.Q0 == null) {
                            xh8 a = aqf.a(string);
                            pVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            eg1 eg1Var = (eg1) a.d;
                            pVar.B0 = eg1Var.c() + " *" + eg1Var.d();
                        } else {
                            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = new TLRPC.TL_inputPaymentCredentialsGooglePay();
                            pVar.N0 = tL_inputPaymentCredentialsGooglePay;
                            tL_inputPaymentCredentialsGooglePay.payment_token = new TLRPC.TL_dataJSON();
                            pVar.N0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                pVar.B0 = "Android Pay";
                            } else {
                                pVar.B0 = optString;
                            }
                        }
                        pVar.p0();
                    } catch (JSONException e5) {
                        tk4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = ha0.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    tk4.d(sb.toString());
                }
                pVar.V0(true, false);
                pVar.R0(false);
                FrameLayout frameLayout = pVar.T;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                xt8 xt8Var = (xt8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                xt8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = hwc.w0;
                    Point point = cn.q;
                    ho hoVar = new ho(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = hoVar.q(0L, false);
                    hoVar.u();
                    cn.g3(new xf5((Object) xt8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    tk4.g(th5, true);
                    cn.g3(new aq8(xt8Var, b));
                    return;
                }
            case 27:
                xt8 xt8Var2 = (xt8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == xt8Var2.a) {
                    xt8Var2.setImageBitmap(bitmap);
                    xt8Var2.c = true;
                    xt8Var2.b = false;
                    return;
                }
                return;
            case 28:
                b();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str6 = (String) this.d;
                int i35 = this.b;
                RectF rectF = ProfileActivity.o7;
                cn.g(str6);
                if (i35 == profileActivity.a3) {
                    d61.b0(profileActivity).i(xo6.M0(2131753675, null)).j();
                    return;
                } else {
                    d61.b0(profileActivity).i(xo6.M0(2131743640, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ xf5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ xf5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

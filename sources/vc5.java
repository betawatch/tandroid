// default package

import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.net.Uri;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.FrameLayout;
import com.google.android.gms.common.api.Status;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.AbstractMap;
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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ vc5(int i, int[] iArr, rj5 rj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = rj5Var;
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
        to6 to6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        lj7 lj7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        lj7 lj7Var2;
        vc5 vc5Var = this;
        lj7 lj7Var3 = (lj7) vc5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) vc5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            lj7Var3.getUserConfig().y(0, lj7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (o21.a) {
                    bg4.b("search migrate id " + message2.id + " date " + hi6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (o21.a) {
                bg4.b("migrate step with id " + message.id + " date " + hi6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (o21.a) {
                    bg4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    lj7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, lj7Var3.getUserConfig().L, lj7Var3.getUserConfig().M, lj7Var3.getUserConfig().N, lj7Var3.getUserConfig().O, lj7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            to6Var = new to6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                si3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                to6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = lj7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) to6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (ab7.B0(message3) == longValue) {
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
                    to6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (o21.a) {
                    bg4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = lj7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = vc5Var.b;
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
                                lj7 lj7Var4 = lj7Var3;
                                try {
                                    lj7Var3.getUserConfig().w(i12, lj7Var3.getUserConfig().K, lj7Var3.getUserConfig().L, lj7Var3.getUserConfig().M, lj7Var3.getUserConfig().N, lj7Var4.getUserConfig().O, lj7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    lj7Var3 = lj7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    lj7Var3 = lj7Var4;
                                    z3 = z;
                                    bg4.g(e, z3);
                                    bm.f3(new xg7(lj7Var3, (byte) 10));
                                    return;
                                }
                            }
                            z2 = z3;
                            lj7Var2 = lj7Var3;
                            if (o21.a) {
                                bg4.b("migrate stop due to reached loaded dialogs " + hi6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            lj7Var2 = lj7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = ab7.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) to6Var.f(B0);
                        to6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        lj7Var2 = lj7Var3;
                    }
                    i10++;
                    vc5Var = this;
                    lj7Var3 = lj7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                lj7Var = lj7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        lj7Var.getUserConfig().w(i14, lj7Var.getUserConfig().K, lj7Var.getUserConfig().L, lj7Var.getUserConfig().M, lj7Var.getUserConfig().N, lj7Var.getUserConfig().O, lj7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (o21.a) {
                        bg4.b(str2 + hi6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    lj7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        lj7Var.getUserConfig().O = message.peer_id.channel_id;
                        lj7Var.getUserConfig().N = 0L;
                        lj7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == lj7Var.getUserConfig().O) {
                                lj7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        lj7Var.getUserConfig().N = message.peer_id.chat_id;
                        lj7Var.getUserConfig().O = 0L;
                        lj7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == lj7Var.getUserConfig().N) {
                                lj7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        lj7Var.getUserConfig().M = message.peer_id.user_id;
                        lj7Var.getUserConfig().N = 0L;
                        lj7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == lj7Var.getUserConfig().M) {
                                lj7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    lj7Var3 = lj7Var;
                    lj7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                lj7Var = lj7Var3;
            }
            lj7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            bg4.g(e, z3);
            bm.f3(new xg7(lj7Var3, (byte) 10));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        lj7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        lj7Var3 = lj7Var;
    }

    private final void b() {
        sl8 sl8Var = (sl8) this.c;
        Uri uri = (Uri) this.d;
        int i = this.b;
        sl8Var.getClass();
        try {
            File file = new File(uri.getPath());
            int i2 = dlc.t0;
            Point point = bm.q;
            fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, i2, false, point.x, point.y, null, 0, true);
            Bitmap q = fnVar.q(0L, false);
            fnVar.u();
            bm.f3(new vc5((Object) sl8Var, i, (Object) q, (byte) 28));
        } catch (Throwable th) {
            bg4.g(th, true);
            bm.f3(new gl8(sl8Var, (byte) 2));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:278:0x062d, code lost:
    
        if (r6 == null) goto L229;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i = 0;
        int i2 = 0;
        r7 = 0;
        int i3 = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                uf5 uf5Var = (uf5) this.c;
                de[] deVarArr = (de[]) this.d;
                int i4 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new pu0(uf5Var, i4, (byte) 6));
                    deVarArr[0].show();
                    return;
                }
                return;
            case 1:
                ak5 ak5Var = (ak5) this.c;
                int i5 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                p4a p4aVar = ak5Var.d;
                bk5 bk5Var = ak5Var.x;
                if (i5 == ak5Var.n) {
                    ak5Var.h = false;
                    TLRPC.Chat chat = bk5Var.L1;
                    wcb wcbVar = bk5Var.p1;
                    if (!bf2.T(chat)) {
                        to6 to6Var = p4aVar.h;
                        ArrayList arrayList2 = p4aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            TLObject tLObject = (TLObject) arrayList.get(i6);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                to6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                to6Var.k(ab7.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        p4aVar.i();
                    }
                    int i7 = ak5Var.f - 1;
                    boolean z = wcbVar.getVisibility() == 0;
                    ak5Var.f();
                    if (ak5Var.f > i7) {
                        bk5Var.E0(i7);
                    }
                    if (ak5Var.h || p4aVar.e() || !bk5Var.j1.Y0()) {
                        return;
                    }
                    wcbVar.e(false, z);
                    return;
                }
                return;
            case 2:
                nl5 nl5Var = (nl5) this.c;
                int i8 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = nl5Var.R;
                int i9 = nl5Var.Q;
                if (i8 == nl5Var.W) {
                    String str3 = (nl5Var.e0[0] ? "$" : "#") + nl5Var.b0;
                    pfb pfbVar = nl5Var.T;
                    if (pfbVar == null || !TextUtils.equals(pfbVar.C, str3)) {
                        nl5Var.T = new pfb(i9, null, str3);
                    }
                    if (nl5Var.T.i.size() <= 0) {
                        nl5Var.T.p(4, true);
                    }
                    nl5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    nl5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        ab7 ab7Var = (ab7) o40.h(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = nl5Var.c0;
                        tL_channels_searchPosts.offset_peer = lj7.s1(i9).m1(ab7Var.k.peer_id);
                    }
                    nl5Var.X = ConnectionsManager.getInstance(i9).sendRequest(tL_channels_searchPosts, new wh7((Object) nl5Var, i8, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                j56 j56Var = (j56) this.c;
                d21 d21Var = (d21) this.d;
                int i10 = this.b;
                if (j56Var.x0.getCurrentBrush() instanceof d21) {
                    j56Var.L0 = true;
                }
                j56Var.s(d21Var);
                d48 d48Var = j56Var.U0;
                int i11 = d48Var.d + 1;
                d48Var.a(i11);
                bm.O3(d48Var.a[i11], i10);
                d48Var.e = true;
                return;
            case 4:
                int i12 = this.b;
                int[] iArr = (int[]) this.c;
                rj5 rj5Var = (rj5) this.d;
                String str4 = LaunchActivity.D1;
                ConnectionsManager.getInstance(i12).cancelRequest(iArr[0], true);
                if (rj5Var != null) {
                    rj5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i13 = this.b;
                re6 re6Var = (re6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    te6 te6Var = (te6) it.next();
                    if (!te6Var.d) {
                        if (i13 != -1) {
                            te6Var.b.b(i13);
                        }
                        te6Var.c = true;
                        re6Var.invoke(te6Var.a);
                    }
                }
                return;
            case 6:
                ru6 ru6Var = (ru6) this.c;
                oga ogaVar = (oga) this.d;
                int i14 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                String str5 = ru6Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    ogaVar.b = ru6Var.b;
                    ogaVar.M = true;
                    if (ru6Var.c != null) {
                        ogaVar.N = new ArrayList();
                        while (true) {
                            int i15 = i + 1;
                            if (i15 < ru6Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = ru6Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i15];
                                ogaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                qga.B(i14).q0(ogaVar);
                return;
            case 7:
                py6 py6Var = (py6) this.c;
                int i16 = this.b;
                xmc xmcVar = (xmc) this.d;
                ArrayList arrayList4 = new ArrayList();
                long j = 0;
                try {
                    sQLiteCursor = py6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i16 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i17 = 0; i17 < readInt32; i17++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i3 = sQLiteCursor.intValue(1);
                        j = py6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        bg4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                py6Var.B1(i16, arrayList4, true, i3, j, new wt3(xmcVar, arrayList4, (byte) 1));
                return;
            case 8:
                py6 py6Var2 = (py6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i18 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        py6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = py6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i18);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = py6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i18);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    bg4.g(e, true);
                    return;
                }
            case 9:
                jy6 jy6Var = (jy6) this.c;
                jy6 jy6Var2 = (jy6) this.d;
                int i19 = this.b;
                SparseArray sparseArray = jy6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i19);
                if (arrayList5 != null) {
                    arrayList5.remove(jy6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i19);
                        return;
                    }
                    return;
                }
                return;
            case 10:
                wq1 wq1Var = (wq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    wq1Var.a = (TLRPC.User) tLObject2;
                    lj7.s1(i20).j4(wq1Var.a, false, false);
                }
                qo4 qo4Var = wq1Var.c;
                fd6 fd6Var = wq1Var.b;
                wq1Var.setEnabled(wq1Var.a != null);
                TLRPC.User user = wq1Var.a;
                if (user != null) {
                    fd6Var.setText(bm.Q2(hi6.a0(null, null, 2131748317, rlc.r(user)), -1, 2, new hu((Object) wq1Var, user.id, (byte) 20), null));
                }
                fd6Var.animate().alpha(1.0f).setDuration(220L).start();
                qo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new fj4(qo4Var)).start();
                return;
            case 11:
                lj7 lj7Var = (lj7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i21 = this.b;
                if (tLObject3 != null) {
                    lj7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = lj7Var.Z3.edit();
                    int i22 = tL_peerNotifySettings.flags & 1;
                    if (i21 == 0) {
                        if (i22 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i21 == 1) {
                        if (i22 != 0) {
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
                        if (i22 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    lj7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i21);
                    edit.apply();
                    if (lj7Var.m2 == 0) {
                        lj7Var.getUserConfig().T = true;
                        lj7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                a();
                return;
            case 13:
                lj7 lj7Var2 = (lj7) this.c;
                int i23 = this.b;
                e eVar = (e) this.d;
                lj7Var2.getConnectionsManager().cancelRequest(i23, true);
                eVar.setVisibleDialog(null);
                return;
            case 14:
                ti7 ti7Var = (ti7) this.c;
                int i24 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = ti7Var.b;
                arrayList6.clear();
                ti7Var.f = -1;
                ti7Var.g = -1;
                for (int i25 = 0; i25 < i24; i25++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                ti7Var.h.getNotificationCenter().k(rv7.h3, ti7Var);
                ti7Var.a(0, 80);
                return;
            case 15:
                ((zl7) this.c).getNotificationCenter().k(rv7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 16:
                zl7 zl7Var = (zl7) this.c;
                int i26 = this.b;
                sr0 sr0Var = (sr0) this.d;
                ul7 ul7Var = new ul7();
                try {
                    try {
                        SQLiteCursor queryFinalized = zl7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i26, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    ul7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    ul7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = zl7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i26 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            ul7Var.a.add(TLdeserialize);
                                            zl7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            zl7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    zl7Var.p(e, true);
                                    bm.f3(new af7(sr0Var, ul7Var, (byte) 29));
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
                                zl7Var.R(TextUtils.join(",", arrayList8), ul7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                zl7Var.m0(arrayList7, ul7Var.b, false);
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
                bm.f3(new af7(sr0Var, ul7Var, (byte) 29));
                return;
            case 17:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 18:
                ul7 ul7Var2 = (ul7) this.c;
                int i27 = this.b;
                vl4 vl4Var = (vl4) this.d;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList9 = ul7Var2.b;
                ArrayList arrayList10 = ul7Var2.a;
                int size2 = arrayList9.size();
                int i28 = 0;
                while (i28 < size2) {
                    Object obj = arrayList9.get(i28);
                    i28++;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    hashMap2.put(Long.valueOf(user2.id), user2);
                }
                ArrayList arrayList11 = ul7Var2.c;
                int size3 = arrayList11.size();
                int i29 = 0;
                while (i29 < size3) {
                    Object obj2 = arrayList11.get(i29);
                    i29++;
                    TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                    hashMap3.put(Long.valueOf(chat2.id), chat2);
                }
                ArrayList arrayList12 = new ArrayList(arrayList10.size());
                int size4 = arrayList10.size();
                while (i2 < size4) {
                    Object obj3 = arrayList10.get(i2);
                    i2++;
                    arrayList12.add(new ab7(i27, (TLRPC.Message) obj3, (AbstractMap) hashMap2, (AbstractMap) hashMap3, false, false));
                }
                bm.f3(new na6(i27, vl4Var, ul7Var2, arrayList12));
                return;
            case 19:
                ((mt7) this.c).p0(this.b, (vl4) this.d);
                return;
            case 20:
                ((rv7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 21:
                px7 px7Var = (px7) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                int i30 = this.b;
                px7Var.w.addAll(0, arrayList13);
                if (a.x || !a.w) {
                    if (i30 == 3 || ((i30 == 1 && a.w) || (i30 == 2 && !a.w))) {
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
            case 22:
                y18 y18Var = (y18) this.c;
                w85 w85Var = (w85) this.d;
                int i31 = this.b;
                y18Var.run();
                bm.f3(new xn0(bm.V2(hi6.a0(null, null, 2131749495, v18.n(w85Var.b), hi6.x(i31, true))), c == true ? 1 : 0));
                return;
            case 23:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 24:
                r58 r58Var = (r58) this.c;
                d21 d21Var2 = (d21) this.d;
                int i32 = this.b;
                if (r58Var.p0.getCurrentBrush() instanceof d21) {
                    r58Var.D0 = true;
                }
                r58Var.s(d21Var2);
                d48 d48Var2 = r58Var.L0;
                int i33 = d48Var2.d + 1;
                d48Var2.a(i33);
                bm.O3(d48Var2.a[i33], i32);
                d48Var2.e = true;
                return;
            case 25:
                b68 b68Var = (b68) this.c;
                b68Var.e((bma) this.d, this.b, b68Var.h);
                b68Var.h = null;
                return;
            case 26:
                p pVar = (p) this.c;
                int i34 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i34 == -1) {
                    Parcelable.Creator<ka8> creator = ka8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    ka8 ka8Var = (ka8) (byteArrayExtra != null ? n9f.a(byteArrayExtra, creator) : null);
                    if (ka8Var == null || (str = ka8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            bn9 a = lcf.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            ne1 ne1Var = (ne1) a.d;
                            pVar.y0 = ne1Var.c() + " *" + ne1Var.d();
                        } else {
                            TLRPC.TL_inputPaymentCredentialsGooglePay tL_inputPaymentCredentialsGooglePay = new TLRPC.TL_inputPaymentCredentialsGooglePay();
                            pVar.K0 = tL_inputPaymentCredentialsGooglePay;
                            tL_inputPaymentCredentialsGooglePay.payment_token = new TLRPC.TL_dataJSON();
                            pVar.K0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                pVar.y0 = "Android Pay";
                            } else {
                                pVar.y0 = optString;
                            }
                        }
                        pVar.j0();
                    } catch (JSONException e5) {
                        bg4.g(e5, true);
                    }
                } else if (i34 == 1) {
                    int i35 = w80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    bg4.d(sb.toString());
                }
                pVar.O0(true, false);
                pVar.K0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 27:
                b();
                return;
            case 28:
                sl8 sl8Var = (sl8) this.c;
                int i36 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i36 == sl8Var.a) {
                    sl8Var.setImageBitmap(bitmap);
                    sl8Var.c = true;
                    sl8Var.b = false;
                    return;
                }
                return;
            default:
                dr8 dr8Var = (dr8) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i37 = this.b;
                gw1 gw1Var = pm1Var.b;
                int i38 = gw1.Pd;
                gw1Var.Qa(i37);
                dr8Var.b(i37 == 1 || i37 == 13);
                return;
        }
    }

    public /* synthetic */ vc5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ vc5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

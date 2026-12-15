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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yc5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yc5(int i, int[] iArr, uj5 uj5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = uj5Var;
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
        wo6 wo6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        oj7 oj7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        oj7 oj7Var2;
        yc5 yc5Var = this;
        oj7 oj7Var3 = (oj7) yc5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) yc5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            oj7Var3.getUserConfig().y(0, oj7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (o21.a) {
                    cg4.b("search migrate id " + message2.id + " date " + ki6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (o21.a) {
                cg4.b("migrate step with id " + message.id + " date " + ki6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (o21.a) {
                    cg4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    oj7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, oj7Var3.getUserConfig().L, oj7Var3.getUserConfig().M, oj7Var3.getUserConfig().N, oj7Var3.getUserConfig().O, oj7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            wo6Var = new wo6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                si3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                wo6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = oj7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) wo6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (db7.B0(message3) == longValue) {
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
                    wo6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (o21.a) {
                    cg4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = oj7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = yc5Var.b;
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
                                oj7 oj7Var4 = oj7Var3;
                                try {
                                    oj7Var3.getUserConfig().w(i12, oj7Var3.getUserConfig().K, oj7Var3.getUserConfig().L, oj7Var3.getUserConfig().M, oj7Var3.getUserConfig().N, oj7Var4.getUserConfig().O, oj7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    oj7Var3 = oj7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    oj7Var3 = oj7Var4;
                                    z3 = z;
                                    cg4.g(e, z3);
                                    bm.f3(new ah7(oj7Var3, (byte) 10));
                                    return;
                                }
                            }
                            z2 = z3;
                            oj7Var2 = oj7Var3;
                            if (o21.a) {
                                cg4.b("migrate stop due to reached loaded dialogs " + ki6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            oj7Var2 = oj7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = db7.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) wo6Var.f(B0);
                        wo6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        oj7Var2 = oj7Var3;
                    }
                    i10++;
                    yc5Var = this;
                    oj7Var3 = oj7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                oj7Var = oj7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        oj7Var.getUserConfig().w(i14, oj7Var.getUserConfig().K, oj7Var.getUserConfig().L, oj7Var.getUserConfig().M, oj7Var.getUserConfig().N, oj7Var.getUserConfig().O, oj7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (o21.a) {
                        cg4.b(str2 + ki6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    oj7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        oj7Var.getUserConfig().O = message.peer_id.channel_id;
                        oj7Var.getUserConfig().N = 0L;
                        oj7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == oj7Var.getUserConfig().O) {
                                oj7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        oj7Var.getUserConfig().N = message.peer_id.chat_id;
                        oj7Var.getUserConfig().O = 0L;
                        oj7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == oj7Var.getUserConfig().N) {
                                oj7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        oj7Var.getUserConfig().M = message.peer_id.user_id;
                        oj7Var.getUserConfig().N = 0L;
                        oj7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == oj7Var.getUserConfig().M) {
                                oj7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    oj7Var3 = oj7Var;
                    oj7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                oj7Var = oj7Var3;
            }
            oj7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            cg4.g(e, z3);
            bm.f3(new ah7(oj7Var3, (byte) 10));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        oj7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        oj7Var3 = oj7Var;
    }

    private final void b() {
        vl8 vl8Var = (vl8) this.c;
        Uri uri = (Uri) this.d;
        int i = this.b;
        vl8Var.getClass();
        try {
            File file = new File(uri.getPath());
            int i2 = ilc.t0;
            Point point = bm.q;
            fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, i2, false, point.x, point.y, null, 0, true);
            Bitmap q = fnVar.q(0L, false);
            fnVar.u();
            bm.f3(new yc5((Object) vl8Var, i, (Object) q, (byte) 28));
        } catch (Throwable th) {
            cg4.g(th, true);
            bm.f3(new il8(vl8Var, (byte) 3));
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
                xf5 xf5Var = (xf5) this.c;
                de[] deVarArr = (de[]) this.d;
                int i4 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new pu0(xf5Var, i4, (byte) 6));
                    deVarArr[0].show();
                    return;
                }
                return;
            case 1:
                dk5 dk5Var = (dk5) this.c;
                int i5 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                s4a s4aVar = dk5Var.d;
                ek5 ek5Var = dk5Var.x;
                if (i5 == dk5Var.n) {
                    dk5Var.h = false;
                    TLRPC.Chat chat = ek5Var.L1;
                    zcb zcbVar = ek5Var.p1;
                    if (!bf2.T(chat)) {
                        wo6 wo6Var = s4aVar.h;
                        ArrayList arrayList2 = s4aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            TLObject tLObject = (TLObject) arrayList.get(i6);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                wo6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                wo6Var.k(db7.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        s4aVar.i();
                    }
                    int i7 = dk5Var.f - 1;
                    boolean z = zcbVar.getVisibility() == 0;
                    dk5Var.f();
                    if (dk5Var.f > i7) {
                        ek5Var.E0(i7);
                    }
                    if (dk5Var.h || s4aVar.e() || !ek5Var.j1.Y0()) {
                        return;
                    }
                    zcbVar.e(false, z);
                    return;
                }
                return;
            case 2:
                ql5 ql5Var = (ql5) this.c;
                int i8 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = ql5Var.R;
                int i9 = ql5Var.Q;
                if (i8 == ql5Var.W) {
                    String str3 = (ql5Var.e0[0] ? "$" : "#") + ql5Var.b0;
                    sfb sfbVar = ql5Var.T;
                    if (sfbVar == null || !TextUtils.equals(sfbVar.C, str3)) {
                        ql5Var.T = new sfb(i9, null, str3);
                    }
                    if (ql5Var.T.i.size() <= 0) {
                        ql5Var.T.p(4, true);
                    }
                    ql5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    ql5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        db7 db7Var = (db7) o40.h(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = ql5Var.c0;
                        tL_channels_searchPosts.offset_peer = oj7.s1(i9).m1(db7Var.k.peer_id);
                    }
                    ql5Var.X = ConnectionsManager.getInstance(i9).sendRequest(tL_channels_searchPosts, new zh7((Object) ql5Var, i8, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                m56 m56Var = (m56) this.c;
                d21 d21Var = (d21) this.d;
                int i10 = this.b;
                if (m56Var.x0.getCurrentBrush() instanceof d21) {
                    m56Var.L0 = true;
                }
                m56Var.s(d21Var);
                g48 g48Var = m56Var.U0;
                int i11 = g48Var.d + 1;
                g48Var.a(i11);
                bm.O3(g48Var.a[i11], i10);
                g48Var.e = true;
                return;
            case 4:
                int i12 = this.b;
                int[] iArr = (int[]) this.c;
                uj5 uj5Var = (uj5) this.d;
                String str4 = LaunchActivity.D1;
                ConnectionsManager.getInstance(i12).cancelRequest(iArr[0], true);
                if (uj5Var != null) {
                    uj5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i13 = this.b;
                ue6 ue6Var = (ue6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    we6 we6Var = (we6) it.next();
                    if (!we6Var.d) {
                        if (i13 != -1) {
                            we6Var.b.b(i13);
                        }
                        we6Var.c = true;
                        ue6Var.invoke(we6Var.a);
                    }
                }
                return;
            case 6:
                uu6 uu6Var = (uu6) this.c;
                rga rgaVar = (rga) this.d;
                int i14 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.K1;
                String str5 = uu6Var.b;
                if (str5 != null && !str5.isEmpty()) {
                    rgaVar.b = uu6Var.b;
                    rgaVar.M = true;
                    if (uu6Var.c != null) {
                        rgaVar.N = new ArrayList();
                        while (true) {
                            int i15 = i + 1;
                            if (i15 < uu6Var.c.length) {
                                TLRPC.TL_transcriptionTimestamp tL_transcriptionTimestamp = new TLRPC.TL_transcriptionTimestamp();
                                int[] iArr2 = uu6Var.c;
                                tL_transcriptionTimestamp.offset = iArr2[i];
                                tL_transcriptionTimestamp.time_ms = iArr2[i15];
                                rgaVar.N.add(tL_transcriptionTimestamp);
                                i += 2;
                            }
                        }
                    }
                }
                tga.B(i14).q0(rgaVar);
                return;
            case 7:
                sy6 sy6Var = (sy6) this.c;
                int i16 = this.b;
                cnc cncVar = (cnc) this.d;
                ArrayList arrayList4 = new ArrayList();
                long j = 0;
                try {
                    sQLiteCursor = sy6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i16 + 1), new Object[0]);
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
                        j = sy6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        cg4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                sy6Var.B1(i16, arrayList4, true, i3, j, new xt3(cncVar, arrayList4, (byte) 1));
                return;
            case 8:
                sy6 sy6Var2 = (sy6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i18 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        sy6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = sy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i18);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = sy6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i18);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 9:
                my6 my6Var = (my6) this.c;
                my6 my6Var2 = (my6) this.d;
                int i19 = this.b;
                SparseArray sparseArray = my6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i19);
                if (arrayList5 != null) {
                    arrayList5.remove(my6Var2);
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
                    oj7.s1(i20).j4(wq1Var.a, false, false);
                }
                ro4 ro4Var = wq1Var.c;
                id6 id6Var = wq1Var.b;
                wq1Var.setEnabled(wq1Var.a != null);
                TLRPC.User user = wq1Var.a;
                if (user != null) {
                    id6Var.setText(bm.Q2(ki6.a0(null, null, 2131748317, wlc.r(user)), -1, 2, new hu((Object) wq1Var, user.id, (byte) 20), null));
                }
                id6Var.animate().alpha(1.0f).setDuration(220L).start();
                ro4Var.animate().alpha(0.0f).setDuration(220L).setListener(new gj4(ro4Var)).start();
                return;
            case 11:
                oj7 oj7Var = (oj7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i21 = this.b;
                if (tLObject3 != null) {
                    oj7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = oj7Var.Z3.edit();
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
                    oj7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i21);
                    edit.apply();
                    if (oj7Var.m2 == 0) {
                        oj7Var.getUserConfig().T = true;
                        oj7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 12:
                a();
                return;
            case 13:
                oj7 oj7Var2 = (oj7) this.c;
                int i23 = this.b;
                e eVar = (e) this.d;
                oj7Var2.getConnectionsManager().cancelRequest(i23, true);
                eVar.setVisibleDialog(null);
                return;
            case 14:
                wi7 wi7Var = (wi7) this.c;
                int i24 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = wi7Var.b;
                arrayList6.clear();
                wi7Var.f = -1;
                wi7Var.g = -1;
                for (int i25 = 0; i25 < i24; i25++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                wi7Var.h.getNotificationCenter().k(uv7.h3, wi7Var);
                wi7Var.a(0, 80);
                return;
            case 15:
                ((cm7) this.c).getNotificationCenter().k(uv7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 16:
                cm7 cm7Var = (cm7) this.c;
                int i26 = this.b;
                sr0 sr0Var = (sr0) this.d;
                xl7 xl7Var = new xl7();
                try {
                    try {
                        SQLiteCursor queryFinalized = cm7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i26, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    xl7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    xl7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = cm7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i26 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            xl7Var.a.add(TLdeserialize);
                                            cm7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            cm7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    cm7Var.p(e, true);
                                    bm.f3(new df7(sr0Var, xl7Var, (byte) 29));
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
                                cm7Var.R(TextUtils.join(",", arrayList8), xl7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                cm7Var.m0(arrayList7, xl7Var.b, false);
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
                bm.f3(new df7(sr0Var, xl7Var, (byte) 29));
                return;
            case 17:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 18:
                xl7 xl7Var2 = (xl7) this.c;
                int i27 = this.b;
                wl4 wl4Var = (wl4) this.d;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList9 = xl7Var2.b;
                ArrayList arrayList10 = xl7Var2.a;
                int size2 = arrayList9.size();
                int i28 = 0;
                while (i28 < size2) {
                    Object obj = arrayList9.get(i28);
                    i28++;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    hashMap2.put(Long.valueOf(user2.id), user2);
                }
                ArrayList arrayList11 = xl7Var2.c;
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
                    arrayList12.add(new db7(i27, (TLRPC.Message) obj3, (AbstractMap) hashMap2, (AbstractMap) hashMap3, false, false));
                }
                bm.f3(new qa6(i27, wl4Var, xl7Var2, arrayList12));
                return;
            case 19:
                ((pt7) this.c).p0(this.b, (wl4) this.d);
                return;
            case 20:
                ((uv7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 21:
                sx7 sx7Var = (sx7) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                int i30 = this.b;
                sx7Var.w.addAll(0, arrayList13);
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
                b28 b28Var = (b28) this.c;
                z85 z85Var = (z85) this.d;
                int i31 = this.b;
                b28Var.run();
                bm.f3(new xn0(bm.V2(ki6.a0(null, null, 2131749495, y18.n(z85Var.b), ki6.x(i31, true))), c == true ? 1 : 0));
                return;
            case 23:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 24:
                u58 u58Var = (u58) this.c;
                d21 d21Var2 = (d21) this.d;
                int i32 = this.b;
                if (u58Var.p0.getCurrentBrush() instanceof d21) {
                    u58Var.D0 = true;
                }
                u58Var.s(d21Var2);
                g48 g48Var2 = u58Var.L0;
                int i33 = g48Var2.d + 1;
                g48Var2.a(i33);
                bm.O3(g48Var2.a[i33], i32);
                g48Var2.e = true;
                return;
            case 25:
                e68 e68Var = (e68) this.c;
                e68Var.e((ema) this.d, this.b, e68Var.h);
                e68Var.h = null;
                return;
            case 26:
                p pVar = (p) this.c;
                int i34 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i34 == -1) {
                    Parcelable.Creator<na8> creator = na8.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    na8 na8Var = (na8) (byteArrayExtra != null ? r9f.a(byteArrayExtra, creator) : null);
                    if (na8Var == null || (str = na8Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            en9 a = pcf.a(string);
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
                        cg4.g(e5, true);
                    }
                } else if (i34 == 1) {
                    int i35 = w80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    cg4.d(sb.toString());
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
                vl8 vl8Var = (vl8) this.c;
                int i36 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i36 == vl8Var.a) {
                    vl8Var.setImageBitmap(bitmap);
                    vl8Var.c = true;
                    vl8Var.b = false;
                    return;
                }
                return;
            default:
                gr8 gr8Var = (gr8) this.c;
                pm1 pm1Var = (pm1) this.d;
                int i37 = this.b;
                gw1 gw1Var = pm1Var.b;
                int i38 = gw1.Pd;
                gw1Var.Qa(i37);
                gr8Var.b(i37 == 1 || i37 == 13);
                return;
        }
    }

    public /* synthetic */ yc5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ yc5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

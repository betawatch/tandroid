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
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.p;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yb5(int i, int[] iArr, b76 b76Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = b76Var;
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
        vn6 vn6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        li7 li7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        li7 li7Var2;
        yb5 yb5Var = this;
        li7 li7Var3 = (li7) yb5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) yb5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            li7Var3.getUserConfig().y(0, li7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (o21.a) {
                    lf4.b("search migrate id " + message2.id + " date " + jh6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (o21.a) {
                lf4.b("migrate step with id " + message.id + " date " + jh6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (o21.a) {
                    lf4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    li7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, li7Var3.getUserConfig().L, li7Var3.getUserConfig().M, li7Var3.getUserConfig().N, li7Var3.getUserConfig().O, li7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            vn6Var = new vn6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                fi3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                vn6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = li7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) vn6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (ca7.B0(message3) == longValue) {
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
                    vn6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (o21.a) {
                    lf4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = li7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    i4 = yb5Var.b;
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
                                li7 li7Var4 = li7Var3;
                                try {
                                    li7Var3.getUserConfig().w(i12, li7Var3.getUserConfig().K, li7Var3.getUserConfig().L, li7Var3.getUserConfig().M, li7Var3.getUserConfig().N, li7Var4.getUserConfig().O, li7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    li7Var3 = li7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    li7Var3 = li7Var4;
                                    z3 = z;
                                    lf4.g(e, z3);
                                    am.f3(new xf7(li7Var3, (byte) 10));
                                    return;
                                }
                            }
                            z2 = z3;
                            li7Var2 = li7Var3;
                            if (o21.a) {
                                lf4.b("migrate stop due to reached loaded dialogs " + jh6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            li7Var2 = li7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = ca7.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) vn6Var.f(B0);
                        vn6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        li7Var2 = li7Var3;
                    }
                    i10++;
                    yb5Var = this;
                    li7Var3 = li7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                li7Var = li7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        li7Var.getUserConfig().w(i14, li7Var.getUserConfig().K, li7Var.getUserConfig().L, li7Var.getUserConfig().M, li7Var.getUserConfig().N, li7Var.getUserConfig().O, li7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (o21.a) {
                        lf4.b(str2 + jh6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    li7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        li7Var.getUserConfig().O = message.peer_id.channel_id;
                        li7Var.getUserConfig().N = 0L;
                        li7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == li7Var.getUserConfig().O) {
                                li7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        li7Var.getUserConfig().N = message.peer_id.chat_id;
                        li7Var.getUserConfig().O = 0L;
                        li7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == li7Var.getUserConfig().N) {
                                li7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        li7Var.getUserConfig().M = message.peer_id.user_id;
                        li7Var.getUserConfig().N = 0L;
                        li7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == li7Var.getUserConfig().M) {
                                li7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    li7Var3 = li7Var;
                    li7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                li7Var = li7Var3;
            }
            li7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            lf4.g(e, z3);
            am.f3(new xf7(li7Var3, (byte) 10));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        li7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        li7Var3 = li7Var;
    }

    private final void b() {
        aq8 aq8Var = (aq8) this.c;
        hw1 hw1Var = ((qm1) this.d).b;
        int i = hw1.Qd;
        int i2 = this.b;
        hw1Var.Ua(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        aq8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x06a6, code lost:
    
        if (r8 == null) goto L233;
     */
    /* JADX WARN: Type inference failed for: r9v0, types: [byte] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v4, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        String str;
        long j = 0;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r9 = 0;
        int i2 = 0;
        int i3 = 0;
        boolean z = true;
        switch (this.a) {
            case 0:
                xe5 xe5Var = (xe5) this.c;
                ce[] ceVarArr = (ce[]) this.d;
                int i4 = this.b;
                ce ceVar = ceVarArr[0];
                if (ceVar != null) {
                    ceVar.setOnCancelListener(new pu0(xe5Var, i4, (byte) 6));
                    ceVarArr[0].show();
                    return;
                }
                return;
            case 1:
                dj5 dj5Var = (dj5) this.c;
                int i5 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                g3a g3aVar = dj5Var.d;
                ej5 ej5Var = dj5Var.x;
                if (i5 == dj5Var.n) {
                    dj5Var.h = false;
                    TLRPC.Chat chat = ej5Var.L1;
                    gbb gbbVar = ej5Var.p1;
                    if (!ve2.T(chat)) {
                        vn6 vn6Var = g3aVar.h;
                        ArrayList arrayList2 = g3aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            TLObject tLObject = (TLObject) arrayList.get(i6);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                vn6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                vn6Var.k(ca7.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        g3aVar.i();
                    }
                    int i7 = dj5Var.f - 1;
                    boolean z2 = gbbVar.getVisibility() == 0;
                    dj5Var.f();
                    if (dj5Var.f > i7) {
                        ej5Var.E0(i7);
                    }
                    if (dj5Var.h || g3aVar.e() || !ej5Var.j1.X0()) {
                        return;
                    }
                    gbbVar.e(false, z2);
                    return;
                }
                return;
            case 2:
                qk5 qk5Var = (qk5) this.c;
                int i8 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = qk5Var.R;
                int i9 = qk5Var.Q;
                if (i8 == qk5Var.W) {
                    String str3 = (qk5Var.e0[0] ? "$" : "#") + qk5Var.b0;
                    aeb aebVar = qk5Var.T;
                    if (aebVar == null || !TextUtils.equals(aebVar.C, str3)) {
                        qk5Var.T = new aeb(i9, null, str3);
                    }
                    if (qk5Var.T.i.size() <= 0) {
                        qk5Var.T.p(4, true);
                    }
                    qk5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    qk5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        ca7 ca7Var = (ca7) j10.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = qk5Var.c0;
                        tL_channels_searchPosts.offset_peer = li7.s1(i9).m1(ca7Var.k.peer_id);
                    }
                    qk5Var.X = ConnectionsManager.getInstance(i9).sendRequest(tL_channels_searchPosts, new wg7((Object) qk5Var, i8, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                l46 l46Var = (l46) this.c;
                d21 d21Var = (d21) this.d;
                int i10 = this.b;
                if (l46Var.w0.getCurrentBrush() instanceof d21) {
                    l46Var.K0 = true;
                }
                l46Var.s(d21Var);
                w28 w28Var = l46Var.T0;
                int i11 = w28Var.d + 1;
                w28Var.a(i11);
                am.O3(w28Var.a[i11], i10);
                w28Var.e = true;
                return;
            case 4:
                int i12 = this.b;
                int[] iArr = (int[]) this.c;
                b76 b76Var = (b76) this.d;
                String str4 = LaunchActivity.D1;
                ConnectionsManager.getInstance(i12).cancelRequest(iArr[0], true);
                if (b76Var != null) {
                    b76Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i13 = this.b;
                td6 td6Var = (td6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    vd6 vd6Var = (vd6) it.next();
                    if (!vd6Var.d) {
                        if (i13 != -1) {
                            vd6Var.b.b(i13);
                        }
                        vd6Var.c = true;
                        td6Var.invoke(vd6Var.a);
                    }
                }
                return;
            case 6:
                rx6 rx6Var = (rx6) this.c;
                int i14 = this.b;
                xkc xkcVar = (xkc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = rx6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i14 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i15 = 0; i15 < readInt32; i15++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        r9 = sQLiteCursor.intValue(1);
                        j = rx6.s(arrayList4);
                        i3 = r9;
                    }
                } catch (Throwable th) {
                    try {
                        lf4.g(th, true);
                        i3 = r9;
                        i = r9;
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                i = i3;
                rx6Var.B1(i14, arrayList4, true, i, j, new gt3(xkcVar, arrayList4, (byte) 1));
                return;
            case 7:
                rx6 rx6Var2 = (rx6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i16 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        rx6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = rx6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i16);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = rx6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i16);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    lf4.g(e, true);
                    return;
                }
            case 8:
                lx6 lx6Var = (lx6) this.c;
                lx6 lx6Var2 = (lx6) this.d;
                int i17 = this.b;
                SparseArray sparseArray = lx6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i17);
                if (arrayList5 != null) {
                    arrayList5.remove(lx6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i17);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                yq1 yq1Var = (yq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i18 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    yq1Var.a = (TLRPC.User) tLObject2;
                    li7.s1(i18).j4(yq1Var.a, false, false);
                }
                ao4 ao4Var = yq1Var.c;
                hc6 hc6Var = yq1Var.b;
                yq1Var.setEnabled(yq1Var.a != null);
                TLRPC.User user = yq1Var.a;
                if (user != null) {
                    hc6Var.setText(am.Q2(jh6.a0(null, null, 2131748326, rjc.r(user)), -1, 2, new gu((Object) yq1Var, user.id, (byte) 20), null));
                }
                hc6Var.animate().alpha(1.0f).setDuration(220L).start();
                ao4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ri4(ao4Var)).start();
                return;
            case 10:
                li7 li7Var = (li7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject3 != null) {
                    li7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = li7Var.Z3.edit();
                    int i20 = tL_peerNotifySettings.flags & 1;
                    if (i19 == 0) {
                        if (i20 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i19 == 1) {
                        if (i20 != 0) {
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
                        if (i20 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    li7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i19);
                    edit.apply();
                    if (li7Var.m2 == 0) {
                        li7Var.getUserConfig().T = true;
                        li7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                li7 li7Var2 = (li7) this.c;
                int i21 = this.b;
                e eVar = (e) this.d;
                li7Var2.getConnectionsManager().cancelRequest(i21, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                th7 th7Var = (th7) this.c;
                int i22 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = th7Var.b;
                arrayList6.clear();
                th7Var.f = -1;
                th7Var.g = -1;
                for (int i23 = 0; i23 < i22; i23++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                th7Var.h.getNotificationCenter().k(ru7.h3, th7Var);
                th7Var.a(0, 80);
                return;
            case 14:
                ((zk7) this.c).getNotificationCenter().k(ru7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                zk7 zk7Var = (zk7) this.c;
                int i24 = this.b;
                sr0 sr0Var = (sr0) this.d;
                uk7 uk7Var = new uk7();
                try {
                    try {
                        SQLiteCursor queryFinalized = zk7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i24, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    uk7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    uk7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = zk7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i24 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            uk7Var.a.add(TLdeserialize);
                                            zk7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            zk7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    zk7Var.p(e, true);
                                    am.f3(new zd7(sr0Var, uk7Var, (byte) 28));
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
                                zk7Var.R(TextUtils.join(",", arrayList8), uk7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                zk7Var.m0(arrayList7, uk7Var.b, false);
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
                am.f3(new zd7(sr0Var, uk7Var, (byte) 28));
                return;
            case 16:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 17:
                uk7 uk7Var2 = (uk7) this.c;
                int i25 = this.b;
                hl4 hl4Var = (hl4) this.d;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList9 = uk7Var2.b;
                ArrayList arrayList10 = uk7Var2.a;
                int size2 = arrayList9.size();
                int i26 = 0;
                while (i26 < size2) {
                    Object obj = arrayList9.get(i26);
                    i26++;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    hashMap2.put(Long.valueOf(user2.id), user2);
                }
                ArrayList arrayList11 = uk7Var2.c;
                int size3 = arrayList11.size();
                int i27 = 0;
                while (i27 < size3) {
                    Object obj2 = arrayList11.get(i27);
                    i27++;
                    TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                    hashMap3.put(Long.valueOf(chat2.id), chat2);
                }
                ArrayList arrayList12 = new ArrayList(arrayList10.size());
                int size4 = arrayList10.size();
                while (i2 < size4) {
                    Object obj3 = arrayList10.get(i2);
                    i2++;
                    arrayList12.add(new ca7(i25, (TLRPC.Message) obj3, (AbstractMap) hashMap2, (AbstractMap) hashMap3, false, false));
                }
                am.f3(new p96(i25, hl4Var, uk7Var2, arrayList12));
                return;
            case 18:
                ((ms7) this.c).p0(this.b, (hl4) this.d);
                return;
            case 19:
                ((ru7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                pw7 pw7Var = (pw7) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                int i28 = this.b;
                pw7Var.w.addAll(0, arrayList13);
                if (a.x || !a.w) {
                    if (i28 == 3 || ((i28 == 1 && a.w) || (i28 == 2 && !a.w))) {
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
                t08 t08Var = (t08) this.c;
                e85 e85Var = (e85) this.d;
                int i29 = this.b;
                t08Var.run();
                am.f3(new xn0(am.V2(jh6.a0(null, null, 2131749504, q08.n(e85Var.b), jh6.x(i29, true))), z ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                m48 m48Var = (m48) this.c;
                d21 d21Var2 = (d21) this.d;
                int i30 = this.b;
                if (m48Var.o0.getCurrentBrush() instanceof d21) {
                    m48Var.C0 = true;
                }
                m48Var.s(d21Var2);
                w28 w28Var2 = m48Var.K0;
                int i31 = w28Var2.d + 1;
                w28Var2.a(i31);
                am.O3(w28Var2.a[i31], i30);
                w28Var2.e = true;
                return;
            case 24:
                x48 x48Var = (x48) this.c;
                x48Var.e((oka) this.d, this.b, x48Var.h);
                x48Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i32 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i32 == -1) {
                    Parcelable.Creator<f98> creator = f98.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    f98 f98Var = (f98) (byteArrayExtra != null ? j7f.a(byteArrayExtra, creator) : null);
                    if (f98Var == null || (str = f98Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            op9 a = o9f.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            je1 je1Var = (je1) a.d;
                            pVar.y0 = je1Var.c() + " *" + je1Var.d();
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
                        lf4.g(e5, true);
                    }
                } else if (i32 == 1) {
                    int i33 = v80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    lf4.d(sb.toString());
                }
                pVar.O0(true, false);
                pVar.K0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                pk8 pk8Var = (pk8) this.c;
                Uri uri = (Uri) this.d;
                int i34 = this.b;
                pk8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i35 = djc.t0;
                    Point point = am.q;
                    en enVar = new en(file, true, 0L, 0, null, null, null, 0L, i35, false, point.x, point.y, null, 0, true);
                    Bitmap q = enVar.q(0L, false);
                    enVar.u();
                    am.f3(new yb5((Object) pk8Var, i34, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    lf4.g(th5, true);
                    am.f3(new ok8(pk8Var, r9));
                    return;
                }
            case 27:
                pk8 pk8Var2 = (pk8) this.c;
                int i36 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i36 == pk8Var2.a) {
                    pk8Var2.setImageBitmap(bitmap);
                    pk8Var2.c = true;
                    pk8Var2.b = false;
                    return;
                }
                return;
            case 28:
                b();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i37 = this.b;
                RectF rectF = ProfileActivity.s7;
                am.g(str5);
                if (i37 == profileActivity.X2) {
                    m41.b0(profileActivity).i(jh6.M0(2131753707, null)).j();
                    return;
                } else {
                    m41.b0(profileActivity).i(jh6.M0(2131743766, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ yb5(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ yb5(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

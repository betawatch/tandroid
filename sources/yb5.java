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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yb5 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yb5(int i, int[] iArr, ui5 ui5Var) {
        this.a = (byte) 4;
        this.b = i;
        this.c = iArr;
        this.d = ui5Var;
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
        wn6 wn6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        xi7 xi7Var;
        int i3;
        TLRPC.Peer peer;
        int i4;
        String str;
        boolean z2;
        xi7 xi7Var2;
        yb5 yb5Var = this;
        xi7 xi7Var3 = (xi7) yb5Var.c;
        TLRPC.messages_Dialogs messages_dialogs = (TLRPC.messages_Dialogs) yb5Var.d;
        boolean z3 = true;
        try {
            i = 0;
            xi7Var3.getUserConfig().y(0, xi7Var3.getUserConfig().m(0) + messages_dialogs.dialogs.size());
            message = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= messages_dialogs.messages.size()) {
                    break;
                }
                TLRPC.Message message2 = messages_dialogs.messages.get(i5);
                if (o21.a) {
                    mf4.b("search migrate id " + message2.id + " date " + kh6.D0().y0().format(message2.date * 1000));
                }
                if (message == null || message2.date < message.date) {
                    message = message2;
                }
                i5++;
            }
            if (o21.a) {
                mf4.b("migrate step with id " + message.id + " date " + kh6.D0().y0().format(message.date * 1000));
            }
            if (messages_dialogs.dialogs.size() >= 100) {
                i2 = message.id;
            } else {
                if (o21.a) {
                    mf4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    xi7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, xi7Var3.getUserConfig().L, xi7Var3.getUserConfig().M, xi7Var3.getUserConfig().N, xi7Var3.getUserConfig().O, xi7Var3.getUserConfig().P);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(messages_dialogs.dialogs.size() * 12);
            wn6Var = new wn6();
            for (int i8 = 0; i8 < messages_dialogs.dialogs.size(); i8++) {
                TLRPC.Dialog dialog = messages_dialogs.dialogs.get(i8);
                gi3.w(dialog);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(dialog.id);
                wn6Var.k(dialog.id, dialog);
            }
            SQLiteDatabase sQLiteDatabase = xi7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    TLRPC.Dialog dialog2 = (TLRPC.Dialog) wn6Var.f(longValue);
                    if (dialog2 != null) {
                        if (dialog2.folder_id == intValue) {
                            messages_dialogs.dialogs.remove(dialog2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= messages_dialogs.messages.size()) {
                                    break;
                                }
                                TLRPC.Message message3 = messages_dialogs.messages.get(i9);
                                if (pa7.B0(message3) == longValue) {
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
                    wn6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (o21.a) {
                    mf4.b("migrate found missing dialogs " + messages_dialogs.dialogs.size());
                }
                queryFinalized = xi7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                                xi7 xi7Var4 = xi7Var3;
                                try {
                                    xi7Var3.getUserConfig().w(i12, xi7Var3.getUserConfig().K, xi7Var3.getUserConfig().L, xi7Var3.getUserConfig().M, xi7Var3.getUserConfig().N, xi7Var4.getUserConfig().O, xi7Var4.getUserConfig().P);
                                    i11 = i12 + 1;
                                    xi7Var3 = xi7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    xi7Var3 = xi7Var4;
                                    z3 = z;
                                    mf4.g(e, z3);
                                    bm.f3(new kg7(xi7Var3, (byte) 10));
                                    return;
                                }
                            }
                            z2 = z3;
                            xi7Var2 = xi7Var3;
                            if (o21.a) {
                                mf4.b("migrate stop due to reached loaded dialogs " + kh6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            xi7Var2 = xi7Var3;
                        }
                        messages_dialogs.messages.remove(i10);
                        i10--;
                        long B0 = pa7.B0(message4);
                        TLRPC.Dialog dialog3 = (TLRPC.Dialog) wn6Var.f(B0);
                        wn6Var.l(B0);
                        if (dialog3 != null) {
                            messages_dialogs.dialogs.remove(dialog3);
                        }
                    } else {
                        z2 = z3;
                        xi7Var2 = xi7Var3;
                    }
                    i10++;
                    yb5Var = this;
                    xi7Var3 = xi7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                xi7Var = xi7Var3;
                if (message != null && message.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        xi7Var.getUserConfig().w(i14, xi7Var.getUserConfig().K, xi7Var.getUserConfig().L, xi7Var.getUserConfig().M, xi7Var.getUserConfig().N, xi7Var.getUserConfig().O, xi7Var.getUserConfig().P);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (o21.a) {
                        mf4.b(str2 + kh6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    xi7Var.getUserConfig().L = message.date;
                    peer = message.peer_id;
                    if (peer.channel_id == 0) {
                        xi7Var.getUserConfig().O = message.peer_id.channel_id;
                        xi7Var.getUserConfig().N = 0L;
                        xi7Var.getUserConfig().M = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat = messages_dialogs.chats.get(i15);
                            if (chat.id == xi7Var.getUserConfig().O) {
                                xi7Var.getUserConfig().P = chat.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (peer.chat_id != 0) {
                        xi7Var.getUserConfig().N = message.peer_id.chat_id;
                        xi7Var.getUserConfig().O = 0L;
                        xi7Var.getUserConfig().M = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= messages_dialogs.chats.size()) {
                                break;
                            }
                            TLRPC.Chat chat2 = messages_dialogs.chats.get(i16);
                            if (chat2.id == xi7Var.getUserConfig().N) {
                                xi7Var.getUserConfig().P = chat2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (peer.user_id != 0) {
                        xi7Var.getUserConfig().M = message.peer_id.user_id;
                        xi7Var.getUserConfig().N = 0L;
                        xi7Var.getUserConfig().O = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= messages_dialogs.users.size()) {
                                break;
                            }
                            TLRPC.User user = messages_dialogs.users.get(i17);
                            if (user.id == xi7Var.getUserConfig().M) {
                                xi7Var.getUserConfig().P = user.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    xi7Var3 = xi7Var;
                    xi7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                xi7Var = xi7Var3;
            }
            xi7Var3.U3(messages_dialogs, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            mf4.g(e, z3);
            bm.f3(new kg7(xi7Var3, (byte) 10));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        xi7Var.getUserConfig().L = message.date;
        peer = message.peer_id;
        if (peer.channel_id == 0) {
        }
        xi7Var3 = xi7Var;
    }

    private final void b() {
        kq8 kq8Var = (kq8) this.c;
        kw1 kw1Var = ((tm1) this.d).b;
        int i = kw1.Md;
        int i2 = this.b;
        kw1Var.Ta(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        kq8Var.b(z);
    }

    /* JADX WARN: Code restructure failed: missing block: B:285:0x06a6, code lost:
    
        if (r8 == null) goto L233;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        String str;
        long j = 0;
        byte b = 2;
        SQLiteCursor sQLiteCursor = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLiteCursor sQLiteCursor3 = null;
        int i = 0;
        char c = 1;
        switch (this.a) {
            case 0:
                xe5 xe5Var = (xe5) this.c;
                de[] deVarArr = (de[]) this.d;
                int i2 = this.b;
                de deVar = deVarArr[0];
                if (deVar != null) {
                    deVar.setOnCancelListener(new pu0(xe5Var, i2, (byte) 6));
                    deVarArr[0].show();
                    return;
                }
                return;
            case 1:
                ej5 ej5Var = (ej5) this.c;
                int i3 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                p3a p3aVar = ej5Var.d;
                fj5 fj5Var = ej5Var.x;
                if (i3 == ej5Var.n) {
                    ej5Var.h = false;
                    TLRPC.Chat chat = fj5Var.L1;
                    kbb kbbVar = fj5Var.p1;
                    if (!we2.T(chat)) {
                        wn6 wn6Var = p3aVar.h;
                        ArrayList arrayList2 = p3aVar.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i4 = 0; i4 < size; i4++) {
                            TLObject tLObject = (TLObject) arrayList.get(i4);
                            if (tLObject instanceof TLRPC.ChatParticipant) {
                                wn6Var.k(((TLRPC.ChatParticipant) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                wn6Var.k(pa7.C1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        p3aVar.i();
                    }
                    int i5 = ej5Var.f - 1;
                    boolean z = kbbVar.getVisibility() == 0;
                    ej5Var.f();
                    if (ej5Var.f > i5) {
                        fj5Var.E0(i5);
                    }
                    if (ej5Var.h || p3aVar.e() || !fj5Var.j1.X0()) {
                        return;
                    }
                    kbbVar.e(false, z);
                    return;
                }
                return;
            case 2:
                rk5 rk5Var = (rk5) this.c;
                int i6 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = rk5Var.R;
                int i7 = rk5Var.Q;
                if (i6 == rk5Var.W) {
                    String str3 = (rk5Var.e0[0] ? "$" : "#") + rk5Var.b0;
                    feb febVar = rk5Var.T;
                    if (febVar == null || !TextUtils.equals(febVar.C, str3)) {
                        rk5Var.T = new feb(i7, null, str3);
                    }
                    if (rk5Var.T.i.size() <= 0) {
                        rk5Var.T.p(4, true);
                    }
                    rk5Var.S = true;
                    TLRPC.TL_channels_searchPosts tL_channels_searchPosts = new TLRPC.TL_channels_searchPosts();
                    tL_channels_searchPosts.flags |= 1;
                    rk5Var.b0 = str2;
                    tL_channels_searchPosts.hashtag = str2;
                    tL_channels_searchPosts.limit = 10;
                    if (arrayList3.isEmpty()) {
                        tL_channels_searchPosts.offset_peer = new TLRPC.TL_inputPeerEmpty();
                    } else {
                        pa7 pa7Var = (pa7) k10.g(1, arrayList3);
                        tL_channels_searchPosts.offset_rate = rk5Var.c0;
                        tL_channels_searchPosts.offset_peer = xi7.s1(i7).m1(pa7Var.k.peer_id);
                    }
                    rk5Var.X = ConnectionsManager.getInstance(i7).sendRequest(tL_channels_searchPosts, new jh7((Object) rk5Var, i6, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 3:
                o46 o46Var = (o46) this.c;
                d21 d21Var = (d21) this.d;
                int i8 = this.b;
                if (o46Var.w0.getCurrentBrush() instanceof d21) {
                    o46Var.K0 = true;
                }
                o46Var.s(d21Var);
                i38 i38Var = o46Var.T0;
                int i9 = i38Var.d + 1;
                i38Var.a(i9);
                bm.O3(i38Var.a[i9], i8);
                i38Var.e = true;
                return;
            case 4:
                int i10 = this.b;
                int[] iArr = (int[]) this.c;
                ui5 ui5Var = (ui5) this.d;
                String str4 = LaunchActivity.C1;
                ConnectionsManager.getInstance(i10).cancelRequest(iArr[0], true);
                if (ui5Var != null) {
                    ui5Var.run();
                    return;
                }
                return;
            case 5:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i11 = this.b;
                ud6 ud6Var = (ud6) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    wd6 wd6Var = (wd6) it.next();
                    if (!wd6Var.d) {
                        if (i11 != -1) {
                            wd6Var.b.b(i11);
                        }
                        wd6Var.c = true;
                        ud6Var.invoke(wd6Var.a);
                    }
                }
                return;
            case 6:
                dy6 dy6Var = (dy6) this.c;
                int i12 = this.b;
                glc glcVar = (glc) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = dy6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i12 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i13 = 0; i13 < readInt32; i13++) {
                                arrayList4.add(TLRPC.messages_StickerSet.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = dy6.s(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        mf4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                dy6Var.B1(i12, arrayList4, true, i, j, new it3(glcVar, arrayList4, (byte) 1));
                return;
            case 7:
                dy6 dy6Var2 = (dy6) this.c;
                TLRPC.TL_help_premiumPromo tL_help_premiumPromo = (TLRPC.TL_help_premiumPromo) this.d;
                int i14 = this.b;
                try {
                    if (tL_help_premiumPromo != null) {
                        dy6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = dy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_help_premiumPromo.getObjectSize());
                        tL_help_premiumPromo.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i14);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = dy6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i14);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 8:
                xx6 xx6Var = (xx6) this.c;
                xx6 xx6Var2 = (xx6) this.d;
                int i15 = this.b;
                SparseArray sparseArray = xx6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i15);
                if (arrayList5 != null) {
                    arrayList5.remove(xx6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i15);
                        return;
                    }
                    return;
                }
                return;
            case 9:
                ar1 ar1Var = (ar1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i16 = this.b;
                if (tLObject2 instanceof TLRPC.User) {
                    ar1Var.a = (TLRPC.User) tLObject2;
                    xi7.s1(i16).j4(ar1Var.a, false, false);
                }
                bo4 bo4Var = ar1Var.c;
                ic6 ic6Var = ar1Var.b;
                ar1Var.setEnabled(ar1Var.a != null);
                TLRPC.User user = ar1Var.a;
                if (user != null) {
                    ic6Var.setText(bm.Q2(kh6.a0(null, null, 2131748334, bkc.r(user)), -1, 2, new gu((Object) ar1Var, user.id, (byte) 20), null));
                }
                ic6Var.animate().alpha(1.0f).setDuration(220L).start();
                bo4Var.animate().alpha(0.0f).setDuration(220L).setListener(new si4(bo4Var)).start();
                return;
            case 10:
                xi7 xi7Var = (xi7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i17 = this.b;
                if (tLObject3 != null) {
                    xi7Var.m2--;
                    TLRPC.TL_peerNotifySettings tL_peerNotifySettings = (TLRPC.TL_peerNotifySettings) tLObject3;
                    SharedPreferences.Editor edit = xi7Var.Z3.edit();
                    int i18 = tL_peerNotifySettings.flags & 1;
                    if (i17 == 0) {
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewGroup", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", tL_peerNotifySettings.mute_until);
                        }
                    } else if (i17 == 1) {
                        if (i18 != 0) {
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
                        if (i18 != 0) {
                            edit.putBoolean("EnablePreviewChannel", tL_peerNotifySettings.show_previews);
                        }
                        if ((tL_peerNotifySettings.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", tL_peerNotifySettings.mute_until);
                        }
                    }
                    xi7Var.getNotificationsController().h0.a(tL_peerNotifySettings.android_sound, edit, 0L, 0L, i17);
                    edit.apply();
                    if (xi7Var.m2 == 0) {
                        xi7Var.getUserConfig().T = true;
                        xi7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                a();
                return;
            case 12:
                xi7 xi7Var2 = (xi7) this.c;
                int i19 = this.b;
                e eVar = (e) this.d;
                xi7Var2.getConnectionsManager().cancelRequest(i19, true);
                eVar.setVisibleDialog(null);
                return;
            case 13:
                gi7 gi7Var = (gi7) this.c;
                int i20 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = gi7Var.b;
                arrayList6.clear();
                gi7Var.f = -1;
                gi7Var.g = -1;
                for (int i21 = 0; i21 < i20; i21++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                gi7Var.h.getNotificationCenter().k(dv7.h3, gi7Var);
                gi7Var.a(0, 80);
                return;
            case 14:
                ((ml7) this.c).getNotificationCenter().k(dv7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 15:
                ml7 ml7Var = (ml7) this.c;
                int i22 = this.b;
                rr0 rr0Var = (rr0) this.d;
                hl7 hl7Var = new hl7();
                try {
                    try {
                        SQLiteCursor queryFinalized = ml7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i22, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    hl7Var.d = TL_feed.FeedPosition.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    hl7Var.e = TL_feed.FeedPosition.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = ml7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i22 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof TLRPC.TL_messageEmpty) && TLdeserialize.peer_id != null) {
                                            hl7Var.a.add(TLdeserialize);
                                            ml7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            ml7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    ml7Var.p(e, true);
                                    bm.f3(new le7(rr0Var, hl7Var, (byte) 28));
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
                                ml7Var.R(TextUtils.join(",", arrayList8), hl7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                ml7Var.m0(arrayList7, hl7Var.b, false);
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
                bm.f3(new le7(rr0Var, hl7Var, (byte) 28));
                return;
            case 16:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 17:
                hl7 hl7Var2 = (hl7) this.c;
                int i23 = this.b;
                hl4 hl4Var = (hl4) this.d;
                HashMap hashMap2 = new HashMap();
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList9 = hl7Var2.b;
                ArrayList arrayList10 = hl7Var2.a;
                int size2 = arrayList9.size();
                int i24 = 0;
                while (i24 < size2) {
                    Object obj = arrayList9.get(i24);
                    i24++;
                    TLRPC.User user2 = (TLRPC.User) obj;
                    hashMap2.put(Long.valueOf(user2.id), user2);
                }
                ArrayList arrayList11 = hl7Var2.c;
                int size3 = arrayList11.size();
                int i25 = 0;
                while (i25 < size3) {
                    Object obj2 = arrayList11.get(i25);
                    i25++;
                    TLRPC.Chat chat2 = (TLRPC.Chat) obj2;
                    hashMap3.put(Long.valueOf(chat2.id), chat2);
                }
                ArrayList arrayList12 = new ArrayList(arrayList10.size());
                int size4 = arrayList10.size();
                while (i < size4) {
                    Object obj3 = arrayList10.get(i);
                    i++;
                    arrayList12.add(new pa7(i23, (TLRPC.Message) obj3, (AbstractMap) hashMap2, (AbstractMap) hashMap3, false, false));
                }
                bm.f3(new r96(i23, hl4Var, hl7Var2, arrayList12));
                return;
            case 18:
                ((zs7) this.c).o0(this.b, (hl4) this.d);
                return;
            case 19:
                ((dv7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                cx7 cx7Var = (cx7) this.c;
                ArrayList arrayList13 = (ArrayList) this.d;
                int i26 = this.b;
                cx7Var.w.addAll(0, arrayList13);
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
                e18 e18Var = (e18) this.c;
                f85 f85Var = (f85) this.d;
                int i27 = this.b;
                e18Var.run();
                bm.f3(new wn0(bm.V2(kh6.a0(null, null, 2131749512, b18.m(f85Var.b), kh6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (TLRPC.TL_error) this.d, this.b);
                return;
            case 23:
                y48 y48Var = (y48) this.c;
                d21 d21Var2 = (d21) this.d;
                int i28 = this.b;
                if (y48Var.o0.getCurrentBrush() instanceof d21) {
                    y48Var.C0 = true;
                }
                y48Var.s(d21Var2);
                i38 i38Var2 = y48Var.K0;
                int i29 = i38Var2.d + 1;
                i38Var2.a(i29);
                bm.O3(i38Var2.a[i29], i28);
                i38Var2.e = true;
                return;
            case 24:
                i58 i58Var = (i58) this.c;
                i58Var.e((uka) this.d, this.b, i58Var.h);
                i58Var.h = null;
                return;
            case 25:
                p pVar = (p) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<p98> creator = p98.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    p98 p98Var = (p98) (byteArrayExtra != null ? s7f.a(byteArrayExtra, creator) : null);
                    if (p98Var == null || (str = p98Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (pVar.L0 == null && pVar.N0 == null) {
                            kv9 a = x9f.a(string);
                            pVar.x0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.c, (String) a.b);
                            ke1 ke1Var = (ke1) a.d;
                            pVar.y0 = ke1Var.c() + " *" + ke1Var.d();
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
                        pVar.i0();
                    } catch (JSONException e5) {
                        mf4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = v80.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    mf4.d(sb.toString());
                }
                pVar.N0(true, false);
                pVar.J0(false);
                FrameLayout frameLayout = pVar.Q;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                yk8 yk8Var = (yk8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                yk8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = njc.t0;
                    Point point = bm.q;
                    fn fnVar = new fn(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = fnVar.q(0L, false);
                    fnVar.u();
                    bm.f3(new yb5((Object) yk8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    mf4.g(th5, true);
                    bm.f3(new mk8(yk8Var, b));
                    return;
                }
            case 27:
                yk8 yk8Var2 = (yk8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == yk8Var2.a) {
                    yk8Var2.setImageBitmap(bitmap);
                    yk8Var2.c = true;
                    yk8Var2.b = false;
                    return;
                }
                return;
            case 28:
                b();
                return;
            default:
                ProfileActivity profileActivity = (ProfileActivity) this.c;
                String str5 = (String) this.d;
                int i35 = this.b;
                RectF rectF = ProfileActivity.s7;
                bm.g(str5);
                if (i35 == profileActivity.X2) {
                    m41.b0(profileActivity).i(kh6.M0(2131753706, null)).j();
                    return;
                } else {
                    m41.b0(profileActivity).i(kh6.M0(2131743780, null)).j();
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

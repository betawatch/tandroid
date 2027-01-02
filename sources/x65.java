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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PopupNotificationActivity;
import org.telegram.ui.ProfileActivity;
import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class x65 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ x65(int i, int[] iArr, y06 y06Var) {
        this.a = (byte) 5;
        this.b = i;
        this.c = iArr;
        this.d = y06Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0348 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0388 A[Catch: Exception -> 0x0425, TryCatch #2 {Exception -> 0x0425, blocks: (B:84:0x0232, B:92:0x0256, B:94:0x025e, B:96:0x0285, B:98:0x029b, B:100:0x02a5, B:108:0x02b6, B:115:0x02c1, B:117:0x0301, B:119:0x0307, B:121:0x0333, B:123:0x0348, B:124:0x035f, B:126:0x0367, B:130:0x037b, B:128:0x0385, B:138:0x0388, B:140:0x038e, B:141:0x03a5, B:143:0x03ad, B:147:0x03c1, B:145:0x03ca, B:149:0x03cd, B:151:0x03d3, B:152:0x03ea, B:154:0x03f2, B:158:0x0406), top: B:83:0x0232 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        int i;
        a9c a9cVar;
        long j;
        int i2;
        long j2;
        xj6 xj6Var;
        boolean z;
        SQLiteCursor queryFinalized;
        rd7 rd7Var;
        int i3;
        ylc ylcVar;
        int i4;
        String str;
        boolean z2;
        rd7 rd7Var2;
        x65 x65Var = this;
        rd7 rd7Var3 = (rd7) x65Var.c;
        jmd jmdVar = (jmd) x65Var.d;
        boolean z3 = true;
        try {
            i = 0;
            rd7Var3.getUserConfig().y(0, rd7Var3.getUserConfig().m(0) + jmdVar.dialogs.size());
            a9cVar = null;
            int i5 = 0;
            while (true) {
                j = 1000;
                if (i5 >= jmdVar.messages.size()) {
                    break;
                }
                a9c a9cVar2 = jmdVar.messages.get(i5);
                if (i21.a) {
                    xc4.b("search migrate id " + a9cVar2.id + " date " + md6.D0().y0().format(a9cVar2.date * 1000));
                }
                if (a9cVar == null || a9cVar2.date < a9cVar.date) {
                    a9cVar = a9cVar2;
                }
                i5++;
            }
            if (i21.a) {
                xc4.b("migrate step with id " + a9cVar.id + " date " + md6.D0().y0().format(a9cVar.date * 1000));
            }
            if (jmdVar.dialogs.size() >= 100) {
                i2 = a9cVar.id;
            } else {
                if (i21.a) {
                    xc4.b("migrate stop due to not 100 dialogs");
                }
                int i6 = 0;
                for (int i7 = 2; i6 < i7; i7 = 2) {
                    rd7Var3.getUserConfig().w(i6, ConnectionsManager.DEFAULT_DATACENTER_ID, rd7Var3.getUserConfig().O, rd7Var3.getUserConfig().P, rd7Var3.getUserConfig().Q, rd7Var3.getUserConfig().R, rd7Var3.getUserConfig().S);
                    i6++;
                    j = j;
                }
                i2 = -1;
            }
            j2 = j;
            StringBuilder sb = new StringBuilder(jmdVar.dialogs.size() * 12);
            xj6Var = new xj6();
            for (int i8 = 0; i8 < jmdVar.dialogs.size(); i8++) {
                krb krbVar = jmdVar.dialogs.get(i8);
                pth.w(krbVar);
                if (sb.length() > 0) {
                    sb.append(",");
                }
                sb.append(krbVar.id);
                xj6Var.k(krbVar.id, krbVar);
            }
            SQLiteDatabase sQLiteDatabase = rd7Var3.getMessagesStorage().b;
            Locale locale = Locale.US;
            try {
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT did, folder_id FROM dialogs WHERE did IN (" + sb.toString() + ")", new Object[0]);
                while (queryFinalized2.next()) {
                    long longValue = queryFinalized2.longValue(0);
                    int intValue = queryFinalized2.intValue(1);
                    krb krbVar2 = (krb) xj6Var.f(longValue);
                    if (krbVar2 != null) {
                        if (krbVar2.folder_id == intValue) {
                            jmdVar.dialogs.remove(krbVar2);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= jmdVar.messages.size()) {
                                    break;
                                }
                                a9c a9cVar3 = jmdVar.messages.get(i9);
                                if (n57.E0(a9cVar3) == longValue) {
                                    jmdVar.messages.remove(i9);
                                    i9--;
                                    if (a9cVar3.id == krbVar2.top_message) {
                                        krbVar2.top_message = 0;
                                        break;
                                    }
                                }
                                i9++;
                            }
                        }
                    }
                    xj6Var.l(longValue);
                }
                queryFinalized2.dispose();
                if (i21.a) {
                    xc4.b("migrate found missing dialogs " + jmdVar.dialogs.size());
                }
                queryFinalized = rd7Var3.getMessagesStorage().b.queryFinalized("SELECT min(date) FROM dialogs WHERE date != 0 AND did >> 32 NOT IN (536870912, 1073741824)", new Object[0]);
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
                    int size = jmdVar.messages.size();
                    i4 = x65Var.b;
                    str = "migrate stop due to reached loaded dialogs ";
                    if (i10 >= size) {
                        break;
                    }
                    a9c a9cVar4 = jmdVar.messages.get(i10);
                    if (a9cVar4.date < max) {
                        if (i4 != -1) {
                            int i11 = i;
                            while (i11 < 2) {
                                int i12 = i11;
                                z = z3;
                                rd7 rd7Var4 = rd7Var3;
                                try {
                                    rd7Var3.getUserConfig().w(i12, rd7Var3.getUserConfig().N, rd7Var3.getUserConfig().O, rd7Var3.getUserConfig().P, rd7Var3.getUserConfig().Q, rd7Var4.getUserConfig().R, rd7Var4.getUserConfig().S);
                                    i11 = i12 + 1;
                                    rd7Var3 = rd7Var4;
                                    z3 = z;
                                } catch (Exception e3) {
                                    e = e3;
                                    rd7Var3 = rd7Var4;
                                    z3 = z;
                                    xc4.g(e, z3);
                                    pm.h3(new vb7(rd7Var3, (byte) 4));
                                    return;
                                }
                            }
                            z2 = z3;
                            rd7Var2 = rd7Var3;
                            if (i21.a) {
                                xc4.b("migrate stop due to reached loaded dialogs " + md6.D0().y0().format(max * j2));
                            }
                            i2 = -1;
                        } else {
                            z2 = z3;
                            rd7Var2 = rd7Var3;
                        }
                        jmdVar.messages.remove(i10);
                        i10--;
                        long E0 = n57.E0(a9cVar4);
                        krb krbVar3 = (krb) xj6Var.f(E0);
                        xj6Var.l(E0);
                        if (krbVar3 != null) {
                            jmdVar.dialogs.remove(krbVar3);
                        }
                    } else {
                        z2 = z3;
                        rd7Var2 = rd7Var3;
                    }
                    i10++;
                    x65Var = this;
                    rd7Var3 = rd7Var2;
                    z3 = z2;
                    i = 0;
                }
                z = z3;
                rd7Var = rd7Var3;
                if (a9cVar != null && a9cVar.date < max && i4 != -1) {
                    int i13 = 0;
                    while (i13 < 2) {
                        int i14 = i13;
                        rd7Var.getUserConfig().w(i14, rd7Var.getUserConfig().N, rd7Var.getUserConfig().O, rd7Var.getUserConfig().P, rd7Var.getUserConfig().Q, rd7Var.getUserConfig().R, rd7Var.getUserConfig().S);
                        i13 = i14 + 1;
                        str = str;
                    }
                    String str2 = str;
                    if (i21.a) {
                        xc4.b(str2 + md6.D0().y0().format(max * j2));
                    }
                    i3 = -1;
                    queryFinalized.dispose();
                    rd7Var.getUserConfig().O = a9cVar.date;
                    ylcVar = a9cVar.peer_id;
                    if (ylcVar.channel_id == 0) {
                        rd7Var.getUserConfig().R = a9cVar.peer_id.channel_id;
                        rd7Var.getUserConfig().Q = 0L;
                        rd7Var.getUserConfig().P = 0L;
                        int i15 = 0;
                        while (true) {
                            if (i15 >= jmdVar.chats.size()) {
                                break;
                            }
                            jlb jlbVar = jmdVar.chats.get(i15);
                            if (jlbVar.id == rd7Var.getUserConfig().R) {
                                rd7Var.getUserConfig().S = jlbVar.access_hash;
                                break;
                            }
                            i15++;
                        }
                    } else if (ylcVar.chat_id != 0) {
                        rd7Var.getUserConfig().Q = a9cVar.peer_id.chat_id;
                        rd7Var.getUserConfig().R = 0L;
                        rd7Var.getUserConfig().P = 0L;
                        int i16 = 0;
                        while (true) {
                            if (i16 >= jmdVar.chats.size()) {
                                break;
                            }
                            jlb jlbVar2 = jmdVar.chats.get(i16);
                            if (jlbVar2.id == rd7Var.getUserConfig().Q) {
                                rd7Var.getUserConfig().S = jlbVar2.access_hash;
                                break;
                            }
                            i16++;
                        }
                    } else if (ylcVar.user_id != 0) {
                        rd7Var.getUserConfig().P = a9cVar.peer_id.user_id;
                        rd7Var.getUserConfig().Q = 0L;
                        rd7Var.getUserConfig().R = 0L;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= jmdVar.users.size()) {
                                break;
                            }
                            w8d w8dVar = jmdVar.users.get(i17);
                            if (w8dVar.id == rd7Var.getUserConfig().P) {
                                rd7Var.getUserConfig().S = w8dVar.access_hash;
                                break;
                            }
                            i17++;
                        }
                    }
                    rd7Var3 = rd7Var;
                    rd7Var3.Y3(jmdVar, null, null, 0, i3, 0, 0, false, true, false);
                    return;
                }
            } else {
                z = true;
                rd7Var = rd7Var3;
            }
            rd7Var3.Y3(jmdVar, null, null, 0, i3, 0, 0, false, true, false);
            return;
        } catch (Exception e4) {
            e = e4;
            z3 = z;
            xc4.g(e, z3);
            pm.h3(new vb7(rd7Var3, (byte) 4));
            return;
        }
        i3 = i2;
        queryFinalized.dispose();
        rd7Var.getUserConfig().O = a9cVar.date;
        ylcVar = a9cVar.peer_id;
        if (ylcVar.channel_id == 0) {
        }
        rd7Var3 = rd7Var;
    }

    private final void b() {
        tk8 tk8Var = (tk8) this.c;
        ku1 ku1Var = ((sl1) this.d).b;
        int i = ku1.Yd;
        int i2 = this.b;
        ku1Var.eb(i2);
        boolean z = true;
        if (i2 != 1 && i2 != 13) {
            z = false;
        }
        tk8Var.b(z);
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
                y65 y65Var = (y65) this.c;
                r7g r7gVar = (r7g) this.d;
                int i2 = this.b;
                z65 z65Var = y65Var.c;
                if (z65Var.c(r7gVar, i2)) {
                    z65Var.f("invalid streaming JSON");
                    return;
                }
                return;
            case 1:
                vb5 vb5Var = (vb5) this.c;
                bf[] bfVarArr = (bf[]) this.d;
                int i3 = this.b;
                bf bfVar = bfVarArr[0];
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new ju0(vb5Var, i3, (byte) 6));
                    bfVarArr[0].show();
                    return;
                }
                return;
            case 2:
                jf5 jf5Var = (jf5) this.c;
                int i4 = this.b;
                ArrayList arrayList = (ArrayList) this.d;
                jv9 jv9Var = jf5Var.d;
                kf5 kf5Var = jf5Var.x;
                if (i4 == jf5Var.n) {
                    jf5Var.h = false;
                    jlb jlbVar = kf5Var.O1;
                    r0b r0bVar = kf5Var.s1;
                    if (!lc2.T(jlbVar)) {
                        xj6 xj6Var = jv9Var.h;
                        ArrayList arrayList2 = jv9Var.g;
                        arrayList2.clear();
                        arrayList2.addAll(arrayList);
                        int size = arrayList.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            TLObject tLObject = (TLObject) arrayList.get(i5);
                            if (tLObject instanceof qnb) {
                                xj6Var.k(((qnb) tLObject).user_id, tLObject);
                            } else if (tLObject instanceof TLRPC.ChannelParticipant) {
                                xj6Var.k(n57.G1(((TLRPC.ChannelParticipant) tLObject).peer), tLObject);
                            }
                        }
                        jv9Var.i();
                    }
                    int i6 = jf5Var.f - 1;
                    boolean z = r0bVar.getVisibility() == 0;
                    jf5Var.f();
                    if (jf5Var.f > i6) {
                        kf5Var.F0(i6);
                    }
                    if (jf5Var.h || jv9Var.e() || !kf5Var.m1.Z0()) {
                        return;
                    }
                    r0bVar.e(false, z);
                    return;
                }
                return;
            case 3:
                sw9 sw9Var = (sw9) this.c;
                int i7 = this.b;
                String str2 = (String) this.d;
                ArrayList arrayList3 = sw9Var.U;
                int i8 = sw9Var.T;
                if (i7 == sw9Var.Z) {
                    String str3 = (sw9Var.h0[0] ? "$" : "#") + sw9Var.e0;
                    b3b b3bVar = sw9Var.W;
                    if (b3bVar == null || !TextUtils.equals(b3bVar.C, str3)) {
                        sw9Var.W = new b3b(i8, null, str3);
                    }
                    if (sw9Var.W.i.size() <= 0) {
                        sw9Var.W.p(4, true);
                    }
                    sw9Var.V = true;
                    m3e m3eVar = new m3e();
                    sw9Var.e0 = str2;
                    m3eVar.hashtag = str2;
                    m3eVar.limit = 10;
                    if (arrayList3.isEmpty()) {
                        m3eVar.offset_peer = new z2c();
                    } else {
                        n57 n57Var = (n57) b50.g(1, arrayList3);
                        m3eVar.offset_rate = sw9Var.f0;
                        m3eVar.offset_peer = rd7.w1(i8).p1(n57Var.k.peer_id);
                    }
                    sw9Var.a0 = ConnectionsManager.getInstance(i8).sendRequest(m3eVar, new gc7((Object) sw9Var, i7, (Object) str3, (byte) 8));
                    return;
                }
                return;
            case 4:
                g06 g06Var = (g06) this.c;
                w11 w11Var = (w11) this.d;
                int i9 = this.b;
                if (g06Var.A0.getCurrentBrush() instanceof w11) {
                    g06Var.O0 = true;
                }
                g06Var.s(w11Var);
                cz7 cz7Var = g06Var.X0;
                int i10 = cz7Var.d + 1;
                cz7Var.a(i10);
                pm.Q3(cz7Var.a[i10], i9);
                cz7Var.e = true;
                return;
            case 5:
                int i11 = this.b;
                int[] iArr = (int[]) this.c;
                y06 y06Var = (y06) this.d;
                String str4 = LaunchActivity.I1;
                ConnectionsManager.getInstance(i11).cancelRequest(iArr[0], true);
                if (y06Var != null) {
                    y06Var.run();
                    return;
                }
                return;
            case 6:
                CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) this.c;
                int i12 = this.b;
                j96 j96Var = (j96) this.d;
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    l96 l96Var = (l96) it.next();
                    if (!l96Var.d) {
                        if (i12 != -1) {
                            l96Var.b.c(i12);
                        }
                        l96Var.c = true;
                        j96Var.invoke(l96Var.a);
                    }
                }
                return;
            case 7:
                mi4 mi4Var = (mi4) this.c;
                s6a s6aVar = (s6a) this.d;
                int i13 = this.b;
                ConcurrentHashMap concurrentHashMap = MediaController.N1;
                String str5 = (String) mi4Var.c;
                if (str5 != null && !str5.isEmpty()) {
                    s6aVar.b = (String) mi4Var.c;
                    s6aVar.M = true;
                    if (((int[]) mi4Var.e) != null) {
                        s6aVar.N = new ArrayList();
                        while (true) {
                            int i14 = i + 1;
                            if (i14 < ((int[]) mi4Var.e).length) {
                                d2d d2dVar = new d2d();
                                int[] iArr2 = (int[]) mi4Var.e;
                                d2dVar.offset = iArr2[i];
                                d2dVar.time_ms = iArr2[i14];
                                s6aVar.N.add(d2dVar);
                                i += 2;
                            }
                        }
                    }
                }
                u6a.B(i13).q0(s6aVar);
                return;
            case 8:
                ut6 ut6Var = (ut6) this.c;
                int i15 = this.b;
                xjf xjfVar = (xjf) this.d;
                ArrayList arrayList4 = new ArrayList();
                try {
                    sQLiteCursor = ut6Var.getMessagesStorage().b.queryFinalized("SELECT data, date, hash FROM stickers_v2 WHERE id = " + (i15 + 1), new Object[0]);
                    if (sQLiteCursor.next()) {
                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                        if (byteBufferValue != null) {
                            int readInt32 = byteBufferValue.readInt32(false);
                            for (int i16 = 0; i16 < readInt32; i16++) {
                                arrayList4.add(jpd.a(byteBufferValue, byteBufferValue.readInt32(false), false));
                            }
                            byteBufferValue.reuse();
                        }
                        i = sQLiteCursor.intValue(1);
                        j = ut6.t(arrayList4);
                    }
                } catch (Throwable th) {
                    try {
                        xc4.g(th, true);
                        break;
                    } finally {
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                    }
                }
                sQLiteCursor.dispose();
                ut6Var.C1(i15, arrayList4, true, i, j, new or3(xjfVar, arrayList4, (byte) 1));
                return;
            case 9:
                ut6 ut6Var2 = (ut6) this.c;
                kkd kkdVar = (kkd) this.d;
                int i17 = this.b;
                try {
                    if (kkdVar != null) {
                        ut6Var2.getMessagesStorage().b.executeFast("DELETE FROM premium_promo").stepThis().dispose();
                        SQLitePreparedStatement executeFast = ut6Var2.getMessagesStorage().b.executeFast("REPLACE INTO premium_promo VALUES(?, ?)");
                        executeFast.requery();
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(kkdVar.getObjectSize());
                        kkdVar.serializeToStream(nativeByteBuffer);
                        executeFast.bindByteBuffer(1, nativeByteBuffer);
                        executeFast.bindInteger(2, i17);
                        executeFast.step();
                        nativeByteBuffer.reuse();
                        executeFast.dispose();
                    } else {
                        SQLitePreparedStatement executeFast2 = ut6Var2.getMessagesStorage().b.executeFast("UPDATE premium_promo SET date = ?");
                        executeFast2.requery();
                        executeFast2.bindInteger(1, i17);
                        executeFast2.step();
                        executeFast2.dispose();
                    }
                    return;
                } catch (Exception e) {
                    xc4.g(e, true);
                    return;
                }
            case 10:
                ot6 ot6Var = (ot6) this.c;
                ot6 ot6Var2 = (ot6) this.d;
                int i18 = this.b;
                SparseArray sparseArray = ot6Var.w.getMessagesStorage().h;
                ArrayList arrayList5 = (ArrayList) sparseArray.get(i18);
                if (arrayList5 != null) {
                    arrayList5.remove(ot6Var2);
                    if (arrayList5.isEmpty()) {
                        sparseArray.remove(i18);
                        return;
                    }
                    return;
                }
                return;
            case 11:
                dq1 dq1Var = (dq1) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                int i19 = this.b;
                if (tLObject2 instanceof w8d) {
                    dq1Var.a = (w8d) tLObject2;
                    rd7.w1(i19).n4(dq1Var.a, false, false);
                }
                fl4 fl4Var = dq1Var.c;
                x76 x76Var = dq1Var.b;
                dq1Var.setEnabled(dq1Var.a != null);
                w8d w8dVar = dq1Var.a;
                if (w8dVar != null) {
                    x76Var.setText(pm.S2(md6.a0(null, null, 2131748205, hif.r(w8dVar)), -1, 2, new uu((Object) dq1Var, w8dVar.id, (byte) 20), null));
                }
                x76Var.animate().alpha(1.0f).setDuration(220L).start();
                fl4Var.animate().alpha(0.0f).setDuration(220L).setListener(new ph4(fl4Var)).start();
                return;
            case 12:
                rd7 rd7Var = (rd7) this.c;
                TLObject tLObject3 = (TLObject) this.d;
                int i20 = this.b;
                if (tLObject3 != null) {
                    rd7Var.p2--;
                    hmc hmcVar = (hmc) tLObject3;
                    SharedPreferences.Editor edit = rd7Var.c4.edit();
                    int i21 = hmcVar.flags & 1;
                    if (i20 == 0) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewGroup", hmcVar.show_previews);
                        }
                        if ((hmcVar.flags & 4) != 0) {
                            edit.putInt("EnableGroup2", hmcVar.mute_until);
                        }
                    } else if (i20 == 1) {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewAll", hmcVar.show_previews);
                        }
                        if ((hmcVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !hmcVar.stories_muted);
                        }
                        if ((hmcVar.flags & 128) != 0) {
                            edit.putBoolean("EnableHideStoriesSenders", hmcVar.stories_hide_sender);
                        }
                        if ((hmcVar.flags & 4) != 0) {
                            edit.putInt("EnableAll2", hmcVar.mute_until);
                        }
                        if ((hmcVar.flags & 64) != 0) {
                            edit.putBoolean("EnableAllStories", !hmcVar.stories_muted);
                        }
                    } else {
                        if (i21 != 0) {
                            edit.putBoolean("EnablePreviewChannel", hmcVar.show_previews);
                        }
                        if ((hmcVar.flags & 4) != 0) {
                            edit.putInt("EnableChannel2", hmcVar.mute_until);
                        }
                    }
                    rd7Var.getNotificationsController().k0.c(hmcVar.android_sound, edit, 0L, 0L, i20);
                    edit.apply();
                    if (rd7Var.p2 == 0) {
                        rd7Var.getUserConfig().W = true;
                        rd7Var.getUserConfig().u(false);
                        return;
                    }
                    return;
                }
                return;
            case 13:
                a();
                return;
            case 14:
                rd7 rd7Var2 = (rd7) this.c;
                int i22 = this.b;
                e eVar = (e) this.d;
                rd7Var2.getConnectionsManager().cancelRequest(i22, true);
                eVar.setVisibleDialog(null);
                return;
            case 15:
                ad7 ad7Var = (ad7) this.c;
                int i23 = this.b;
                HashMap hashMap = (HashMap) this.d;
                ArrayList arrayList6 = ad7Var.b;
                arrayList6.clear();
                ad7Var.f = -1;
                ad7Var.g = -1;
                for (int i24 = 0; i24 < i23; i24++) {
                    arrayList6.add(null);
                }
                for (Map.Entry entry : hashMap.entrySet()) {
                    arrayList6.set(((Integer) entry.getKey()).intValue(), (TLRPC.Photo) entry.getValue());
                }
                ad7Var.h.getNotificationCenter().k(jq7.k3, ad7Var);
                ad7Var.a(0, 80);
                return;
            case 16:
                ((hg7) this.c).getNotificationCenter().k(jq7.t1, (Long) this.d, Integer.valueOf(this.b), Boolean.TRUE);
                return;
            case 17:
                hg7 hg7Var = (hg7) this.c;
                int i25 = this.b;
                j71 j71Var = (j71) this.d;
                cg7 cg7Var = new cg7();
                try {
                    try {
                        SQLiteCursor queryFinalized = hg7Var.b.queryFinalized("SELECT offset_pos, read_pos, updated_at FROM news_feed_state WHERE feed_type = " + i25, new Object[0]);
                        try {
                            if (queryFinalized.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    cg7Var.d = rvb.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                }
                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(1);
                                if (byteBufferValue3 != null) {
                                    cg7Var.e = rvb.a(byteBufferValue3, byteBufferValue3.readInt32(false), false);
                                    byteBufferValue3.reuse();
                                }
                                cg7Var.f = queryFinalized.longValue(2);
                            }
                            queryFinalized.dispose();
                            ArrayList arrayList7 = new ArrayList();
                            ArrayList arrayList8 = new ArrayList();
                            SQLiteCursor queryFinalized2 = hg7Var.b.queryFinalized("SELECT data FROM news_feed_messages WHERE feed_type = " + i25 + " ORDER BY pos ASC", new Object[0]);
                            while (queryFinalized2.next()) {
                                try {
                                    NativeByteBuffer byteBufferValue4 = queryFinalized2.byteBufferValue(0);
                                    if (byteBufferValue4 != null) {
                                        a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue4, byteBufferValue4.readInt32(false), false);
                                        byteBufferValue4.reuse();
                                        if (TLdeserialize != null && !(TLdeserialize instanceof mgc) && TLdeserialize.peer_id != null) {
                                            cg7Var.a.add(TLdeserialize);
                                            hg7.b(TLdeserialize.peer_id, arrayList7, arrayList8);
                                            hg7.d(TLdeserialize, arrayList7, arrayList8, null);
                                        }
                                    }
                                } catch (Exception e2) {
                                    e = e2;
                                    sQLiteCursor3 = queryFinalized2;
                                    hg7Var.p(e, true);
                                    pm.h3(new kd7(j71Var, cg7Var, (byte) 13));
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
                                hg7Var.T(TextUtils.join(",", arrayList8), cg7Var.c);
                            }
                            if (!arrayList7.isEmpty()) {
                                hg7Var.o0(arrayList7, cg7Var.b, false);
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
                pm.h3(new kd7(j71Var, cg7Var, (byte) 13));
                return;
            case 18:
                ((NativeInstance) this.c).lambda$onEmitJoinPayload$3(this.b, (String) this.d);
                return;
            case 19:
                ((jq7) this.c).k(this.b, (Object[]) this.d);
                return;
            case 20:
                is7 is7Var = (is7) this.c;
                ArrayList arrayList9 = (ArrayList) this.d;
                int i26 = this.b;
                is7Var.w.addAll(0, arrayList9);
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
                zw7 zw7Var = (zw7) this.c;
                x55 x55Var = (x55) this.d;
                int i27 = this.b;
                zw7Var.run();
                pm.h3(new fo0(pm.X2(md6.a0(null, null, 2131749428, ww7.n(x55Var.b), md6.x(i27, true))), c == true ? 1 : 0));
                return;
            case 22:
                OpusDred.lambda$download$7((TLObject) this.c, (bvb) this.d, this.b);
                return;
            case 23:
                q08 q08Var = (q08) this.c;
                w11 w11Var2 = (w11) this.d;
                int i28 = this.b;
                if (q08Var.s0.getCurrentBrush() instanceof w11) {
                    q08Var.G0 = true;
                }
                q08Var.s(w11Var2);
                cz7 cz7Var2 = q08Var.O0;
                int i29 = cz7Var2.d + 1;
                cz7Var2.a(i29);
                pm.Q3(cz7Var2.a[i29], i28);
                cz7Var2.e = true;
                return;
            case 24:
                a18 a18Var = (a18) this.c;
                a18Var.e((wba) this.d, this.b, a18Var.h);
                a18Var.h = null;
                return;
            case 25:
                m mVar = (m) this.c;
                int i30 = this.b;
                Intent intent2 = (Intent) this.d;
                if (i30 == -1) {
                    Parcelable.Creator<a58> creator = a58.CREATOR;
                    byte[] byteArrayExtra = intent2.getByteArrayExtra("com.google.android.gms.wallet.PaymentData");
                    a58 a58Var = (a58) (byteArrayExtra != null ? d9i.a(byteArrayExtra, creator) : null);
                    if (a58Var == null || (str = a58Var.h) == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(str).getJSONObject("paymentMethodData");
                        JSONObject jSONObject2 = jSONObject.getJSONObject("tokenizationData");
                        jSONObject2.getString(TeXSymbolParser.TYPE_ATTR);
                        String string = jSONObject2.getString("token");
                        if (mVar.O0 == null && mVar.Q0 == null) {
                            lu6 a = gei.a(string);
                            mVar.A0 = String.format(Locale.US, "{\"type\":\"%1$s\", \"id\":\"%2$s\"}", (String) a.b, (String) a.c);
                            vd1 vd1Var = (vd1) a.d;
                            mVar.B0 = vd1Var.c() + " *" + vd1Var.d();
                        } else {
                            p2c p2cVar = new p2c();
                            mVar.N0 = p2cVar;
                            p2cVar.payment_token = new vpb();
                            mVar.N0.payment_token.data = jSONObject2.toString();
                            String optString = jSONObject.optString("description");
                            if (TextUtils.isEmpty(optString)) {
                                mVar.B0 = "Android Pay";
                            } else {
                                mVar.B0 = optString;
                            }
                        }
                        mVar.p0();
                    } catch (JSONException e5) {
                        xc4.g(e5, true);
                    }
                } else if (i30 == 1) {
                    int i31 = j90.b;
                    Status status = intent2 != null ? (Status) intent2.getParcelableExtra("com.google.android.gms.common.api.AutoResolveHelper.status") : null;
                    StringBuilder sb = new StringBuilder("android pay error ");
                    sb.append(status != null ? status.b : "");
                    xc4.d(sb.toString());
                }
                mVar.V0(true, false);
                mVar.R0(false);
                FrameLayout frameLayout = mVar.T;
                if (frameLayout != null) {
                    frameLayout.setClickable(true);
                    return;
                }
                return;
            case 26:
                lf8 lf8Var = (lf8) this.c;
                Uri uri = (Uri) this.d;
                int i32 = this.b;
                lf8Var.getClass();
                try {
                    File file = new File(uri.getPath());
                    int i33 = yhf.w0;
                    Point point = pm.q;
                    tn tnVar = new tn(file, true, 0L, 0, null, null, null, 0L, i33, false, point.x, point.y, null, 0, true);
                    Bitmap q = tnVar.q(0L, false);
                    tnVar.u();
                    pm.h3(new x65((Object) lf8Var, i32, (Object) q, (byte) 27));
                    return;
                } catch (Throwable th5) {
                    xc4.g(th5, true);
                    pm.h3(new rb8(lf8Var, b));
                    return;
                }
            case 27:
                lf8 lf8Var2 = (lf8) this.c;
                int i34 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                if (i34 == lf8Var2.a) {
                    lf8Var2.setImageBitmap(bitmap);
                    lf8Var2.c = true;
                    lf8Var2.b = false;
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
                pm.g(str6);
                if (i35 == profileActivity.a3) {
                    d41.b0(profileActivity).i(md6.M0(2131753675, null)).j();
                    return;
                } else {
                    d41.b0(profileActivity).i(md6.M0(2131743545, null)).j();
                    return;
                }
        }
    }

    public /* synthetic */ x65(Object obj, int i, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = i;
        this.d = obj2;
    }

    public /* synthetic */ x65(Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = i;
    }
}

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
import org.telegram.tgnet.Vector;
import org.telegram.ui.Components.EditTextBoldCursor;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class vs1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ vs1(cw6 cw6Var, int i, boolean z, yjf yjfVar) {
        this.a = (byte) 8;
        this.d = cw6Var;
        this.c = i;
        this.b = z;
        this.e = yjfVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:23|(4:24|25|26|27)|(18:(3:178|179|(29:181|182|183|30|31|32|33|(2:36|34)|37|38|39|40|(6:42|43|44|45|(1:47)(1:156)|48)(1:167)|49|50|(3:136|137|(1:143))|52|53|(9:108|109|110|111|112|113|114|115|(3:117|(1:119)|120))(1:55)|56|(1:107)(2:60|(1:62))|63|(1:65)|66|(4:70|(1:72)|73|(1:77))|78|(2:80|(1:82))|105|106))|49|50|(0)|52|53|(0)(0)|56|(1:58)|107|63|(0)|66|(5:68|70|(0)|73|(2:75|77))|78|(0)|105|106)|29|30|31|32|33|(1:34)|37|38|39|40|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x02af, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x02a8, code lost:
    
        r12 = r4;
        r4 = null;
        r5 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:172:0x02ad, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x02a2, code lost:
    
        r12 = r4;
        r4 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:175:0x02b6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x02b7, code lost:
    
        r12 = r4;
        r5 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0190 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0149 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ea A[Catch: all -> 0x02b1, Exception -> 0x02b6, LOOP:0: B:34:0x00e4->B:36:0x00ea, LOOP_END, TryCatch #9 {Exception -> 0x02b6, blocks: (B:31:0x00bf, B:34:0x00e4, B:36:0x00ea, B:38:0x00ff, B:40:0x011e, B:42:0x0124), top: B:30:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0124 A[Catch: all -> 0x02b1, Exception -> 0x02b6, TRY_LEAVE, TryCatch #9 {Exception -> 0x02b6, blocks: (B:31:0x00bf, B:34:0x00e4, B:36:0x00ea, B:38:0x00ff, B:40:0x011e, B:42:0x0124), top: B:30:0x00bf }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0200 A[Catch: all -> 0x0281, Exception -> 0x0284, TryCatch #24 {Exception -> 0x0284, all -> 0x0281, blocks: (B:112:0x0196, B:117:0x01a6, B:119:0x01ad, B:56:0x01db, B:58:0x01e2, B:60:0x01e8, B:62:0x01f0, B:63:0x01fa, B:65:0x0200, B:66:0x0218, B:68:0x021f, B:70:0x0223, B:72:0x0229, B:73:0x0230, B:75:0x0238, B:77:0x0242, B:78:0x024d, B:80:0x0253, B:82:0x0262), top: B:111:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0229 A[Catch: all -> 0x0281, Exception -> 0x0284, TryCatch #24 {Exception -> 0x0284, all -> 0x0281, blocks: (B:112:0x0196, B:117:0x01a6, B:119:0x01ad, B:56:0x01db, B:58:0x01e2, B:60:0x01e8, B:62:0x01f0, B:63:0x01fa, B:65:0x0200, B:66:0x0218, B:68:0x021f, B:70:0x0223, B:72:0x0229, B:73:0x0230, B:75:0x0238, B:77:0x0242, B:78:0x024d, B:80:0x0253, B:82:0x0262), top: B:111:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0253 A[Catch: all -> 0x0281, Exception -> 0x0284, TryCatch #24 {Exception -> 0x0284, all -> 0x0281, blocks: (B:112:0x0196, B:117:0x01a6, B:119:0x01ad, B:56:0x01db, B:58:0x01e2, B:60:0x01e8, B:62:0x01f0, B:63:0x01fa, B:65:0x0200, B:66:0x0218, B:68:0x021f, B:70:0x0223, B:72:0x0229, B:73:0x0230, B:75:0x0238, B:77:0x0242, B:78:0x024d, B:80:0x0253, B:82:0x0262), top: B:111:0x0196 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x02de  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x02f4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        char c;
        SQLiteCursor sQLiteCursor;
        t8d t8dVar;
        boolean z;
        int i;
        boolean z2;
        SQLiteCursor queryFinalized;
        t8d TLdeserialize;
        SQLiteCursor queryFinalized2;
        int i2;
        boolean z3;
        boolean z4;
        ArrayList arrayList;
        long j;
        ArrayList arrayList2;
        nnc nncVar;
        long j2;
        long j3;
        switch (this.a) {
            case 0:
                e17 e17Var = (e17) this.d;
                boolean z5 = this.b;
                ArrayList arrayList3 = (ArrayList) this.e;
                int i3 = this.c;
                wu1 wu1Var = (wu1) e17Var.c;
                if (!z5) {
                    if (wu1Var.B4) {
                        for (int i4 = 0; i4 < arrayList3.size(); i4++) {
                            wu1Var.getMessagesController().Q3(wu1Var.e, wu1Var.f, ((Integer) arrayList3.get(i4)).intValue(), true, false, false);
                        }
                    } else {
                        gg7 messagesController = wu1Var.getMessagesController();
                        iqb iqbVar = wu1Var.e;
                        s8d s8dVar = wu1Var.f;
                        messagesController.getClass();
                        if (iqbVar != null || s8dVar != null) {
                            cge cgeVar = new cge();
                            cgeVar.peer = messagesController.n1(iqbVar != null ? -iqbVar.id : s8dVar.id);
                            messagesController.getConnectionsManager().sendRequest(cgeVar, new ub5(messagesController, iqbVar, s8dVar, (byte) 24));
                        }
                    }
                }
                if (i3 == wu1Var.V3) {
                    wu1Var.T3 = null;
                    return;
                }
                return;
            case 1:
                ((s12) this.d).d0((EditTextBoldCursor) this.e, this.b, this.c - 1);
                return;
            case 2:
                ((ConnectionsManager) this.d).lambda$cancelRequest$9((Runnable) this.e, this.c, this.b);
                return;
            case 3:
                bm3 bm3Var = (bm3) this.d;
                int i5 = this.c;
                oee oeeVar = (oee) this.e;
                boolean z6 = this.b;
                if (i5 == bm3Var.j0 && TextUtils.equals(oeeVar.q, bm3Var.k0)) {
                    ConnectionsManager.getInstance(bm3Var.T).sendRequest(oeeVar, new vl3(bm3Var, i5, oeeVar, z6, (byte) 0));
                    return;
                }
                return;
            case 4:
                g1a g1aVar = (g1a) this.d;
                int i6 = this.c;
                oee oeeVar2 = (oee) this.e;
                boolean z7 = this.b;
                if (i6 == g1aVar.g0 && TextUtils.equals(oeeVar2.q, g1aVar.h0)) {
                    ConnectionsManager.getInstance(g1aVar.T).sendRequest(oeeVar2, new vl3(g1aVar, i6, oeeVar2, z7, (byte) 1));
                    return;
                }
                return;
            case 5:
                rd5 rd5Var = (rd5) this.d;
                TLObject tLObject = (TLObject) this.e;
                int i7 = this.c;
                boolean z8 = this.b;
                boolean z9 = tLObject instanceof bsd;
                String[] strArr = rd5Var.H4;
                if (z9) {
                    strArr[i7] = ((bsd) tLObject).link;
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
                if (z8 || !rd5Var.B0() || rd5Var.S2.b.join_muted) {
                    c = 0;
                } else {
                    c = 0;
                    strArr[0] = null;
                }
                if (strArr[c] != null || strArr[1] != null || !gd2.t0(rd5Var.R2)) {
                    rd5Var.k1(strArr[0], strArr[1], false, z8);
                    return;
                }
                rd5Var.k1(null, gg7.w1(rd5Var.m1.a).S2 + "/" + gd2.K(false, rd5Var.R2), true, z8);
                return;
            case 6:
                pe peVar = (pe) this.d;
                int i9 = this.c;
                String str2 = (String) this.e;
                boolean z10 = this.b;
                peVar.getClass();
                pm.h3(new cq5(i9, str2, z10));
                ((sq5) peVar.c).u.remove(str2);
                return;
            case 7:
                rf6 rf6Var = (rf6) this.d;
                Vector vector = (Vector) this.e;
                boolean z11 = this.b;
                int i10 = this.c;
                HashMap hashMap = rf6Var.N;
                ArrayList arrayList4 = rf6Var.J;
                HashMap hashMap2 = rf6Var.M;
                rf6Var.I = false;
                ArrayList arrayList5 = rf6Var.L;
                int size = arrayList5.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ((of6) arrayList5.get(i11)).k = ConnectionsManager.DEFAULT_DATACENTER_ID;
                }
                int size2 = vector.objects.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    k9c k9cVar = (k9c) vector.objects.get(i12);
                    if (n21.a) {
                        dd8.q(k9cVar.name, new StringBuilder("loaded lang "));
                    }
                    of6 of6Var = new of6();
                    of6Var.b = k9cVar.name;
                    of6Var.a = k9cVar.native_name;
                    of6Var.c = k9cVar.lang_code.replace('-', '_').toLowerCase();
                    String str3 = k9cVar.base_lang_code;
                    if (str3 != null) {
                        of6Var.e = str3.replace('-', '_').toLowerCase();
                    } else {
                        of6Var.e = "";
                    }
                    of6Var.f = k9cVar.plural_code.replace('-', '_').toLowerCase();
                    of6Var.g = k9cVar.rtl;
                    of6Var.d = "remote";
                    of6Var.k = i12;
                    of6 F0 = rf6Var.F0(of6Var.b());
                    if (F0 == null) {
                        arrayList4.add(of6Var);
                        hashMap.put(of6Var.b(), of6Var);
                    } else {
                        F0.b = of6Var.b;
                        F0.a = of6Var.a;
                        F0.e = of6Var.e;
                        F0.f = of6Var.f;
                        F0.d = of6Var.d;
                        F0.k = of6Var.k;
                        of6Var = F0;
                    }
                    if (!hashMap2.containsKey(of6Var.b())) {
                        arrayList5.add(of6Var);
                        hashMap2.put(of6Var.b(), of6Var);
                    }
                }
                int i13 = 0;
                while (i13 < arrayList5.size()) {
                    of6 of6Var2 = (of6) arrayList5.get(i13);
                    if (of6Var2.k == Integer.MAX_VALUE && of6Var2 != rf6Var.B) {
                        if (n21.a) {
                            qe4.b("remove lang " + of6Var2.b());
                        }
                        arrayList5.remove(i13);
                        hashMap2.remove(of6Var2.b());
                        arrayList4.remove(of6Var2);
                        hashMap.remove(of6Var2.b());
                        i13--;
                    }
                    i13++;
                }
                rf6Var.a1();
                ws7.e().k(ws7.H4, new Object[0]);
                if (z11) {
                    rf6Var.d(rf6Var.B, true, false, i10);
                    return;
                }
                return;
            case 8:
                ((cw6) this.d).e1(this.c, false, this.b, false, (yjf) this.e);
                return;
            case 9:
                wi7 wi7Var = (wi7) this.d;
                s8d s8dVar2 = (s8d) this.e;
                boolean z12 = this.b;
                int i14 = this.c;
                HashMap hashMap3 = new HashMap();
                ArrayList arrayList6 = new ArrayList();
                try {
                    queryFinalized = wi7Var.b.queryFinalized("SELECT info, pinned FROM user_settings WHERE uid = " + s8dVar2.id, new Object[0]);
                    try {
                        try {
                        } catch (Exception e) {
                            e = e;
                            sQLiteCursor = queryFinalized;
                            z = true;
                            t8dVar = null;
                            i = 0;
                            z2 = false;
                            try {
                                wi7Var.p(e, z);
                                gg7 messagesController2 = wi7Var.getMessagesController();
                                messagesController2.getClass();
                                pm.h3(new j9a(messagesController2, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                }
                            } catch (Throwable th) {
                                th = th;
                                gg7 messagesController3 = wi7Var.getMessagesController();
                                messagesController3.getClass();
                                pm.h3(new j9a(messagesController3, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor = queryFinalized;
                        t8dVar = null;
                        i = 0;
                        z2 = false;
                        gg7 messagesController32 = wi7Var.getMessagesController();
                        messagesController32.getClass();
                        pm.h3(new j9a(messagesController32, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                        if (sQLiteCursor != null) {
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                try {
                    try {
                        if (queryFinalized.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue != null) {
                                    TLdeserialize = t8d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                    try {
                                        try {
                                            TLdeserialize.pinned_msg_id = queryFinalized.intValue(1);
                                            byteBufferValue.reuse();
                                            queryFinalized.dispose();
                                            SQLiteDatabase sQLiteDatabase = wi7Var.getMessagesStorage().b;
                                            Locale locale = Locale.US;
                                            int i15 = 0;
                                            queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + s8dVar2.id + " ORDER BY mid DESC", new Object[0]);
                                            while (queryFinalized2.next()) {
                                                int intValue = queryFinalized2.intValue(i15);
                                                arrayList6.add(Integer.valueOf(intValue));
                                                hashMap3.put(Integer.valueOf(intValue), null);
                                                i15 = 0;
                                            }
                                            queryFinalized2.dispose();
                                            queryFinalized = wi7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + s8dVar2.id, new Object[0]);
                                            if (queryFinalized.next()) {
                                                i2 = 0;
                                                z3 = false;
                                            } else {
                                                i2 = queryFinalized.intValue(0);
                                                try {
                                                    z3 = queryFinalized.intValue(1) != 0;
                                                } catch (Exception e3) {
                                                    e = e3;
                                                    i = i2;
                                                    t8dVar = TLdeserialize;
                                                    z = true;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    wi7Var.p(e, z);
                                                    gg7 messagesController22 = wi7Var.getMessagesController();
                                                    messagesController22.getClass();
                                                    pm.h3(new j9a(messagesController22, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    i = i2;
                                                    t8dVar = TLdeserialize;
                                                    z2 = false;
                                                    sQLiteCursor = queryFinalized;
                                                    gg7 messagesController322 = wi7Var.getMessagesController();
                                                    messagesController322.getClass();
                                                    pm.h3(new j9a(messagesController322, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            queryFinalized.dispose();
                                            if (TLdeserialize != null) {
                                                try {
                                                    if (TLdeserialize.pinned_msg_id != 0 && (arrayList6.isEmpty() || TLdeserialize.pinned_msg_id > ((Integer) arrayList6.get(0)).intValue())) {
                                                        arrayList6.clear();
                                                        arrayList6.add(Integer.valueOf(TLdeserialize.pinned_msg_id));
                                                        hashMap3.put(Integer.valueOf(TLdeserialize.pinned_msg_id), null);
                                                    }
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    i = i2;
                                                    t8dVar = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    z = true;
                                                    wi7Var.p(e, z);
                                                    gg7 messagesController222 = wi7Var.getMessagesController();
                                                    messagesController222.getClass();
                                                    pm.h3(new j9a(messagesController222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                } catch (Throwable th5) {
                                                    th = th5;
                                                    i = i2;
                                                    t8dVar = TLdeserialize;
                                                    z2 = z3;
                                                    sQLiteCursor = null;
                                                    gg7 messagesController3222 = wi7Var.getMessagesController();
                                                    messagesController3222.getClass();
                                                    pm.h3(new j9a(messagesController3222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            if (arrayList6.isEmpty()) {
                                                try {
                                                    z4 = z3;
                                                    try {
                                                        try {
                                                            ArrayList T0 = wi7Var.getMediaDataController().T0(s8dVar2.id, 0L, arrayList6, true);
                                                            if (T0 != null) {
                                                                int size3 = T0.size();
                                                                for (int i16 = 0; i16 < size3; i16++) {
                                                                    z77 z77Var = (z77) T0.get(i16);
                                                                    hashMap3.put(Integer.valueOf(z77Var.j1()), z77Var);
                                                                }
                                                            }
                                                        } catch (Exception e5) {
                                                            e = e5;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            t8dVar = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            z = true;
                                                            wi7Var.p(e, z);
                                                            gg7 messagesController2222 = wi7Var.getMessagesController();
                                                            messagesController2222.getClass();
                                                            pm.h3(new j9a(messagesController2222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                                            if (sQLiteCursor != null) {
                                                            }
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            arrayList6 = arrayList6;
                                                            z2 = z4;
                                                            i = i2;
                                                            t8dVar = TLdeserialize;
                                                            sQLiteCursor = null;
                                                            gg7 messagesController32222 = wi7Var.getMessagesController();
                                                            messagesController32222.getClass();
                                                            pm.h3(new j9a(messagesController32222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            throw th;
                                                        }
                                                    } catch (Exception e6) {
                                                        e = e6;
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                    }
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    z4 = z3;
                                                } catch (Throwable th8) {
                                                    th = th8;
                                                    z4 = z3;
                                                }
                                            } else {
                                                z4 = z3;
                                            }
                                            arrayList = new ArrayList();
                                            if (TLdeserialize != null || (TLdeserialize.flags2 & 64) == 0) {
                                                j = 0;
                                            } else {
                                                j = 0;
                                                long j4 = TLdeserialize.personal_channel_id;
                                                if (j4 != 0) {
                                                    arrayList.add(Long.valueOf(j4));
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                ArrayList arrayList7 = new ArrayList();
                                                wi7Var.T(TextUtils.join(",", arrayList), arrayList7);
                                                pm.h3(new w51(wi7Var, arrayList7, (byte) 17));
                                            }
                                            arrayList2 = new ArrayList();
                                            if (TLdeserialize != null && (nncVar = TLdeserialize.settings) != null) {
                                                j2 = nncVar.bot_inviter_id;
                                                if (j2 != j) {
                                                    arrayList2.add(Long.valueOf(j2));
                                                }
                                                j3 = TLdeserialize.settings.bot_owner_id;
                                                if (j3 != j && !arrayList2.contains(Long.valueOf(j3))) {
                                                    arrayList2.add(Long.valueOf(TLdeserialize.settings.bot_owner_id));
                                                }
                                            }
                                            if (!arrayList2.isEmpty()) {
                                                ArrayList arrayList8 = new ArrayList();
                                                wi7Var.o0(arrayList2, arrayList8, false);
                                                if (!arrayList8.isEmpty()) {
                                                    pm.h3(new w51(wi7Var, arrayList8, (byte) 18));
                                                }
                                            }
                                            gg7 messagesController4 = wi7Var.getMessagesController();
                                            messagesController4.getClass();
                                            pm.h3(new j9a(messagesController4, s8dVar2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
                                            return;
                                        } catch (Exception e8) {
                                            e = e8;
                                            t8dVar = TLdeserialize;
                                            z = true;
                                            i = 0;
                                            z2 = false;
                                            sQLiteCursor = queryFinalized;
                                            wi7Var.p(e, z);
                                            gg7 messagesController22222 = wi7Var.getMessagesController();
                                            messagesController22222.getClass();
                                            pm.h3(new j9a(messagesController22222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                                return;
                                            }
                                            return;
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        t8dVar = TLdeserialize;
                                        i = 0;
                                        z2 = false;
                                        sQLiteCursor = queryFinalized;
                                        gg7 messagesController322222 = wi7Var.getMessagesController();
                                        messagesController322222.getClass();
                                        pm.h3(new j9a(messagesController322222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                        if (sQLiteCursor != null) {
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteCursor = queryFinalized;
                                z = true;
                                t8dVar = null;
                                i = 0;
                                z2 = false;
                                wi7Var.p(e, z);
                                gg7 messagesController222222 = wi7Var.getMessagesController();
                                messagesController222222.getClass();
                                pm.h3(new j9a(messagesController222222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                                if (sQLiteCursor != null) {
                                }
                            }
                        }
                        if (arrayList6.isEmpty()) {
                        }
                        arrayList = new ArrayList();
                        if (TLdeserialize != null) {
                        }
                        j = 0;
                        if (!arrayList.isEmpty()) {
                        }
                        arrayList2 = new ArrayList();
                        if (TLdeserialize != null) {
                            j2 = nncVar.bot_inviter_id;
                            if (j2 != j) {
                            }
                            j3 = TLdeserialize.settings.bot_owner_id;
                            if (j3 != j) {
                                arrayList2.add(Long.valueOf(TLdeserialize.settings.bot_owner_id));
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                        }
                        gg7 messagesController42 = wi7Var.getMessagesController();
                        messagesController42.getClass();
                        pm.h3(new j9a(messagesController42, s8dVar2, i14, z12, TLdeserialize, arrayList6, hashMap3, i2, z4));
                        return;
                    } catch (Exception e10) {
                        e = e10;
                        i = i2;
                        z2 = z3;
                    } catch (Throwable th10) {
                        th = th10;
                        i = i2;
                        z2 = z3;
                    }
                    queryFinalized.dispose();
                    if (TLdeserialize != null) {
                    }
                } catch (Exception e11) {
                    e = e11;
                    i = i2;
                    z2 = z3;
                    t8dVar = TLdeserialize;
                    z = true;
                    sQLiteCursor = queryFinalized;
                    wi7Var.p(e, z);
                    gg7 messagesController2222222 = wi7Var.getMessagesController();
                    messagesController2222222.getClass();
                    pm.h3(new j9a(messagesController2222222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                } catch (Throwable th11) {
                    th = th11;
                    i = i2;
                    z2 = z3;
                    t8dVar = TLdeserialize;
                    sQLiteCursor = queryFinalized;
                    gg7 messagesController3222222 = wi7Var.getMessagesController();
                    messagesController3222222.getClass();
                    pm.h3(new j9a(messagesController3222222, s8dVar2, i14, z12, t8dVar, arrayList6, hashMap3, i, z2));
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                TLdeserialize = null;
                queryFinalized.dispose();
                SQLiteDatabase sQLiteDatabase2 = wi7Var.getMessagesStorage().b;
                Locale locale2 = Locale.US;
                int i152 = 0;
                queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT mid FROM chat_pinned_v2 WHERE uid = " + s8dVar2.id + " ORDER BY mid DESC", new Object[0]);
                while (queryFinalized2.next()) {
                }
                queryFinalized2.dispose();
                queryFinalized = wi7Var.b.queryFinalized("SELECT count, end FROM chat_pinned_count WHERE uid = " + s8dVar2.id, new Object[0]);
                if (queryFinalized.next()) {
                }
                break;
            case 10:
                qqa qqaVar = (qqa) this.d;
                boolean z13 = this.b;
                int i17 = this.c;
                hc2 hc2Var = (hc2) this.e;
                if (z13 && qqaVar.U == null && qqaVar.V == null && qqaVar.T == null) {
                    qqaVar.N = (byte) 2;
                    qqaVar.Z0 = true;
                }
                qqaVar.X0 = false;
                if (!qqaVar.a1 && qqaVar.Y0) {
                    qqaVar.y(true);
                    return;
                }
                qqaVar.W0 = qqaVar.k1[0];
                ls3.q(i17).v(hc2Var);
                qqaVar.E();
                qqaVar.t();
                return;
            default:
                ((VoIPService) this.d).lambda$startConferenceGroupCall$58((String) this.e, this.c, this.b);
                return;
        }
    }

    public /* synthetic */ vs1(e17 e17Var, boolean z, ArrayList arrayList, int i) {
        this.a = (byte) 0;
        this.d = e17Var;
        this.b = z;
        this.e = arrayList;
        this.c = i;
    }

    public /* synthetic */ vs1(qqa qqaVar, boolean z, int i, hc2 hc2Var) {
        this.a = (byte) 10;
        this.d = qqaVar;
        this.b = z;
        this.c = i;
        this.e = hc2Var;
    }

    public /* synthetic */ vs1(Object obj, int i, Object obj2, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
        this.b = z;
    }

    public /* synthetic */ vs1(Object obj, Object obj2, int i, boolean z, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
        this.b = z;
    }

    public /* synthetic */ vs1(Object obj, Object obj2, boolean z, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.e = obj2;
        this.b = z;
        this.c = i;
    }
}

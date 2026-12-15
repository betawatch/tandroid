// default package

import android.content.Intent;
import android.graphics.SurfaceTexture;
import android.view.View;
import android.widget.TextView;
import java.io.RandomAccessFile;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_chatlists;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class x24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ x24(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x013b, code lost:
    
        if (r8 != null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x014c, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62 */
    /* JADX WARN: Type inference failed for: r0v63 */
    /* JADX WARN: Type inference failed for: r0v66 */
    /* JADX WARN: Type inference failed for: r11v2, types: [o94] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v97, types: [kj4, org.telegram.ui.ActionBar.e] */
    /* JADX WARN: Type inference failed for: r2v23 */
    /* JADX WARN: Type inference failed for: r2v24 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v57 */
    /* JADX WARN: Type inference failed for: r2v58 */
    /* JADX WARN: Type inference failed for: r2v62 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        ?? r14;
        int i2 = -1;
        byte b = 2;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        int i3 = 0;
        final byte b2 = 1;
        switch (this.a) {
            case 0:
                i34 i34Var = (i34) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i4 = i34Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    my6.d0(i4).M1(tL_messages_stickerSet, true);
                    my6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 1:
                e44 e44Var = (e44) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                e44Var.x.f = true;
                ArrayList arrayList = e44Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                e44Var.a(true);
                return;
            case 2:
                l44 l44Var = (l44) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                m44 m44Var = l44Var.a;
                m44Var.G.W.d(false);
                ArrayList arrayList3 = m44Var.r;
                m44Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                m44Var.f();
                return;
            case 3:
                final l44 l44Var2 = (l44) this.b;
                final String str = (String) this.c;
                String[] G0 = bm.G0();
                m54 m54Var = l44Var2.a.G;
                if (!Arrays.equals(m54Var.X0, G0)) {
                    my6.d0(m54Var.d1).O(G0, false);
                }
                m54Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new qmc() { // from class: k44
                    @Override // qmc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        l44 l44Var3 = l44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                my6.d0(l44Var3.a.G.d1).b2(true, str2, new rd(l44Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                m54 m54Var2 = l44Var3.a.G;
                                if (doa.E || wkc.h(m54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i5 = m54Var2.d1;
                                    ArrayList t0 = my6.d0(m54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new f44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = my6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = my6.d0(i5).m0(my6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new f44(stickerSetCovered, arrayList7));
                                                        hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                runnable.run();
                                break;
                        }
                    }
                }, new tx1((Object) l44Var2, (Object) str, (byte) 19), new qmc() { // from class: k44
                    @Override // qmc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        l44 l44Var3 = l44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                my6.d0(l44Var3.a.G.d1).b2(true, str2, new rd(l44Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                m54 m54Var2 = l44Var3.a.G;
                                if (doa.E || wkc.h(m54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i5 = m54Var2.d1;
                                    ArrayList t0 = my6.d0(m54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new f44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = my6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = my6.d0(i5).m0(my6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new f44(stickerSetCovered, arrayList7));
                                                        hashSet.add(Long.valueOf(stickerSetCovered.set.id));
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                runnable.run();
                                break;
                        }
                    }
                }, new tx1((Object) l44Var2, (Object) arrayList4, (byte) 20), new qv0(l44Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 4:
                r44 r44Var = (r44) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = r44Var.M.d1;
                ij7.s1(i5).k4(tL_contacts_resolvedPeer.users, false);
                ij7.s1(i5).d4(tL_contacts_resolvedPeer.chats, false);
                wl7.a0(i5).p1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = r44Var.x;
                r44Var.x = null;
                r44Var.F(str2, "", false, false, false);
                return;
            case 5:
                ((r44) this.b).F((String) this.c, "", true, false, false);
                return;
            case 6:
                ((p64) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 7:
                ?? r11 = (o94) this.b;
                v94 v94Var = (v94) this.c;
                int i6 = r11.J - v94Var.c;
                r11.J = i6;
                if (v94Var.d) {
                    r11.K = v94Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    a2c a2cVar = v94Var.b.a;
                    if (!r11.p0.a.p() && a2cVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!a2cVar.p()) {
                        List asList = Arrays.asList(((ip8) a2cVar).k);
                        a7f.p(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((l94) r11.p.get(i7)).c = (a2c) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = v94Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = v94Var.b.b.b(r11.p0.b);
                        ?? r7 = v94Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (a2cVar.p() || v94Var.b.b.c()) {
                                j2 = v94Var.b.d;
                            } else {
                                eo8 eo8Var = v94Var.b;
                                w57 w57Var = eo8Var.b;
                                long j3 = eo8Var.d;
                                Object obj = w57Var.a;
                                x1c x1cVar = r11.o;
                                a2cVar.g(obj, x1cVar);
                                j2 = j3 + x1cVar.e;
                            }
                        }
                        i = i2;
                        j = j2;
                        r14 = b2;
                    } else {
                        i = -1;
                        j = -9223372036854775807L;
                        r14 = 0;
                    }
                    r11.L = false;
                    r11.w1(v94Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 8:
                j94 j94Var = (j94) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = j94Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((mpc) ((epc) obj2)).K.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 9:
                ((qec) this.b).a((ArrayList) this.c);
                return;
            case 10:
                ij7.s1(((lb4) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 11:
                wl7 wl7Var = (wl7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = wl7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        zf4.g(e, true);
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                    }
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            case 12:
                ((ub4) this.b).a((Intent) this.c);
                return;
            case 13:
                sd4 sd4Var = (sd4) this.b;
                String str3 = (String) this.c;
                TextView textView = sd4Var.c;
                textView.setText(str3);
                textView.animate().alpha(1.0f).setDuration(125L).withEndAction(null).start();
                return;
            case 14:
                boolean[] zArr = (boolean[]) this.b;
                Runnable runnable = (Runnable) this.c;
                if (zArr[0]) {
                    return;
                }
                zArr[0] = true;
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 15:
                ef4 ef4Var = (ef4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    zf4.g(e2, false);
                    if (bm.G1(e2)) {
                        LaunchActivity.E(1);
                    } else if (bm.H1(e2)) {
                        doa.h(ef4Var.L0);
                    }
                }
                if (ef4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    nu5 nu5Var = ef4.l1;
                    if (nu5Var == null) {
                        ef4.l1 = new nu5(i8);
                    } else {
                        nu5Var.b();
                    }
                    ef4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        cf4 cf4Var = (cf4) arrayList8.get(i9);
                        ef4.l1.d(cf4Var.a);
                        ef4.l1.d(cf4Var.b);
                    }
                    synchronized (ef4Var) {
                        RandomAccessFile randomAccessFile = ef4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        ef4Var.S0.write(ef4.l1.a, 0, i8);
                        ef4Var.Y0 = false;
                        if (ef4Var.Z0) {
                            try {
                                ef4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                zf4.g(e3, true);
                            }
                            ef4Var.S0.close();
                            ef4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 16:
                ef4 ef4Var2 = (ef4) this.b;
                ?? r0 = ef4Var2.y && ((boolean[]) this.c)[0];
                int i10 = ef4Var2.J;
                ?? r22 = i10 > 0 && ef4Var2.a0 >= ((long) i10) && ef4Var2.j && ef4Var2.W0 < 3;
                long j4 = ef4Var2.b0;
                if (j4 == 0 || !(r0 == true || ef4Var2.a0 == j4 || r22 == true)) {
                    ef4Var2.q(-1);
                    return;
                }
                try {
                    ef4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    ef4Var2.h(0, true);
                    return;
                }
            case 17:
                uf4 uf4Var = (uf4) this.b;
                kv7[] kv7VarArr = (kv7[]) this.c;
                uf4Var.getNotificationCenter().n(kv7VarArr[0], ov7.W1);
                uf4Var.getNotificationCenter().n(kv7VarArr[0], ov7.X1);
                return;
            case 18:
                ef4 ef4Var3 = (ef4) ((uf4) this.b).w.get(uf4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (ef4Var3 != null) {
                    if (ef4Var3.y) {
                        ef4Var3.o(false);
                    }
                    ef4Var3.V0 = true;
                    ef4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) ef4Var3.e1.d).remove(ef4Var3);
                    ef4Var3.e1.a(ef4Var3);
                    ef4Var3.e1.b(false);
                    return;
                }
                return;
            case 19:
                uf4 uf4Var2 = (uf4) this.b;
                uf4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                uf4Var2.getNotificationCenter().k(ov7.g5, new Object[0]);
                return;
            case 20:
                ef4 ef4Var4 = (ef4) this.b;
                wf4 wf4Var = (wf4) this.c;
                ef4Var4.a = true;
                wf4Var.b(false);
                return;
            case 21:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    zf4.j().a.write(zf4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    zf4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        zf4.j().a.write(zf4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    zf4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 22:
                gg4 gg4Var = (gg4) this.b;
                List list = (List) this.c;
                gg4Var.getClass();
                try {
                    gg4Var.c();
                    gg4Var.c.beginTransaction();
                    sQLitePreparedStatement = gg4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((o81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        zf4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        gg4Var.c.commitTransaction();
                    }
                }
            case 23:
                ((vg4) this.b).getMessagesController().j4((TLRPC.User) this.c, false, false);
                return;
            case 24:
                ((vg4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 25:
                fi4 fi4Var = (fi4) this.b;
                ((de) this.c).dismiss();
                hi4 hi4Var = fi4Var.F.c;
                qmc qmcVar = hi4Var.x;
                if (qmcVar != null) {
                    qmcVar.a(hi4Var.d);
                }
                hi4Var.finishFragment();
                return;
            case 26:
                ?? r1 = (kj4) this.b;
                hi4 hi4Var2 = new hi4(r1.r, ((bj4) this.c).m);
                hi4Var2.y = new li4(r1, b2);
                hi4Var2.x = new li4(r1, b);
                r1.presentFragment(hi4Var2);
                return;
            case 27:
                kj4 kj4Var = (kj4) this.b;
                Runnable runnable2 = (Runnable) this.c;
                kj4Var.h = false;
                kj4Var.s = false;
                kj4Var.r.g = kj4Var.E;
                kj4Var.m0(true);
                kj4Var.getNotificationCenter().k(ov7.P2, new Object[0]);
                runnable2.run();
                return;
            case 28:
                kj4 kj4Var2 = (kj4) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = kj4Var2.M;
                kj4Var2.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    kj4Var2.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    kj4Var2.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    kj4Var2.D0();
                }
                kj4Var2.N = 0;
                return;
            default:
                kj4 kj4Var3 = (kj4) this.b;
                de deVar = (de) this.c;
                ni7 ni7Var = kj4Var3.r;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e5) {
                        zf4.g(e5, true);
                    }
                }
                kj4Var3.getMessagesController().t4(ni7Var);
                wl7 messagesStorage = kj4Var3.getMessagesStorage();
                messagesStorage.a.b(new xe7(messagesStorage, ni7Var, (byte) 26));
                kj4Var3.finishFragment();
                return;
        }
    }
}

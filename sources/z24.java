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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class z24 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ z24(Object obj, Object obj2, byte b) {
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
    /* JADX WARN: Type inference failed for: r11v2, types: [q94] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r1v97, types: [mj4, org.telegram.ui.ActionBar.e] */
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
                k34 k34Var = (k34) this.b;
                TLObject tLObject = (TLObject) this.c;
                int i4 = k34Var.a.d1;
                if (tLObject instanceof TLRPC.TL_messages_stickerSet) {
                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) tLObject;
                    py6.d0(i4).M1(tL_messages_stickerSet, true);
                    py6.d0(i4).T1(tL_messages_stickerSet);
                    return;
                }
                return;
            case 1:
                g44 g44Var = (g44) this.b;
                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = (TLRPC.TL_messages_stickerSet) this.c;
                g44Var.x.f = true;
                ArrayList arrayList = g44Var.H.q1;
                if (!arrayList.contains(Long.valueOf(tL_messages_stickerSet2.set.id))) {
                    arrayList.add(Long.valueOf(tL_messages_stickerSet2.set.id));
                }
                g44Var.a(true);
                return;
            case 2:
                n44 n44Var = (n44) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                o44 o44Var = n44Var.a;
                o44Var.G.W.d(false);
                ArrayList arrayList3 = o44Var.r;
                o44Var.F = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                o44Var.f();
                return;
            case 3:
                final n44 n44Var2 = (n44) this.b;
                final String str = (String) this.c;
                String[] G0 = bm.G0();
                o54 o54Var = n44Var2.a.G;
                if (!Arrays.equals(o54Var.X0, G0)) {
                    py6.d0(o54Var.d1).O(G0, false);
                }
                o54Var.X0 = G0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                final byte b3 = r9 ? (byte) 1 : (byte) 0;
                Utilities.u(0, new xmc() { // from class: m44
                    @Override // xmc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b3;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        n44 n44Var3 = n44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                py6.d0(n44Var3.a.G.d1).b2(true, str2, new rd(n44Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                o54 o54Var2 = n44Var3.a.G;
                                if (goa.E || dlc.h(o54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i5 = o54Var2.d1;
                                    ArrayList t0 = py6.d0(o54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new h44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = py6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = py6.d0(i5).m0(py6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new h44(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) n44Var2, (Object) str, (byte) 19), new xmc() { // from class: m44
                    @Override // xmc
                    public final void a(Object obj) {
                        TLRPC.StickerSet stickerSet;
                        ArrayList<TLRPC.Document> arrayList7;
                        TLRPC.StickerSet stickerSet2;
                        ArrayList<TLRPC.Document> arrayList8;
                        byte b4 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        n44 n44Var3 = n44Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b4) {
                            case 0:
                                py6.d0(n44Var3.a.G.d1).b2(true, str2, new rd(n44Var3, arrayList9, runnable, (byte) 16));
                                break;
                            default:
                                o54 o54Var2 = n44Var3.a.G;
                                if (goa.E || dlc.h(o54Var2.d1).p()) {
                                    String L3 = bm.L3((str2 + "").toLowerCase());
                                    int i5 = o54Var2.d1;
                                    ArrayList t0 = py6.d0(o54Var2.d1).t0(5);
                                    HashSet hashSet = new HashSet();
                                    if (t0 != null) {
                                        for (int i6 = 0; i6 < t0.size(); i6++) {
                                            TLRPC.TL_messages_stickerSet tL_messages_stickerSet3 = (TLRPC.TL_messages_stickerSet) t0.get(i6);
                                            if (tL_messages_stickerSet3 != null && (stickerSet2 = tL_messages_stickerSet3.set) != null && stickerSet2.title != null && (arrayList8 = tL_messages_stickerSet3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(tL_messages_stickerSet3.set.id))) {
                                                String L32 = bm.L3(tL_messages_stickerSet3.set.title.toLowerCase());
                                                if (L32.startsWith(L3) || L32.contains(" ".concat(L3))) {
                                                    arrayList9.add(new h44(tL_messages_stickerSet3, tL_messages_stickerSet3.documents));
                                                    hashSet.add(Long.valueOf(tL_messages_stickerSet3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = py6.d0(i5).t0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            TLRPC.StickerSetCovered stickerSetCovered = (TLRPC.StickerSetCovered) arrayList10.get(i7);
                                            if (stickerSetCovered != null && (stickerSet = stickerSetCovered.set) != null && stickerSet.title != null && !hashSet.contains(Long.valueOf(stickerSet.id))) {
                                                String L33 = bm.L3(stickerSetCovered.set.title.toLowerCase());
                                                if (L33.startsWith(L3) || L33.contains(" ".concat(L3))) {
                                                    if (stickerSetCovered instanceof TLRPC.TL_stickerSetFullCovered) {
                                                        arrayList7 = ((TLRPC.TL_stickerSetFullCovered) stickerSetCovered).documents;
                                                    } else if (stickerSetCovered instanceof TLRPC.TL_stickerSetNoCovered) {
                                                        TLRPC.TL_messages_stickerSet m0 = py6.d0(i5).m0(py6.b0(stickerSetCovered.set), Integer.valueOf(stickerSetCovered.set.hash), true, false, null);
                                                        arrayList7 = m0 != null ? m0.documents : null;
                                                    } else {
                                                        arrayList7 = stickerSetCovered.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new h44(stickerSetCovered, arrayList7));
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
                }, new ux1((Object) n44Var2, (Object) arrayList4, (byte) 20), new qv0(n44Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 4:
                t44 t44Var = (t44) this.b;
                TLRPC.TL_contacts_resolvedPeer tL_contacts_resolvedPeer = (TLRPC.TL_contacts_resolvedPeer) ((TLObject) this.c);
                int i5 = t44Var.M.d1;
                lj7.s1(i5).k4(tL_contacts_resolvedPeer.users, false);
                lj7.s1(i5).d4(tL_contacts_resolvedPeer.chats, false);
                zl7.a0(i5).q1(tL_contacts_resolvedPeer.users, tL_contacts_resolvedPeer.chats, true, true);
                String str2 = t44Var.x;
                t44Var.x = null;
                t44Var.F(str2, "", false, false, false);
                return;
            case 5:
                ((t44) this.b).F((String) this.c, "", true, false, false);
                return;
            case 6:
                ((r64) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 7:
                ?? r11 = (q94) this.b;
                x94 x94Var = (x94) this.c;
                int i6 = r11.J - x94Var.c;
                r11.J = i6;
                if (x94Var.d) {
                    r11.K = x94Var.e;
                    r11.L = true;
                }
                if (i6 == 0) {
                    h2c h2cVar = x94Var.b.a;
                    if (!r11.p0.a.p() && h2cVar.p()) {
                        r11.q0 = -1;
                        r11.r0 = 0L;
                    }
                    if (!h2cVar.p()) {
                        List asList = Arrays.asList(((lp8) h2cVar).k);
                        k7f.p(asList.size() == r11.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((n94) r11.p.get(i7)).c = (h2c) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (r11.L) {
                        ?? r2 = x94Var.b.a.p() && r11.p0.a.p();
                        boolean b4 = x94Var.b.b.b(r11.p0.b);
                        ?? r7 = x94Var.b.d == r11.p0.s;
                        if (r2 != false || (b4 && r7 != false)) {
                            b2 = 0;
                        }
                        if (b2 != 0) {
                            i2 = r11.l0();
                            if (h2cVar.p() || x94Var.b.b.c()) {
                                j2 = x94Var.b.d;
                            } else {
                                ho8 ho8Var = x94Var.b;
                                z57 z57Var = ho8Var.b;
                                long j3 = ho8Var.d;
                                Object obj = z57Var.a;
                                e2c e2cVar = r11.o;
                                h2cVar.g(obj, e2cVar);
                                j2 = j3 + e2cVar.e;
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
                    r11.w1(x94Var.b, 1, r14, r11.K, j, i, false);
                    return;
                }
                return;
            case 8:
                l94 l94Var = (l94) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = l94Var.a.t0;
                int size = arrayList7.size();
                while (i3 < size) {
                    Object obj2 = arrayList7.get(i3);
                    i3++;
                    ((tpc) ((lpc) obj2)).K.onSurfaceTextureUpdated(surfaceTexture);
                }
                return;
            case 9:
                ((xec) this.b).a((ArrayList) this.c);
                return;
            case 10:
                lj7.s1(((nb4) this.b).a).Z3((TLRPC.Updates) ((TLObject) this.c), false);
                return;
            case 11:
                zl7 zl7Var = (zl7) this.b;
                TLRPC.TL_factCheck tL_factCheck = (TLRPC.TL_factCheck) this.c;
                try {
                    try {
                        sQLitePreparedStatement = zl7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, tL_factCheck.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_factCheck.getObjectSize());
                        tL_factCheck.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        bg4.g(e, true);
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
                ((wb4) this.b).a((Intent) this.c);
                return;
            case 13:
                ud4 ud4Var = (ud4) this.b;
                String str3 = (String) this.c;
                TextView textView = ud4Var.c;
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
                gf4 gf4Var = (gf4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    bg4.g(e2, false);
                    if (bm.G1(e2)) {
                        LaunchActivity.E(1);
                    } else if (bm.H1(e2)) {
                        goa.h(gf4Var.L0);
                    }
                }
                if (gf4Var.S0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    pu5 pu5Var = gf4.l1;
                    if (pu5Var == null) {
                        gf4.l1 = new pu5(i8);
                    } else {
                        pu5Var.b();
                    }
                    gf4.l1.c(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        ef4 ef4Var = (ef4) arrayList8.get(i9);
                        gf4.l1.d(ef4Var.a);
                        gf4.l1.d(ef4Var.b);
                    }
                    synchronized (gf4Var) {
                        RandomAccessFile randomAccessFile = gf4Var.S0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        gf4Var.S0.write(gf4.l1.a, 0, i8);
                        gf4Var.Y0 = false;
                        if (gf4Var.Z0) {
                            try {
                                gf4Var.S0.getChannel().close();
                            } catch (Exception e3) {
                                bg4.g(e3, true);
                            }
                            gf4Var.S0.close();
                            gf4Var.S0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 16:
                gf4 gf4Var2 = (gf4) this.b;
                ?? r0 = gf4Var2.y && ((boolean[]) this.c)[0];
                int i10 = gf4Var2.J;
                ?? r22 = i10 > 0 && gf4Var2.a0 >= ((long) i10) && gf4Var2.j && gf4Var2.W0 < 3;
                long j4 = gf4Var2.b0;
                if (j4 == 0 || !(r0 == true || gf4Var2.a0 == j4 || r22 == true)) {
                    gf4Var2.q(-1);
                    return;
                }
                try {
                    gf4Var2.i(1, false, true);
                    return;
                } catch (Exception unused) {
                    gf4Var2.h(0, true);
                    return;
                }
            case 17:
                wf4 wf4Var = (wf4) this.b;
                nv7[] nv7VarArr = (nv7[]) this.c;
                wf4Var.getNotificationCenter().n(nv7VarArr[0], rv7.W1);
                wf4Var.getNotificationCenter().n(nv7VarArr[0], rv7.X1);
                return;
            case 18:
                gf4 gf4Var3 = (gf4) ((wf4) this.b).w.get(wf4.s("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (gf4Var3 != null) {
                    if (gf4Var3.y) {
                        gf4Var3.o(false);
                    }
                    gf4Var3.V0 = true;
                    gf4Var3.W0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) gf4Var3.e1.d).remove(gf4Var3);
                    gf4Var3.e1.a(gf4Var3);
                    gf4Var3.e1.b(false);
                    return;
                }
                return;
            case 19:
                wf4 wf4Var2 = (wf4) this.b;
                wf4Var2.getDownloadController().I.removeAll((ArrayList) this.c);
                wf4Var2.getNotificationCenter().k(rv7.g5, new Object[0]);
                return;
            case 20:
                gf4 gf4Var4 = (gf4) this.b;
                yf4 yf4Var = (yf4) this.c;
                gf4Var4.a = true;
                yf4Var.b(false);
                return;
            case 21:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    bg4.j().a.write(bg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    bg4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        bg4.j().a.write(bg4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    bg4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 22:
                ig4 ig4Var = (ig4) this.b;
                List list = (List) this.c;
                ig4Var.getClass();
                try {
                    ig4Var.c();
                    ig4Var.c.beginTransaction();
                    sQLitePreparedStatement = ig4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((o81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        bg4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        ig4Var.c.commitTransaction();
                    }
                }
            case 23:
                ((xg4) this.b).getMessagesController().j4((TLRPC.User) this.c, false, false);
                return;
            case 24:
                ((xg4) this.b).getMediaDataController().T1((TLRPC.TL_messages_stickerSet) this.c);
                return;
            case 25:
                hi4 hi4Var = (hi4) this.b;
                ((de) this.c).dismiss();
                ji4 ji4Var = hi4Var.F.c;
                xmc xmcVar = ji4Var.x;
                if (xmcVar != null) {
                    xmcVar.a(ji4Var.d);
                }
                ji4Var.finishFragment();
                return;
            case 26:
                ?? r1 = (mj4) this.b;
                ji4 ji4Var2 = new ji4(r1.r, ((dj4) this.c).m);
                ji4Var2.y = new ni4(r1, b2);
                ji4Var2.x = new ni4(r1, b);
                r1.presentFragment(ji4Var2);
                return;
            case 27:
                mj4 mj4Var = (mj4) this.b;
                Runnable runnable2 = (Runnable) this.c;
                mj4Var.h = false;
                mj4Var.s = false;
                mj4Var.r.g = mj4Var.E;
                mj4Var.m0(true);
                mj4Var.getNotificationCenter().k(rv7.P2, new Object[0]);
                runnable2.run();
                return;
            case 28:
                mj4 mj4Var2 = (mj4) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                ArrayList arrayList9 = mj4Var2.M;
                mj4Var2.O = false;
                if (tLObject2 instanceof TL_chatlists.TL_chatlists_exportedInvites) {
                    TL_chatlists.TL_chatlists_exportedInvites tL_chatlists_exportedInvites = (TL_chatlists.TL_chatlists_exportedInvites) tLObject2;
                    mj4Var2.getMessagesController().d4(tL_chatlists_exportedInvites.chats, false);
                    mj4Var2.getMessagesController().k4(tL_chatlists_exportedInvites.users, false);
                    arrayList9.clear();
                    arrayList9.addAll(tL_chatlists_exportedInvites.invites);
                    mj4Var2.D0();
                }
                mj4Var2.N = 0;
                return;
            default:
                mj4 mj4Var3 = (mj4) this.b;
                de deVar = (de) this.c;
                qi7 qi7Var = mj4Var3.r;
                if (deVar != null) {
                    try {
                        deVar.dismiss();
                    } catch (Exception e5) {
                        bg4.g(e5, true);
                    }
                }
                mj4Var3.getMessagesController().t4(qi7Var);
                zl7 messagesStorage = mj4Var3.getMessagesStorage();
                messagesStorage.a.b(new af7(messagesStorage, qi7Var, (byte) 27));
                mj4Var3.finishFragment();
                return;
        }
    }
}

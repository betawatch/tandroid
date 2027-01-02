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
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class yw3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ yw3(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
    
        if (r8 != null) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        return;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        long j;
        boolean z;
        int i2 = -1;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r9 = true;
        boolean z2 = true;
        final byte b = 0;
        switch (this.a) {
            case 0:
                zw3 zw3Var = (zw3) this.b;
                TLObject tLObject = (TLObject) this.c;
                bx3 bx3Var = zw3Var.s;
                if (tLObject instanceof mid) {
                    mid midVar = (mid) tLObject;
                    sx3 sx3Var = bx3Var.r;
                    int i3 = sx3.B1;
                    rd7.w1(sx3Var.a).o4(midVar.users, false);
                    rd7.w1(sx3Var.a).h4(midVar.chats, false);
                    hg7.c0(sx3Var.a).s1(midVar.users, midVar.chats, true, true);
                }
                zw3Var.n = true;
                zw3Var.F();
                return;
            case 1:
                rd7.w1(((wy3) ((o53) this.b).b).a).A5((xtb) this.c, null);
                return;
            case 2:
                rd7.w1(((d24) ((yhg) this.b).b).g1).A5((xtb) this.c, null);
                return;
            case 3:
                yhg yhgVar = (yhg) this.b;
                TLObject tLObject2 = (TLObject) this.c;
                int i4 = ((d24) yhgVar.b).g1;
                if (tLObject2 instanceof jpd) {
                    jpd jpdVar = (jpd) tLObject2;
                    ut6.e0(i4).N1(jpdVar, true);
                    ut6.e0(i4).U1(jpdVar);
                    return;
                }
                return;
            case 4:
                b14 b14Var = (b14) this.b;
                jpd jpdVar2 = (jpd) this.c;
                b14Var.x.f = true;
                ArrayList arrayList = b14Var.K.t1;
                if (!arrayList.contains(Long.valueOf(jpdVar2.set.id))) {
                    arrayList.add(Long.valueOf(jpdVar2.set.id));
                }
                b14Var.a(true);
                return;
            case 5:
                zq3 zq3Var = (zq3) this.b;
                ArrayList arrayList2 = (ArrayList) this.c;
                h14 h14Var = (h14) zq3Var.b;
                h14Var.J.c0.d(false);
                ArrayList arrayList3 = h14Var.r;
                h14Var.I = arrayList3.size() >= arrayList2.size();
                arrayList3.clear();
                arrayList3.addAll(arrayList2);
                h14Var.f();
                return;
            case 6:
                final zq3 zq3Var2 = (zq3) this.b;
                final String str = (String) this.c;
                String[] H0 = pm.H0();
                d24 d24Var = ((h14) zq3Var2.b).J;
                if (!Arrays.equals(d24Var.a1, H0)) {
                    ut6.e0(d24Var.g1).P(H0, false);
                }
                d24Var.a1 = H0;
                ArrayList arrayList4 = new ArrayList();
                final ArrayList arrayList5 = new ArrayList();
                final ArrayList arrayList6 = new ArrayList();
                xjf xjfVar = new xjf() { // from class: g14
                    @Override // xjf
                    public final void a(Object obj) {
                        uzc uzcVar;
                        ArrayList<dsb> arrayList7;
                        uzc uzcVar2;
                        ArrayList<dsb> arrayList8;
                        byte b2 = b;
                        ArrayList arrayList9 = arrayList6;
                        String str2 = str;
                        zq3 zq3Var3 = zq3Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b2) {
                            case 0:
                                ut6.e0(((h14) zq3Var3.b).J.g1).c2(true, str2, new ec7(zq3Var3, arrayList9, runnable, (byte) 18));
                                break;
                            default:
                                d24 d24Var2 = ((h14) zq3Var3.b).J;
                                if (yda.D || yhf.h(d24Var2.g1).p()) {
                                    String N3 = pm.N3((str2 + "").toLowerCase());
                                    int i5 = d24Var2.g1;
                                    ArrayList u0 = ut6.e0(d24Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            jpd jpdVar3 = (jpd) u0.get(i6);
                                            if (jpdVar3 != null && (uzcVar2 = jpdVar3.set) != null && uzcVar2.title != null && (arrayList8 = jpdVar3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(jpdVar3.set.id))) {
                                                String N32 = pm.N3(jpdVar3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new c14(jpdVar3, jpdVar3.documents));
                                                    hashSet.add(Long.valueOf(jpdVar3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = ut6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            vzc vzcVar = (vzc) arrayList10.get(i7);
                                            if (vzcVar != null && (uzcVar = vzcVar.set) != null && uzcVar.title != null && !hashSet.contains(Long.valueOf(uzcVar.id))) {
                                                String N33 = pm.N3(vzcVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (vzcVar instanceof xzc) {
                                                        arrayList7 = ((xzc) vzcVar).documents;
                                                    } else if (vzcVar instanceof a0d) {
                                                        jpd n0 = ut6.e0(i5).n0(ut6.c0(vzcVar.set), Integer.valueOf(vzcVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = vzcVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new c14(vzcVar, arrayList7));
                                                        hashSet.add(Long.valueOf(vzcVar.set.id));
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
                };
                aw1 aw1Var = new aw1(zq3Var2, str, (byte) 20);
                final byte b2 = r9 ? (byte) 1 : (byte) 0;
                Utilities.v(0, xjfVar, aw1Var, new xjf() { // from class: g14
                    @Override // xjf
                    public final void a(Object obj) {
                        uzc uzcVar;
                        ArrayList<dsb> arrayList7;
                        uzc uzcVar2;
                        ArrayList<dsb> arrayList8;
                        byte b22 = b2;
                        ArrayList arrayList9 = arrayList5;
                        String str2 = str;
                        zq3 zq3Var3 = zq3Var2;
                        Runnable runnable = (Runnable) obj;
                        switch (b22) {
                            case 0:
                                ut6.e0(((h14) zq3Var3.b).J.g1).c2(true, str2, new ec7(zq3Var3, arrayList9, runnable, (byte) 18));
                                break;
                            default:
                                d24 d24Var2 = ((h14) zq3Var3.b).J;
                                if (yda.D || yhf.h(d24Var2.g1).p()) {
                                    String N3 = pm.N3((str2 + "").toLowerCase());
                                    int i5 = d24Var2.g1;
                                    ArrayList u0 = ut6.e0(d24Var2.g1).u0(5);
                                    HashSet hashSet = new HashSet();
                                    if (u0 != null) {
                                        for (int i6 = 0; i6 < u0.size(); i6++) {
                                            jpd jpdVar3 = (jpd) u0.get(i6);
                                            if (jpdVar3 != null && (uzcVar2 = jpdVar3.set) != null && uzcVar2.title != null && (arrayList8 = jpdVar3.documents) != null && !arrayList8.isEmpty() && !hashSet.contains(Long.valueOf(jpdVar3.set.id))) {
                                                String N32 = pm.N3(jpdVar3.set.title.toLowerCase());
                                                if (N32.startsWith(N3) || N32.contains(" ".concat(N3))) {
                                                    arrayList9.add(new c14(jpdVar3, jpdVar3.documents));
                                                    hashSet.add(Long.valueOf(jpdVar3.set.id));
                                                }
                                            }
                                        }
                                    }
                                    ArrayList arrayList10 = ut6.e0(i5).w0[1];
                                    if (arrayList10 != null) {
                                        for (int i7 = 0; i7 < arrayList10.size(); i7++) {
                                            vzc vzcVar = (vzc) arrayList10.get(i7);
                                            if (vzcVar != null && (uzcVar = vzcVar.set) != null && uzcVar.title != null && !hashSet.contains(Long.valueOf(uzcVar.id))) {
                                                String N33 = pm.N3(vzcVar.set.title.toLowerCase());
                                                if (N33.startsWith(N3) || N33.contains(" ".concat(N3))) {
                                                    if (vzcVar instanceof xzc) {
                                                        arrayList7 = ((xzc) vzcVar).documents;
                                                    } else if (vzcVar instanceof a0d) {
                                                        jpd n0 = ut6.e0(i5).n0(ut6.c0(vzcVar.set), Integer.valueOf(vzcVar.set.hash), true, false, null);
                                                        arrayList7 = n0 != null ? n0.documents : null;
                                                    } else {
                                                        arrayList7 = vzcVar.covers;
                                                    }
                                                    if (arrayList7 != null && !arrayList7.isEmpty()) {
                                                        arrayList9.add(new c14(vzcVar, arrayList7));
                                                        hashSet.add(Long.valueOf(vzcVar.set.id));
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
                }, new aw1(zq3Var2, arrayList4, (byte) 21), new jv0(zq3Var2, str, arrayList4, arrayList5, arrayList6));
                return;
            case 7:
                m14 m14Var = (m14) this.b;
                mid midVar2 = (mid) ((TLObject) this.c);
                int i5 = m14Var.P.g1;
                rd7.w1(i5).o4(midVar2.users, false);
                rd7.w1(i5).h4(midVar2.chats, false);
                hg7.c0(i5).s1(midVar2.users, midVar2.chats, true, true);
                String str2 = m14Var.x;
                m14Var.x = null;
                m14Var.F(str2, "", false, false, false);
                return;
            case 8:
                ((m14) this.b).F((String) this.c, "", true, false, false);
                return;
            case 9:
                ((k34) this.b).a.setOnClickListener((View.OnClickListener) this.c);
                return;
            case 10:
                m64 m64Var = (m64) this.b;
                t64 t64Var = (t64) this.c;
                int i6 = m64Var.J - t64Var.c;
                m64Var.J = i6;
                if (t64Var.d) {
                    m64Var.K = t64Var.e;
                    m64Var.L = true;
                }
                if (i6 == 0) {
                    dze dzeVar = t64Var.b.a;
                    if (!m64Var.p0.a.p() && dzeVar.p()) {
                        m64Var.q0 = -1;
                        m64Var.r0 = 0L;
                    }
                    if (!dzeVar.p()) {
                        List asList = Arrays.asList(((hj8) dzeVar).k);
                        d7i.q(asList.size() == m64Var.p.size());
                        for (int i7 = 0; i7 < asList.size(); i7++) {
                            ((i64) m64Var.p.get(i7)).c = (dze) asList.get(i7);
                        }
                    }
                    long j2 = -9223372036854775807L;
                    if (m64Var.L) {
                        boolean z3 = t64Var.b.a.p() && m64Var.p0.a.p();
                        boolean b3 = t64Var.b.b.b(m64Var.p0.b);
                        boolean z4 = t64Var.b.d == m64Var.p0.s;
                        if (z3 || (b3 && z4)) {
                            z2 = false;
                        }
                        if (z2) {
                            i2 = m64Var.l0();
                            if (dzeVar.p() || t64Var.b.b.c()) {
                                j2 = t64Var.b.d;
                            } else {
                                ci8 ci8Var = t64Var.b;
                                c17 c17Var = ci8Var.b;
                                long j3 = ci8Var.d;
                                Object obj = c17Var.a;
                                aze azeVar = m64Var.o;
                                dzeVar.g(obj, azeVar);
                                j2 = j3 + azeVar.e;
                            }
                        }
                        i = i2;
                        j = j2;
                        z = z2;
                    } else {
                        i = -1;
                        j = -9223372036854775807L;
                        z = false;
                    }
                    m64Var.L = false;
                    m64Var.z1(t64Var.b, 1, z, m64Var.K, j, i, false);
                    return;
                }
                return;
            case 11:
                g64 g64Var = (g64) this.b;
                SurfaceTexture surfaceTexture = (SurfaceTexture) this.c;
                ArrayList arrayList7 = g64Var.a.t0;
                int size = arrayList7.size();
                while (b < size) {
                    ((aof) arrayList7.get(b)).N.onSurfaceTextureUpdated(surfaceTexture);
                    b++;
                }
                return;
            case 12:
                ((tbf) this.b).a((ArrayList) this.c);
                return;
            case 13:
                rd7.w1(((q84) this.b).a).d4((k8d) ((TLObject) this.c), false);
                return;
            case 14:
                hg7 hg7Var = (hg7) this.b;
                mvb mvbVar = (mvb) this.c;
                try {
                    try {
                        sQLitePreparedStatement = hg7Var.b.executeFast("REPLACE INTO fact_checks VALUES(?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindLong(1, mvbVar.hash);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(mvbVar.getObjectSize());
                        mvbVar.serializeToStream(nativeByteBuffer);
                        sQLitePreparedStatement.bindByteBuffer(2, nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(3, System.currentTimeMillis() + 889032704);
                        sQLitePreparedStatement.step();
                        sQLitePreparedStatement.dispose();
                    } catch (Exception e) {
                        xc4.g(e, true);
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
            case 15:
                ll2 ll2Var = (ll2) this.b;
                ((m96) ll2Var.b).e(-1, new ur3(ll2Var, (o9f) this.c));
                return;
            case 16:
                ((z84) this.b).a((Intent) this.c);
                return;
            case 17:
                ta4 ta4Var = (ta4) this.b;
                String str3 = (String) this.c;
                TextView textView = ta4Var.c;
                textView.setText(str3);
                textView.animate().alpha(1.0f).setDuration(125L).withEndAction(null).start();
                return;
            case 18:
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
            case 19:
                dc4 dc4Var = (dc4) this.b;
                ArrayList arrayList8 = (ArrayList) this.c;
                System.currentTimeMillis();
                try {
                } catch (Exception e2) {
                    xc4.g(e2, false);
                    if (pm.H1(e2)) {
                        LaunchActivity.E(1);
                    } else if (pm.I1(e2)) {
                        yda.h(dc4Var.I0);
                    }
                }
                if (dc4Var.P0 != null) {
                    int size2 = arrayList8.size();
                    int i8 = (size2 << 4) + 4;
                    qp5 qp5Var = dc4.i1;
                    if (qp5Var == null) {
                        dc4.i1 = new qp5(i8);
                    } else {
                        qp5Var.b();
                    }
                    dc4.i1.d(size2);
                    for (int i9 = 0; i9 < size2; i9++) {
                        bc4 bc4Var = (bc4) arrayList8.get(i9);
                        dc4.i1.e(bc4Var.a);
                        dc4.i1.e(bc4Var.b);
                    }
                    synchronized (dc4Var) {
                        RandomAccessFile randomAccessFile = dc4Var.P0;
                        if (randomAccessFile == null) {
                            return;
                        }
                        randomAccessFile.seek(0L);
                        dc4Var.P0.write(dc4.i1.a, 0, i8);
                        dc4Var.V0 = false;
                        if (dc4Var.W0) {
                            try {
                                dc4Var.P0.getChannel().close();
                            } catch (Exception e3) {
                                xc4.g(e3, true);
                            }
                            dc4Var.P0.close();
                            dc4Var.P0 = null;
                        }
                        System.currentTimeMillis();
                        return;
                    }
                }
                return;
            case 20:
                dc4 dc4Var2 = (dc4) this.b;
                boolean z5 = dc4Var2.y && ((boolean[]) this.c)[0];
                int i10 = dc4Var2.J;
                boolean z6 = i10 > 0 && dc4Var2.Z >= ((long) i10) && dc4Var2.j && dc4Var2.T0 < 3;
                long j4 = dc4Var2.a0;
                if (j4 == 0 || !(z5 || dc4Var2.Z == j4 || z6)) {
                    dc4Var2.s(-1);
                    return;
                }
                try {
                    dc4Var2.k(1, false, true);
                    return;
                } catch (Exception unused) {
                    dc4Var2.j(0, true);
                    return;
                }
            case 21:
                sc4 sc4Var = (sc4) this.b;
                fq7[] fq7VarArr = (fq7[]) this.c;
                sc4Var.getNotificationCenter().n(fq7VarArr[0], jq7.W1);
                sc4Var.getNotificationCenter().n(fq7VarArr[0], jq7.X1);
                return;
            case 22:
                dc4 dc4Var3 = (dc4) ((sc4) this.b).w.get(sc4.t("mp4", (TLRPC.TL_fileLocationToBeDeprecated) this.c));
                if (dc4Var3 != null) {
                    if (dc4Var3.y) {
                        dc4Var3.q(false);
                    }
                    dc4Var3.S0 = true;
                    dc4Var3.T0 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                    ((ArrayList) dc4Var3.b1.d).remove(dc4Var3);
                    dc4Var3.b1.a(dc4Var3);
                    dc4Var3.b1.b(false);
                    return;
                }
                return;
            case 23:
                sc4 sc4Var2 = (sc4) this.b;
                sc4Var2.getDownloadController().L.removeAll((ArrayList) this.c);
                sc4Var2.getNotificationCenter().k(jq7.k5, new Object[0]);
                return;
            case 24:
                dc4 dc4Var4 = (dc4) this.b;
                uc4 uc4Var = (uc4) this.c;
                dc4Var4.a = true;
                uc4Var.b(false);
                return;
            case 25:
                String str4 = (String) this.b;
                Throwable th2 = (Throwable) this.c;
                try {
                    xc4.j().a.write(xc4.j().b.format(System.currentTimeMillis()) + " E/tmessages: " + str4 + "\n");
                    xc4.j().a.write(th2.toString());
                    for (StackTraceElement stackTraceElement : th2.getStackTrace()) {
                        xc4.j().a.write(xc4.j().b.format(System.currentTimeMillis()) + " E/tmessages: \tat " + stackTraceElement + "\n");
                    }
                    xc4.j().a.flush();
                    return;
                } catch (Exception e4) {
                    e4.printStackTrace();
                    return;
                }
            case 26:
                fd4 fd4Var = (fd4) this.b;
                List list = (List) this.c;
                fd4Var.getClass();
                try {
                    fd4Var.c();
                    fd4Var.c.beginTransaction();
                    sQLitePreparedStatement = fd4Var.c.executeFast("DELETE FROM paths_by_dialog_id WHERE path = ?");
                    for (int i11 = 0; i11 < list.size(); i11++) {
                        sQLitePreparedStatement.requery();
                        sQLitePreparedStatement.bindString(1, ((e81) list.get(i11)).a.getPath().replace("'", "").replace("\"", ""));
                        sQLitePreparedStatement.step();
                    }
                    break;
                } catch (Throwable th3) {
                    try {
                        xc4.g(th3, true);
                        break;
                    } finally {
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        fd4Var.c.commitTransaction();
                    }
                }
            case 27:
                ((ud4) this.b).getMessagesController().n4((w8d) this.c, false, false);
                return;
            case 28:
                ((ud4) this.b).getMediaDataController().U1((jpd) this.c);
                return;
            default:
                ff4 ff4Var = (ff4) this.b;
                ((bf) this.c).dismiss();
                gf4 gf4Var = (gf4) ff4Var.I.d;
                xjf xjfVar2 = gf4Var.x;
                if (xjfVar2 != null) {
                    xjfVar2.a(gf4Var.d);
                }
                gf4Var.finishFragment();
                return;
        }
    }
}

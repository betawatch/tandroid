// default package

import android.media.MediaDrmException;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import java.io.FileInputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class wuf implements vha, et2, foe, l40, sz2, c94, b69, v22, u39, wob, rqc {
    public static wuf b;
    public final /* synthetic */ byte a;
    public static final wuf c = new wuf(1);
    public static final wuf d = new wuf(2);
    public static final tia e = new tia(null, null, null, null, null);
    public static final /* synthetic */ wuf f = new wuf(3);
    public static final wuf h = new wuf(4);
    public static final wuf n = new wuf(5);
    public static final wuf r = new wuf(6);
    public static final wuf s = new wuf(7);
    public static final wuf w = new wuf(8);
    public static final wuf x = new wuf(9);
    public static final wuf y = new wuf(10);
    public static final wuf E = new wuf(11);
    public static final wuf F = new wuf(12);

    public /* synthetic */ wuf(byte b2) {
        this.a = b2;
    }

    public static qe6 I(li9 li9Var) {
        zu5 listIterator = li9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((nz6) listIterator.next()).b == null) {
                return rye.b(new UnsupportedOperationException());
            }
        }
        return rye.c(li9Var);
    }

    public static synchronized void S() {
        synchronized (wuf.class) {
            if (b == null) {
                b = new wuf((byte) 0);
            }
        }
    }

    @Override // v22
    public final void A(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(11:0|1|(2:3|(7:5|6|7|(1:(1:(6:11|12|13|(1:15)|16|17)(2:20|21))(2:22|23))(6:30|31|32|33|(1:35)|28)|24|25|26))|43|6|7|(0)(0)|24|25|26|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0084, code lost:
    
        if (r7 != r5) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        r7 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x008e, code lost:
    
        android.util.Log.w("FirebaseSessions", "Error getting Firebase installation id .", r7);
        r8 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x006b, code lost:
    
        r7 = e;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v18, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v22 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object B(sm4 sm4Var, rz2 rz2Var) {
        yw5 yw5Var;
        int i;
        sm4 sm4Var2;
        ?? r8;
        if (rz2Var instanceof yw5) {
            yw5Var = (yw5) rz2Var;
            int i2 = yw5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                yw5Var.d = i2 - TLObject.FLAG_31;
                Object obj = yw5Var.b;
                i = yw5Var.d;
                String str = "";
                m03 m03Var = m03.a;
                if (i != 0) {
                    e9f.b(obj);
                    rm4 rm4Var = (rm4) sm4Var;
                    Task f2 = rm4Var.f();
                    try {
                        f2.getClass();
                        yw5Var.a = rm4Var;
                        yw5Var.d = 1;
                        Object a = kbf.a(f2, yw5Var);
                        if (a != m03Var) {
                            sm4Var = rm4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        sm4Var = rm4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        sm4Var2 = sm4Var;
                        r8 = "";
                        Task e3 = ((rm4) sm4Var2).e();
                        e3.getClass();
                        yw5Var.a = r8;
                        yw5Var.d = 2;
                        obj = kbf.a(e3, yw5Var);
                        sm4Var = r8;
                    }
                    return m03Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) yw5Var.a;
                    e9f.b(obj);
                    sm4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = sm4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = sm4Var;
                    }
                    return new zw5(str, r83);
                }
                sm4 sm4Var3 = (sm4) yw5Var.a;
                e9f.b(obj);
                sm4Var = sm4Var3;
                String str3 = ((ib0) obj).a;
                str3.getClass();
                sm4 sm4Var4 = sm4Var;
                r8 = str3;
                sm4Var2 = sm4Var4;
                Task e32 = ((rm4) sm4Var2).e();
                e32.getClass();
                yw5Var.a = r8;
                yw5Var.d = 2;
                obj = kbf.a(e32, yw5Var);
                sm4Var = r8;
            }
        }
        yw5Var = new yw5(this, rz2Var);
        Object obj2 = yw5Var.b;
        i = yw5Var.d;
        String str4 = "";
        m03 m03Var2 = m03.a;
        if (i != 0) {
        }
        String str32 = ((ib0) obj2).a;
        str32.getClass();
        sm4 sm4Var42 = sm4Var;
        r8 = str32;
        sm4Var2 = sm4Var42;
        Task e322 = ((rm4) sm4Var2).e();
        e322.getClass();
        yw5Var.a = r8;
        yw5Var.d = 2;
        obj2 = kbf.a(e322, yw5Var);
        sm4Var = r8;
    }

    @Override // v22
    public final void B0() {
        byte b2 = this.a;
    }

    @Override // v22
    public final void C1(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 3:
                return new x56((zle) mo2Var.a(zle.class), (p84) mo2Var.a(p84.class));
            default:
                return new qjd();
        }
    }

    @Override // v22
    public final void M0() {
        byte b2 = this.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x0081 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x0084 -> B:13:0x0063). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object P(List list, ma3 ma3Var, rz2 rz2Var) {
        r93 r93Var;
        int i;
        List list2;
        Iterator it;
        rh9 rh9Var;
        Throwable th;
        if (rz2Var instanceof r93) {
            r93Var = (r93) rz2Var;
            int i2 = r93Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                r93Var.e = i2 - TLObject.FLAG_31;
                Object obj = r93Var.c;
                i = r93Var.e;
                Object obj2 = m03.a;
                if (i != 0) {
                    e9f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    t93 t93Var = new t93(list, arrayList, null);
                    r93Var.a = arrayList;
                    r93Var.e = 1;
                    if (ma3Var.a(t93Var, r93Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        vrb.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = r93Var.b;
                    rh9Var = (rh9) r93Var.a;
                    try {
                        e9f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = rh9Var.a;
                        if (obj3 == null) {
                            rh9Var.a = th2;
                        } else {
                            yve.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        vv4 vv4Var = (vv4) it.next();
                        r93Var.a = rh9Var;
                        r93Var.b = it;
                        r93Var.e = 2;
                        if (vv4Var.invoke(r93Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) rh9Var.a;
                    if (th == null) {
                        return qjc.a;
                    }
                    throw th;
                }
                list2 = (List) r93Var.a;
                e9f.b(obj);
                rh9 rh9Var2 = new rh9();
                it = list2.iterator();
                rh9Var = rh9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) rh9Var.a;
                if (th == null) {
                }
            }
        }
        r93Var = new r93(this, rz2Var);
        Object obj4 = r93Var.c;
        i = r93Var.e;
        Object obj22 = m03.a;
        if (i != 0) {
        }
        rh9 rh9Var22 = new rh9();
        it = list2.iterator();
        rh9Var = rh9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) rh9Var.a;
        if (th == null) {
        }
    }

    @Override // v22
    public final void T0(Object obj) {
        byte b2 = this.a;
    }

    @Override // v22
    public final boolean U1() {
        byte b2 = this.a;
        return false;
    }

    @Override // v22
    public final boolean V() {
        byte b2 = this.a;
        return false;
    }

    @Override // v22
    public final void V0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // l40
    public final void a(String str) {
        if (o21.a) {
            cg4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // c94
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // vha
    public final Object d() {
        return e;
    }

    @Override // c94
    public final b94 e() {
        throw new IllegalStateException();
    }

    @Override // c94
    public final pv4 f(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // wob
    public final boolean g(is4 is4Var) {
        return false;
    }

    @Override // c69
    public final Object get() {
        return d2c.a;
    }

    @Override // vha
    public final void h(Object obj, xic xicVar) {
        byte[] bytes = f36.d.b(tia.Companion.serializer(), (tia) obj).getBytes(wl1.a);
        bytes.getClass();
        xicVar.a.write(bytes);
    }

    @Override // v22
    public final void i1(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // c94
    public final byte[] j() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // vha
    public final Object l(FileInputStream fileInputStream) {
        try {
            f36 f36Var = f36.d;
            String str = new String(g6e.b(fileInputStream), wl1.a);
            wuf wufVar = f36Var.b;
            return (tia) f36Var.a(tia.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new q03("Cannot parse session configs", e2);
        }
    }

    @Override // c94
    public final void m(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // l40
    public final void n(String str, Throwable th) {
        cg4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // wob
    public final yob p(is4 is4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // c94
    public final byte[] r(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // c94
    public final void s(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // c94
    public final a94 u(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // c94
    public final int v() {
        return 1;
    }

    @Override // c94
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // wob
    public final int y(is4 is4Var) {
        return 1;
    }

    public final void z(n64 n64Var) {
        n64Var.a(llf.class, jwe.a);
        n64Var.a(vsf.class, zdf.a);
        n64Var.a(olf.class, mwe.a);
        n64Var.a(vlf.class, ywe.a);
        n64Var.a(qlf.class, swe.a);
        n64Var.a(tlf.class, cxe.a);
        n64Var.a(phf.class, epe.a);
        n64Var.a(mhf.class, zoe.a);
        n64Var.a(vjf.class, hue.a);
        n64Var.a(trf.class, rbf.a);
        n64Var.a(khf.class, toe.a);
        n64Var.a(ihf.class, ooe.a);
        n64Var.a(fof.class, e4f.a);
        n64Var.a(ztf.class, xse.a);
        n64Var.a(kjf.class, jte.a);
        n64Var.a(cjf.class, rse.a);
        n64Var.a(gof.class, j4f.a);
        n64Var.a(qrf.class, ebf.a);
        n64Var.a(rrf.class, ibf.a);
        n64Var.a(orf.class, abf.a);
        n64Var.a(emf.class, pye.a);
        n64Var.a(xtf.class, pke.a);
        n64Var.a(fmf.class, tye.a);
        n64Var.a(tof.class, x5f.a);
        n64Var.a(ipf.class, h6f.a);
        n64Var.a(wof.class, e6f.a);
        n64Var.a(vof.class, b6f.a);
        n64Var.a(vpf.class, h8f.a);
        n64Var.a(xpf.class, m8f.a);
        n64Var.a(aqf.class, t8f.a);
        n64Var.a(ypf.class, o8f.a);
        n64Var.a(dmf.class, lye.a);
        n64Var.a(bqf.class, z8f.a);
        n64Var.a(dqf.class, b9f.a);
        n64Var.a(eqf.class, f9f.a);
        n64Var.a(gqf.class, k9f.a);
        n64Var.a(mqf.class, x9f.a);
        n64Var.a(kqf.class, aaf.a);
        n64Var.a(upf.class, g7f.a);
        n64Var.a(ckf.class, gve.a);
        n64Var.a(rpf.class, q7f.a);
        n64Var.a(ppf.class, k7f.a);
        n64Var.a(spf.class, d8f.a);
        n64Var.a(srf.class, mbf.a);
        n64Var.a(etf.class, uef.a);
        n64Var.a(igf.class, gme.a);
        n64Var.a(cgf.class, ile.a);
        n64Var.a(nff.class, ale.a);
        n64Var.a(ggf.class, nle.a);
        n64Var.a(kqd.class, tme.a);
        n64Var.a(kgf.class, nme.a);
        n64Var.a(pgf.class, zme.a);
        n64Var.a(sgf.class, fne.a);
        n64Var.a(ugf.class, kne.a);
        n64Var.a(wgf.class, rne.a);
        n64Var.a(ygf.class, vne.a);
        n64Var.a(s9e.class, tje.a);
        n64Var.a(fae.class, fke.a);
        n64Var.a(y9e.class, ake.a);
        n64Var.a(zjf.class, wue.a);
        n64Var.a(rhf.class, kpe.a);
        n64Var.a(h0e.class, oae.a);
        n64Var.a(b0e.class, tae.a);
        n64Var.a(xif.class, tre.a);
        n64Var.a(q0e.class, zae.a);
        n64Var.a(m0e.class, ebe.a);
        n64Var.a(q3e.class, ede.a);
        n64Var.a(t2e.class, hde.a);
        n64Var.a(b1e.class, ibe.a);
        n64Var.a(v0e.class, nbe.a);
        n64Var.a(u4e.class, iee.a);
        n64Var.a(r4e.class, xee.a);
        n64Var.a(r5e.class, tfe.a);
        n64Var.a(k5e.class, yfe.a);
        n64Var.a(m9e.class, hje.a);
        n64Var.a(u8e.class, nje.a);
        n64Var.a(d6e.class, ege.a);
        n64Var.a(x5e.class, kge.a);
        n64Var.a(o6e.class, pge.a);
        n64Var.a(h6e.class, whe.a);
        n64Var.a(ptf.class, acf.a);
        n64Var.a(gtf.class, ppe.a);
        n64Var.a(ltf.class, fye.a);
        n64Var.a(ktf.class, yxe.a);
        n64Var.a(itf.class, bte.a);
        n64Var.a(otf.class, ybf.a);
        n64Var.a(mtf.class, wbf.a);
        n64Var.a(qtf.class, lcf.a);
        n64Var.a(jtf.class, nue.a);
        n64Var.a(wtf.class, bff.a);
        n64Var.a(utf.class, fff.a);
        n64Var.a(stf.class, xef.a);
        n64Var.a(vrf.class, qcf.a);
        n64Var.a(xjf.class, sue.a);
        n64Var.a(ekf.class, lve.a);
        n64Var.a(mff.class, uke.a);
        n64Var.a(ljf.class, ote.a);
        n64Var.a(vgf.class, ave.a);
        n64Var.a(zif.class, kse.a);
        n64Var.a(whf.class, cqe.a);
        n64Var.a(xhf.class, iqe.a);
        n64Var.a(thf.class, xpe.a);
        n64Var.a(aif.class, oqe.a);
        n64Var.a(amf.class, vxe.a);
        n64Var.a(ylf.class, gxe.a);
        n64Var.a(vzd.class, kae.a);
        n64Var.a(zsf.class, jef.a);
        n64Var.a(ctf.class, pef.a);
        n64Var.a(atf.class, mef.a);
        n64Var.a(jff.class, kke.a);
        n64Var.a(ghf.class, koe.a);
        n64Var.a(dhf.class, eoe.a);
        n64Var.a(bhf.class, zne.a);
        n64Var.a(aof.class, o3f.a);
        n64Var.a(dof.class, y3f.a);
        n64Var.a(cof.class, u3f.a);
        n64Var.a(o2e.class, tce.a);
        n64Var.a(i2e.class, ade.a);
        n64Var.a(iof.class, m4f.a);
        n64Var.a(mof.class, c5f.a);
        n64Var.a(jof.class, s4f.a);
        n64Var.a(lof.class, y4f.a);
        n64Var.a(b4e.class, mde.a);
        n64Var.a(w3e.class, sde.a);
        n64Var.a(bsf.class, idf.a);
        n64Var.a(asf.class, fdf.a);
        n64Var.a(wsf.class, cef.a);
        n64Var.a(xsf.class, gef.a);
        n64Var.a(jpf.class, o6f.a);
        n64Var.a(opf.class, c7f.a);
        n64Var.a(lpf.class, s6f.a);
        n64Var.a(mpf.class, w6f.a);
        n64Var.a(pjf.class, bue.a);
        n64Var.a(d5e.class, efe.a);
        n64Var.a(y4e.class, kfe.a);
        n64Var.a(njf.class, vte.a);
        n64Var.a(ejf.class, fte.a);
        n64Var.a(oof.class, h5f.a);
        n64Var.a(sof.class, s5f.a);
        n64Var.a(qof.class, o5f.a);
        n64Var.a(n4e.class, vde.a);
        n64Var.a(j4e.class, cee.a);
        n64Var.a(lnf.class, i1f.a);
        n64Var.a(nnf.class, m1f.a);
        n64Var.a(onf.class, q1f.a);
        n64Var.a(y9.class, bce.a);
        n64Var.a(o1e.class, gce.a);
        n64Var.a(wmf.class, t0f.a);
        n64Var.a(xmf.class, y0f.a);
        n64Var.a(knf.class, e1f.a);
        n64Var.a(j1e.class, rbe.a);
        n64Var.a(e1e.class, wbe.a);
        n64Var.a(qnf.class, v1f.a);
        n64Var.a(rnf.class, x1f.a);
        n64Var.a(tnf.class, b2f.a);
        n64Var.a(unf.class, e2f.a);
        n64Var.a(d2e.class, kce.a);
        n64Var.a(y1e.class, pce.a);
        n64Var.a(xrf.class, wcf.a);
        n64Var.a(wrf.class, ycf.a);
        n64Var.a(gkf.class, qve.a);
        n64Var.a(lkf.class, awe.a);
        n64Var.a(ikf.class, vve.a);
        n64Var.a(nkf.class, ewe.a);
        n64Var.a(nqf.class, eaf.a);
        n64Var.a(pqf.class, kaf.a);
        n64Var.a(m7e.class, mie.a);
        n64Var.a(f7e.class, qie.a);
        n64Var.a(csf.class, mdf.a);
        n64Var.a(hqf.class, n9f.a);
        n64Var.a(jqf.class, s9f.a);
        n64Var.a(z6e.class, bie.a);
        n64Var.a(s6e.class, fie.a);
        n64Var.a(yrf.class, bdf.a);
        n64Var.a(umf.class, dze.a);
        n64Var.a(tmf.class, o0f.a);
        n64Var.a(omf.class, c0f.a);
        n64Var.a(nmf.class, wze.a);
        n64Var.a(qmf.class, f0f.a);
        n64Var.a(rmf.class, k0f.a);
        n64Var.a(mmf.class, sze.a);
        n64Var.a(hmf.class, yye.a);
        n64Var.a(kmf.class, oze.a);
        n64Var.a(jmf.class, jze.a);
        n64Var.a(xnf.class, g3f.a);
        n64Var.a(jif.class, ire.a);
        n64Var.a(wnf.class, y2f.a);
        n64Var.a(znf.class, j3f.a);
        n64Var.a(gif.class, ere.a);
        n64Var.a(mif.class, nre.a);
        n64Var.a(urf.class, ncf.a);
        n64Var.a(rqf.class, oaf.a);
        n64Var.a(isf.class, wdf.a);
        n64Var.a(grf.class, xaf.a);
        n64Var.a(drf.class, saf.a);
        n64Var.a(fsf.class, qdf.a);
        n64Var.a(n8e.class, uie.a);
        n64Var.a(d8e.class, bje.a);
        n64Var.a(gsf.class, tdf.a);
        n64Var.a(eif.class, uqe.a);
    }

    @Override // foe
    public final pqe zzb(Class cls) {
        if (!xhe.class.isAssignableFrom(cls)) {
            ji6.j("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (pqe) xhe.h(cls.asSubclass(xhe.class)).d(3);
        } catch (Exception e2) {
            rfc.h("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // foe
    public final boolean zzc(Class cls) {
        return xhe.class.isAssignableFrom(cls);
    }

    private final void J() {
    }

    private final void K() {
    }

    private final void N() {
    }

    private final void O() {
    }

    @Override // u39
    public final void C() {
    }

    @Override // rqc
    public final void onFirstFrameRendered() {
    }

    @Override // rqc
    public final void q() {
    }

    @Override // c94
    public final void release() {
    }

    @Override // rqc
    public final void t() {
    }

    private final void F(TLRPC.User user) {
    }

    private final void G(TLRPC.User user) {
    }

    private final void L(Object obj) {
    }

    private final void M(Object obj) {
    }

    @Override // rqc
    public final void b(uqc uqcVar) {
    }

    @Override // c94
    public final void k(pd3 pd3Var) {
    }

    @Override // c94
    public final void o(byte[] bArr) {
    }

    @Override // u39
    public final void i(int i, Serializable serializable) {
    }

    @Override // c94
    public final void w(byte[] bArr, fp8 fp8Var) {
    }

    private final void Q(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void R(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void E(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

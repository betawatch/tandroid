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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class xsf implements sga, ts2, gme, l40, iz2, m84, e59, z22, w29, dnb, woc {
    public static xsf b;
    public final /* synthetic */ byte a;
    public static final xsf c = new xsf(1);
    public static final xsf d = new xsf(2);
    public static final lha e = new lha(null, null, null, null, null);
    public static final /* synthetic */ xsf f = new xsf(3);
    public static final xsf h = new xsf(4);
    public static final xsf n = new xsf(5);
    public static final xsf r = new xsf(6);
    public static final xsf s = new xsf(7);
    public static final xsf w = new xsf(8);
    public static final xsf x = new xsf(9);
    public static final xsf y = new xsf(10);
    public static final xsf E = new xsf(11);
    public static final xsf F = new xsf(12);

    public /* synthetic */ xsf(byte b2) {
        this.a = b2;
    }

    public static qd6 L(mh9 mh9Var) {
        au5 listIterator = mh9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((yy6) listIterator.next()).b == null) {
                return rwe.b(new UnsupportedOperationException());
            }
        }
        return rwe.c(mh9Var);
    }

    public static synchronized void V() {
        synchronized (xsf.class) {
            if (b == null) {
                b = new xsf((byte) 0);
            }
        }
    }

    @Override // dnb
    public final int A(ur4 ur4Var) {
        return 1;
    }

    @Override // z22
    public final void H() {
        byte b2 = this.a;
    }

    @Override // z22
    public final void I() {
        byte b2 = this.a;
    }

    @Override // z22
    public final void K(Object obj) {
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
    public final Object S(List list, aa3 aa3Var, hz2 hz2Var) {
        f93 f93Var;
        int i;
        List list2;
        Iterator it;
        sg9 sg9Var;
        Throwable th;
        if (hz2Var instanceof f93) {
            f93Var = (f93) hz2Var;
            int i2 = f93Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                f93Var.e = i2 - TLObject.FLAG_31;
                Object obj = f93Var.c;
                i = f93Var.e;
                Object obj2 = c03.a;
                if (i != 0) {
                    f7f.b(obj);
                    ArrayList arrayList = new ArrayList();
                    h93 h93Var = new h93(list, arrayList, null);
                    f93Var.a = arrayList;
                    f93Var.e = 1;
                    if (aa3Var.a(h93Var, f93Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = f93Var.b;
                    sg9Var = (sg9) f93Var.a;
                    try {
                        f7f.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = sg9Var.a;
                        if (obj3 == null) {
                            sg9Var.a = th2;
                        } else {
                            ute.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        fv4 fv4Var = (fv4) it.next();
                        f93Var.a = sg9Var;
                        f93Var.b = it;
                        f93Var.e = 2;
                        if (fv4Var.invoke(f93Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) sg9Var.a;
                    if (th == null) {
                        return whc.a;
                    }
                    throw th;
                }
                list2 = (List) f93Var.a;
                f7f.b(obj);
                sg9 sg9Var2 = new sg9();
                it = list2.iterator();
                sg9Var = sg9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) sg9Var.a;
                if (th == null) {
                }
            }
        }
        f93Var = new f93(this, hz2Var);
        Object obj4 = f93Var.c;
        i = f93Var.e;
        Object obj22 = c03.a;
        if (i != 0) {
        }
        sg9 sg9Var22 = new sg9();
        it = list2.iterator();
        sg9Var = sg9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) sg9Var.a;
        if (th == null) {
        }
    }

    @Override // l40
    public final void a(String str) {
        if (o21.a) {
            mf4.b("AudioRecorderV2 ".concat(str));
        }
    }

    @Override // z22
    public final void a0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // m84
    public final Map c(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // sga
    public final Object d() {
        return e;
    }

    @Override // m84
    public final l84 e() {
        throw new IllegalStateException();
    }

    @Override // ts2
    public final Object e0(ao2 ao2Var) {
        switch (this.a) {
            case 3:
                return new z46((zje) ao2Var.a(zje.class), (z74) ao2Var.a(z74.class));
            default:
                return new rhd();
        }
    }

    @Override // m84
    public final yu4 g(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // f59
    public final Object get() {
        return g0c.a;
    }

    @Override // m84
    public final byte[] i() {
        throw new MediaDrmException("Attempting to open a session using a dummy ExoMediaDrm.");
    }

    @Override // z22
    public final void i0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // dnb
    public final boolean j(ur4 ur4Var) {
        return false;
    }

    @Override // m84
    public final void k(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // z22
    public final void l(p1 p1Var) {
        byte b2 = this.a;
        p1Var.run();
    }

    @Override // sga
    public final void n(Object obj, fhc fhcVar) {
        byte[] bytes = g26.d.b(lha.Companion.serializer(), (lha) obj).getBytes(wl1.a);
        bytes.getClass();
        fhcVar.a.write(bytes);
    }

    @Override // m84
    public final byte[] o(byte[] bArr, byte[] bArr2) {
        throw new IllegalStateException();
    }

    @Override // sga
    public final Object p(FileInputStream fileInputStream) {
        try {
            g26 g26Var = g26.d;
            String str = new String(h4e.b(fileInputStream), wl1.a);
            xsf xsfVar = g26Var.b;
            return (lha) g26Var.a(lha.Companion.serializer(), str);
        } catch (Exception e2) {
            throw new g03("Cannot parse session configs", e2);
        }
    }

    @Override // m84
    public final void q(byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // l40
    public final void r(String str, Throwable th) {
        mf4.e("AudioRecorderV2 ".concat(str), th);
    }

    @Override // m84
    public final k84 s(byte[] bArr, List list, int i, HashMap hashMap) {
        throw new IllegalStateException();
    }

    @Override // m84
    public final int t() {
        return 1;
    }

    @Override // dnb
    public final fnb v(ur4 ur4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // z22
    public final boolean w() {
        byte b2 = this.a;
        return false;
    }

    @Override // m84
    public final boolean x(String str, byte[] bArr) {
        throw new IllegalStateException();
    }

    @Override // z22
    public final void x0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    public final void y(y54 y54Var) {
        y54Var.a(njf.class, kue.a);
        y54Var.a(wqf.class, bcf.a);
        y54Var.a(qjf.class, nue.a);
        y54Var.a(xjf.class, zue.a);
        y54Var.a(sjf.class, tue.a);
        y54Var.a(vjf.class, dve.a);
        y54Var.a(rff.class, fne.a);
        y54Var.a(off.class, ane.a);
        y54Var.a(xhf.class, ise.a);
        y54Var.a(upf.class, t9f.a);
        y54Var.a(mff.class, ume.a);
        y54Var.a(kff.class, pme.a);
        y54Var.a(hmf.class, g2f.a);
        y54Var.a(asf.class, yqe.a);
        y54Var.a(mhf.class, kre.a);
        y54Var.a(ehf.class, sqe.a);
        y54Var.a(imf.class, l2f.a);
        y54Var.a(rpf.class, g9f.a);
        y54Var.a(spf.class, k9f.a);
        y54Var.a(ppf.class, c9f.a);
        y54Var.a(gkf.class, qwe.a);
        y54Var.a(yrf.class, qie.a);
        y54Var.a(hkf.class, uwe.a);
        y54Var.a(vmf.class, z3f.a);
        y54Var.a(knf.class, j4f.a);
        y54Var.a(ymf.class, g4f.a);
        y54Var.a(xmf.class, d4f.a);
        y54Var.a(xnf.class, j6f.a);
        y54Var.a(znf.class, o6f.a);
        y54Var.a(cof.class, v6f.a);
        y54Var.a(aof.class, q6f.a);
        y54Var.a(fkf.class, mwe.a);
        y54Var.a(dof.class, b7f.a);
        y54Var.a(fof.class, d7f.a);
        y54Var.a(gof.class, h7f.a);
        y54Var.a(iof.class, m7f.a);
        y54Var.a(oof.class, z7f.a);
        y54Var.a(mof.class, c8f.a);
        y54Var.a(wnf.class, i5f.a);
        y54Var.a(eif.class, hte.a);
        y54Var.a(tnf.class, s5f.a);
        y54Var.a(rnf.class, m5f.a);
        y54Var.a(unf.class, f6f.a);
        y54Var.a(tpf.class, o9f.a);
        y54Var.a(frf.class, wcf.a);
        y54Var.a(kef.class, hke.a);
        y54Var.a(eef.class, jje.a);
        y54Var.a(pdf.class, bje.a);
        y54Var.a(ief.class, oje.a);
        y54Var.a(pef.class, uke.a);
        y54Var.a(mef.class, oke.a);
        y54Var.a(ref.class, ale.a);
        y54Var.a(uef.class, gle.a);
        y54Var.a(wef.class, lle.a);
        y54Var.a(yef.class, sle.a);
        y54Var.a(aff.class, wle.a);
        y54Var.a(t7e.class, uhe.a);
        y54Var.a(g8e.class, gie.a);
        y54Var.a(z7e.class, bie.a);
        y54Var.a(xef.class, xse.a);
        y54Var.a(tff.class, lne.a);
        y54Var.a(iyd.class, p8e.a);
        y54Var.a(cyd.class, u8e.a);
        y54Var.a(zgf.class, upe.a);
        y54Var.a(ryd.class, a9e.a);
        y54Var.a(nyd.class, f9e.a);
        y54Var.a(r1e.class, fbe.a);
        y54Var.a(t0e.class, ibe.a);
        y54Var.a(czd.class, j9e.a);
        y54Var.a(wyd.class, o9e.a);
        y54Var.a(v2e.class, jce.a);
        y54Var.a(s2e.class, yce.a);
        y54Var.a(s3e.class, ude.a);
        y54Var.a(l3e.class, zde.a);
        y54Var.a(n7e.class, ihe.a);
        y54Var.a(v6e.class, ohe.a);
        y54Var.a(e4e.class, fee.a);
        y54Var.a(y3e.class, lee.a);
        y54Var.a(p4e.class, qee.a);
        y54Var.a(i4e.class, xfe.a);
        y54Var.a(qrf.class, caf.a);
        y54Var.a(hrf.class, qne.a);
        y54Var.a(mrf.class, gwe.a);
        y54Var.a(lrf.class, zve.a);
        y54Var.a(jrf.class, cre.a);
        y54Var.a(prf.class, aaf.a);
        y54Var.a(nrf.class, y9f.a);
        y54Var.a(rrf.class, naf.a);
        y54Var.a(krf.class, ose.a);
        y54Var.a(xrf.class, ddf.a);
        y54Var.a(vrf.class, hdf.a);
        y54Var.a(trf.class, zcf.a);
        y54Var.a(wpf.class, saf.a);
        y54Var.a(zhf.class, tse.a);
        y54Var.a(gif.class, mte.a);
        y54Var.a(odf.class, vie.a);
        y54Var.a(nhf.class, pre.a);
        y54Var.a(cif.class, bte.a);
        y54Var.a(bhf.class, lqe.a);
        y54Var.a(see.class, doe.a);
        y54Var.a(zff.class, joe.a);
        y54Var.a(vff.class, yne.a);
        y54Var.a(cgf.class, poe.a);
        y54Var.a(ckf.class, wve.a);
        y54Var.a(akf.class, hve.a);
        y54Var.a(wxd.class, l8e.a);
        y54Var.a(arf.class, lcf.a);
        y54Var.a(drf.class, rcf.a);
        y54Var.a(brf.class, ocf.a);
        y54Var.a(ldf.class, lie.a);
        y54Var.a(iff.class, lme.a);
        y54Var.a(fff.class, fme.a);
        y54Var.a(dff.class, ame.a);
        y54Var.a(cmf.class, q1f.a);
        y54Var.a(fmf.class, a2f.a);
        y54Var.a(emf.class, w1f.a);
        y54Var.a(o0e.class, uae.a);
        y54Var.a(i0e.class, bbe.a);
        y54Var.a(kmf.class, o2f.a);
        y54Var.a(omf.class, e3f.a);
        y54Var.a(lmf.class, u2f.a);
        y54Var.a(nmf.class, a3f.a);
        y54Var.a(c2e.class, nbe.a);
        y54Var.a(x1e.class, tbe.a);
        y54Var.a(cqf.class, kbf.a);
        y54Var.a(bqf.class, hbf.a);
        y54Var.a(xqf.class, ecf.a);
        y54Var.a(yqf.class, icf.a);
        y54Var.a(lnf.class, q4f.a);
        y54Var.a(qnf.class, e5f.a);
        y54Var.a(nnf.class, u4f.a);
        y54Var.a(onf.class, y4f.a);
        y54Var.a(rhf.class, cse.a);
        y54Var.a(e3e.class, fde.a);
        y54Var.a(z2e.class, lde.a);
        y54Var.a(phf.class, wre.a);
        y54Var.a(ghf.class, gre.a);
        y54Var.a(qmf.class, j3f.a);
        y54Var.a(umf.class, u3f.a);
        y54Var.a(smf.class, q3f.a);
        y54Var.a(o2e.class, wbe.a);
        y54Var.a(k2e.class, dce.a);
        y54Var.a(nlf.class, kze.a);
        y54Var.a(plf.class, oze.a);
        y54Var.a(qlf.class, sze.a);
        y54Var.a(x9.class, cae.a);
        y54Var.a(pzd.class, hae.a);
        y54Var.a(ykf.class, vye.a);
        y54Var.a(zkf.class, aze.a);
        y54Var.a(mlf.class, gze.a);
        y54Var.a(kzd.class, s9e.a);
        y54Var.a(fzd.class, x9e.a);
        y54Var.a(slf.class, xze.a);
        y54Var.a(tlf.class, zze.a);
        y54Var.a(vlf.class, d0f.a);
        y54Var.a(wlf.class, g0f.a);
        y54Var.a(d0e.class, lae.a);
        y54Var.a(yzd.class, qae.a);
        y54Var.a(ypf.class, yaf.a);
        y54Var.a(xpf.class, abf.a);
        y54Var.a(iif.class, rte.a);
        y54Var.a(nif.class, bue.a);
        y54Var.a(kif.class, wte.a);
        y54Var.a(pif.class, fue.a);
        y54Var.a(pof.class, g8f.a);
        y54Var.a(rof.class, m8f.a);
        y54Var.a(n5e.class, nge.a);
        y54Var.a(g5e.class, rge.a);
        y54Var.a(dqf.class, obf.a);
        y54Var.a(jof.class, p7f.a);
        y54Var.a(lof.class, u7f.a);
        y54Var.a(a5e.class, cge.a);
        y54Var.a(t4e.class, gge.a);
        y54Var.a(zpf.class, dbf.a);
        y54Var.a(wkf.class, exe.a);
        y54Var.a(vkf.class, qye.a);
        y54Var.a(qkf.class, eye.a);
        y54Var.a(pkf.class, xxe.a);
        y54Var.a(skf.class, hye.a);
        y54Var.a(tkf.class, mye.a);
        y54Var.a(okf.class, txe.a);
        y54Var.a(jkf.class, zwe.a);
        y54Var.a(mkf.class, pxe.a);
        y54Var.a(lkf.class, kxe.a);
        y54Var.a(zlf.class, i1f.a);
        y54Var.a(lgf.class, jpe.a);
        y54Var.a(ylf.class, a1f.a);
        y54Var.a(bmf.class, l1f.a);
        y54Var.a(igf.class, fpe.a);
        y54Var.a(ogf.class, ope.a);
        y54Var.a(vpf.class, paf.a);
        y54Var.a(tof.class, q8f.a);
        y54Var.a(jqf.class, ybf.a);
        y54Var.a(hpf.class, z8f.a);
        y54Var.a(epf.class, u8f.a);
        y54Var.a(gqf.class, sbf.a);
        y54Var.a(o6e.class, vge.a);
        y54Var.a(e6e.class, che.a);
        y54Var.a(hqf.class, vbf.a);
        y54Var.a(ggf.class, voe.a);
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
    public final Object z(bm4 bm4Var, hz2 hz2Var) {
        zv5 zv5Var;
        int i;
        bm4 bm4Var2;
        ?? r8;
        if (hz2Var instanceof zv5) {
            zv5Var = (zv5) hz2Var;
            int i2 = zv5Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                zv5Var.d = i2 - TLObject.FLAG_31;
                Object obj = zv5Var.b;
                i = zv5Var.d;
                String str = "";
                c03 c03Var = c03.a;
                if (i != 0) {
                    f7f.b(obj);
                    am4 am4Var = (am4) bm4Var;
                    Task f2 = am4Var.f();
                    try {
                        f2.getClass();
                        zv5Var.a = am4Var;
                        zv5Var.d = 1;
                        Object a = j9f.a(f2, zv5Var);
                        if (a != c03Var) {
                            bm4Var = am4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        bm4Var = am4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        bm4Var2 = bm4Var;
                        r8 = "";
                        Task e3 = ((am4) bm4Var2).e();
                        e3.getClass();
                        zv5Var.a = r8;
                        zv5Var.d = 2;
                        obj = j9f.a(e3, zv5Var);
                        bm4Var = r8;
                    }
                    return c03Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        bqb.d("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) zv5Var.a;
                    f7f.b(obj);
                    bm4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = bm4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = bm4Var;
                    }
                    return new aw5(str, r83);
                }
                bm4 bm4Var3 = (bm4) zv5Var.a;
                f7f.b(obj);
                bm4Var = bm4Var3;
                String str3 = ((hb0) obj).a;
                str3.getClass();
                bm4 bm4Var4 = bm4Var;
                r8 = str3;
                bm4Var2 = bm4Var4;
                Task e32 = ((am4) bm4Var2).e();
                e32.getClass();
                zv5Var.a = r8;
                zv5Var.d = 2;
                obj = j9f.a(e32, zv5Var);
                bm4Var = r8;
            }
        }
        zv5Var = new zv5(this, hz2Var);
        Object obj2 = zv5Var.b;
        i = zv5Var.d;
        String str4 = "";
        c03 c03Var2 = c03.a;
        if (i != 0) {
        }
        String str32 = ((hb0) obj2).a;
        str32.getClass();
        bm4 bm4Var42 = bm4Var;
        r8 = str32;
        bm4Var2 = bm4Var42;
        Task e322 = ((am4) bm4Var2).e();
        e322.getClass();
        zv5Var.a = r8;
        zv5Var.d = 2;
        obj2 = j9f.a(e322, zv5Var);
        bm4Var = r8;
    }

    @Override // z22
    public final boolean z0() {
        byte b2 = this.a;
        return false;
    }

    @Override // gme
    public final qoe zzb(Class cls) {
        if (!yfe.class.isAssignableFrom(cls)) {
            jh6.j("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            return (qoe) yfe.h(cls.asSubclass(yfe.class)).d(3);
        } catch (Exception e2) {
            ffc.g("Unable to get message info for ".concat(cls.getName()), e2);
            return null;
        }
    }

    @Override // gme
    public final boolean zzc(Class cls) {
        return yfe.class.isAssignableFrom(cls);
    }

    private final void M() {
    }

    private final void N() {
    }

    private final void Q() {
    }

    private final void R() {
    }

    @Override // w29
    public final void C() {
    }

    @Override // woc
    public final void D() {
    }

    @Override // woc
    public final void E() {
    }

    @Override // woc
    public final void onFirstFrameRendered() {
    }

    @Override // m84
    public final void release() {
    }

    private final void G(TLRPC.User user) {
    }

    private final void J(TLRPC.User user) {
    }

    private final void O(Object obj) {
    }

    private final void P(Object obj) {
    }

    @Override // woc
    public final void b(zoc zocVar) {
    }

    @Override // m84
    public final void f(oo6 oo6Var) {
    }

    @Override // m84
    public final void m(byte[] bArr) {
    }

    @Override // w29
    public final void h(int i, Serializable serializable) {
    }

    @Override // m84
    public final void u(byte[] bArr, jo8 jo8Var) {
    }

    private final void T(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void U(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void B(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void F(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

// default package

import android.content.Context;
import android.os.Build;
import android.text.Editable;
import android.util.Log;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import java.io.Serializable;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.Executor;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class wph implements ev2, y6b, OnFailureListener, b7e, ag7, el0, n42, z50, ie9, xb9, syb, nme {
    public static wph b;
    public final /* synthetic */ byte a;
    public static final wph c = new wph(1);
    public static final wph d = new wph(2);
    public static final /* synthetic */ wph e = new wph(3);
    public static final /* synthetic */ wph f = new wph(4);
    public static final wph h = new wph(5);
    public static final wph n = new wph(6);
    public static final wph r = new wph(7);
    public static final wph s = new wph(8);
    public static final wph w = new wph(9);
    public static final wph x = new wph(10);
    public static final wph y = new wph(11);
    public static final /* synthetic */ wph H = new wph(12);

    public wph() {
        this.a = (byte) 18;
        if (Build.VERSION.SDK_INT >= 35) {
        }
    }

    public static xk6 p(tq9 tq9Var) {
        vv4 listIterator = tq9Var.listIterator(0);
        while (listIterator.hasNext()) {
            if (((l67) listIterator.next()).b == null) {
                return kvg.b(new UnsupportedOperationException());
            }
        }
        return kvg.c(tq9Var);
    }

    @Override // n42
    public final void A0(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
        byte b2 = this.a;
    }

    @Override // ag7
    public final boolean C0(hf7 hf7Var) {
        return false;
    }

    @Override // n42
    public final void E0(TLRPC.User user) {
        byte b2 = this.a;
    }

    @Override // n42
    public final boolean I() {
        byte b2 = this.a;
        return false;
    }

    @Override // n42
    public final void J0(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
        byte b2 = this.a;
    }

    @Override // n42
    public final boolean K0() {
        byte b2 = this.a;
        return false;
    }

    @Override // n42
    public final void N() {
        byte b2 = this.a;
    }

    @Override // syb
    public final int V0(cx4 cx4Var) {
        return 1;
    }

    @Override // syb
    public final uyb Y(cx4 cx4Var) {
        throw new IllegalStateException("This SubtitleParser.Factory doesn't support any formats.");
    }

    @Override // b7e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    public final void f(ia4 ia4Var) {
        ia4Var.c(zxg.class, f8g.a);
        ia4Var.c(j8h.class, mmg.a);
        ia4Var.c(hyg.class, j8g.a);
        ia4Var.c(lzg.class, s8g.a);
        ia4Var.c(wyg.class, o8g.a);
        ia4Var.c(ezg.class, z8g.a);
        ia4Var.c(atg.class, e3g.a);
        ia4Var.c(wsg.class, y2g.a);
        ia4Var.c(awg.class, y6g.a);
        ia4Var.c(h7h.class, rkg.a);
        ia4Var.c(qsg.class, r2g.a);
        ia4Var.c(ksg.class, n2g.a);
        ia4Var.c(a1h.class, sbg.a);
        ia4Var.c(yah.class, s5g.a);
        ia4Var.c(mvg.class, j6g.a);
        ia4Var.c(wug.class, m5g.a);
        ia4Var.c(g1h.class, xbg.a);
        ia4Var.c(v6h.class, ckg.a);
        ia4Var.c(y6h.class, ikg.a);
        ia4Var.c(vqa.class, xjg.a);
        ia4Var.c(c0h.class, bag.a);
        ia4Var.c(uah.class, oyf.a);
        ia4Var.c(i0h.class, hag.a);
        ia4Var.c(q2h.class, peg.a);
        ia4Var.c(e3h.class, gfg.a);
        ia4Var.c(b3h.class, afg.a);
        ia4Var.c(v2h.class, teg.a);
        ia4Var.c(a5h.class, hhg.a);
        ia4Var.c(e5h.class, mhg.a);
        ia4Var.c(l5h.class, lig.a);
        ia4Var.c(i5h.class, eig.a);
        ia4Var.c(wzg.class, u9g.a);
        ia4Var.c(q5h.class, rig.a);
        ia4Var.c(v5h.class, xig.a);
        ia4Var.c(z5h.class, djg.a);
        ia4Var.c(d6h.class, ijg.a);
        ia4Var.c(m6h.class, pjg.a);
        ia4Var.c(i6h.class, tjg.a);
        ia4Var.c(x4h.class, jgg.a);
        ia4Var.c(gxg.class, v7g.a);
        ia4Var.c(q4h.class, tgg.a);
        ia4Var.c(k4h.class, ogg.a);
        ia4Var.c(r4h.class, zgg.a);
        ia4Var.c(c7h.class, mkg.a);
        ia4Var.c(c9h.class, iog.a);
        ia4Var.c(lqg.class, i0g.a);
        ia4Var.c(zpg.class, wzf.a);
        ia4Var.c(tpg.class, qzf.a);
        ia4Var.c(fqg.class, a0g.a);
        ia4Var.c(uqg.class, r0g.a);
        ia4Var.c(qqg.class, n0g.a);
        ia4Var.c(yqg.class, u0g.a);
        ia4Var.c(erg.class, x0g.a);
        ia4Var.c(jrg.class, d1g.a);
        ia4Var.c(org.class, j1g.a);
        ia4Var.c(trg.class, q1g.a);
        ia4Var.c(jqf.class, vxf.a);
        ia4Var.c(vqf.class, eyf.a);
        ia4Var.c(oqf.class, ayf.a);
        ia4Var.c(wwg.class, m7g.a);
        ia4Var.c(etg.class, l3g.a);
        ia4Var.c(alf.class, erf.a);
        ia4Var.c(xkf.class, jrf.a);
        ia4Var.c(nug.class, n4g.a);
        ia4Var.c(slf.class, orf.a);
        ia4Var.c(ilf.class, trf.a);
        ia4Var.c(anf.class, xtf.a);
        ia4Var.c(vmf.class, duf.a);
        ia4Var.c(gmf.class, xrf.a);
        ia4Var.c(ylf.class, dsf.a);
        ia4Var.c(sof.class, gvf.a);
        ia4Var.c(kof.class, ovf.a);
        ia4Var.c(kpf.class, iwf.a);
        ia4Var.c(epf.class, owf.a);
        ia4Var.c(gqf.class, lxf.a);
        ia4Var.c(dqf.class, pxf.a);
        ia4Var.c(rpf.class, rwf.a);
        ia4Var.c(opf.class, xwf.a);
        ia4Var.c(zpf.class, dxf.a);
        ia4Var.c(upf.class, gxf.a);
        ia4Var.c(eah.class, ilg.a);
        ia4Var.c(f9h.class, r3g.a);
        ia4Var.c(u9h.class, r9g.a);
        ia4Var.c(q9h.class, l9g.a);
        ia4Var.c(j9h.class, y5g.a);
        ia4Var.c(aah.class, clg.a);
        ia4Var.c(x9h.class, xkg.a);
        ia4Var.c(hah.class, nlg.a);
        ia4Var.c(n9h.class, d7g.a);
        ia4Var.c(dhe.class, vog.a);
        ia4Var.c(qah.class, zog.a);
        ia4Var.c(kah.class, pog.a);
        ia4Var.c(k7h.class, vlg.a);
        ia4Var.c(rwg.class, h7g.a);
        ia4Var.c(kxg.class, a8g.a);
        ia4Var.c(mpg.class, tyf.a);
        ia4Var.c(qvg.class, n6g.a);
        ia4Var.c(cxg.class, q7g.a);
        ia4Var.c(rug.class, u4g.a);
        ia4Var.c(wtg.class, z3g.a);
        ia4Var.c(dug.class, d4g.a);
        ia4Var.c(ttg.class, w3g.a);
        ia4Var.c(jug.class, j4g.a);
        ia4Var.c(szg.class, g9g.a);
        ia4Var.c(mzg.class, d9g.a);
        ia4Var.c(ukf.class, brf.a);
        ia4Var.c(t8h.class, gng.a);
        ia4Var.c(z8h.class, rng.a);
        ia4Var.c(w8h.class, lng.a);
        ia4Var.c(hpg.class, jyf.a);
        ia4Var.c(hsg.class, g2g.a);
        ia4Var.c(csg.class, c2g.a);
        ia4Var.c(yrg.class, w1g.a);
        ia4Var.c(l0h.class, wag.a);
        ia4Var.c(w0h.class, jbg.a);
        ia4Var.c(r0h.class, dbg.a);
        ia4Var.c(rmf.class, ktf.a);
        ia4Var.c(mmf.class, qtf.a);
        ia4Var.c(m1h.class, dcg.a);
        ia4Var.c(a2h.class, vdg.a);
        ia4Var.c(q1h.class, jcg.a);
        ia4Var.c(v1h.class, ocg.a);
        ia4Var.c(xnf.class, huf.a);
        ia4Var.c(snf.class, nuf.a);
        ia4Var.c(u7h.class, gmg.a);
        ia4Var.c(p7h.class, amg.a);
        ia4Var.c(bmd.class, smg.a);
        ia4Var.c(r8h.class, cng.a);
        ia4Var.c(i3h.class, mfg.a);
        ia4Var.c(f4h.class, egg.a);
        ia4Var.c(o3h.class, sfg.a);
        ia4Var.c(b4h.class, zfg.a);
        ia4Var.c(zof.class, wvf.a);
        ia4Var.c(xof.class, cwf.a);
        ia4Var.c(uvg.class, s6g.a);
        ia4Var.c(bvg.class, f6g.a);
        ia4Var.c(c2h.class, aeg.a);
        ia4Var.c(m2h.class, leg.a);
        ia4Var.c(g2h.class, eeg.a);
        ia4Var.c(hof.class, wuf.a);
        ia4Var.c(bof.class, avf.a);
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
    public final Object g(hr4 hr4Var, q13 q13Var) {
        u26 u26Var;
        int i;
        hr4 hr4Var2;
        ?? r8;
        if (q13Var instanceof u26) {
            u26Var = (u26) q13Var;
            int i2 = u26Var.d;
            if ((i2 & TLObject.FLAG_31) != 0) {
                u26Var.d = i2 - TLObject.FLAG_31;
                Object obj = u26Var.b;
                i = u26Var.d;
                String str = "";
                l23 l23Var = l23.a;
                if (i != 0) {
                    q5h.b(obj);
                    gr4 gr4Var = (gr4) hr4Var;
                    Task f2 = gr4Var.f();
                    try {
                        f2.getClass();
                        u26Var.a = gr4Var;
                        u26Var.d = 1;
                        Object a = w8h.a(f2, u26Var);
                        if (a != l23Var) {
                            hr4Var = gr4Var;
                            obj = a;
                        }
                    } catch (Exception e2) {
                        hr4Var = gr4Var;
                        e = e2;
                        Log.w("FirebaseSessions", "Error getting authentication token.", e);
                        hr4Var2 = hr4Var;
                        r8 = "";
                        Task e3 = ((gr4) hr4Var2).e();
                        e3.getClass();
                        u26Var.a = r8;
                        u26Var.d = 2;
                        obj = w8h.a(e3, u26Var);
                        hr4Var = r8;
                    }
                    return l23Var;
                }
                if (i != 1) {
                    if (i != 2) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ?? r82 = (String) u26Var.a;
                    q5h.b(obj);
                    hr4Var = r82;
                    String str2 = (String) obj;
                    ?? r83 = hr4Var;
                    if (str2 != null) {
                        str = str2;
                        r83 = hr4Var;
                    }
                    return new v26(str, r83);
                }
                hr4 hr4Var3 = (hr4) u26Var.a;
                q5h.b(obj);
                hr4Var = hr4Var3;
                String str3 = ((rc0) obj).a;
                str3.getClass();
                hr4 hr4Var4 = hr4Var;
                r8 = str3;
                hr4Var2 = hr4Var4;
                Task e32 = ((gr4) hr4Var2).e();
                e32.getClass();
                u26Var.a = r8;
                u26Var.d = 2;
                obj = w8h.a(e32, u26Var);
                hr4Var = r8;
            }
        }
        u26Var = new u26(this, q13Var);
        Object obj2 = u26Var.b;
        i = u26Var.d;
        String str4 = "";
        l23 l23Var2 = l23.a;
        if (i != 0) {
        }
        String str32 = ((rc0) obj2).a;
        str32.getClass();
        hr4 hr4Var42 = hr4Var;
        r8 = str32;
        hr4Var2 = hr4Var42;
        Task e322 = ((gr4) hr4Var2).e();
        e322.getClass();
        u26Var.a = r8;
        u26Var.d = 2;
        obj2 = w8h.a(e322, u26Var);
        hr4Var = r8;
    }

    @Override // je9
    public final Object get() {
        return rvd.a;
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        (i == 6 ? z50.l : i > i2 ? z50.i : i < i2 ? z50.j : z50.k).h(shortBuffer, i, shortBuffer2, i2);
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return (i2 == 6 ? z50.l : i2 > i3 ? z50.i : i2 < i3 ? z50.j : z50.k).k(i, i2, i3);
    }

    @Override // n42
    public final void m0() {
        byte b2 = this.a;
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        j5 j5Var = gu7.e;
        if (Log.isLoggable(j5Var.a, 6)) {
            String str = j5Var.b;
            Log.e("MobileVisionBase", str != null ? str.concat("Error preloading model resource") : "Error preloading model resource", exc);
        }
    }

    @Override // n42
    public final void s(o1 o1Var) {
        byte b2 = this.a;
        o1Var.run();
    }

    @Override // syb
    public final boolean t(cx4 cx4Var) {
        return false;
    }

    public final String toString() {
        switch (this.a) {
            case 2:
                return "NoDeclaredBrand";
            default:
                return super.toString();
        }
    }

    @Override // ev2
    public final Object x(jq2 jq2Var) {
        switch (this.a) {
            case 1:
                Object g = jq2Var.g(new yh9(ln0.class, Executor.class));
                g.getClass();
                return new kc4((Executor) g);
            default:
                ArrayList arrayList = new ArrayList(jq2Var.G(yff.class));
                g4h.j("No delegate creator registered.", !arrayList.isEmpty());
                Collections.sort(arrayList, r77.e);
                return new zhg((Context) jq2Var.a(Context.class), (yff) arrayList.get(0));
        }
    }

    @Override // n42
    public final void z0(Object obj) {
        byte b2 = this.a;
    }

    public /* synthetic */ wph(byte b2) {
        this.a = b2;
    }

    private final void A() {
    }

    private final void B() {
    }

    private final void q() {
    }

    private final void r() {
    }

    private final void u() {
    }

    private final void z() {
    }

    @Override // xb9
    public final void d() {
    }

    @Override // nme
    public final void l0() {
    }

    @Override // nme
    public final void onFirstFrameRendered() {
    }

    @Override // nme
    public final void u0() {
    }

    private final void m(TLRPC.User user) {
    }

    private final void n(TLRPC.User user) {
    }

    private final void o(TLRPC.User user) {
    }

    private final void v(Object obj) {
    }

    private final void w(Object obj) {
    }

    private final void y(Object obj) {
    }

    @Override // nme
    public final void b(rme rmeVar) {
    }

    @Override // el0
    public final long c(long j) {
        return j;
    }

    @Override // nme
    public final void t0(pme pmeVar) {
    }

    @Override // xb9
    public final void a(int i, Serializable serializable) {
    }

    @Override // ag7
    public final void e(hf7 hf7Var, boolean z) {
    }

    private final void C(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void D(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void E(ArrayList arrayList, Editable editable, boolean z, int i, int i2, long j, boolean z2, long j2) {
    }

    private final void i(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void j(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }

    private final void l(int i, boolean z, boolean z2, int i2, int i3, long j, boolean z3, boolean z4, long j2) {
    }
}

// default package

import android.content.Context;
import android.content.res.Resources;
import android.graphics.RectF;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.style.CharacterStyle;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.LatLngBounds;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class yef implements et2, w43, ri9, edc, ife, wn5, z59, IMapsProvider, fjc, sd2, zrc, y40 {
    public static yef G;
    public static yef b;
    public final /* synthetic */ byte a;
    public static final yef c = new yef(1);
    public static final yef d = new yef(2);
    public static final yef e = new yef(3);
    public static final /* synthetic */ yef f = new yef(4);
    public static final yef h = new yef(5);
    public static final yef n = new yef(6);
    public static final /* synthetic */ yef r = new yef(7);
    public static final yef s = new yef(8);
    public static final yef w = new yef(9);
    public static final yef x = new yef(10);
    public static final /* synthetic */ yef y = new yef(11);
    public static final yef E = new yef(12);
    public static final /* synthetic */ yef F = new yef(13);

    public /* synthetic */ yef(byte b2) {
        this.a = b2;
    }

    public static void j(tbd tbdVar, boolean z) {
        at0 at0Var;
        jv9 jv9Var;
        kbd g = nbd.g(tbdVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(tbdVar.a);
        sb.append(": engine process died");
        ps9.r(z ? ", restarting" : "", sb);
        if (z && g != null && (jv9Var = g.y) != null) {
            if (!jv9Var.h0 || jv9Var.a0 == null) {
                return;
            }
            jv9Var.t0();
            jv9Var.s0();
            return;
        }
        if (!z || g == null || (at0Var = g.p) == null || !at0Var.G) {
            return;
        }
        at0Var.g();
        at0Var.f();
    }

    public static synchronized void l() {
        synchronized (yef.class) {
            if (b == null) {
                b = new yef((byte) 0);
            }
        }
    }

    @Override // sd2
    public final /* synthetic */ boolean A1(ab7 ab7Var) {
        return ds1.a(ab7Var);
    }

    @Override // sd2
    public final boolean B1(yd2 yd2Var, int i) {
        return false;
    }

    @Override // sd2
    public final gwb B2() {
        return null;
    }

    @Override // sd2
    public final boolean F0(yd2 yd2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // sd2
    public final boolean G(yd2 yd2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // et2
    public final Object H(mo2 mo2Var) {
        switch (this.a) {
            case 1:
                Object l = mo2Var.l(new m99(xe0.class, Executor.class));
                l.getClass();
                return new n84((Executor) l);
            default:
                return new b9e((zm7) mo2Var.a(zm7.class));
        }
    }

    @Override // sd2
    public final boolean H0(yd2 yd2Var) {
        return false;
    }

    @Override // sd2
    public final int I0() {
        return 0;
    }

    @Override // sd2
    public final void J1(yd2 yd2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(yd2Var.getContext(), str);
    }

    @Override // sd2
    public final boolean M1() {
        return false;
    }

    @Override // sd2
    public final boolean N0(long j) {
        return false;
    }

    @Override // sd2
    public final boolean P() {
        return false;
    }

    @Override // sd2
    public final boolean R() {
        return false;
    }

    @Override // sd2
    public final boolean S1(bn bnVar) {
        return false;
    }

    @Override // sd2
    public final int W() {
        return 0;
    }

    @Override // sd2
    public final boolean X0(yd2 yd2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // sd2
    public final int Y(yd2 yd2Var) {
        return 0;
    }

    @Override // sd2
    public final xm8 Y1() {
        return null;
    }

    @Override // wn5
    public final w68 a(sn5 sn5Var, on5 on5Var) {
        return new vn5(sn5Var, on5Var);
    }

    @Override // sd2
    public final qw1 a0() {
        return null;
    }

    @Override // ri9
    public final void accept(Object obj, Object obj2) {
        bl6 bl6Var = sud.H;
        qmd qmdVar = (qmd) ((bxf) obj).k();
        qmdVar.W(qmdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // edc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // sd2
    public final boolean b() {
        return false;
    }

    @Override // sd2
    public final boolean b2(long j) {
        return false;
    }

    @Override // wn5
    public final w68 c() {
        return new vn5(sn5.o, null);
    }

    public final void d(m64 m64Var) {
        m64Var.a(xxe.class, dae.a);
        m64Var.a(r8f.class, sme.a);
        m64Var.a(yxe.class, hae.a);
        m64Var.a(qye.class, sae.a);
        m64Var.a(eye.class, rae.a);
        m64Var.a(mye.class, bbe.a);
        m64Var.a(cte.class, a6e.a);
        m64Var.a(zse.class, w5e.a);
        m64Var.a(zue.class, c8e.a);
        m64Var.a(i7f.class, ike.a);
        m64Var.a(yse.class, q5e.a);
        m64Var.a(qse.class, k5e.a);
        m64Var.a(i0f.class, xce.a);
        m64Var.a(pbf.class, l7e.a);
        m64Var.a(gue.class, x7e.a);
        m64Var.a(aue.class, f7e.a);
        m64Var.a(j0f.class, fde.a);
        m64Var.a(v6f.class, tje.a);
        m64Var.a(w6f.class, yje.a);
        m64Var.a(q6f.class, mje.a);
        m64Var.a(hze.class, dce.a);
        m64Var.a(kbf.class, o1e.a);
        m64Var.a(pze.class, ice.a);
        m64Var.a(r0f.class, kde.a);
        m64Var.a(f1f.class, vde.a);
        m64Var.a(x0f.class, tde.a);
        m64Var.a(w0f.class, lde.a);
        m64Var.a(c4f.class, mfe.a);
        m64Var.a(d4f.class, rfe.a);
        m64Var.a(q4f.class, dge.a);
        m64Var.a(l4f.class, xfe.a);
        m64Var.a(gze.class, zbe.a);
        m64Var.a(r4f.class, ige.a);
        m64Var.a(b5f.class, phe.a);
        m64Var.a(g5f.class, uhe.a);
        m64Var.a(h5f.class, eie.a);
        m64Var.a(h6f.class, aje.a);
        m64Var.a(g6f.class, gje.a);
        m64Var.a(x3f.class, bee.a);
        m64Var.a(cwe.class, r9e.a);
        m64Var.a(x2f.class, xee.a);
        m64Var.a(u1f.class, qee.a);
        m64Var.a(n3f.class, dfe.a);
        m64Var.a(d7f.class, dke.a);
        m64Var.a(d9f.class, one.a);
        m64Var.a(qpe.class, m2e.a);
        m64Var.a(dpe.class, b2e.a);
        m64Var.a(xoe.class, x1e.a);
        m64Var.a(ipe.class, h2e.a);
        m64Var.a(bqe.class, p3e.a);
        m64Var.a(vpe.class, j3e.a);
        m64Var.a(hqe.class, u3e.a);
        m64Var.a(sqe.class, c4e.a);
        m64Var.a(xqe.class, h4e.a);
        m64Var.a(bre.class, l4e.a);
        m64Var.a(lre.class, r4e.a);
        m64Var.a(cud.class, v0e.a);
        m64Var.a(oud.class, d1e.a);
        m64Var.a(hud.class, b1e.a);
        m64Var.a(jve.class, f9e.a);
        m64Var.a(hte.class, h6e.a);
        m64Var.a(ypd.class, xud.a);
        m64Var.a(qpd.class, cvd.a);
        m64Var.a(ote.class, s6e.a);
        m64Var.a(jqd.class, gvd.a);
        m64Var.a(eqd.class, lvd.a);
        m64Var.a(csd.class, pxd.a);
        m64Var.a(urd.class, vxd.a);
        m64Var.a(sqd.class, pvd.a);
        m64Var.a(nqd.class, vvd.a);
        m64Var.a(lsd.class, ayd.a);
        m64Var.a(fsd.class, fyd.a);
        m64Var.a(ssd.class, oyd.a);
        m64Var.a(qsd.class, syd.a);
        m64Var.a(ztd.class, j0e.a);
        m64Var.a(wtd.class, p0e.a);
        m64Var.a(dtd.class, yyd.a);
        m64Var.a(xsd.class, gzd.a);
        m64Var.a(ktd.class, ozd.a);
        m64Var.a(htd.class, uzd.a);
        m64Var.a(qaf.class, ble.a);
        m64Var.a(l9f.class, l6e.a);
        m64Var.a(baf.class, ube.a);
        m64Var.a(x9f.class, pbe.a);
        m64Var.a(p9f.class, q7e.a);
        m64Var.a(laf.class, tke.a);
        m64Var.a(daf.class, nke.a);
        m64Var.a(gnb.class, gle.a);
        m64Var.a(q9f.class, g8e.a);
        m64Var.a(osb.class, xne.a);
        m64Var.a(bbf.class, doe.a);
        m64Var.a(xaf.class, wne.a);
        m64Var.a(j7f.class, zle.a);
        m64Var.a(eve.class, n8e.a);
        m64Var.a(kwe.class, y9e.a);
        m64Var.a(soe.class, r1e.a);
        m64Var.a(lue.class, b8e.a);
        m64Var.a(ove.class, l9e.a);
        m64Var.a(ute.class, y6e.a);
        m64Var.a(aze.class, kbe.a);
        m64Var.a(rye.class, gbe.a);
        m64Var.a(kpd.class, uud.a);
        m64Var.a(s8f.class, yme.a);
        m64Var.a(c9f.class, kne.a);
        m64Var.a(z8f.class, dne.a);
        m64Var.a(moe.class, h1e.a);
        m64Var.a(kse.class, d5e.a);
        m64Var.a(dse.class, x4e.a);
        m64Var.a(mre.class, w4e.a);
        m64Var.a(uze.class, mce.a);
        m64Var.a(d0f.class, tce.a);
        m64Var.a(vze.class, sce.a);
        m64Var.a(qrd.class, cxd.a);
        m64Var.a(lrd.class, ixd.a);
        m64Var.a(q5f.class, fie.a);
        m64Var.a(b6f.class, uie.a);
        m64Var.a(u5f.class, jie.a);
        m64Var.a(v5f.class, tie.a);
        m64Var.a(std.class, a0e.a);
        m64Var.a(ntd.class, g0e.a);
        m64Var.a(e8f.class, mme.a);
        m64Var.a(a8f.class, gme.a);
    }

    @Override // zrc
    public final wrc e(Class cls, x43 x43Var) {
        x43Var.getClass();
        return new o2a();
    }

    @Override // sd2
    public final String e1(yd2 yd2Var) {
        return null;
    }

    @Override // zrc
    public final /* synthetic */ wrc f(uk2 uk2Var, x43 x43Var) {
        return j4c.a(this, uk2Var, x43Var);
    }

    @Override // sd2
    public final boolean f0() {
        return false;
    }

    @Override // sd2
    public final boolean f2(ab7 ab7Var) {
        return true;
    }

    public final iaf g(hs4 hs4Var) {
        byte b2;
        byte b3;
        String str = hs4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new qs(b3);
                case "application/x-icy":
                    return new as5();
                case "application/id3":
                    return new fs5(null);
                case "application/x-emsg":
                    return new qs(b2);
                case "application/x-scte35":
                    return new sya();
            }
        }
        gi6.j(o40.j("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // sd2
    public final CharacterStyle g0(yd2 yd2Var) {
        return null;
    }

    @Override // z59
    public final Object get() {
        return new wk5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748917;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // y40
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            gi6.j("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            gi6.j(ps9.j(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
            return;
        }
        int remaining = shortBuffer.remaining() / i3;
        int ceil = ((int) Math.ceil((i2 / i) * remaining)) - remaining;
        float f2 = remaining;
        float f3 = f2 / f2;
        float f4 = ceil;
        float f5 = f4 / f4;
        while (remaining > 0 && ceil > 0) {
            if (f3 >= f5) {
                shortBuffer2.put(shortBuffer.get());
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer.get());
                }
                remaining--;
                f3 = remaining / f2;
            } else {
                shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                if (i3 == 2) {
                    shortBuffer2.put(shortBuffer2.get(shortBuffer2.position() - i3));
                }
                ceil--;
                f5 = ceil / f4;
            }
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (mr6.class) {
            mr6.a(context);
        }
    }

    @Override // sd2
    public final boolean j1(yd2 yd2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // sd2
    public final boolean j2(yd2 yd2Var, TLRPC.User user) {
        return false;
    }

    public final boolean k(hs4 hs4Var) {
        String str = hs4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // sd2
    public final boolean k0() {
        return false;
    }

    @Override // sd2
    public final boolean k2(yd2 yd2Var) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final fq5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        r0f.a(openRawResource);
                        r0f.a(byteArrayOutputStream);
                        dr6 dr6Var = new dr6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        t65 t65Var = new t65();
                        t65Var.a = dr6Var;
                        return t65Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    r0f.a(openRawResource);
                    r0f.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    @Override // sd2
    public final boolean m() {
        return true;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final bq5 newCameraUpdateLatLng(jq5 jq5Var) {
        LatLng latLng = new LatLng(jq5Var.a, jq5Var.b);
        try {
            brd brdVar = d6e.a;
            j7f.i(brdVar, "CameraUpdateFactory is not initialized");
            Parcel R = brdVar.R();
            jwd.b(R, latLng);
            Parcel Q = brdVar.Q(R, 8);
            jr5 T = hz7.T(Q.readStrongBinder());
            Q.recycle();
            return new p65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            xad.g(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final bq5 newCameraUpdateLatLngBounds(dq5 dq5Var, int i) {
        LatLngBounds latLngBounds = ((q65) dq5Var).a;
        try {
            brd brdVar = d6e.a;
            j7f.i(brdVar, "CameraUpdateFactory is not initialized");
            Parcel R = brdVar.R();
            jwd.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = brdVar.Q(R, 10);
            jr5 T = hz7.T(Q.readStrongBinder());
            Q.recycle();
            return new p65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            xad.g(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final bq5 newCameraUpdateLatLngZoom(jq5 jq5Var, float f2) {
        LatLng latLng = new LatLng(jq5Var.a, jq5Var.b);
        try {
            brd brdVar = d6e.a;
            j7f.i(brdVar, "CameraUpdateFactory is not initialized");
            Parcel R = brdVar.R();
            jwd.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = brdVar.Q(R, 9);
            jr5 T = hz7.T(Q.readStrongBinder());
            Q.recycle();
            return new p65(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            xad.g(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final cq5 onCreateCircleOptions() {
        v64 v64Var = new v64();
        jk2 jk2Var = new jk2();
        jk2Var.a = null;
        jk2Var.b = 0.0d;
        jk2Var.c = 10.0f;
        jk2Var.d = -16777216;
        jk2Var.e = 0;
        jk2Var.f = 0.0f;
        jk2Var.h = true;
        jk2Var.n = false;
        jk2Var.r = null;
        v64Var.a = jk2Var;
        return v64Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final eq5 onCreateLatLngBoundsBuilder() {
        pd3 pd3Var = new pd3((byte) 12);
        c66 c66Var = new c66((byte) 0);
        c66Var.b = Double.POSITIVE_INFINITY;
        c66Var.c = Double.NEGATIVE_INFINITY;
        c66Var.d = Double.NaN;
        c66Var.e = Double.NaN;
        pd3Var.b = c66Var;
        return pd3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final gq5 onCreateMapView(Context context) {
        mo2 mo2Var = new mo2((byte) 6, false);
        mo2Var.b = new m7a(mo2Var, context);
        return mo2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final hq5 onCreateMarkerOptions() {
        xl4 xl4Var = new xl4((byte) 7, false);
        wr6 wr6Var = new wr6();
        wr6Var.e = 0.5f;
        wr6Var.f = 1.0f;
        wr6Var.n = true;
        wr6Var.r = false;
        wr6Var.s = 0.0f;
        wr6Var.w = 0.5f;
        wr6Var.x = 0.0f;
        wr6Var.y = 1.0f;
        xl4Var.b = wr6Var;
        return xl4Var;
    }

    @Override // sd2
    public final boolean u0(yd2 yd2Var, boolean z) {
        return false;
    }

    @Override // sd2
    public final boolean w2(int i) {
        return false;
    }

    @Override // sd2
    public final String x(long j) {
        return null;
    }

    @Override // sd2
    public final boolean y2(yd2 yd2Var, ab7 ab7Var) {
        return false;
    }

    @Override // sd2
    public final boolean z0(yd2 yd2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // sd2
    public final boolean z1() {
        return false;
    }

    @Override // ife
    public final Object zza() {
        bl6 bl6Var = cxf.n;
        bl6 bl6Var2 = we1.l;
        j7f.e("Must be called from the main thread.");
        we1 we1Var = we1.n;
        j7f.h(we1Var);
        j7f.e("Must be called from the main thread.");
        return we1Var.e.a;
    }

    @Override // sd2
    public final void D0() {
    }

    @Override // sd2
    public final void Q1() {
    }

    @Override // fjc
    public final void i() {
    }

    @Override // sd2
    public final void k1() {
    }

    @Override // sd2
    public final void q() {
    }

    @Override // sd2
    public final void s2() {
    }

    @Override // sd2
    public final void u() {
    }

    @Override // sd2
    public final void z2() {
    }

    @Override // sd2
    public final void E(yd2 yd2Var) {
    }

    @Override // sd2
    public final void E1(xa7 xa7Var) {
    }

    @Override // sd2
    public final void E2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void K(yd2 yd2Var) {
    }

    @Override // sd2
    public final void L1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void R0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void W1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X(yd2 yd2Var) {
    }

    @Override // sd2
    public final void X1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void Z(yd2 yd2Var) {
    }

    @Override // sd2
    public final void a1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void b0(ab7 ab7Var) {
    }

    @Override // sd2
    public final void d2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void e0(int i) {
    }

    @Override // sd2
    public final void f1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void l0(ab7 ab7Var) {
    }

    @Override // sd2
    public final void n0(String str) {
    }

    @Override // sd2
    public final void n1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void p1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void r(yd2 yd2Var) {
    }

    @Override // sd2
    public final void s1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t0(yd2 yd2Var) {
    }

    @Override // sd2
    public final void t2(yd2 yd2Var) {
    }

    @Override // sd2
    public final void y1(yd2 yd2Var) {
    }

    @Override // sd2
    public final void D1(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void G0(yd2 yd2Var, long j) {
    }

    @Override // sd2
    public final void G1(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void N1(yd2 yd2Var, rr0 rr0Var) {
    }

    @Override // sd2
    public final void Q0(yd2 yd2Var, boolean z) {
    }

    @Override // sd2
    public final void Z0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void a2(String str, String str2) {
    }

    @Override // sd2
    public final void c0(yd2 yd2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // sd2
    public final void c2(yd2 yd2Var, hc8 hc8Var) {
    }

    @Override // sd2
    public final void i2(yd2 yd2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // sd2
    public final void o0(yd2 yd2Var, int i) {
    }

    @Override // sd2
    public final void x0(yd2 yd2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // sd2
    public final void B(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void H1(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void J(yd2 yd2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // sd2
    public final void Q(yd2 yd2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // sd2
    public final void V1(yd2 yd2Var, TLObject tLObject, boolean z) {
    }

    @Override // sd2
    public final void b1(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void q2(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void u2(yd2 yd2Var, boolean z, boolean z2) {
    }

    @Override // sd2
    public final void w1(yd2 yd2Var, float f2, float f3) {
    }

    @Override // sd2
    public final void y0(yd2 yd2Var, int i, int i2) {
    }

    @Override // sd2
    public final void C0(yd2 yd2Var, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void D(yd2 yd2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // sd2
    public final void d0(yd2 yd2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // sd2
    public final void t(yd2 yd2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // sd2
    public final void N(yd2 yd2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void o1(yd2 yd2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // sd2
    public final void t1(yd2 yd2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // sd2
    public final void h2(yd2 yd2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // sd2
    public final void I1(ab7 ab7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}

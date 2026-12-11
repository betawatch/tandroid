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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class wcf implements ss2, j43, mh9, ebc, gde, zm5, u49, IMapsProvider, fhc, nd2, ypc, x40 {
    public static wcf G;
    public static wcf b;
    public final /* synthetic */ byte a;
    public static final wcf c = new wcf(1);
    public static final wcf d = new wcf(2);
    public static final wcf e = new wcf(3);
    public static final /* synthetic */ wcf f = new wcf(4);
    public static final wcf h = new wcf(5);
    public static final wcf n = new wcf(6);
    public static final /* synthetic */ wcf r = new wcf(7);
    public static final wcf s = new wcf(8);
    public static final wcf w = new wcf(9);
    public static final wcf x = new wcf(10);
    public static final /* synthetic */ wcf y = new wcf(11);
    public static final wcf E = new wcf(12);
    public static final /* synthetic */ wcf F = new wcf(13);

    public /* synthetic */ wcf(byte b2) {
        this.a = b2;
    }

    public static void d(q9d q9dVar, boolean z) {
        at0 at0Var;
        au9 au9Var;
        g9d g = j9d.g(q9dVar);
        StringBuilder sb = new StringBuilder("widget ");
        sb.append(q9dVar.a);
        sb.append(": engine process died");
        gp9.s(z ? ", restarting" : "", sb);
        if (z && g != null && (au9Var = g.y) != null) {
            if (!au9Var.h0 || au9Var.a0 == null) {
                return;
            }
            au9Var.t0();
            au9Var.s0();
            return;
        }
        if (!z || g == null || (at0Var = g.p) == null || !at0Var.G) {
            return;
        }
        at0Var.g();
        at0Var.e();
    }

    public static synchronized void o() {
        synchronized (wcf.class) {
            if (b == null) {
                b = new wcf((byte) 0);
            }
        }
    }

    @Override // nd2
    public final boolean D(td2 td2Var, TLRPC.TodoItem todoItem) {
        return false;
    }

    @Override // nd2
    public final boolean D1(an anVar) {
        return false;
    }

    @Override // nd2
    public final boolean G0(td2 td2Var, TLRPC.TodoItem todoItem, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean J() {
        return false;
    }

    @Override // nd2
    public final ul8 J1() {
        return null;
    }

    @Override // nd2
    public final boolean L1(long j) {
        return false;
    }

    @Override // nd2
    public final boolean M() {
        return false;
    }

    @Override // nd2
    public final int N() {
        return 0;
    }

    @Override // nd2
    public final String O0(td2 td2Var) {
        return null;
    }

    @Override // nd2
    public final int P(td2 td2Var) {
        return 0;
    }

    @Override // nd2
    public final qw1 R() {
        return null;
    }

    @Override // nd2
    public final boolean R1(ca7 ca7Var) {
        return true;
    }

    @Override // nd2
    public final boolean S0(td2 td2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // nd2
    public final boolean V1(td2 td2Var, TLRPC.User user) {
        return false;
    }

    @Override // nd2
    public final boolean W1(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final boolean Y() {
        return false;
    }

    @Override // nd2
    public final CharacterStyle Z(td2 td2Var) {
        return null;
    }

    public final void a(w54 w54Var) {
        w54Var.a(uve.class, b8e.a);
        w54Var.a(o6f.class, pke.a);
        w54Var.a(vve.class, f8e.a);
        w54Var.a(nwe.class, q8e.a);
        w54Var.a(bwe.class, p8e.a);
        w54Var.a(jwe.class, z8e.a);
        w54Var.a(zqe.class, y3e.a);
        w54Var.a(wqe.class, u3e.a);
        w54Var.a(wse.class, a6e.a);
        w54Var.a(f5f.class, gie.a);
        w54Var.a(vqe.class, o3e.a);
        w54Var.a(nqe.class, i3e.a);
        w54Var.a(fye.class, vae.a);
        w54Var.a(m9f.class, j5e.a);
        w54Var.a(dse.class, u5e.a);
        w54Var.a(xre.class, d5e.a);
        w54Var.a(gye.class, dbe.a);
        w54Var.a(s4f.class, rhe.a);
        w54Var.a(t4f.class, whe.a);
        w54Var.a(n4f.class, khe.a);
        w54Var.a(exe.class, bae.a);
        w54Var.a(h9f.class, lzd.a);
        w54Var.a(mxe.class, gae.a);
        w54Var.a(oye.class, ibe.a);
        w54Var.a(cze.class, tbe.a);
        w54Var.a(uye.class, rbe.a);
        w54Var.a(tye.class, jbe.a);
        w54Var.a(z1f.class, kde.a);
        w54Var.a(a2f.class, pde.a);
        w54Var.a(n2f.class, bee.a);
        w54Var.a(i2f.class, vde.a);
        w54Var.a(dxe.class, x9e.a);
        w54Var.a(o2f.class, gee.a);
        w54Var.a(y2f.class, nfe.a);
        w54Var.a(d3f.class, sfe.a);
        w54Var.a(e3f.class, cge.a);
        w54Var.a(e4f.class, yge.a);
        w54Var.a(d4f.class, ehe.a);
        w54Var.a(u1f.class, zbe.a);
        w54Var.a(zte.class, p7e.a);
        w54Var.a(u0f.class, vce.a);
        w54Var.a(rze.class, oce.a);
        w54Var.a(k1f.class, bde.a);
        w54Var.a(a5f.class, bie.a);
        w54Var.a(a7f.class, lle.a);
        w54Var.a(nne.class, j0e.a);
        w54Var.a(ane.class, yzd.a);
        w54Var.a(ume.class, uzd.a);
        w54Var.a(fne.class, e0e.a);
        w54Var.a(yne.class, n1e.a);
        w54Var.a(sne.class, h1e.a);
        w54Var.a(eoe.class, s1e.a);
        w54Var.a(poe.class, a2e.a);
        w54Var.a(uoe.class, f2e.a);
        w54Var.a(yoe.class, j2e.a);
        w54Var.a(ipe.class, p2e.a);
        w54Var.a(bsd.class, tyd.a);
        w54Var.a(nsd.class, bzd.a);
        w54Var.a(gsd.class, zyd.a);
        w54Var.a(gte.class, d7e.a);
        w54Var.a(ere.class, f4e.a);
        w54Var.a(wnd.class, wsd.a);
        w54Var.a(ond.class, btd.a);
        w54Var.a(lre.class, q4e.a);
        w54Var.a(hod.class, ftd.a);
        w54Var.a(cod.class, ktd.a);
        w54Var.a(aqd.class, ovd.a);
        w54Var.a(spd.class, uvd.a);
        w54Var.a(qod.class, otd.a);
        w54Var.a(lod.class, utd.a);
        w54Var.a(jqd.class, yvd.a);
        w54Var.a(dqd.class, dwd.a);
        w54Var.a(qqd.class, mwd.a);
        w54Var.a(oqd.class, qwd.a);
        w54Var.a(yrd.class, hyd.a);
        w54Var.a(vrd.class, nyd.a);
        w54Var.a(brd.class, wwd.a);
        w54Var.a(vqd.class, exd.a);
        w54Var.a(ird.class, mxd.a);
        w54Var.a(frd.class, sxd.a);
        w54Var.a(nlb.class, zie.a);
        w54Var.a(i7f.class, j4e.a);
        w54Var.a(y7f.class, s9e.a);
        w54Var.a(u7f.class, n9e.a);
        w54Var.a(m7f.class, o5e.a);
        w54Var.a(i8f.class, rie.a);
        w54Var.a(a8f.class, lie.a);
        w54Var.a(n8f.class, eje.a);
        w54Var.a(n7f.class, e6e.a);
        w54Var.a(y8f.class, ule.a);
        w54Var.a(vqb.class, ame.a);
        w54Var.a(u8f.class, tle.a);
        w54Var.a(g5f.class, wje.a);
        w54Var.a(bte.class, l6e.a);
        w54Var.a(hue.class, w7e.a);
        w54Var.a(pme.class, ozd.a);
        w54Var.a(ise.class, z5e.a);
        w54Var.a(lte.class, j7e.a);
        w54Var.a(rre.class, w4e.a);
        w54Var.a(xwe.class, i9e.a);
        w54Var.a(owe.class, e9e.a);
        w54Var.a(ind.class, tsd.a);
        w54Var.a(p6f.class, vke.a);
        w54Var.a(z6f.class, hle.a);
        w54Var.a(w6f.class, ale.a);
        w54Var.a(jme.class, fzd.a);
        w54Var.a(hqe.class, b3e.a);
        w54Var.a(aqe.class, v2e.a);
        w54Var.a(jpe.class, u2e.a);
        w54Var.a(rxe.class, kae.a);
        w54Var.a(aye.class, rae.a);
        w54Var.a(sxe.class, qae.a);
        w54Var.a(opd.class, bvd.a);
        w54Var.a(jpd.class, hvd.a);
        w54Var.a(n3f.class, dge.a);
        w54Var.a(y3f.class, sge.a);
        w54Var.a(r3f.class, hge.a);
        w54Var.a(s3f.class, rge.a);
        w54Var.a(rrd.class, yxd.a);
        w54Var.a(mrd.class, eyd.a);
        w54Var.a(b6f.class, jke.a);
        w54Var.a(x5f.class, dke.a);
    }

    @Override // mh9
    public final void accept(Object obj, Object obj2) {
        dk6 dk6Var = rsd.H;
        nkd nkdVar = (nkd) ((zuf) obj).k();
        nkdVar.W(nkdVar.R(), 19);
        ((TaskCompletionSource) obj2).setResult(Boolean.TRUE);
    }

    @Override // ebc
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // nd2
    public final boolean b() {
        return false;
    }

    @Override // nd2
    public final boolean b0() {
        return false;
    }

    public final c8f c(sr4 sr4Var) {
        byte b2;
        byte b3;
        String str = sr4Var.t;
        if (str != null) {
            b2 = 1;
            b3 = 0;
            switch (str) {
                case "application/vnd.dvb.ait":
                    return new ps(b3);
                case "application/x-icy":
                    return new dr5();
                case "application/id3":
                    return new ir5(null);
                case "application/x-emsg":
                    return new ps(b2);
                case "application/x-scte35":
                    return new gxa();
            }
        }
        ih6.i(j10.i("Attempted to create decoder for unsupported MIME type: ", str));
        return null;
    }

    @Override // ss2
    public final Object d0(ao2 ao2Var) {
        switch (this.a) {
            case 1:
                Object f2 = ao2Var.f(new i89(we0.class, Executor.class));
                f2.getClass();
                return new x74((Executor) f2);
            default:
                return new z6e((zl7) ao2Var.a(zl7.class));
        }
    }

    @Override // ypc
    public final vpc e(Class cls, k43 k43Var) {
        k43Var.getClass();
        return new f1a();
    }

    @Override // nd2, jm1
    public final boolean f() {
        return true;
    }

    @Override // u49
    public final Object get() {
        return new zj5(Executors.newSingleThreadExecutor(), (byte) 1);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748926;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // zm5
    public final s58 h(vm5 vm5Var, rm5 rm5Var) {
        return new ym5(vm5Var, rm5Var);
    }

    @Override // ypc
    public final /* synthetic */ vpc i(ik2 ik2Var, k43 k43Var) {
        return gwb.a(this, ik2Var, k43Var);
    }

    @Override // nd2
    public final boolean i2(int i) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (qq6.class) {
            qq6.a(context);
        }
    }

    @Override // nd2
    public final boolean j0(td2 td2Var, boolean z) {
        return false;
    }

    @Override // nd2
    public final boolean j2(td2 td2Var, ca7 ca7Var) {
        return false;
    }

    @Override // zm5
    public final s58 l() {
        return new ym5(vm5.o, null);
    }

    @Override // nd2
    public final mub l2() {
        return null;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ip5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        lye.a(openRawResource);
                        lye.a(byteArrayOutputStream);
                        hq6 hq6Var = new hq6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        b65 b65Var = new b65();
                        b65Var.a = hq6Var;
                        return b65Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    lye.a(openRawResource);
                    lye.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
    }

    public final boolean m(sr4 sr4Var) {
        String str = sr4Var.t;
        return "application/id3".equals(str) || "application/x-emsg".equals(str) || "application/x-scte35".equals(str) || "application/x-icy".equals(str) || "application/vnd.dvb.ait".equals(str);
    }

    @Override // nd2
    public final boolean m1() {
        return false;
    }

    @Override // nd2
    public final boolean n0(td2 td2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // nd2
    public final /* synthetic */ boolean n1(ca7 ca7Var) {
        return kq1.a(ca7Var);
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ep5 newCameraUpdateLatLng(mp5 mp5Var) {
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        try {
            zod zodVar = b4e.a;
            f5f.i(zodVar, "CameraUpdateFactory is not initialized");
            Parcel R = zodVar.R();
            iud.b(R, latLng);
            Parcel Q = zodVar.Q(R, 8);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            t8d.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ep5 newCameraUpdateLatLngBounds(gp5 gp5Var, int i) {
        LatLngBounds latLngBounds = ((y55) gp5Var).a;
        try {
            zod zodVar = b4e.a;
            f5f.i(zodVar, "CameraUpdateFactory is not initialized");
            Parcel R = zodVar.R();
            iud.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = zodVar.Q(R, 10);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            t8d.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final ep5 newCameraUpdateLatLngZoom(mp5 mp5Var, float f2) {
        LatLng latLng = new LatLng(mp5Var.a, mp5Var.b);
        try {
            zod zodVar = b4e.a;
            f5f.i(zodVar, "CameraUpdateFactory is not initialized");
            Parcel R = zodVar.R();
            iud.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = zodVar.Q(R, 9);
            mq5 T = hy7.T(Q.readStrongBinder());
            Q.recycle();
            return new x55(new el0(T, (byte) 1));
        } catch (RemoteException e2) {
            t8d.j(e2);
            return null;
        }
    }

    @Override // nd2
    public final boolean o1(td2 td2Var, int i) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final fp5 onCreateCircleOptions() {
        av4 av4Var = new av4();
        xj2 xj2Var = new xj2();
        xj2Var.a = null;
        xj2Var.b = 0.0d;
        xj2Var.c = 10.0f;
        xj2Var.d = -16777216;
        xj2Var.e = 0;
        xj2Var.f = 0.0f;
        xj2Var.h = true;
        xj2Var.n = false;
        xj2Var.r = null;
        av4Var.a = xj2Var;
        return av4Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final hp5 onCreateLatLngBoundsBuilder() {
        w64 w64Var = new w64((byte) 9);
        e56 e56Var = new e56((byte) 0);
        e56Var.b = Double.POSITIVE_INFINITY;
        e56Var.c = Double.NEGATIVE_INFINITY;
        e56Var.d = Double.NaN;
        e56Var.e = Double.NaN;
        w64Var.b = e56Var;
        return w64Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final jp5 onCreateMapView(Context context) {
        ao2 ao2Var = new ao2((byte) 6, false);
        ao2Var.b = new f6a(ao2Var, context);
        return ao2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final kp5 onCreateMarkerOptions() {
        fj4 fj4Var = new fj4((byte) 8, false);
        ar6 ar6Var = new ar6();
        ar6Var.e = 0.5f;
        ar6Var.f = 1.0f;
        ar6Var.n = true;
        ar6Var.r = false;
        ar6Var.s = 0.0f;
        ar6Var.w = 0.5f;
        ar6Var.x = 0.0f;
        ar6Var.y = 1.0f;
        fj4Var.b = ar6Var;
        return fj4Var;
    }

    @Override // x40
    public final void r(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            ih6.i("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            ih6.i(gp9.k(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // nd2
    public final boolean r0(td2 td2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // nd2
    public final String t(long j) {
        return null;
    }

    @Override // nd2
    public final boolean u0(td2 td2Var) {
        return false;
    }

    @Override // nd2
    public final int v0() {
        return 0;
    }

    @Override // nd2
    public final boolean x0(long j) {
        return false;
    }

    @Override // nd2
    public final void x1(td2 td2Var, TLRPC.WebPage webPage, String str, boolean z) {
        v11.u(td2Var.getContext(), str);
    }

    @Override // nd2
    public final boolean z1() {
        return false;
    }

    @Override // gde
    public final Object zza() {
        dk6 dk6Var = avf.n;
        dk6 dk6Var2 = se1.l;
        f5f.e("Must be called from the main thread.");
        se1 se1Var = se1.n;
        f5f.h(se1Var);
        f5f.e("Must be called from the main thread.");
        return se1Var.e.a;
    }

    @Override // nd2
    public final void C1() {
    }

    @Override // nd2
    public final void T0() {
    }

    @Override // nd2
    public final void d2() {
    }

    @Override // nd2
    public final void g() {
    }

    @Override // fhc
    public final void j() {
    }

    @Override // nd2
    public final void k2() {
    }

    @Override // nd2
    public final void q() {
    }

    @Override // nd2
    public final void q0() {
    }

    @Override // nd2
    public final void C0(td2 td2Var) {
    }

    @Override // nd2
    public final void F(td2 td2Var) {
    }

    @Override // nd2
    public final void H1(td2 td2Var) {
    }

    @Override // nd2
    public final void I1(td2 td2Var) {
    }

    @Override // nd2
    public final void K0(td2 td2Var) {
    }

    @Override // nd2
    public final void N1(td2 td2Var) {
    }

    @Override // nd2
    public final void O(td2 td2Var) {
    }

    @Override // nd2
    public final void P0(td2 td2Var) {
    }

    @Override // nd2
    public final void Q(td2 td2Var) {
    }

    @Override // nd2
    public final void S(ca7 ca7Var) {
    }

    @Override // nd2
    public final void X(int i) {
    }

    @Override // nd2
    public final void X0(td2 td2Var) {
    }

    @Override // nd2
    public final void b1(td2 td2Var) {
    }

    @Override // nd2
    public final void c0(ca7 ca7Var) {
    }

    @Override // nd2
    public final void d1(td2 td2Var) {
    }

    @Override // nd2
    public final void e2(td2 td2Var) {
    }

    @Override // nd2
    public final void f0(String str) {
    }

    @Override // nd2
    public final void i0(td2 td2Var) {
    }

    @Override // nd2
    public final void k(td2 td2Var) {
    }

    @Override // nd2
    public final void k1(td2 td2Var) {
    }

    @Override // nd2
    public final void m2(td2 td2Var) {
    }

    @Override // nd2
    public final void q1(z97 z97Var) {
    }

    @Override // nd2
    public final void y1(td2 td2Var) {
    }

    @Override // nd2
    public final void z(td2 td2Var) {
    }

    @Override // nd2
    public final void A0(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void B1(td2 td2Var, rr0 rr0Var) {
    }

    @Override // nd2
    public final void I0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void K1(String str, String str2) {
    }

    @Override // nd2
    public final void M1(td2 td2Var, cb8 cb8Var) {
    }

    @Override // nd2
    public final void T(td2 td2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // nd2
    public final void U1(td2 td2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // nd2
    public final void g0(td2 td2Var, int i) {
    }

    @Override // nd2
    public final void k0(td2 td2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // nd2
    public final void p1(td2 td2Var, boolean z) {
    }

    @Override // nd2
    public final void s0(td2 td2Var, long j) {
    }

    @Override // nd2
    public final void u1(td2 td2Var, int i) {
    }

    @Override // nd2
    public final void E(td2 td2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // nd2
    public final void G1(td2 td2Var, TLObject tLObject, boolean z) {
    }

    @Override // nd2
    public final void L(td2 td2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // nd2
    public final void N0(td2 td2Var, float f2, float f3) {
    }

    @Override // nd2
    public final void a2(td2 td2Var, float f2, float f3) {
    }

    @Override // nd2
    public final void h2(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void j1(td2 td2Var, float f2, float f3) {
    }

    @Override // nd2
    public final void m0(td2 td2Var, int i, int i2) {
    }

    @Override // nd2
    public final void u(td2 td2Var, float f2, float f3) {
    }

    @Override // nd2
    public final void v1(td2 td2Var, boolean z, boolean z2) {
    }

    @Override // nd2
    public final void V(td2 td2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // nd2
    public final void n(td2 td2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // nd2
    public final void p0(td2 td2Var, float f2, float f3, boolean z) {
    }

    @Override // nd2
    public final void y(td2 td2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // nd2
    public final void G(td2 td2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // nd2
    public final void Y0(td2 td2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // nd2
    public final void f1(td2 td2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // nd2
    public final void T1(td2 td2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // nd2
    public final void w1(ca7 ca7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}

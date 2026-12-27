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
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ShortBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.telegram.messenger.IMapsProvider;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.tgnet.tl.TL_keyboard;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class yhg implements cr9, jn8, b7e, r13, z50, of4, IMapsProvider, kde, pf2, aoe, g60 {
    public static final yhg a = new yhg();
    public static final yhg b = new yhg();
    public static final yhg c = new yhg();
    public static final /* synthetic */ yhg d = new yhg();
    public static final /* synthetic */ yhg e = new yhg();
    public static final yhg f = new yhg();
    public static final yhg h = new yhg();
    public static final yhg n = new yhg();
    public static final yhg r = new yhg();
    public static final yhg s = new yhg();
    public static final yhg w = new yhg();
    public static final yhg x = new yhg();
    public static final /* synthetic */ yhg y = new yhg();

    public static in6 d(hn6 hn6Var, re reVar) {
        IOException iOException = (IOException) reVar.c;
        if (!(iOException instanceof pu5)) {
            return null;
        }
        int i = ((pu5) iOException).c;
        if (i != 403 && i != 404 && i != 410 && i != 416 && i != 500 && i != 503) {
            return null;
        }
        if (hn6Var.e) {
            if (hn6Var.a(2)) {
                return new in6(2, 60000L);
            }
            if (hn6Var.a(1)) {
                return new in6(1, 300000L);
            }
            return null;
        }
        if (hn6Var.a(1)) {
            return new in6(1, 300000L);
        }
        if (hn6Var.a(2)) {
            return new in6(2, 60000L);
        }
        return null;
    }

    public static long f(re reVar) {
        for (Throwable th = (IOException) reVar.c; th != null; th = th.getCause()) {
            if ((th instanceof we8) || (th instanceof FileNotFoundException) || (th instanceof mu5) || (th instanceof rn6)) {
                return -9223372036854775807L;
            }
            if ((th instanceof hc3) && ((hc3) th).a == 2008) {
                return -9223372036854775807L;
            }
        }
        return Math.min((reVar.b - 1) * 1000, 5000);
    }

    public static short l(short s2, short s3) {
        int i = s2 + 32768;
        int i2 = s3 + 32768;
        int i3 = (i < 32768 || i2 < 32768) ? (i * i2) / 32768 : (((i + i2) << 1) - ((i * i2) / 32768)) - 65535;
        return (short) ((i3 != 65536 ? i3 : 65535) - 32768);
    }

    @Override // pf2
    public final boolean B1(ao aoVar) {
        return false;
    }

    @Override // of4
    public final z5e E0(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    @Override // of4
    public final void F0(aha ahaVar) {
        throw new UnsupportedOperationException();
    }

    @Override // g60
    public final void G(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2, int i3) {
        if (i > i2) {
            po6.j("Illegal use of UpsampleAudioResampler");
            return;
        }
        if (i3 != 1 && i3 != 2) {
            po6.j(ayb.i(i3, "Illegal use of UpsampleAudioResampler. Channels:"));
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

    @Override // pf2
    public final boolean J() {
        return false;
    }

    @Override // pf2
    public final yu8 K1() {
        return null;
    }

    @Override // pf2
    public final boolean L() {
        return false;
    }

    @Override // pf2
    public final boolean M1(long j) {
        return false;
    }

    @Override // pf2
    public final int O() {
        return 0;
    }

    @Override // pf2
    public final boolean O0(wf2 wf2Var, q9c q9cVar) {
        return false;
    }

    @Override // pf2
    public final String P0(wf2 wf2Var) {
        return null;
    }

    @Override // pf2
    public final int Q(wf2 wf2Var) {
        return 0;
    }

    @Override // pf2
    public final boolean R0(wf2 wf2Var, TL_iv.PageBlock pageBlock) {
        return false;
    }

    @Override // of4
    public final void S() {
        throw new UnsupportedOperationException();
    }

    @Override // pf2
    public final boolean S1(vh7 vh7Var) {
        return true;
    }

    @Override // pf2
    public final by1 T() {
        return null;
    }

    @Override // pf2
    public final boolean W1(wf2 wf2Var, TLRPC.User user) {
        return false;
    }

    @Override // pf2
    public final boolean Y1(wf2 wf2Var) {
        return false;
    }

    @Override // jn8
    public final Object a(qv9 qv9Var) {
        return Integer.valueOf(((ieg) qv9Var).b);
    }

    @Override // pf2
    public final boolean a0() {
        return false;
    }

    @Override // cr9
    public final void accept(Object obj, Object obj2) {
        lr6 lr6Var = yqf.H;
        ((zif) ((eth) obj).k()).Z();
        ((TaskCompletionSource) obj2).setResult(null);
    }

    @Override // b7e
    public final Object apply(Object obj) {
        return (byte[]) obj;
    }

    @Override // pf2
    public final boolean b() {
        return false;
    }

    @Override // pf2
    public final CharacterStyle b0(wf2 wf2Var) {
        return null;
    }

    public final void c(ia4 ia4Var) {
        ia4Var.c(j5h.class, yjg.a);
        ia4Var.c(xch.class, cvg.a);
        ia4Var.c(m5h.class, dkg.a);
        ia4Var.c(a6h.class, nkg.a);
        ia4Var.c(r5h.class, jkg.a);
        ia4Var.c(w5h.class, skg.a);
        ia4Var.c(ny6.class, tfg.a);
        ia4Var.c(m0h.class, nfg.a);
        ia4Var.c(f3h.class, mig.a);
        ia4Var.c(lch.class, ftg.a);
        ia4Var.c(j0h.class, hfg.a);
        ia4Var.c(d0h.class, bfg.a);
        ia4Var.c(l7h.class, hng.a);
        ia4Var.c(scg.class, ahg.a);
        ia4Var.c(n2h.class, nhg.a);
        ia4Var.c(w1h.class, ugg.a);
        ia4Var.c(q7h.class, mng.a);
        ia4Var.c(ach.class, rsg.a);
        ia4Var.c(ech.class, xsg.a);
        ia4Var.c(obh.class, lsg.a);
        ia4Var.c(q6h.class, bmg.a);
        ia4Var.c(ueh.class, cag.a);
        ia4Var.c(w6h.class, hmg.a);
        ia4Var.c(v7h.class, sng.a);
        ia4Var.c(d9h.class, wog.a);
        ia4Var.c(u8h.class, qog.a);
        ia4Var.c(k8h.class, jog.a);
        ia4Var.c(v9h.class, upg.a);
        ia4Var.c(y9h.class, aqg.a);
        ia4Var.c(fah.class, mqg.a);
        ia4Var.c(bah.class, gqg.a);
        ia4Var.c(n6h.class, wlg.a);
        ia4Var.c(iah.class, rqg.a);
        ia4Var.c(lah.class, vqg.a);
        ia4Var.c(oah.class, zqg.a);
        ia4Var.c(sah.class, frg.a);
        ia4Var.c(kbh.class, dsg.a);
        ia4Var.c(hbh.class, isg.a);
        ia4Var.c(r9h.class, apg.a);
        ia4Var.c(g4h.class, qjg.a);
        ia4Var.c(k9h.class, ipg.a);
        ia4Var.c(g9h.class, epg.a);
        ia4Var.c(o9h.class, npg.a);
        ia4Var.c(gch.class, btg.a);
        ia4Var.c(gdh.class, vvg.a);
        ia4Var.c(pxg.class, tbg.a);
        ia4Var.c(hxg.class, ebg.a);
        ia4Var.c(dxg.class, xag.a);
        ia4Var.c(lxg.class, kbg.a);
        ia4Var.c(wxg.class, ecg.a);
        ia4Var.c(uxg.class, ybg.a);
        ia4Var.c(ayg.class, kcg.a);
        ia4Var.c(dyg.class, pcg.a);
        ia4Var.c(xyg.class, wdg.a);
        ia4Var.c(fzg.class, beg.a);
        ia4Var.c(izg.class, feg.a);
        ia4Var.c(x3g.class, h9g.a);
        ia4Var.c(e4g.class, s9g.a);
        ia4Var.c(a4g.class, m9g.a);
        ia4Var.c(p3h.class, ejg.a);
        ia4Var.c(x0h.class, agg.a);
        ia4Var.c(w9.class, o4g.a);
        ia4Var.c(wxf.class, v4g.a);
        ia4Var.c(n1h.class, kgg.a);
        ia4Var.c(kyf.class, n5g.a);
        ia4Var.c(fyf.class, t5g.a);
        ia4Var.c(j0g.class, t6g.a);
        ia4Var.c(b0g.class, z6g.a);
        ia4Var.c(uyf.class, z5g.a);
        ia4Var.c(pyf.class, g6g.a);
        ia4Var.c(k1g.class, e7g.a);
        ia4Var.c(y0g.class, i7g.a);
        ia4Var.c(x1g.class, n7g.a);
        ia4Var.c(r1g.class, r7g.a);
        ia4Var.c(s3g.class, a9g.a);
        ia4Var.c(m3g.class, e9g.a);
        ia4Var.c(h2g.class, w7g.a);
        ia4Var.c(d2g.class, b8g.a);
        ia4Var.c(s2g.class, g8g.a);
        ia4Var.c(o2g.class, k8g.a);
        ia4Var.c(zdh.class, eug.a);
        ia4Var.c(idh.class, fgg.a);
        ia4Var.c(rdh.class, olg.a);
        ia4Var.c(pdh.class, jlg.a);
        ia4Var.c(kdh.class, ihg.a);
        ia4Var.c(wdh.class, xtg.a);
        ia4Var.c(udh.class, utg.a);
        ia4Var.c(deh.class, kug.a);
        ia4Var.c(ndh.class, sig.a);
        ia4Var.c(leh.class, ewg.a);
        ia4Var.c(ieh.class, jwg.a);
        ia4Var.c(feh.class, bwg.a);
        ia4Var.c(mch.class, oug.a);
        ia4Var.c(j3h.class, yig.a);
        ia4Var.c(l4h.class, ujg.a);
        ia4Var.c(xwg.class, iag.a);
        ia4Var.c(r2h.class, fig.a);
        ia4Var.c(c4h.class, jjg.a);
        ia4Var.c(r1h.class, pgg.a);
        ia4Var.c(j6h.class, dlg.a);
        ia4Var.c(e6h.class, ykg.a);
        ia4Var.c(qxf.class, k4g.a);
        ia4Var.c(adh.class, ivg.a);
        ia4Var.c(fdh.class, rvg.a);
        ia4Var.c(cdh.class, nvg.a);
        ia4Var.c(swg.class, v9g.a);
        ia4Var.c(xzg.class, ueg.a);
        ia4Var.c(tzg.class, qeg.a);
        ia4Var.c(nzg.class, meg.a);
        ia4Var.c(z6h.class, nmg.a);
        ia4Var.c(xwb.class, dng.a);
        ia4Var.c(d7h.class, tmg.a);
        ia4Var.c(xzf.class, k6g.a);
        ia4Var.c(rzf.class, o6g.a);
        ia4Var.c(vah.class, krg.a);
        ia4Var.c(gbh.class, zrg.a);
        ia4Var.c(zah.class, prg.a);
        ia4Var.c(dbh.class, urg.a);
        ia4Var.c(f3g.class, p8g.a);
        ia4Var.c(z2g.class, t8g.a);
        ia4Var.c(rch.class, xug.a);
        ia4Var.c(och.class, sug.a);
    }

    @Override // pf2
    public final boolean d0() {
        return false;
    }

    public final int e(int i) {
        return i == 7 ? 6 : 3;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final int getInstallMapsString() {
        return 2131748838;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final String getMapsAppPackageName() {
        return "com.google.android.apps.maps";
    }

    @Override // z50
    public final void h(ShortBuffer shortBuffer, int i, ShortBuffer shortBuffer2, int i2) {
        int min = Math.min(shortBuffer.remaining() / 2, shortBuffer2.remaining());
        for (int i3 = 0; i3 < min; i3++) {
            shortBuffer2.put(l(shortBuffer.get(), shortBuffer.get()));
        }
    }

    @Override // pf2
    public final boolean h1(wf2 wf2Var, q9c q9cVar, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean i() {
        return true;
    }

    @Override // pf2
    public final boolean i1() {
        return false;
    }

    @Override // pf2
    public final boolean i2(int i) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final void initializeMaps(Context context) {
        synchronized (my6.class) {
            my6.a(context);
        }
    }

    @Override // pf2
    public final /* synthetic */ boolean j1(vh7 vh7Var) {
        return xr1.a(vh7Var);
    }

    @Override // pf2
    public final boolean j2(wf2 wf2Var, vh7 vh7Var) {
        return false;
    }

    @Override // z50
    public final int k(int i, int i2, int i3) {
        return i / 2;
    }

    @Override // pf2
    public final boolean k0(wf2 wf2Var, boolean z) {
        return false;
    }

    @Override // pf2
    public final boolean k1(wf2 wf2Var, int i) {
        return false;
    }

    @Override // pf2
    public final rpd l2() {
        return null;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final yv5 loadRawResourceStyle(Context context, int i) {
        InputStream openRawResource = context.getResources().openRawResource(i);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                try {
                    int read = openRawResource.read(bArr, 0, 1024);
                    if (read == -1) {
                        cxg.a(openRawResource);
                        cxg.a(byteArrayOutputStream);
                        dy6 dy6Var = new dy6(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
                        nc5 nc5Var = new nc5();
                        nc5Var.a = dy6Var;
                        return nc5Var;
                    }
                    byteArrayOutputStream.write(bArr, 0, read);
                } catch (Throwable th) {
                    cxg.a(openRawResource);
                    cxg.a(byteArrayOutputStream);
                    throw th;
                }
            }
        } catch (IOException e2) {
            throw new Resources.NotFoundException("Failed to read resource " + i + ": " + e2.toString());
        }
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
    public final Object m(List list, oc3 oc3Var, q13 q13Var) {
        tb3 tb3Var;
        int i;
        List list2;
        Iterator it;
        zp9 zp9Var;
        Throwable th;
        if (q13Var instanceof tb3) {
            tb3Var = (tb3) q13Var;
            int i2 = tb3Var.e;
            if ((i2 & TLObject.FLAG_31) != 0) {
                tb3Var.e = i2 - TLObject.FLAG_31;
                Object obj = tb3Var.c;
                i = tb3Var.e;
                Object obj2 = l23.a;
                if (i != 0) {
                    q5h.b(obj);
                    ArrayList arrayList = new ArrayList();
                    vb3 vb3Var = new vb3(list, arrayList, null);
                    tb3Var.a = arrayList;
                    tb3Var.e = 1;
                    if (oc3Var.a(vb3Var, tb3Var) != obj2) {
                        list2 = arrayList;
                    }
                    return obj2;
                }
                if (i != 1) {
                    if (i != 2) {
                        dld.b("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = tb3Var.b;
                    zp9Var = (zp9) tb3Var.a;
                    try {
                        q5h.b(obj);
                    } catch (Throwable th2) {
                        Object obj3 = zp9Var.a;
                        if (obj3 == null) {
                            zp9Var.a = th2;
                        } else {
                            qsg.a((Throwable) obj3, th2);
                        }
                    }
                    while (it.hasNext()) {
                        w05 w05Var = (w05) it.next();
                        tb3Var.a = zp9Var;
                        tb3Var.b = it;
                        tb3Var.e = 2;
                        if (w05Var.invoke(tb3Var) == obj2) {
                            return obj2;
                        }
                    }
                    th = (Throwable) zp9Var.a;
                    if (th == null) {
                        return rde.a;
                    }
                    throw th;
                }
                list2 = (List) tb3Var.a;
                q5h.b(obj);
                zp9 zp9Var2 = new zp9();
                it = list2.iterator();
                zp9Var = zp9Var2;
                while (it.hasNext()) {
                }
                th = (Throwable) zp9Var.a;
                if (th == null) {
                }
            }
        }
        tb3Var = new tb3(this, q13Var);
        Object obj4 = tb3Var.c;
        i = tb3Var.e;
        Object obj22 = l23.a;
        if (i != 0) {
        }
        zp9 zp9Var22 = new zp9();
        it = list2.iterator();
        zp9Var = zp9Var22;
        while (it.hasNext()) {
        }
        th = (Throwable) zp9Var.a;
        if (th == null) {
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final uv5 newCameraUpdateLatLng(cw5 cw5Var) {
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        try {
            inf infVar = z2g.a;
            g4h.i(infVar, "CameraUpdateFactory is not initialized");
            Parcel R = infVar.R();
            qsf.b(R, latLng);
            Parcel Q = infVar.Q(R, 8);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new ic5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            yaf.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final uv5 newCameraUpdateLatLngBounds(wv5 wv5Var, int i) {
        LatLngBounds latLngBounds = ((jc5) wv5Var).a;
        try {
            inf infVar = z2g.a;
            g4h.i(infVar, "CameraUpdateFactory is not initialized");
            Parcel R = infVar.R();
            qsf.b(R, latLngBounds);
            R.writeInt(i);
            Parcel Q = infVar.Q(R, 10);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new ic5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            yaf.j(e2);
            return null;
        }
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final uv5 newCameraUpdateLatLngZoom(cw5 cw5Var, float f2) {
        LatLng latLng = new LatLng(cw5Var.a, cw5Var.b);
        try {
            inf infVar = z2g.a;
            g4h.i(infVar, "CameraUpdateFactory is not initialized");
            Parcel R = infVar.R();
            qsf.b(R, latLng);
            R.writeFloat(f2);
            Parcel Q = infVar.Q(R, 9);
            cx5 T = v68.T(Q.readStrongBinder());
            Q.recycle();
            return new ic5(new mm0(T, (byte) 1));
        } catch (RemoteException e2) {
            yaf.j(e2);
            return null;
        }
    }

    @Override // aoe
    public final xne o(Class cls, x63 x63Var) {
        x63Var.getClass();
        return new mba();
    }

    @Override // pf2
    public final boolean o0(wf2 wf2Var, TLRPC.Chat chat) {
        return false;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final vv5 onCreateCircleOptions() {
        bl3 bl3Var = new bl3((byte) 9, false);
        hm2 hm2Var = new hm2();
        hm2Var.a = null;
        hm2Var.b = 0.0d;
        hm2Var.c = 10.0f;
        hm2Var.d = -16777216;
        hm2Var.e = 0;
        hm2Var.f = 0.0f;
        hm2Var.h = true;
        hm2Var.n = false;
        hm2Var.r = null;
        bl3Var.b = hm2Var;
        return bl3Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final xv5 onCreateLatLngBoundsBuilder() {
        zo4 zo4Var = new zo4((byte) 6, false);
        lc6 lc6Var = new lc6((byte) 0);
        lc6Var.b = Double.POSITIVE_INFINITY;
        lc6Var.c = Double.NEGATIVE_INFINITY;
        lc6Var.d = Double.NaN;
        lc6Var.e = Double.NaN;
        zo4Var.b = lc6Var;
        return zo4Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final zv5 onCreateMapView(Context context) {
        jq2 jq2Var = new jq2((byte) 8, false);
        jq2Var.b = new pga(jq2Var, context);
        return jq2Var;
    }

    @Override // org.telegram.messenger.IMapsProvider
    public final aw5 onCreateMarkerOptions() {
        hk3 hk3Var = new hk3((byte) 13, false);
        wy6 wy6Var = new wy6();
        wy6Var.e = 0.5f;
        wy6Var.f = 1.0f;
        wy6Var.n = true;
        wy6Var.r = false;
        wy6Var.s = 0.0f;
        wy6Var.w = 0.5f;
        wy6Var.x = 0.0f;
        wy6Var.y = 1.0f;
        hk3Var.b = wy6Var;
        return hk3Var;
    }

    @Override // pf2
    public final boolean r0(wf2 wf2Var, TLRPC.PollAnswer pollAnswer) {
        return false;
    }

    @Override // aoe
    public final /* synthetic */ xne s(sm2 sm2Var, x63 x63Var) {
        return ayb.a(this, sm2Var, x63Var);
    }

    @Override // pf2
    public final String u(long j) {
        return null;
    }

    @Override // pf2
    public final boolean u0(wf2 wf2Var) {
        return false;
    }

    @Override // pf2
    public final int v0() {
        return 0;
    }

    @Override // pf2
    public final void v1(wf2 wf2Var, TLRPC.WebPage webPage, String str, boolean z) {
        g31.u(wf2Var.getContext(), str);
    }

    @Override // pf2
    public final boolean x1() {
        return false;
    }

    @Override // pf2
    public final boolean y0(long j) {
        return false;
    }

    @Override // pf2
    public final void A1() {
    }

    @Override // pf2
    public final void S0() {
    }

    @Override // pf2
    public final void d2() {
    }

    @Override // kde
    public final void g() {
    }

    @Override // pf2
    public final void j() {
    }

    @Override // pf2
    public final void k2() {
    }

    @Override // pf2
    public final void q0() {
    }

    @Override // pf2
    public final void r() {
    }

    @Override // pf2
    public final void B(wf2 wf2Var) {
    }

    @Override // pf2
    public final void D0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void F(wf2 wf2Var) {
    }

    @Override // pf2
    public final void H1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void J1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void L0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P(wf2 wf2Var) {
    }

    @Override // pf2
    public final void P1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Q0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void R(wf2 wf2Var) {
    }

    @Override // pf2
    public final void T0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void U(vh7 vh7Var) {
    }

    @Override // pf2
    public final void W0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void Z(int i) {
    }

    @Override // pf2
    public final void Z0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void e0(vh7 vh7Var) {
    }

    @Override // pf2
    public final void e2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void f0(String str) {
    }

    @Override // pf2
    public final void g1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void i0(wf2 wf2Var) {
    }

    @Override // pf2
    public final void m1(sh7 sh7Var) {
    }

    @Override // pf2
    public final void m2(wf2 wf2Var) {
    }

    @Override // pf2
    public final void n(wf2 wf2Var) {
    }

    @Override // pf2
    public final void w1(wf2 wf2Var) {
    }

    @Override // pf2
    public final void B0(wf2 wf2Var, boolean z) {
    }

    @Override // pf2
    public final void I0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void L1(String str, String str2) {
    }

    @Override // pf2
    public final void V(wf2 wf2Var, TLRPC.MessageExtendedMedia messageExtendedMedia) {
    }

    @Override // pf2
    public final void V1(wf2 wf2Var, TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
    }

    @Override // pf2
    public final void W(wf2 wf2Var, vc8 vc8Var) {
    }

    @Override // pf2
    public final void g0(wf2 wf2Var, int i) {
    }

    @Override // pf2
    public final void l0(wf2 wf2Var, TL_keyboard.KeyboardButtonProto keyboardButtonProto) {
    }

    @Override // pf2
    public final void l1(wf2 wf2Var, boolean z) {
    }

    @Override // pf2
    public final void r1(wf2 wf2Var, int i) {
    }

    @Override // pf2
    public final void t0(wf2 wf2Var, long j) {
    }

    @Override // pf2
    public final void y1(wf2 wf2Var, ct0 ct0Var) {
    }

    @Override // pf2
    public final void E(wf2 wf2Var, TLRPC.Document document, RectF rectF) {
    }

    @Override // pf2
    public final void F1(wf2 wf2Var, TLObject tLObject, boolean z) {
    }

    @Override // pf2
    public final void K(wf2 wf2Var, CharacterStyle characterStyle, boolean z) {
    }

    @Override // pf2
    public final void M0(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void c2(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void f1(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void h2(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void n0(wf2 wf2Var, int i, int i2) {
    }

    @Override // pf2
    public final void s1(wf2 wf2Var, boolean z, boolean z2) {
    }

    @Override // pf2
    public final void w(wf2 wf2Var, float f2, float f3) {
    }

    @Override // pf2
    public final void A(wf2 wf2Var, TLRPC.User user, TLRPC.Document document, String str) {
    }

    @Override // pf2
    public final void X(wf2 wf2Var, TLRPC.User user, float f2, float f3) {
    }

    @Override // pf2
    public final void p0(wf2 wf2Var, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void q(wf2 wf2Var, TLRPC.PollAnswer pollAnswer, TLRPC.MessageMedia messageMedia, int i) {
    }

    @Override // pf2
    public final void H(wf2 wf2Var, int i, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void U0(wf2 wf2Var, TLRPC.ReactionCount reactionCount, boolean z, float f2, float f3) {
    }

    @Override // pf2
    public final void b1(wf2 wf2Var, ArrayList arrayList, int i, int i2, int i3) {
    }

    @Override // pf2
    public final void U1(wf2 wf2Var, TLRPC.Chat chat, int i, float f2, float f3, boolean z) {
    }

    @Override // pf2
    public final void u1(vh7 vh7Var, String str, String str2, String str3, String str4, int i, int i2) {
    }
}

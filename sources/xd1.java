// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.SparseArray;
import android.widget.FrameLayout;
import j$.util.Objects;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class xd1 {
    public final Object a;
    public boolean b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public xd1(Context context, xn2 xn2Var, g55 g55Var, mef mefVar, Executor executor, pg3 pg3Var, boolean z, boolean z2, boolean z3) {
        this.a = context;
        this.c = xn2Var;
        this.d = g55Var;
        this.e = mefVar;
        this.g = executor;
        this.f = pg3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.b = z2;
        dx5 dx5Var = new dx5(new wb4(g55Var, mefVar, z, z2));
        sparseArray.put(1, dx5Var);
        sparseArray.put(4, dx5Var);
        sparseArray.put(2, new dx5(new zl0(g55Var, mefVar, z3)));
        sparseArray.put(3, new dx5(new lie(g55Var, mefVar)));
    }

    public static ih6 a(w88 w88Var, long j, long j2) {
        hh6 hh6Var = new hh6(w88Var.a, w88Var.b, j);
        vbb vbbVar = w88Var.d;
        hh6Var.d = vbbVar.c;
        hh6Var.e = vbbVar.d;
        hh6Var.f = j2;
        hh6Var.g = vbbVar.b;
        return new ih6(hh6Var);
    }

    public final void b() {
        this.i = null;
        o41 o41Var = (o41) this.j;
        if (o41Var != null) {
            o41Var.b();
            this.j = null;
        }
    }

    public final void c() {
        wyh.q(this.b);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        zd3 zd3Var = (zd3) this.f;
        zd3Var.getClass();
        jn5 jn5Var = (jn5) zd3Var.b;
        wyh.q(jn5Var.k);
        String str = jn5Var.l;
        String valueOf = String.valueOf(jn5Var.c.b());
        seh.a("_HLS_pathway", str);
        seh.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(lj9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        w88 w88Var = new w88(((t15) this.a).createDataSource(), new o93(build, 1, null, map, 0L, -1L, null, 0), 8, new yji((byte) 27));
        d57 d57Var = (d57) this.j;
        d57Var.getClass();
        d57Var.q0(w88Var, (h39) this.c, 0);
    }

    public final void d() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            dx5 dx5Var = (dx5) sparseArray.get(sparseArray.keyAt(i));
            if (!dx5Var.d) {
                dx5Var.d = true;
                dx5Var.a.l();
                nf3 nf3Var = dx5Var.b;
                if (nf3Var != null) {
                    nf3Var.release();
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(int i, kw4 kw4Var) {
        int i2;
        int i3;
        String glGetString;
        nf3 nf3Var;
        nf3 nf3Var2;
        f51 f51Var;
        ((m55) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = lbf.a;
        wyh.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            f51 f51Var2 = ((dx5) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (f51Var2 != null) {
                f51Var2.b = false;
            }
        }
        dx5 dx5Var = (dx5) sparseArray.get(i);
        xn2 xn2Var = kw4Var.a.L;
        xn2Var.getClass();
        int i5 = xn2Var.c;
        xn2 xn2Var2 = (xn2) this.c;
        Context context = (Context) this.a;
        if (i != 1) {
            if (i == 2 || i == 3) {
                gj9 gj9Var = nf3.w;
                wyh.q(i5 != 2 || i == 2);
                boolean h = xn2.h(xn2Var);
                boolean z = i == 2 && xn2Var2.a == 6;
                fg0 k = nf3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    wyh.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(xn2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                yr4 yr4Var = fv5.b;
                gj9 gj9Var2 = gj9.e;
                if (i == 2) {
                    gj9Var2 = fv5.u(new mf3());
                }
                nf3Var = nf3.l(k, xn2Var, xn2Var2, gj9Var2);
                Executor executor = (Executor) this.g;
                pg3 pg3Var = (pg3) this.f;
                nf3Var.e = executor;
                nf3Var.d = pg3Var;
                ws2 ws2Var = dx5Var.a;
                nf3Var2 = dx5Var.b;
                if (nf3Var2 != null) {
                    nf3Var2.release();
                }
                dx5Var.b = nf3Var;
                ws2Var.q(nf3Var);
                nf3Var.g(ws2Var);
                g55 g55Var = (g55) this.d;
                nf3 nf3Var3 = dx5Var.b;
                nf3Var3.getClass();
                f51 f51Var3 = new f51(g55Var, nf3Var3, (m55) this.i, (mef) this.e);
                dx5Var.c = f51Var3;
                nf3 nf3Var4 = dx5Var.b;
                nf3Var4.getClass();
                nf3Var4.c = f51Var3;
                f51Var = dx5Var.c;
                if (f51Var != null) {
                    f51Var.b = true;
                }
                m55 m55Var = (m55) this.i;
                f51Var.getClass();
                m55Var.g(f51Var);
                ws2 ws2Var2 = dx5Var.a;
                this.j = ws2Var2;
                ws2Var2.n(kw4Var, i != 4);
            }
            if (i != 4) {
                throw new hef(mob.j(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.b;
        gj9 gj9Var3 = nf3.w;
        boolean h2 = xn2.h(xn2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        fg0 k2 = nf3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = agg.p();
                    EGLContext h3 = agg.h(EGL14.EGL_NO_CONTEXT, p, 2, agg.a);
                    agg.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    agg.k(h3, p);
                } catch (p55 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", xn2Var.b == 1 ? nf3.x : nf3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(xn2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new hef("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        yr4 yr4Var2 = fv5.b;
        nf3Var = nf3.l(k2, xn2Var, xn2Var2, gj9.e);
        Executor executor2 = (Executor) this.g;
        pg3 pg3Var2 = (pg3) this.f;
        nf3Var.e = executor2;
        nf3Var.d = pg3Var2;
        ws2 ws2Var3 = dx5Var.a;
        nf3Var2 = dx5Var.b;
        if (nf3Var2 != null) {
        }
        dx5Var.b = nf3Var;
        ws2Var3.q(nf3Var);
        nf3Var.g(ws2Var3);
        g55 g55Var2 = (g55) this.d;
        nf3 nf3Var32 = dx5Var.b;
        nf3Var32.getClass();
        f51 f51Var32 = new f51(g55Var2, nf3Var32, (m55) this.i, (mef) this.e);
        dx5Var.c = f51Var32;
        nf3 nf3Var42 = dx5Var.b;
        nf3Var42.getClass();
        nf3Var42.c = f51Var32;
        f51Var = dx5Var.c;
        if (f51Var != null) {
        }
        m55 m55Var2 = (m55) this.i;
        f51Var.getClass();
        m55Var2.g(f51Var);
        ws2 ws2Var22 = dx5Var.a;
        this.j = ws2Var22;
        ws2Var22.n(kw4Var, i != 4);
    }

    public final void f(long j, long j2, boolean z) {
        ule uleVar = (ule) this.e;
        Context context = (Context) this.a;
        if (!z) {
            b();
            return;
        }
        boolean z2 = ((i41) this.i) == null;
        if (z2) {
            i41 i41Var = new i41(context, uleVar);
            this.i = i41Var;
            i41Var.a.setAutoRepeat(true);
            ((i41) this.i).a.f(R.raw.download_progress, 32, 32, null);
            ((i41) this.i).a.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            i41 i41Var2 = (i41) this.i;
            String str = (String) this.g;
            if (str == null) {
                str = fj6.a0(null, null, 2131744128, (String) this.f);
            }
            i41Var2.setMultilineTitle(str);
            i41 i41Var3 = (i41) this.i;
            m41 m41Var = new m41(uleVar, context, true);
            m41Var.b = new nt0(this, (byte) 25);
            i41Var3.setButton(m41Var);
            e eVar = (e) this.d;
            this.j = eVar != null ? o41.g(eVar, (i41) this.i, -1) : o41.f((FrameLayout) this.c, (i41) this.i, -1);
        }
        if (j2 > 0) {
            ((i41) this.i).c.c(fj6.a0(null, null, 2131744126, nm.j0(Math.min(j, j2), false, false), nm.j0(j2, false, false)), !z2, true);
        }
        if (z2) {
            ((o41) this.j).k(this.b);
        }
    }

    public xd1(e eVar, String str, Runnable runnable) {
        this.b = true;
        this.a = eVar.getContext();
        this.c = null;
        this.d = eVar;
        this.e = eVar.getResourceProvider();
        this.f = str;
        this.h = runnable;
    }

    public xd1(Context context, FrameLayout frameLayout, ule uleVar, String str, Runnable runnable) {
        this.b = true;
        this.a = context;
        this.c = frameLayout;
        this.d = null;
        this.e = uleVar;
        this.f = str;
        this.h = runnable;
    }

    public xd1(t15 t15Var) {
        this.a = t15Var;
        this.c = new h39(this, (byte) 17);
        this.d = new krb(new Handler(lbf.B(), null));
    }
}

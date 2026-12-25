// default package

import android.content.Context;
import android.net.Uri;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.GLES20;
import android.os.Handler;
import android.util.SparseArray;
import j$.util.Objects;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.Executor;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class w26 {
    public boolean a;
    public final Object b;
    public final Object c;
    public final Object d;
    public Object e;
    public Object f;
    public Object g;
    public Object h;
    public Object i;
    public Object j;

    public w26(Context context, rq2 rq2Var, l95 l95Var, ozc ozcVar, Executor executor, qj3 qj3Var, boolean z, boolean z2, boolean z3) {
        this.b = context;
        this.c = rq2Var;
        this.d = l95Var;
        this.e = ozcVar;
        this.g = executor;
        this.f = qj3Var;
        SparseArray sparseArray = new SparseArray();
        this.h = sparseArray;
        this.a = z2;
        v26 v26Var = new v26(new qf4(l95Var, ozcVar, z, z2));
        sparseArray.put(1, v26Var);
        sparseArray.put(4, v26Var);
        sparseArray.put(2, new v26(new ym0(l95Var, ozcVar, z3)));
        sparseArray.put(3, new v26(new s3c(l95Var, ozcVar)));
    }

    public static on6 a(de8 de8Var, long j, long j2) {
        nn6 nn6Var = new nn6(de8Var.a, de8Var.b, j);
        rkb rkbVar = de8Var.d;
        nn6Var.d = rkbVar.c;
        nn6Var.e = rkbVar.d;
        nn6Var.f = j2;
        nn6Var.g = rkbVar.b;
        return new on6(nn6Var);
    }

    public final void b() {
        tjf.q(this.a);
        Uri uri = (Uri) this.e;
        uri.getClass();
        Uri.Builder buildUpon = uri.buildUpon();
        sp4 sp4Var = (sp4) this.f;
        sp4Var.getClass();
        bt5 bt5Var = (bt5) sp4Var.b;
        tjf.q(bt5Var.k);
        String str = bt5Var.l;
        String valueOf = String.valueOf(bt5Var.c.b());
        fle.a("_HLS_pathway", str);
        fle.a("_HLS_throughput", valueOf);
        for (Map.Entry entry : new TreeMap(eq9.j(2, new Object[]{"_HLS_pathway", str, "_HLS_throughput", valueOf}, null)).entrySet()) {
            buildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
        }
        Map map = Collections.EMPTY_MAP;
        Uri build = buildUpon.build();
        build.getClass();
        de8 de8Var = new de8(((w55) this.b).createDataSource(), new qc3(build, 1, null, map, 0L, -1L, null, 0), 8, new mqf((byte) 27));
        ma7 ma7Var = (ma7) this.j;
        ma7Var.getClass();
        ma7Var.C0(de8Var, (ap8) this.c, 0);
    }

    public final void c() {
        SparseArray sparseArray = (SparseArray) this.h;
        for (int i = 0; i < sparseArray.size(); i++) {
            v26 v26Var = (v26) sparseArray.get(sparseArray.keyAt(i));
            if (!v26Var.d) {
                v26Var.d = true;
                v26Var.a.l();
                oi3 oi3Var = v26Var.b;
                if (oi3Var != null) {
                    oi3Var.release();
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
    public final void d(int i, n05 n05Var) {
        int i2;
        int i3;
        String glGetString;
        oi3 oi3Var;
        oi3 oi3Var2;
        l61 l61Var;
        ((r95) this.i).getClass();
        SparseArray sparseArray = (SparseArray) this.h;
        String str = swc.a;
        tjf.o(i, "Input type not registered: %s", sparseArray.indexOfKey(i) >= 0);
        for (int i4 = 0; i4 < sparseArray.size(); i4++) {
            l61 l61Var2 = ((v26) sparseArray.get(sparseArray.keyAt(i4))).c;
            if (l61Var2 != null) {
                l61Var2.b = false;
            }
        }
        v26 v26Var = (v26) sparseArray.get(i);
        rq2 rq2Var = n05Var.a.L;
        rq2Var.getClass();
        int i5 = rq2Var.c;
        rq2 rq2Var2 = (rq2) this.c;
        Context context = (Context) this.b;
        if (i != 1) {
            if (i == 2 || i == 3) {
                zp9 zp9Var = oi3.w;
                tjf.q(i5 != 2 || i == 2);
                boolean h = rq2.h(rq2Var);
                boolean z = i == 2 && rq2Var2.a == 6;
                bh0 k = oi3.k(context, (h || z) ? R.raw.vertex_shader_transformation_es3 : R.raw.vertex_shader_transformation_es2, z ? R.raw.fragment_shader_transformation_ultra_hdr_es3 : h ? R.raw.fragment_shader_transformation_hdr_internal_es3 : R.raw.fragment_shader_transformation_sdr_internal_es2);
                if (!z) {
                    tjf.f(h || i5 == 2 || i5 == 3);
                    k.i(i5, "uInputColorTransfer");
                }
                if (h) {
                    k.i(rq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
                }
                zv4 zv4Var = x06.b;
                zp9 zp9Var2 = zp9.e;
                if (i == 2) {
                    zp9Var2 = x06.u(new ni3());
                }
                oi3Var = oi3.l(k, rq2Var, rq2Var2, zp9Var2);
                Executor executor = (Executor) this.g;
                qj3 qj3Var = (qj3) this.f;
                oi3Var.e = executor;
                oi3Var.d = qj3Var;
                qv2 qv2Var = v26Var.a;
                oi3Var2 = v26Var.b;
                if (oi3Var2 != null) {
                    oi3Var2.release();
                }
                v26Var.b = oi3Var;
                qv2Var.q(oi3Var);
                oi3Var.g(qv2Var);
                l95 l95Var = (l95) this.d;
                oi3 oi3Var3 = v26Var.b;
                oi3Var3.getClass();
                l61 l61Var3 = new l61(l95Var, oi3Var3, (r95) this.i, (ozc) this.e);
                v26Var.c = l61Var3;
                oi3 oi3Var4 = v26Var.b;
                oi3Var4.getClass();
                oi3Var4.c = l61Var3;
                l61Var = v26Var.c;
                if (l61Var != null) {
                    l61Var.b = true;
                }
                r95 r95Var = (r95) this.i;
                l61Var.getClass();
                r95Var.g(l61Var);
                qv2 qv2Var2 = v26Var.a;
                this.j = qv2Var2;
                qv2Var2.n(n05Var, i != 4);
            }
            if (i != 4) {
                throw new jzc(bxb.i(i, "Unsupported input type "));
            }
        }
        boolean z2 = this.a;
        zp9 zp9Var3 = oi3.w;
        boolean h2 = rq2.h(rq2Var);
        if (h2) {
            i2 = R.raw.fragment_shader_transformation_external_yuv_es3;
            i3 = R.raw.vertex_shader_transformation_es3;
        } else {
            i2 = R.raw.fragment_shader_transformation_sdr_external_es2;
            i3 = R.raw.vertex_shader_transformation_es2;
        }
        bh0 k2 = oi3.k(context, i3, i2);
        if (h2) {
            if (Objects.equals(EGL14.eglGetCurrentContext(), EGL14.EGL_NO_CONTEXT)) {
                try {
                    EGLDisplay p = i1e.p();
                    EGLContext h3 = i1e.h(EGL14.EGL_NO_CONTEXT, p, 2, i1e.a);
                    i1e.i(h3, p);
                    glGetString = GLES20.glGetString(7939);
                    i1e.k(h3, p);
                } catch (u95 unused) {
                }
            } else {
                glGetString = GLES20.glGetString(7939);
            }
            if (glGetString != null && glGetString.contains("GL_EXT_YUV_target")) {
                k2.h("uYuvToRgbColorTransform", rq2Var.b == 1 ? oi3.x : oi3.y);
                k2.i(i5, "uInputColorTransfer");
                k2.i(rq2Var2.a != 6 ? 1 : 0, "uApplyHdrToSdrToneMapping");
            }
            throw new jzc("The EXT_YUV_target extension is required for HDR editing input.");
        }
        k2.b = z2;
        zv4 zv4Var2 = x06.b;
        oi3Var = oi3.l(k2, rq2Var, rq2Var2, zp9.e);
        Executor executor2 = (Executor) this.g;
        qj3 qj3Var2 = (qj3) this.f;
        oi3Var.e = executor2;
        oi3Var.d = qj3Var2;
        qv2 qv2Var3 = v26Var.a;
        oi3Var2 = v26Var.b;
        if (oi3Var2 != null) {
        }
        v26Var.b = oi3Var;
        qv2Var3.q(oi3Var);
        oi3Var.g(qv2Var3);
        l95 l95Var2 = (l95) this.d;
        oi3 oi3Var32 = v26Var.b;
        oi3Var32.getClass();
        l61 l61Var32 = new l61(l95Var2, oi3Var32, (r95) this.i, (ozc) this.e);
        v26Var.c = l61Var32;
        oi3 oi3Var42 = v26Var.b;
        oi3Var42.getClass();
        oi3Var42.c = l61Var32;
        l61Var = v26Var.c;
        if (l61Var != null) {
        }
        r95 r95Var2 = (r95) this.i;
        l61Var.getClass();
        r95Var2.g(l61Var);
        qv2 qv2Var22 = v26Var.a;
        this.j = qv2Var22;
        qv2Var22.n(n05Var, i != 4);
    }

    public w26(w55 w55Var) {
        this.b = w55Var;
        this.c = new ap8(this, (byte) 23);
        this.d = new a0c(new Handler(swc.B(), null));
    }
}

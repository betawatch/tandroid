// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xg5 implements js3 {
    public final boolean H;
    public boolean I;
    public gfc J;
    public String K;
    public final RadialProgress2 L;
    public int M;
    public final int N;
    public final int O;
    public int P;
    public ore Q;
    public boolean R;
    public int a;
    public int b;
    public int c;
    public int d;
    public final hc2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public xg5(hc2 hc2Var, z77 z77Var, gfc gfcVar, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.M = 4;
        this.O = 0;
        this.P = 0;
        this.e = hc2Var;
        this.y = z;
        this.H = false;
        if (gfcVar instanceof hfc) {
            mfc mfcVar = ((hfc) gfcVar).media;
            z2 = (mfcVar instanceof rfc) && z77.Y4(mfcVar.document);
            this.H = z2;
            i3 = (int) Math.max(1L, Math.round(z77.K0(mfcVar.document)));
            this.O = i3;
        } else if (gfcVar instanceof ifc) {
            ifc ifcVar = (ifc) gfcVar;
            z2 = (ifcVar.flags & 4) != 0;
            this.H = z2;
            i3 = ifcVar.video_duration;
            this.O = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.P = i3;
            this.Q = new ore(pm.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(hc2Var);
        this.f = imageReceiver;
        imageReceiver.r1 = null;
        this.n = i;
        this.r = i2;
        this.N = ls3.q(hc2Var.g6).k();
        c(gfcVar, z77Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(hc2Var, hc2Var.getResourcesProvider());
        this.L = radialProgress2;
        int a = a();
        this.M = a;
        radialProgress2.setIcon(a, false, false);
    }

    public final int a() {
        return (!this.H || this.I) ? 4 : 0;
    }

    public final void b(int i) {
        if (i != this.M) {
            this.M = i;
            this.L.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(gfc gfcVar, z77 z77Var) {
        boolean z;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (this.J == gfcVar) {
            return;
        }
        this.J = gfcVar;
        this.I = false;
        int i = this.n;
        int i2 = this.r;
        String p = of4.p(i, i2, "_");
        boolean z2 = gfcVar instanceof ifc;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.b0(tq5.f(((ifc) gfcVar).thumb, z77Var.k), p.concat("_b2"), null, null, z77Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            pm.h(colorMatrix, -0.1f);
            imageReceiver.r1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(gfcVar instanceof hfc)) {
            return;
        }
        boolean z3 = z77Var.k2;
        this.h = z3;
        if (z3) {
            p = p.concat("_b3");
        }
        imageReceiver.r1 = null;
        mfc mfcVar = ((hfc) gfcVar).media;
        this.x = z77.Y0(mfcVar);
        if (mfcVar instanceof fgc) {
            fgc fgcVar = (fgc) mfcVar;
            TLRPC.PhotoSize y = le4.y(fgcVar.photo.sizes, pm.b1(false), true, null, true);
            TLRPC.PhotoSize y2 = le4.y(fgcVar.photo.sizes, Math.min(i, i2) / 100, false, y, false);
            tq5 j = tq5.j(y, fgcVar.photo);
            tq5 j2 = tq5.j(y2, fgcVar.photo);
            String str = p;
            imageReceiver.X(j, str, j2, str, null, 0L, null, z77Var, 0);
            return;
        }
        if (!(mfcVar instanceof rfc)) {
            return;
        }
        rfc rfcVar = (rfc) mfcVar;
        boolean z4 = this.h;
        boolean z5 = this.H;
        boolean z6 = this.y;
        if (!z4 && !z6 && z5) {
            boolean z7 = oia.a;
            if (a3i.e(1024)) {
                z = true;
                this.I = z;
                if (z6 && z5 && (document2 = rfcVar.document) != null) {
                    TLRPC.PhotoSize y3 = le4.y(document2.thumbs, pm.b1(false), true, null, true);
                    TLRPC.PhotoSize y4 = le4.y(rfcVar.document.thumbs, Math.min(i, i2), false, y3, false);
                    tq5 c = tq5.c(rfcVar.document);
                    tq5 d = tq5.d(y3, rfcVar.document);
                    tq5 d2 = tq5.d(y4, rfcVar.document);
                    boolean z8 = this.I;
                    tq5 tq5Var = z8 ? c : null;
                    String str2 = p;
                    imageReceiver.W(tq5Var, p.concat(z8 ? "_g" : ""), d, str2, d2, str2, null, 0L, null, z77Var, 0);
                    return;
                }
                document = rfcVar.document;
                if (document == null) {
                    TLRPC.PhotoSize y5 = le4.y(document.thumbs, pm.b1(false), true, null, true);
                    TLRPC.PhotoSize y6 = le4.y(rfcVar.document.thumbs, Math.min(i, i2), false, y5, false);
                    tq5 d3 = tq5.d(y5, rfcVar.document);
                    tq5 d4 = tq5.d(y6, rfcVar.document);
                    String str3 = p;
                    imageReceiver.X(d3, str3, d4, str3, null, 0L, null, z77Var, 0);
                    return;
                }
                return;
            }
        }
        z = false;
        this.I = z;
        if (z6) {
        }
        document = rfcVar.document;
        if (document == null) {
        }
    }

    @Override // js3
    public final int getObserverTag() {
        return this.N;
    }

    @Override // js3
    public final void i(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.downloadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // js3
    public final void m(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.uploadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // js3
    public final void G(boolean z) {
    }

    @Override // js3
    public final void S(String str) {
    }
}

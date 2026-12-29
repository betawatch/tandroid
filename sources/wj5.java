// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class wj5 implements zt3 {
    public final boolean H;
    public boolean I;
    public whc J;
    public String K;
    public final RadialProgress2 L;
    public int M;
    public final int N;
    public final int O;
    public int P;
    public mie Q;
    public boolean R;
    public int a;
    public int b;
    public int c;
    public int d;
    public final pd2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public wj5(pd2 pd2Var, dc7 dc7Var, whc whcVar, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.M = 4;
        this.O = 0;
        this.P = 0;
        this.e = pd2Var;
        this.y = z;
        this.H = false;
        if (whcVar instanceof xhc) {
            TLRPC.MessageMedia messageMedia = ((xhc) whcVar).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && dc7.Y4(messageMedia.document);
            this.H = z2;
            i3 = (int) Math.max(1L, Math.round(dc7.K0(messageMedia.document)));
            this.O = i3;
        } else if (whcVar instanceof yhc) {
            yhc yhcVar = (yhc) whcVar;
            z2 = (yhcVar.flags & 4) != 0;
            this.H = z2;
            i3 = yhcVar.video_duration;
            this.O = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.P = i3;
            this.Q = new mie(nm.h0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(pd2Var);
        this.f = imageReceiver;
        imageReceiver.r1 = null;
        this.n = i;
        this.r = i2;
        this.N = bu3.q(pd2Var.g6).k();
        c(whcVar, dc7Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(pd2Var, pd2Var.getResourcesProvider());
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
    public final void c(whc whcVar, dc7 dc7Var) {
        boolean z;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (this.J == whcVar) {
            return;
        }
        this.J = whcVar;
        this.I = false;
        int i = this.n;
        int i2 = this.r;
        String o = sh4.o(i, i2, "_");
        boolean z2 = whcVar instanceof yhc;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.b0(au5.f(((yhc) whcVar).thumb, dc7Var.k), o.concat("_b2"), null, null, dc7Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            nm.h(colorMatrix, -0.1f);
            imageReceiver.r1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(whcVar instanceof xhc)) {
            return;
        }
        boolean z3 = dc7Var.k2;
        this.h = z3;
        if (z3) {
            o = o.concat("_b3");
        }
        imageReceiver.r1 = null;
        TLRPC.MessageMedia messageMedia = ((xhc) whcVar).media;
        this.x = dc7.Y0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize y = pg4.y(tL_messageMediaPhoto.photo.sizes, nm.b1(false), true, null, true);
            TLRPC.PhotoSize y2 = pg4.y(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, y, false);
            au5 i3 = au5.i(y, tL_messageMediaPhoto.photo);
            au5 i4 = au5.i(y2, tL_messageMediaPhoto.photo);
            String str = o;
            imageReceiver.X(i3, str, i4, str, null, 0L, null, dc7Var, 0);
            return;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
            return;
        }
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
        boolean z4 = this.h;
        boolean z5 = this.H;
        boolean z6 = this.y;
        if (!z4 && !z6 && z5) {
            boolean z7 = apa.a;
            if (tuh.e(1024)) {
                z = true;
                this.I = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize y3 = pg4.y(document2.thumbs, nm.b1(false), true, null, true);
                    TLRPC.PhotoSize y4 = pg4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y3, false);
                    au5 b = au5.b(tL_messageMediaDocument.document);
                    au5 c = au5.c(y3, tL_messageMediaDocument.document);
                    au5 c2 = au5.c(y4, tL_messageMediaDocument.document);
                    boolean z8 = this.I;
                    au5 au5Var = z8 ? b : null;
                    String str2 = o;
                    imageReceiver.W(au5Var, o.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, dc7Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize y5 = pg4.y(document.thumbs, nm.b1(false), true, null, true);
                    TLRPC.PhotoSize y6 = pg4.y(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, y5, false);
                    au5 c3 = au5.c(y5, tL_messageMediaDocument.document);
                    au5 c4 = au5.c(y6, tL_messageMediaDocument.document);
                    String str3 = o;
                    imageReceiver.X(c3, str3, c4, str3, null, 0L, null, dc7Var, 0);
                    return;
                }
                return;
            }
        }
        z = false;
        this.I = z;
        if (z6) {
        }
        document = tL_messageMediaDocument.document;
        if (document == null) {
        }
    }

    @Override // zt3
    public final int getObserverTag() {
        return this.N;
    }

    @Override // zt3
    public final void j(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.downloadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // zt3
    public final void n(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.J.uploadProgress = min;
        this.L.n(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // zt3
    public final void H(boolean z) {
    }

    @Override // zt3
    public final void T(String str) {
    }
}

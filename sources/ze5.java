// default package

import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Path;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.Components.RadialProgress2;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ze5 implements qr3 {
    public final boolean E;
    public boolean F;
    public TLRPC.MessageExtendedMedia G;
    public String H;
    public final RadialProgress2 I;
    public int J;
    public final int K;
    public final int L;
    public int M;
    public qnb N;
    public boolean O;
    public int a;
    public int b;
    public int c;
    public int d;
    public final bd2 e;
    public final ImageReceiver f;
    public boolean h;
    public final int n;
    public final int r;
    public final float[] s = new float[8];
    public final Path w = new Path();
    public String x;
    public final boolean y;

    public ze5(bd2 bd2Var, s67 s67Var, TLRPC.MessageExtendedMedia messageExtendedMedia, boolean z, int i, int i2) {
        int i3;
        boolean z2;
        this.J = 4;
        this.L = 0;
        this.M = 0;
        this.e = bd2Var;
        this.y = z;
        this.E = false;
        if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia) {
            TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
            z2 = (messageMedia instanceof TLRPC.TL_messageMediaDocument) && s67.J4(messageMedia.document);
            this.E = z2;
            i3 = (int) Math.max(1L, Math.round(s67.H0(messageMedia.document)));
            this.L = i3;
        } else if (messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview) {
            TLRPC.TL_messageExtendedMediaPreview tL_messageExtendedMediaPreview = (TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia;
            z2 = (tL_messageExtendedMediaPreview.flags & 4) != 0;
            this.E = z2;
            i3 = tL_messageExtendedMediaPreview.video_duration;
            this.L = i3;
        } else {
            i3 = 0;
            z2 = false;
        }
        if (z2) {
            this.M = i3;
            this.N = new qnb(hm.g0(i3, true, false), 12.0f, null);
        }
        ImageReceiver imageReceiver = new ImageReceiver(bd2Var);
        this.f = imageReceiver;
        imageReceiver.p1 = null;
        this.n = i;
        this.r = i2;
        this.K = sr3.q(bd2Var.a6).k();
        c(messageExtendedMedia, s67Var);
        RadialProgress2 radialProgress2 = new RadialProgress2(bd2Var, bd2Var.getResourcesProvider());
        this.I = radialProgress2;
        int a = a();
        this.J = a;
        radialProgress2.setIcon(a, false, false);
    }

    public final int a() {
        return (!this.E || this.F) ? 4 : 0;
    }

    public final void b(int i) {
        if (i != this.J) {
            this.J = i;
            this.I.setIcon(i, true, true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(TLRPC.MessageExtendedMedia messageExtendedMedia, s67 s67Var) {
        boolean z;
        TLRPC.Document document;
        TLRPC.Document document2;
        if (this.G == messageExtendedMedia) {
            return;
        }
        this.G = messageExtendedMedia;
        this.F = false;
        int i = this.n;
        int i2 = this.r;
        String m = te4.m(i, i2, "_");
        boolean z2 = messageExtendedMedia instanceof TLRPC.TL_messageExtendedMediaPreview;
        ImageReceiver imageReceiver = this.f;
        if (z2) {
            this.h = true;
            this.x = null;
            imageReceiver.d0(ep5.f(((TLRPC.TL_messageExtendedMediaPreview) messageExtendedMedia).thumb, s67Var.k), m.concat("_b2"), null, null, s67Var, 0);
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(1.4f);
            hm.h(colorMatrix, -0.1f);
            imageReceiver.p1 = new ColorMatrixColorFilter(colorMatrix);
            return;
        }
        if (!(messageExtendedMedia instanceof TLRPC.TL_messageExtendedMedia)) {
            return;
        }
        boolean z3 = s67Var.j2;
        this.h = z3;
        if (z3) {
            m = m.concat("_b3");
        }
        imageReceiver.p1 = null;
        TLRPC.MessageMedia messageMedia = ((TLRPC.TL_messageExtendedMedia) messageExtendedMedia).media;
        this.x = s67.U0(messageMedia);
        if (messageMedia instanceof TLRPC.TL_messageMediaPhoto) {
            TLRPC.TL_messageMediaPhoto tL_messageMediaPhoto = (TLRPC.TL_messageMediaPhoto) messageMedia;
            TLRPC.PhotoSize w = ad4.w(tL_messageMediaPhoto.photo.sizes, hm.Y0(false), true, null, true);
            TLRPC.PhotoSize w2 = ad4.w(tL_messageMediaPhoto.photo.sizes, Math.min(i, i2) / 100, false, w, false);
            ep5 i3 = ep5.i(w, tL_messageMediaPhoto.photo);
            ep5 i4 = ep5.i(w2, tL_messageMediaPhoto.photo);
            String str = m;
            imageReceiver.Z(i3, str, i4, str, null, 0L, null, s67Var, 0);
            return;
        }
        if (!(messageMedia instanceof TLRPC.TL_messageMediaDocument)) {
            return;
        }
        TLRPC.TL_messageMediaDocument tL_messageMediaDocument = (TLRPC.TL_messageMediaDocument) messageMedia;
        boolean z4 = this.h;
        boolean z5 = this.E;
        boolean z6 = this.y;
        if (!z4 && !z6 && z5) {
            boolean z7 = rha.a;
            if (ga6.e(1024)) {
                z = true;
                this.F = z;
                if (z6 && z5 && (document2 = tL_messageMediaDocument.document) != null) {
                    TLRPC.PhotoSize w3 = ad4.w(document2.thumbs, hm.Y0(false), true, null, true);
                    TLRPC.PhotoSize w4 = ad4.w(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, w3, false);
                    ep5 b = ep5.b(tL_messageMediaDocument.document);
                    ep5 c = ep5.c(w3, tL_messageMediaDocument.document);
                    ep5 c2 = ep5.c(w4, tL_messageMediaDocument.document);
                    boolean z8 = this.F;
                    ep5 ep5Var = z8 ? b : null;
                    String str2 = m;
                    imageReceiver.Y(ep5Var, m.concat(z8 ? "_g" : ""), c, str2, c2, str2, null, 0L, null, s67Var, 0);
                    return;
                }
                document = tL_messageMediaDocument.document;
                if (document == null) {
                    TLRPC.PhotoSize w5 = ad4.w(document.thumbs, hm.Y0(false), true, null, true);
                    TLRPC.PhotoSize w6 = ad4.w(tL_messageMediaDocument.document.thumbs, Math.min(i, i2), false, w5, false);
                    ep5 c3 = ep5.c(w5, tL_messageMediaDocument.document);
                    ep5 c4 = ep5.c(w6, tL_messageMediaDocument.document);
                    String str3 = m;
                    imageReceiver.Z(c3, str3, c4, str3, null, 0L, null, s67Var, 0);
                    return;
                }
                return;
            }
        }
        z = false;
        this.F = z;
        if (z6) {
        }
        document = tL_messageMediaDocument.document;
        if (document == null) {
        }
    }

    @Override // qr3
    public final int getObserverTag() {
        return this.K;
    }

    @Override // qr3
    public final void h(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.downloadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : a());
        this.e.invalidate();
    }

    @Override // qr3
    public final void l(long j, long j2) {
        float min = j2 == 0 ? 0.0f : Math.min(1.0f, j / j2);
        this.G.uploadProgress = min;
        this.I.o(true, min);
        b(min < 1.0f ? 3 : this.y ? 6 : a());
        this.e.invalidate();
    }

    @Override // qr3
    public final void A(boolean z) {
    }

    @Override // qr3
    public final void N(String str) {
    }
}

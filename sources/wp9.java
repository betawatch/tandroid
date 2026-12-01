// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final class wp9 extends jp9 {
    public final TL_iv.pageBlockVideo t0;
    public final TLRPC.Document u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;
    public final boolean x0;
    public final boolean y0;

    public wp9(bq9 bq9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(bq9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.t0 = pageblockvideo;
        TLRPC.Document s = bq9Var.s(pageblockvideo.video_id);
        this.u0 = s;
        boolean J4 = z77.J4(s);
        this.y0 = J4;
        int i5 = 0;
        this.x0 = J4 || z77.s3(s, false);
        int i6 = 100;
        if (s != null) {
            this.v0 = ud4.x(s.thumbs, or7.q5, false, null, true);
            this.w0 = ud4.S(s.thumbs);
            while (true) {
                if (i5 >= this.u0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.u0.attributes.get(i5);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i3 = documentAttribute.w;
                    i2 = documentAttribute.h;
                    break;
                }
                i5++;
            }
            if (i3 <= 0 || i2 <= 0) {
                TLRPC.PhotoSize photoSize = this.v0;
                if (photoSize != null) {
                    int i7 = photoSize.w;
                    i6 = photoSize.h;
                    i4 = i7;
                } else {
                    i4 = 100;
                }
                int i8 = i6;
                i6 = i4;
                i2 = i8;
            } else {
                i6 = i3;
            }
        } else {
            this.v0 = null;
            this.w0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = gl.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.e0 = i9;
        this.f0 = max;
        n0();
    }

    @Override // jp9
    public final boolean j0() {
        if (this.y0) {
            boolean z = wja.a;
            return mb6.e(1024);
        }
        boolean z2 = wja.a;
        return mb6.e(2048);
    }

    @Override // jp9
    public final void k0(boolean z) {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        iq5 c = tL_photoStrippedSize != null ? iq5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.v0;
        iq5 c2 = photoSize != null ? iq5.c(photoSize, document) : null;
        ImageReceiver imageReceiver = this.a0;
        bq9 bq9Var = this.a;
        if (!z || !this.x0 || (!j0() && !this.o0)) {
            imageReceiver.Y(null, null, c2, null, c, "b1", null, document.size, "mp4", bq9Var.b, 1);
            return;
        }
        imageReceiver.u0 = true;
        imageReceiver.M(1);
        imageReceiver.Y(iq5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", bq9Var.b, 1);
    }

    @Override // jp9
    public final boolean l0() {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return false;
        }
        if (this.x0) {
            return j0() && sr3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // jp9
    public final boolean m0() {
        TLRPC.Document document = this.u0;
        if (document != null) {
            bq9 bq9Var = this.a;
            ud4.H(bq9Var.a);
            File J = ud4.J(document);
            ud4.H(bq9Var.a);
            File L = ud4.L(document, null, true, true);
            if ((J == null || !J.exists()) && (L == null || !L.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // jp9
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override // jp9
    public final String p0() {
        return ud4.s(null, this.u0);
    }

    @Override // jp9
    public final boolean q0() {
        return this.x0;
    }

    @Override // jp9
    public final boolean r0() {
        return this.y0;
    }

    @Override // jp9
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.t0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}

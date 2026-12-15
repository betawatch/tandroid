// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class xt9 extends kt9 {
    public final TL_iv.pageBlockVideo t0;
    public final TLRPC.Document u0;
    public final TLRPC.PhotoSize v0;
    public final TLRPC.TL_photoStrippedSize w0;
    public final boolean x0;
    public final boolean y0;

    public xt9(cu9 cu9Var, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(cu9Var, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.t0 = pageblockvideo;
        TLRPC.Document s = cu9Var.s(pageblockvideo.video_id);
        this.u0 = s;
        boolean M4 = ab7.M4(s);
        this.y0 = M4;
        int i5 = 0;
        this.x0 = M4 || ab7.u3(s, false);
        int i6 = 100;
        if (s != null) {
            this.v0 = wf4.x(s.thumbs, rv7.q5, false, null, true);
            this.w0 = wf4.S(s.thumbs);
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
        Point point = bm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.e0 = i9;
        this.f0 = max;
        n0();
    }

    @Override // kt9
    public final boolean j0() {
        if (this.y0) {
            boolean z = goa.a;
            return ye6.e(1024);
        }
        boolean z2 = goa.a;
        return ye6.e(2048);
    }

    @Override // kt9
    public final void k0(boolean z) {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.w0;
        st5 c = tL_photoStrippedSize != null ? st5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.v0;
        st5 c2 = photoSize != null ? st5.c(photoSize, document) : null;
        st5 b = st5.b(document);
        ImageReceiver imageReceiver = this.a0;
        imageReceiver.O = b;
        cu9 cu9Var = this.a;
        if (!z || !this.x0 || (!j0() && !this.o0)) {
            imageReceiver.Y(null, null, c2, null, c, "b1", null, document.size, "mp4", cu9Var.b, 1);
            return;
        }
        imageReceiver.u0 = true;
        imageReceiver.M(1);
        imageReceiver.Y(st5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", cu9Var.b, 1);
    }

    @Override // kt9
    public final boolean l0() {
        TLRPC.Document document = this.u0;
        if (document == null) {
            return false;
        }
        if (this.x0) {
            return j0() && kt3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // kt9
    public final boolean m0() {
        TLRPC.Document document = this.u0;
        if (document != null) {
            cu9 cu9Var = this.a;
            wf4.H(cu9Var.a);
            File K = wf4.K(document);
            wf4.H(cu9Var.a);
            File L = wf4.L(document, null, true, true);
            if ((K == null || !K.exists()) && (L == null || !L.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // kt9
    public final TL_iv.PageBlock o0() {
        return this.t0;
    }

    @Override // kt9
    public final String p0() {
        return wf4.s(null, this.u0);
    }

    @Override // kt9
    public final boolean q0() {
        return this.x0;
    }

    @Override // kt9
    public final boolean r0() {
        return this.y0;
    }

    @Override // kt9
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.t0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}

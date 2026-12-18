// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class y0a extends k0a {
    public final boolean A0;
    public final boolean B0;
    public final TL_iv.pageBlockVideo w0;
    public final TLRPC.Document x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public y0a(d1a d1aVar, Rect rect, int i, TL_iv.pageBlockVideo pageblockvideo, boolean z) {
        super(d1aVar, rect, i, z);
        int i2;
        int i3;
        int i4;
        this.w0 = pageblockvideo;
        TLRPC.Document s = d1aVar.s(pageblockvideo.video_id);
        this.x0 = s;
        boolean P4 = ug7.P4(s);
        this.B0 = P4;
        int i5 = 0;
        this.A0 = P4 || ug7.x3(s, false);
        int i6 = 100;
        if (s != null) {
            this.y0 = kj4.x(s.thumbs, v18.q5, false, null, true);
            this.z0 = kj4.S(s.thumbs);
            while (true) {
                if (i5 >= this.x0.attributes.size()) {
                    i2 = 100;
                    i3 = 100;
                    break;
                }
                TLRPC.DocumentAttribute documentAttribute = this.x0.attributes.get(i5);
                if (documentAttribute instanceof TLRPC.TL_documentAttributeVideo) {
                    i3 = documentAttribute.w;
                    i2 = documentAttribute.h;
                    break;
                }
                i5++;
            }
            if (i3 <= 0 || i2 <= 0) {
                TLRPC.PhotoSize photoSize = this.y0;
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
            this.y0 = null;
            this.z0 = null;
            i2 = 100;
        }
        int i9 = this.c;
        int max = (int) ((i9 / Math.max(1, i6)) * i2);
        Point point = cm.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i9 = (int) ((max2 / Math.max(1, i2)) * i6);
            max = max2;
        }
        this.h0 = i9;
        this.i0 = max;
        n0();
    }

    @Override // k0a
    public final boolean j0() {
        if (this.B0) {
            boolean z = hwa.a;
            return fk6.e(1024);
        }
        boolean z2 = hwa.a;
        return fk6.e(2048);
    }

    @Override // k0a
    public final void k0(boolean z) {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        qy5 c = tL_photoStrippedSize != null ? qy5.c(tL_photoStrippedSize, document) : null;
        TLRPC.PhotoSize photoSize = this.y0;
        qy5 c2 = photoSize != null ? qy5.c(photoSize, document) : null;
        qy5 b = qy5.b(document);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = b;
        d1a d1aVar = this.a;
        if (!z || !this.A0 || (!j0() && !this.r0)) {
            imageReceiver.X(null, null, c2, null, c, "b1", null, document.size, "mp4", d1aVar.b, 1);
            return;
        }
        imageReceiver.x0 = true;
        imageReceiver.L(1);
        imageReceiver.X(qy5.b(document), "g", c2, null, c, "b1", null, document.size, "mp4", d1aVar.b, 1);
    }

    @Override // k0a
    public final boolean l0() {
        TLRPC.Document document = this.x0;
        if (document == null) {
            return false;
        }
        if (this.A0) {
            return j0() && bw3.q(this.a.a).c(4, document.size);
        }
        return true;
    }

    @Override // k0a
    public final boolean m0() {
        TLRPC.Document document = this.x0;
        if (document != null) {
            d1a d1aVar = this.a;
            kj4.H(d1aVar.a);
            File K = kj4.K(document);
            kj4.H(d1aVar.a);
            File L = kj4.L(document, null, true, true);
            if ((K == null || !K.exists()) && (L == null || !L.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // k0a
    public final TL_iv.PageBlock o0() {
        return this.w0;
    }

    @Override // k0a
    public final String p0() {
        return kj4.s(null, this.x0);
    }

    @Override // k0a
    public final boolean q0() {
        return this.A0;
    }

    @Override // k0a
    public final boolean r0() {
        return this.B0;
    }

    @Override // k0a
    public final boolean s0() {
        TL_iv.pageBlockVideo pageblockvideo = this.w0;
        return pageblockvideo != null && pageblockvideo.spoiler;
    }
}

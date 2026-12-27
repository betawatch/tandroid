// default package

import android.graphics.Point;
import android.graphics.Rect;
import java.io.File;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class w0a extends v0a {
    public final TL_iv.pageBlockPhoto w0;
    public final TLRPC.Photo x0;
    public final TLRPC.PhotoSize y0;
    public final TLRPC.TL_photoStrippedSize z0;

    public w0a(n1a n1aVar, Rect rect, int i, TL_iv.pageBlockPhoto pageblockphoto, boolean z) {
        super(n1aVar, rect, i, z);
        int i2;
        int i3;
        this.w0 = pageblockphoto;
        TLRPC.Photo u = n1aVar.u(pageblockphoto.photo_id);
        this.x0 = u;
        TLRPC.PhotoSize photoSize = null;
        if (u != null) {
            photoSize = gk4.y(u.sizes, an.b1(false), false, null, false);
            this.y0 = photoSize;
            this.z0 = gk4.T(u.sizes);
        } else {
            this.y0 = null;
            this.z0 = null;
        }
        if (photoSize != null) {
            i2 = photoSize.w;
            i3 = photoSize.h;
        } else {
            i2 = 100;
            i3 = 100;
        }
        int i4 = this.c;
        int max = (int) ((i4 / Math.max(1, i2)) * i3);
        Point point = an.q;
        int max2 = (int) (Math.max(point.x, point.y) * 0.55f);
        if (max > max2) {
            i4 = (int) ((max2 / Math.max(1, i3)) * i2);
            max = max2;
        }
        this.h0 = i4;
        this.i0 = max;
        n0();
    }

    @Override // v0a
    public final void k0(boolean z) {
        TLRPC.PhotoSize photoSize;
        TLRPC.Photo photo = this.x0;
        if (photo == null || (photoSize = this.y0) == null) {
            return;
        }
        TLRPC.TL_photoStrippedSize tL_photoStrippedSize = this.z0;
        mz5 i = tL_photoStrippedSize != null ? mz5.i(tL_photoStrippedSize, photo) : null;
        mz5 i2 = mz5.i(photoSize, photo);
        ImageReceiver imageReceiver = this.d0;
        imageReceiver.R = i2;
        n1a n1aVar = this.a;
        if (z) {
            imageReceiver.X(null, null, mz5.i(photoSize, photo), null, i, "b1", null, photoSize.size, null, n1aVar.b, 1);
        } else {
            imageReceiver.X(null, null, null, null, i, "b1", null, photoSize.size, null, n1aVar.b, 1);
        }
    }

    @Override // v0a
    public final boolean m0() {
        TLRPC.PhotoSize photoSize = this.y0;
        if (photoSize != null) {
            n1a n1aVar = this.a;
            gk4.I(n1aVar.a);
            File M = gk4.M(photoSize, null, true, true);
            gk4.I(n1aVar.a);
            File M2 = gk4.M(photoSize, null, false, true);
            if (!M.exists() && (M2 == null || !M2.exists())) {
                return false;
            }
        }
        return true;
    }

    @Override // v0a
    public final TL_iv.PageBlock o0() {
        return this.w0;
    }

    @Override // v0a
    public final String p0() {
        return gk4.t(null, this.y0);
    }

    @Override // v0a
    public final boolean s0() {
        TL_iv.pageBlockPhoto pageblockphoto = this.w0;
        return pageblockphoto != null && pageblockphoto.spoiler;
    }
}

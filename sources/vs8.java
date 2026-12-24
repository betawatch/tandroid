// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vs8 extends st4 {
    public final /* synthetic */ zp8 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs8(PhotoViewer photoViewer, zp8 zp8Var) {
        super(false);
        this.f = photoViewer;
        this.e = zp8Var;
    }

    @Override // bha
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = xo6.G(iArr[0], "Minutes", new Object[0]) + ' ' + xo6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return xo6.a0("AccDescrPlayerDuration", null, 2131754801, str, xo6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + xo6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // st4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // st4
    public final void l(float f) {
        this.e.Q(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}

// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xd8 extends sl4 {
    public final /* synthetic */ hk4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xd8(PhotoViewer photoViewer, hk4 hk4Var) {
        super(false);
        this.f = photoViewer;
        this.e = hk4Var;
    }

    @Override // d1a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = sc6.G(iArr[0], "Minutes", new Object[0]) + ' ' + sc6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return sc6.a0("AccDescrPlayerDuration", null, 2131754801, str, sc6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + sc6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // sl4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // sl4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}

// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zg8 extends nn4 {
    public final /* synthetic */ bo4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zg8(PhotoViewer photoViewer, bo4 bo4Var) {
        super(false);
        this.f = photoViewer;
        this.e = bo4Var;
    }

    @Override // c4a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.m3;
        String str = of6.G(iArr[0], "Minutes", new Object[0]) + ' ' + of6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.n3;
        return of6.a0("AccDescrPlayerDuration", null, 2131754801, str, of6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + of6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // nn4
    public final float k() {
        return this.f.q3.c();
    }

    @Override // nn4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.q3.h(false, f);
        photoViewer.r3.invalidate();
    }
}

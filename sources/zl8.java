// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zl8 extends op4 {
    public final /* synthetic */ nk4 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl8(PhotoViewer photoViewer, nk4 nk4Var) {
        super(false);
        this.f = photoViewer;
        this.e = nk4Var;
    }

    @Override // u8a
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = fj6.G(iArr[0], "Minutes", new Object[0]) + ' ' + fj6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return fj6.a0("AccDescrPlayerDuration", null, 2131754801, str, fj6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + fj6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // op4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // op4
    public final void l(float f) {
        this.e.g(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}

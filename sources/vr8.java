// default package

import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class vr8 extends qt4 {
    public final /* synthetic */ ap8 e;
    public final /* synthetic */ PhotoViewer f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vr8(PhotoViewer photoViewer, ap8 ap8Var) {
        super(false);
        this.f = photoViewer;
        this.e = ap8Var;
    }

    @Override // bga
    public final CharSequence d() {
        PhotoViewer photoViewer = this.f;
        int[] iArr = photoViewer.p3;
        String str = uo6.G(iArr[0], "Minutes", new Object[0]) + ' ' + uo6.G(iArr[1], "Seconds", new Object[0]);
        int[] iArr2 = photoViewer.q3;
        return uo6.a0("AccDescrPlayerDuration", null, 2131754801, str, uo6.G(iArr2[0], "Minutes", new Object[0]) + ' ' + uo6.G(iArr2[1], "Seconds", new Object[0]));
    }

    @Override // qt4
    public final float k() {
        return this.f.t3.c();
    }

    @Override // qt4
    public final void l(float f) {
        this.e.Q(f);
        PhotoViewer photoViewer = this.f;
        photoViewer.t3.h(false, f);
        photoViewer.u3.invalidate();
    }
}

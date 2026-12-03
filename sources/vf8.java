// default package

import android.graphics.drawable.Drawable;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class vf8 implements jd8 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ vf8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    public final void a() {
        ldb ldbVar;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.p7 == null) {
            return;
        }
        nlc nlcVar = photoViewer.l7;
        boolean z = false;
        boolean z2 = (nlcVar == null || (ldbVar = nlcVar.b) == null || ldbVar.f == null) ? false : true;
        if (z2 && nlcVar.d) {
            z = true;
        }
        photoViewer.p0.Q(es7.J1, z2);
        photoViewer.q7.a(z, true);
        photoViewer.p7.setSubtext(qf6.M0(z ? 2131743225 : 2131743226, null));
    }

    public final void b(boolean z) {
        boolean z2 = !z;
        Drawable[] drawableArr = PhotoViewer.e9;
        PhotoViewer photoViewer = this.a;
        if (photoViewer.W0.isClickable() != z2) {
            photoViewer.W0.setClickable(z2);
            photoViewer.W0.setVisibility(0);
            photoViewer.W0.clearAnimation();
            photoViewer.W0.animate().alpha(!z ? 1.0f : 0.0f).setInterpolator(k63.f).setDuration(150L).withEndAction(new r88((byte) 1, (Object) photoViewer, z2));
        }
    }

    public final void c() {
        PhotoViewer photoViewer = this.a;
        mlc mlcVar = photoViewer.G2;
        if (mlcVar == null) {
            return;
        }
        mlcVar.o0((long) (mlcVar.U() * photoViewer.C8));
        photoViewer.G2.f0();
        photoViewer.Y7.setProgress(photoViewer.C8);
        photoViewer.m();
        v58 v58Var = new v58(this, (byte) 19);
        photoViewer.I2 = v58Var;
        pl.f3(v58Var, 860L);
    }
}

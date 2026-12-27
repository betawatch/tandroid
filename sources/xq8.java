// default package

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.z;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xq8 implements bl, ve, ee8, tz5, s78 {
    public final /* synthetic */ PhotoViewer a;

    public /* synthetic */ xq8(PhotoViewer photoViewer) {
        this.a = photoViewer;
    }

    @Override // bl
    public final void D(int i, int i2, boolean z) {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.a.G1(z, i, i2, false, false, false);
    }

    @Override // s78
    public final w9f D1(View view, w9f w9fVar) {
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        qq8 qq8Var = photoViewer.x4;
        Rect rect = photoViewer.w2;
        Rect rect2 = new Rect(rect);
        t26 J0 = an.J0(w9fVar, false);
        int i = w9fVar.a.f(647).d;
        int i2 = J0.a;
        int i3 = J0.b;
        int i4 = J0.c;
        rect.set(i2, i3, i4, i);
        if (!rect2.equals(rect)) {
            byte b = photoViewer.p4;
            if (b == 1 || b == 3) {
                ClippingImageView clippingImageView = photoViewer.l0;
                clippingImageView.setTranslationX(clippingImageView.getTranslationX() - rect.left);
                photoViewer.m4[0][2] = photoViewer.l0.getTranslationX();
            }
            z zVar = photoViewer.k0;
            if (zVar != null) {
                zVar.requestLayout();
            }
        }
        View view2 = photoViewer.n0;
        if (view2 != null) {
            photoViewer.o0 = rect.bottom;
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view2.getLayoutParams();
            int i5 = photoViewer.o0;
            marginLayoutParams.height = i5;
            marginLayoutParams.bottomMargin = (-i5) / 2;
            photoViewer.n0.setLayoutParams(marginLayoutParams);
        }
        photoViewer.i0.setPadding(i2, 0, i4, 0);
        if (photoViewer.J != null) {
            an.r(qq8Var);
            if (photoViewer.e && photoViewer.p4 == 0) {
                an.i3(qq8Var, 200L);
            }
        }
        return w9f.b;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        Drawable[] drawableArr = PhotoViewer.i9;
        this.a.p2(0);
    }

    @Override // tz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        yt8 yt8Var;
        int i;
        Bitmap m;
        int i2;
        Drawable[] drawableArr = PhotoViewer.i9;
        PhotoViewer photoViewer = this.a;
        if (imageReceiver == photoViewer.E4 && z && !z2) {
            if (!photoViewer.v1 && ((photoViewer.w4 == 1 || (i2 = photoViewer.g2) == 1 || i2 == 11) && photoViewer.G1 != null && (m = imageReceiver.m()) != null)) {
                bp8 bp8Var = photoViewer.G1;
                int i3 = imageReceiver.Y;
                int i4 = photoViewer.g2;
                bp8Var.b(m, i3, (i4 == 1 || i4 == 11) ? false : true, true, photoViewer.H1, null, null);
            }
            if (photoViewer.A4.getVisibility() == 0) {
                photoViewer.i0.requestLayout();
            }
            photoViewer.M();
        }
        if (imageReceiver != photoViewer.E4 || !z || (yt8Var = photoViewer.d) == null || !yt8Var.J() || photoViewer.m5 || (i = photoViewer.g2) == 1 || i == 11) {
            return;
        }
        if (photoViewer.V5) {
            photoViewer.X1();
        } else {
            photoViewer.W5 = true;
        }
    }

    @Override // tz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // tz5
    public final void N(int i, Drawable drawable) {
    }
}

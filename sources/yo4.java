// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class yo4 extends st8 {
    public final /* synthetic */ op4 a;

    public yo4(op4 op4Var) {
        this.a = op4Var;
    }

    @Override // st8, yt8
    public final CharSequence B(int i) {
        return qo6.s(((vh7) this.a.f.get(i)).k.date, false);
    }

    @Override // st8, yt8
    public final zt8 M(vh7 vh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (vh7Var != null) {
            cw cwVar = this.a.b;
            int childCount = cwVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cwVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof w1b) {
                    w1b w1bVar = (w1b) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        vh7 vh7Var2 = i3 >= w1bVar.e ? null : w1bVar.b[i3];
                        if (vh7Var2 == null) {
                            break;
                        }
                        if (vh7Var2.i1() == vh7Var.i1()) {
                            vg0 vg0Var = i3 >= w1bVar.e ? null : w1bVar.a[i3].a;
                            ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                            vg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof rxa) {
                    rxa rxaVar = (rxa) childAt;
                    if (rxaVar.getMessage().i1() == vh7Var.i1()) {
                        vg0 imageView = rxaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof l13) {
                        l13 l13Var = (l13) childAt;
                        vh7 vh7Var3 = (vh7) l13Var.getParentObject();
                        if (vh7Var3 != null && vh7Var3.i1() == vh7Var.i1()) {
                            photoImage = l13Var.getPhotoImage();
                            l13Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    zt8 zt8Var = new zt8();
                    zt8Var.b = iArr[0];
                    zt8Var.c = iArr[1];
                    zt8Var.d = cwVar;
                    cwVar.getLocationInWindow(iArr);
                    zt8Var.n = -iArr[1];
                    zt8Var.a = photoImage;
                    zt8Var.o = false;
                    zt8Var.h = photoImage.y();
                    zt8Var.e = zt8Var.a.o();
                    zt8Var.d.getLocationInWindow(iArr);
                    zt8Var.j = 0;
                    if (PhotoViewer.Q0(vh7Var) && (pinnedHeader = cwVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof rxa ? an.M(8.0f) : 0) - zt8Var.c;
                        if (M > childAt.getHeight()) {
                            cwVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return zt8Var;
                        }
                        int height = zt8Var.c - cwVar.getHeight();
                        if (childAt instanceof rxa) {
                            height -= an.M(8.0f);
                        }
                        if (height >= 0) {
                            cwVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return zt8Var;
                }
            }
        }
        return null;
    }

    @Override // st8, yt8
    public final boolean a0() {
        op4 op4Var = this.a;
        if (op4Var.R) {
            return true;
        }
        op4Var.h(op4Var.I, op4Var.J, op4Var.L, op4Var.K, op4Var.H, op4Var.N, op4Var.x, false);
        return true;
    }

    @Override // st8, yt8
    public final CharSequence d0(int i) {
        return op4.c((vh7) this.a.f.get(i), true, 0, null);
    }

    @Override // st8, yt8
    public final int x() {
        return this.a.S;
    }
}

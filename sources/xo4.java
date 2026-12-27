// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xo4 extends ss8 {
    public final /* synthetic */ np4 a;

    public xo4(np4 np4Var) {
        this.a = np4Var;
    }

    @Override // ss8, ys8
    public final CharSequence B(int i) {
        return oo6.s(((hh7) this.a.f.get(i)).k.date, false);
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (hh7Var != null) {
            cw cwVar = this.a.b;
            int childCount = cwVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cwVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof x0b) {
                    x0b x0bVar = (x0b) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        hh7 hh7Var2 = i3 >= x0bVar.e ? null : x0bVar.b[i3];
                        if (hh7Var2 == null) {
                            break;
                        }
                        if (hh7Var2.i1() == hh7Var.i1()) {
                            vg0 vg0Var = i3 >= x0bVar.e ? null : x0bVar.a[i3].a;
                            ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                            vg0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof rwa) {
                    rwa rwaVar = (rwa) childAt;
                    if (rwaVar.getMessage().i1() == hh7Var.i1()) {
                        vg0 imageView = rwaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof k13) {
                        k13 k13Var = (k13) childAt;
                        hh7 hh7Var3 = (hh7) k13Var.getParentObject();
                        if (hh7Var3 != null && hh7Var3.i1() == hh7Var.i1()) {
                            photoImage = k13Var.getPhotoImage();
                            k13Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    zs8 zs8Var = new zs8();
                    zs8Var.b = iArr[0];
                    zs8Var.c = iArr[1];
                    zs8Var.d = cwVar;
                    cwVar.getLocationInWindow(iArr);
                    zs8Var.n = -iArr[1];
                    zs8Var.a = photoImage;
                    zs8Var.o = false;
                    zs8Var.h = photoImage.y();
                    zs8Var.e = zs8Var.a.o();
                    zs8Var.d.getLocationInWindow(iArr);
                    zs8Var.j = 0;
                    if (PhotoViewer.Q0(hh7Var) && (pinnedHeader = cwVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof rwa ? an.M(8.0f) : 0) - zs8Var.c;
                        if (M > childAt.getHeight()) {
                            cwVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return zs8Var;
                        }
                        int height = zs8Var.c - cwVar.getHeight();
                        if (childAt instanceof rwa) {
                            height -= an.M(8.0f);
                        }
                        if (height >= 0) {
                            cwVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return zs8Var;
                }
            }
        }
        return null;
    }

    @Override // ss8, ys8
    public final boolean a0() {
        np4 np4Var = this.a;
        if (np4Var.R) {
            return true;
        }
        np4Var.h(np4Var.I, np4Var.J, np4Var.L, np4Var.K, np4Var.H, np4Var.N, np4Var.x, false);
        return true;
    }

    @Override // ss8, ys8
    public final CharSequence d0(int i) {
        return np4.c((hh7) this.a.f.get(i), true, 0, null);
    }

    @Override // ss8, ys8
    public final int x() {
        return this.a.S;
    }
}

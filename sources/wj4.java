// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class wj4 extends nk8 {
    public final /* synthetic */ kk4 a;

    public wj4(kk4 kk4Var) {
        this.a = kk4Var;
    }

    @Override // nk8, uk8
    public final CharSequence B(int i) {
        return jh6.s(((ca7) this.a.f.get(i)).k.date, false);
    }

    @Override // nk8, uk8
    public final vk8 M(ca7 ca7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (ca7Var != null) {
            bv bvVar = this.a.b;
            int childCount = bvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = bvVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof ira) {
                    ira iraVar = (ira) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        ca7 ca7Var2 = i3 >= iraVar.e ? null : iraVar.b[i3];
                        if (ca7Var2 == null) {
                            break;
                        }
                        if (ca7Var2.f1() == ca7Var.f1()) {
                            lf0 lf0Var = i3 >= iraVar.e ? null : iraVar.a[i3].a;
                            ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                            lf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof wma) {
                    wma wmaVar = (wma) childAt;
                    if (wmaVar.getMessage().f1() == ca7Var.f1()) {
                        lf0 imageView = wmaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof zy2) {
                        zy2 zy2Var = (zy2) childAt;
                        ca7 ca7Var3 = (ca7) zy2Var.getParentObject();
                        if (ca7Var3 != null && ca7Var3.f1() == ca7Var.f1()) {
                            photoImage = zy2Var.getPhotoImage();
                            zy2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    vk8 vk8Var = new vk8();
                    vk8Var.b = iArr[0];
                    vk8Var.c = iArr[1];
                    vk8Var.d = bvVar;
                    bvVar.getLocationInWindow(iArr);
                    vk8Var.n = -iArr[1];
                    vk8Var.a = photoImage;
                    vk8Var.o = false;
                    vk8Var.h = photoImage.z();
                    vk8Var.e = vk8Var.a.p();
                    vk8Var.d.getLocationInWindow(iArr);
                    vk8Var.j = 0;
                    if (PhotoViewer.P0(ca7Var) && (pinnedHeader = bvVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof wma ? am.M(8.0f) : 0) - vk8Var.c;
                        if (M > childAt.getHeight()) {
                            bvVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return vk8Var;
                        }
                        int height = vk8Var.c - bvVar.getHeight();
                        if (childAt instanceof wma) {
                            height -= am.M(8.0f);
                        }
                        if (height >= 0) {
                            bvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return vk8Var;
                }
            }
        }
        return null;
    }

    @Override // nk8, uk8
    public final boolean a0() {
        kk4 kk4Var = this.a;
        if (kk4Var.O) {
            return true;
        }
        kk4Var.h(kk4Var.F, kk4Var.G, kk4Var.I, kk4Var.H, kk4Var.E, kk4Var.K, kk4Var.x, false);
        return true;
    }

    @Override // nk8, uk8
    public final CharSequence d0(int i) {
        return kk4.c((ca7) this.a.f.get(i), true, 0, null);
    }

    @Override // nk8, uk8
    public final int x() {
        return this.a.P;
    }
}

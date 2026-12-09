// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wj4 extends xk8 {
    public final /* synthetic */ kk4 a;

    public wj4(kk4 kk4Var) {
        this.a = kk4Var;
    }

    @Override // xk8, dl8
    public final CharSequence B(int i) {
        return kh6.s(((pa7) this.a.f.get(i)).k.date, false);
    }

    @Override // xk8, dl8
    public final el8 M(pa7 pa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver photoImage;
        View pinnedHeader;
        if (pa7Var != null) {
            cv cvVar = this.a.b;
            int childCount = cvVar.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = cvVar.getChildAt(i2);
                int[] iArr = new int[2];
                if (childAt instanceof pra) {
                    pra praVar = (pra) childAt;
                    photoImage = null;
                    int i3 = 0;
                    while (i3 < 6) {
                        pa7 pa7Var2 = i3 >= praVar.e ? null : praVar.b[i3];
                        if (pa7Var2 == null) {
                            break;
                        }
                        if (pa7Var2.f1() == pa7Var.f1()) {
                            lf0 lf0Var = i3 >= praVar.e ? null : praVar.a[i3].a;
                            ImageReceiver imageReceiver = lf0Var.getImageReceiver();
                            lf0Var.getLocationInWindow(iArr);
                            photoImage = imageReceiver;
                        }
                        i3++;
                    }
                } else if (childAt instanceof dna) {
                    dna dnaVar = (dna) childAt;
                    if (dnaVar.getMessage().f1() == pa7Var.f1()) {
                        lf0 imageView = dnaVar.getImageView();
                        ImageReceiver imageReceiver2 = imageView.getImageReceiver();
                        imageView.getLocationInWindow(iArr);
                        photoImage = imageReceiver2;
                    }
                    photoImage = null;
                } else {
                    if (childAt instanceof cz2) {
                        cz2 cz2Var = (cz2) childAt;
                        pa7 pa7Var3 = (pa7) cz2Var.getParentObject();
                        if (pa7Var3 != null && pa7Var3.f1() == pa7Var.f1()) {
                            photoImage = cz2Var.getPhotoImage();
                            cz2Var.getLocationInWindow(iArr);
                        }
                    }
                    photoImage = null;
                }
                if (photoImage != null) {
                    el8 el8Var = new el8();
                    el8Var.b = iArr[0];
                    el8Var.c = iArr[1];
                    el8Var.d = cvVar;
                    cvVar.getLocationInWindow(iArr);
                    el8Var.n = -iArr[1];
                    el8Var.a = photoImage;
                    el8Var.o = false;
                    el8Var.h = photoImage.z();
                    el8Var.e = el8Var.a.p();
                    el8Var.d.getLocationInWindow(iArr);
                    el8Var.j = 0;
                    if (PhotoViewer.P0(pa7Var) && (pinnedHeader = cvVar.getPinnedHeader()) != null) {
                        int M = (childAt instanceof dna ? bm.M(8.0f) : 0) - el8Var.c;
                        if (M > childAt.getHeight()) {
                            cvVar.scrollBy(0, -(pinnedHeader.getHeight() + M));
                            return el8Var;
                        }
                        int height = el8Var.c - cvVar.getHeight();
                        if (childAt instanceof dna) {
                            height -= bm.M(8.0f);
                        }
                        if (height >= 0) {
                            cvVar.scrollBy(0, childAt.getHeight() + height);
                        }
                    }
                    return el8Var;
                }
            }
        }
        return null;
    }

    @Override // xk8, dl8
    public final boolean a0() {
        kk4 kk4Var = this.a;
        if (kk4Var.O) {
            return true;
        }
        kk4Var.h(kk4Var.F, kk4Var.G, kk4Var.I, kk4Var.H, kk4Var.E, kk4Var.K, kk4Var.x, false);
        return true;
    }

    @Override // xk8, dl8
    public final CharSequence d0(int i) {
        return kk4.c((pa7) this.a.f.get(i), true, 0, null);
    }

    @Override // xk8, dl8
    public final int x() {
        return this.a.P;
    }
}

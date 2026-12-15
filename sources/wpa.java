// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wpa extends sl8 {
    public final /* synthetic */ rsa a;

    public wpa(rsa rsaVar) {
        this.a = rsaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // sl8, yl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final zl8 M(bb7 bb7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        moa moaVar;
        bb7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        rsa rsaVar = this.a;
        fra fraVar = rsaVar.G1;
        iqa iqaVar = rsaVar.U0;
        lra[] lraVarArr = rsaVar.n0;
        if (bb7Var != null) {
            int i4 = 0;
            lra lraVar = lraVarArr[0];
            int i5 = lraVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                upa upaVar = lraVar.h;
                int childCount = upaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = upaVar.getChildAt(i7);
                    int measuredHeight = lraVarArr[i4].h.getMeasuredHeight();
                    View view = (View) rsaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (rsaVar.getY() + rsaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= rsaVar.getBottom() - view.getMeasuredHeight();
                        }
                    } else {
                        imageReceiver = null;
                    }
                    if (childAt.getTop() < measuredHeight) {
                        int T = RecyclerView.T(childAt);
                        if (T < i8 || i8 == i6) {
                            i8 = T;
                        }
                        if (T > i9 || i9 == i6) {
                            i9 = T;
                        }
                        int[] iArr = new int[2];
                        if (childAt instanceof usa) {
                            usa usaVar = (usa) childAt;
                            linkImageView = usaVar.c;
                            bb7 messageObject = usaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == bb7Var.f1()) {
                                    usaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        zl8 zl8Var = new zl8();
                                        zl8Var.b = iArr[i3];
                                        zl8Var.c = iArr[1];
                                        zl8Var.d = upaVar;
                                        lra lraVar2 = lraVarArr[i3];
                                        zl8Var.m = lraVar2.y;
                                        lraVar2.h.getLocationInWindow(iArr);
                                        zl8Var.n = -iArr[1];
                                        zl8Var.a = linkImageView;
                                        zl8Var.o = true;
                                        zl8Var.h = linkImageView.z();
                                        zl8Var.e = zl8Var.a.p();
                                        zl8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        zl8Var.j = i10;
                                        zl8Var.q = rsaVar.w1[i10].m;
                                        if (iqaVar != null && iqaVar.getVisibility() == 0) {
                                            zl8Var.j = bm.M(36.0f) + zl8Var.j;
                                        }
                                        if (PhotoViewer.P0(bb7Var) && (pinnedHeader = upaVar.getPinnedHeader()) != null) {
                                            int height = (iqaVar == null || iqaVar.getVisibility() != 0) ? 0 : iqaVar.getHeight() - bm.M(2.5f);
                                            boolean z3 = childAt instanceof joa;
                                            if (z3) {
                                                height += bm.M(8.0f);
                                            }
                                            int i11 = height - zl8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                upaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return zl8Var;
                                            }
                                            int height2 = zl8Var.c - upaVar.getHeight();
                                            if (z3) {
                                                height2 -= bm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                upaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return zl8Var;
                                    }
                                    i2 = i3;
                                    i7++;
                                    i4 = i2;
                                    i6 = -1;
                                }
                                linkImageView = imageReceiver;
                                if (linkImageView != null) {
                                }
                            }
                        } else {
                            i3 = i4;
                            if (childAt instanceof joa) {
                                joa joaVar = (joa) childAt;
                                if (joaVar.getMessage().f1() == bb7Var.f1()) {
                                    mf0 imageView = joaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof mz2) {
                                    mz2 mz2Var = (mz2) childAt;
                                    bb7 bb7Var2 = (bb7) mz2Var.getParentObject();
                                    if (bb7Var2 != null && bb7Var2.f1() == bb7Var.f1()) {
                                        photoImage = mz2Var.getPhotoImage();
                                        mz2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof moa) && (message = (moaVar = (moa) childAt).getMessage()) != null && message.f1() == bb7Var.f1()) {
                                    linkImageView = moaVar.getLinkImageView();
                                    moaVar.getLocationInWindow(iArr);
                                }
                                linkImageView = imageReceiver;
                            }
                            if (linkImageView != null) {
                            }
                        }
                    }
                    i2 = i4;
                    i7++;
                    i4 = i2;
                    i6 = -1;
                }
                int i12 = i4;
                if (lraVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = rsaVar.K.L(i);
                if (L <= i8) {
                    lraVarArr[i12].x.g1(L, i12);
                    fraVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                lraVarArr[i12].x.h1(L, i12, true);
                fraVar.K();
                return null;
            }
        }
        return null;
    }
}

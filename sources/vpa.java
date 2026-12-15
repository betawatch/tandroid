// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class vpa extends rl8 {
    public final /* synthetic */ qsa a;

    public vpa(qsa qsaVar) {
        this.a = qsaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // rl8, xl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        loa loaVar;
        ab7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        qsa qsaVar = this.a;
        era eraVar = qsaVar.G1;
        hqa hqaVar = qsaVar.U0;
        kra[] kraVarArr = qsaVar.n0;
        if (ab7Var != null) {
            int i4 = 0;
            kra kraVar = kraVarArr[0];
            int i5 = kraVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                tpa tpaVar = kraVar.h;
                int childCount = tpaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = tpaVar.getChildAt(i7);
                    int measuredHeight = kraVarArr[i4].h.getMeasuredHeight();
                    View view = (View) qsaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (qsaVar.getY() + qsaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= qsaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof tsa) {
                            tsa tsaVar = (tsa) childAt;
                            linkImageView = tsaVar.c;
                            ab7 messageObject = tsaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == ab7Var.f1()) {
                                    tsaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        yl8 yl8Var = new yl8();
                                        yl8Var.b = iArr[i3];
                                        yl8Var.c = iArr[1];
                                        yl8Var.d = tpaVar;
                                        kra kraVar2 = kraVarArr[i3];
                                        yl8Var.m = kraVar2.y;
                                        kraVar2.h.getLocationInWindow(iArr);
                                        yl8Var.n = -iArr[1];
                                        yl8Var.a = linkImageView;
                                        yl8Var.o = true;
                                        yl8Var.h = linkImageView.z();
                                        yl8Var.e = yl8Var.a.p();
                                        yl8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        yl8Var.j = i10;
                                        yl8Var.q = qsaVar.w1[i10].m;
                                        if (hqaVar != null && hqaVar.getVisibility() == 0) {
                                            yl8Var.j = bm.M(36.0f) + yl8Var.j;
                                        }
                                        if (PhotoViewer.P0(ab7Var) && (pinnedHeader = tpaVar.getPinnedHeader()) != null) {
                                            int height = (hqaVar == null || hqaVar.getVisibility() != 0) ? 0 : hqaVar.getHeight() - bm.M(2.5f);
                                            boolean z3 = childAt instanceof ioa;
                                            if (z3) {
                                                height += bm.M(8.0f);
                                            }
                                            int i11 = height - yl8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                tpaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return yl8Var;
                                            }
                                            int height2 = yl8Var.c - tpaVar.getHeight();
                                            if (z3) {
                                                height2 -= bm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                tpaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return yl8Var;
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
                            if (childAt instanceof ioa) {
                                ioa ioaVar = (ioa) childAt;
                                if (ioaVar.getMessage().f1() == ab7Var.f1()) {
                                    mf0 imageView = ioaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof mz2) {
                                    mz2 mz2Var = (mz2) childAt;
                                    ab7 ab7Var2 = (ab7) mz2Var.getParentObject();
                                    if (ab7Var2 != null && ab7Var2.f1() == ab7Var.f1()) {
                                        photoImage = mz2Var.getPhotoImage();
                                        mz2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof loa) && (message = (loaVar = (loa) childAt).getMessage()) != null && message.f1() == ab7Var.f1()) {
                                    linkImageView = loaVar.getLinkImageView();
                                    loaVar.getLocationInWindow(iArr);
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
                if (kraVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = qsaVar.K.L(i);
                if (L <= i8) {
                    kraVarArr[i12].x.g1(L, i12);
                    eraVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                kraVarArr[i12].x.h1(L, i12, true);
                eraVar.K();
                return null;
            }
        }
        return null;
    }
}

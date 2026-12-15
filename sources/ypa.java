// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ypa extends ul8 {
    public final /* synthetic */ tsa a;

    public ypa(tsa tsaVar) {
        this.a = tsaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ul8, am8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final bm8 M(db7 db7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        ooa ooaVar;
        db7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        tsa tsaVar = this.a;
        hra hraVar = tsaVar.G1;
        kqa kqaVar = tsaVar.U0;
        nra[] nraVarArr = tsaVar.n0;
        if (db7Var != null) {
            int i4 = 0;
            nra nraVar = nraVarArr[0];
            int i5 = nraVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                wpa wpaVar = nraVar.h;
                int childCount = wpaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = wpaVar.getChildAt(i7);
                    int measuredHeight = nraVarArr[i4].h.getMeasuredHeight();
                    View view = (View) tsaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (tsaVar.getY() + tsaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= tsaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof wsa) {
                            wsa wsaVar = (wsa) childAt;
                            linkImageView = wsaVar.c;
                            db7 messageObject = wsaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == db7Var.f1()) {
                                    wsaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        bm8 bm8Var = new bm8();
                                        bm8Var.b = iArr[i3];
                                        bm8Var.c = iArr[1];
                                        bm8Var.d = wpaVar;
                                        nra nraVar2 = nraVarArr[i3];
                                        bm8Var.m = nraVar2.y;
                                        nraVar2.h.getLocationInWindow(iArr);
                                        bm8Var.n = -iArr[1];
                                        bm8Var.a = linkImageView;
                                        bm8Var.o = true;
                                        bm8Var.h = linkImageView.z();
                                        bm8Var.e = bm8Var.a.p();
                                        bm8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        bm8Var.j = i10;
                                        bm8Var.q = tsaVar.w1[i10].m;
                                        if (kqaVar != null && kqaVar.getVisibility() == 0) {
                                            bm8Var.j = bm.M(36.0f) + bm8Var.j;
                                        }
                                        if (PhotoViewer.P0(db7Var) && (pinnedHeader = wpaVar.getPinnedHeader()) != null) {
                                            int height = (kqaVar == null || kqaVar.getVisibility() != 0) ? 0 : kqaVar.getHeight() - bm.M(2.5f);
                                            boolean z3 = childAt instanceof loa;
                                            if (z3) {
                                                height += bm.M(8.0f);
                                            }
                                            int i11 = height - bm8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                wpaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return bm8Var;
                                            }
                                            int height2 = bm8Var.c - wpaVar.getHeight();
                                            if (z3) {
                                                height2 -= bm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                wpaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return bm8Var;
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
                            if (childAt instanceof loa) {
                                loa loaVar = (loa) childAt;
                                if (loaVar.getMessage().f1() == db7Var.f1()) {
                                    mf0 imageView = loaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof mz2) {
                                    mz2 mz2Var = (mz2) childAt;
                                    db7 db7Var2 = (db7) mz2Var.getParentObject();
                                    if (db7Var2 != null && db7Var2.f1() == db7Var.f1()) {
                                        photoImage = mz2Var.getPhotoImage();
                                        mz2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof ooa) && (message = (ooaVar = (ooa) childAt).getMessage()) != null && message.f1() == db7Var.f1()) {
                                    linkImageView = ooaVar.getLinkImageView();
                                    ooaVar.getLocationInWindow(iArr);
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
                if (nraVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = tsaVar.K.L(i);
                if (L <= i8) {
                    nraVarArr[i12].x.g1(L, i12);
                    hraVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                nraVarArr[i12].x.h1(L, i12, true);
                hraVar.K();
                return null;
            }
        }
        return null;
    }
}

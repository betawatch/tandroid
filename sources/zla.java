// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zla extends ai8 {
    public final /* synthetic */ toa a;

    public zla(toa toaVar) {
        this.a = toaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ai8, gi8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final hi8 M(s87 s87Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        qka qkaVar;
        s87 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        toa toaVar = this.a;
        hna hnaVar = toaVar.G1;
        lma lmaVar = toaVar.U0;
        nna[] nnaVarArr = toaVar.n0;
        if (s87Var != null) {
            int i4 = 0;
            nna nnaVar = nnaVarArr[0];
            int i5 = nnaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                xla xlaVar = nnaVar.h;
                int childCount = xlaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = xlaVar.getChildAt(i7);
                    int measuredHeight = nnaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) toaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (toaVar.getY() + toaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= toaVar.getBottom() - view.getMeasuredHeight();
                        }
                    } else {
                        imageReceiver = null;
                    }
                    if (childAt.getTop() < measuredHeight) {
                        int S = RecyclerView.S(childAt);
                        if (S < i8 || i8 == i6) {
                            i8 = S;
                        }
                        if (S > i9 || i9 == i6) {
                            i9 = S;
                        }
                        int[] iArr = new int[2];
                        if (childAt instanceof xoa) {
                            xoa xoaVar = (xoa) childAt;
                            linkImageView = xoaVar.c;
                            s87 messageObject = xoaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.e1() == s87Var.e1()) {
                                    xoaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        hi8 hi8Var = new hi8();
                                        hi8Var.b = iArr[i3];
                                        hi8Var.c = iArr[1];
                                        hi8Var.d = xlaVar;
                                        nna nnaVar2 = nnaVarArr[i3];
                                        hi8Var.m = nnaVar2.y;
                                        nnaVar2.h.getLocationInWindow(iArr);
                                        hi8Var.n = -iArr[1];
                                        hi8Var.a = linkImageView;
                                        hi8Var.o = true;
                                        hi8Var.h = linkImageView.z();
                                        hi8Var.e = hi8Var.a.p();
                                        hi8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        hi8Var.j = i10;
                                        hi8Var.q = toaVar.w1[i10].m;
                                        if (lmaVar != null && lmaVar.getVisibility() == 0) {
                                            hi8Var.j = ol.M(36.0f) + hi8Var.j;
                                        }
                                        if (PhotoViewer.P0(s87Var) && (pinnedHeader = xlaVar.getPinnedHeader()) != null) {
                                            int height = (lmaVar == null || lmaVar.getVisibility() != 0) ? 0 : lmaVar.getHeight() - ol.M(2.5f);
                                            boolean z3 = childAt instanceof nka;
                                            if (z3) {
                                                height += ol.M(8.0f);
                                            }
                                            int i11 = height - hi8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                xlaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return hi8Var;
                                            }
                                            int height2 = hi8Var.c - xlaVar.getHeight();
                                            if (z3) {
                                                height2 -= ol.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                xlaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return hi8Var;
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
                            if (childAt instanceof nka) {
                                nka nkaVar = (nka) childAt;
                                if (nkaVar.getMessage().e1() == s87Var.e1()) {
                                    af0 imageView = nkaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof sy2) {
                                    sy2 sy2Var = (sy2) childAt;
                                    s87 s87Var2 = (s87) sy2Var.getParentObject();
                                    if (s87Var2 != null && s87Var2.e1() == s87Var.e1()) {
                                        photoImage = sy2Var.getPhotoImage();
                                        sy2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof qka) && (message = (qkaVar = (qka) childAt).getMessage()) != null && message.e1() == s87Var.e1()) {
                                    linkImageView = qkaVar.getLinkImageView();
                                    qkaVar.getLocationInWindow(iArr);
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
                if (nnaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = toaVar.K.L(i);
                if (L <= i8) {
                    nnaVarArr[i12].x.g1(L, i12);
                    hnaVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                nnaVarArr[i12].x.h1(L, i12, true);
                hnaVar.K();
                return null;
            }
        }
        return null;
    }
}

// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class wxa extends js8 {
    public final /* synthetic */ m0b a;

    public wxa(m0b m0bVar) {
        this.a = m0bVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // js8, ps8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        mwa mwaVar;
        ug7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        m0b m0bVar = this.a;
        aza azaVar = m0bVar.q1;
        eya eyaVar = m0bVar.I0;
        hza[] hzaVarArr = m0bVar.b0;
        if (ug7Var != null) {
            int i4 = 0;
            hza hzaVar = hzaVarArr[0];
            int i5 = hzaVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                txa txaVar = hzaVar.h;
                int childCount = txaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = txaVar.getChildAt(i7);
                    int measuredHeight = hzaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) m0bVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (m0bVar.getY() + m0bVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= m0bVar.getBottom() - view.getMeasuredHeight();
                        }
                    } else {
                        imageReceiver = null;
                    }
                    if (childAt.getTop() < measuredHeight) {
                        int U = RecyclerView.U(childAt);
                        if (U < i8 || i8 == i6) {
                            i8 = U;
                        }
                        if (U > i9 || i9 == i6) {
                            i9 = U;
                        }
                        int[] iArr = new int[2];
                        if (childAt instanceof p0b) {
                            p0b p0bVar = (p0b) childAt;
                            linkImageView = p0bVar.c;
                            ug7 messageObject = p0bVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == ug7Var.f1()) {
                                    p0bVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.O0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.P0) + iArr[1];
                                    if (linkImageView != null) {
                                        qs8 qs8Var = new qs8();
                                        qs8Var.b = iArr[i3];
                                        qs8Var.c = iArr[1];
                                        qs8Var.d = txaVar;
                                        hza hzaVar2 = hzaVarArr[i3];
                                        qs8Var.m = hzaVar2.w;
                                        hzaVar2.h.getLocationInWindow(iArr);
                                        qs8Var.n = -iArr[1];
                                        qs8Var.a = linkImageView;
                                        qs8Var.o = true;
                                        qs8Var.h = linkImageView.y();
                                        qs8Var.e = qs8Var.a.o();
                                        qs8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        qs8Var.j = i10;
                                        qs8Var.q = m0bVar.g1[i10].m;
                                        if (eyaVar != null && eyaVar.getVisibility() == 0) {
                                            qs8Var.j = cm.M(36.0f) + qs8Var.j;
                                        }
                                        if (PhotoViewer.P0(ug7Var) && (pinnedHeader = txaVar.getPinnedHeader()) != null) {
                                            int height = (eyaVar == null || eyaVar.getVisibility() != 0) ? 0 : eyaVar.getHeight() - cm.M(2.5f);
                                            boolean z3 = childAt instanceof jwa;
                                            if (z3) {
                                                height += cm.M(8.0f);
                                            }
                                            int i11 = height - qs8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                txaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return qs8Var;
                                            }
                                            int height2 = qs8Var.c - txaVar.getHeight();
                                            if (z3) {
                                                height2 -= cm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                txaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return qs8Var;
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
                            if (childAt instanceof jwa) {
                                jwa jwaVar = (jwa) childAt;
                                if (jwaVar.getMessage().f1() == ug7Var.f1()) {
                                    xf0 imageView = jwaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof r03) {
                                    r03 r03Var = (r03) childAt;
                                    ug7 ug7Var2 = (ug7) r03Var.getParentObject();
                                    if (ug7Var2 != null && ug7Var2.f1() == ug7Var.f1()) {
                                        photoImage = r03Var.getPhotoImage();
                                        r03Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof mwa) && (message = (mwaVar = (mwa) childAt).getMessage()) != null && message.f1() == ug7Var.f1()) {
                                    linkImageView = mwaVar.getLinkImageView();
                                    mwaVar.getLocationInWindow(iArr);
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
                if (hzaVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = m0bVar.n.L(i);
                if (L <= i8) {
                    hzaVarArr[i12].s.g1(L, i12);
                    azaVar.N();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                hzaVarArr[i12].s.h1(L, i12, true);
                azaVar.N();
                return null;
            }
        }
        return null;
    }
}

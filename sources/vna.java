// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class vna extends qj8 {
    public final /* synthetic */ oqa a;

    public vna(oqa oqaVar) {
        this.a = oqaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // qj8, wj8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final xj8 M(k97 k97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        kma kmaVar;
        k97 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        oqa oqaVar = this.a;
        dpa dpaVar = oqaVar.G1;
        hoa hoaVar = oqaVar.U0;
        jpa[] jpaVarArr = oqaVar.n0;
        if (k97Var != null) {
            int i4 = 0;
            jpa jpaVar = jpaVarArr[0];
            int i5 = jpaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                tna tnaVar = jpaVar.h;
                int childCount = tnaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = tnaVar.getChildAt(i7);
                    int measuredHeight = jpaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) oqaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (oqaVar.getY() + oqaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= oqaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof sqa) {
                            sqa sqaVar = (sqa) childAt;
                            linkImageView = sqaVar.c;
                            k97 messageObject = sqaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.f1() == k97Var.f1()) {
                                    sqaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        xj8 xj8Var = new xj8();
                                        xj8Var.b = iArr[i3];
                                        xj8Var.c = iArr[1];
                                        xj8Var.d = tnaVar;
                                        jpa jpaVar2 = jpaVarArr[i3];
                                        xj8Var.m = jpaVar2.y;
                                        jpaVar2.h.getLocationInWindow(iArr);
                                        xj8Var.n = -iArr[1];
                                        xj8Var.a = linkImageView;
                                        xj8Var.o = true;
                                        xj8Var.h = linkImageView.z();
                                        xj8Var.e = xj8Var.a.p();
                                        xj8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        xj8Var.j = i10;
                                        xj8Var.q = oqaVar.w1[i10].m;
                                        if (hoaVar != null && hoaVar.getVisibility() == 0) {
                                            xj8Var.j = ul.M(36.0f) + xj8Var.j;
                                        }
                                        if (PhotoViewer.P0(k97Var) && (pinnedHeader = tnaVar.getPinnedHeader()) != null) {
                                            int height = (hoaVar == null || hoaVar.getVisibility() != 0) ? 0 : hoaVar.getHeight() - ul.M(2.5f);
                                            boolean z3 = childAt instanceof hma;
                                            if (z3) {
                                                height += ul.M(8.0f);
                                            }
                                            int i11 = height - xj8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                tnaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return xj8Var;
                                            }
                                            int height2 = xj8Var.c - tnaVar.getHeight();
                                            if (z3) {
                                                height2 -= ul.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                tnaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return xj8Var;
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
                            if (childAt instanceof hma) {
                                hma hmaVar = (hma) childAt;
                                if (hmaVar.getMessage().f1() == k97Var.f1()) {
                                    gf0 imageView = hmaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof xy2) {
                                    xy2 xy2Var = (xy2) childAt;
                                    k97 k97Var2 = (k97) xy2Var.getParentObject();
                                    if (k97Var2 != null && k97Var2.f1() == k97Var.f1()) {
                                        photoImage = xy2Var.getPhotoImage();
                                        xy2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof kma) && (message = (kmaVar = (kma) childAt).getMessage()) != null && message.f1() == k97Var.f1()) {
                                    linkImageView = kmaVar.getLinkImageView();
                                    kmaVar.getLocationInWindow(iArr);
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
                if (jpaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = oqaVar.K.L(i);
                if (L <= i8) {
                    jpaVarArr[i12].x.g1(L, i12);
                    dpaVar.K();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                jpaVarArr[i12].x.h1(L, i12, true);
                dpaVar.K();
                return null;
            }
        }
        return null;
    }
}

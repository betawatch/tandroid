// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class zia extends ye8 {
    public final /* synthetic */ sla a;

    public zia(sla slaVar) {
        this.a = slaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // ye8, ef8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ff8 M(y57 y57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        pha phaVar;
        y57 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        sla slaVar = this.a;
        hka hkaVar = slaVar.G1;
        lja ljaVar = slaVar.U0;
        nka[] nkaVarArr = slaVar.n0;
        if (y57Var != null) {
            int i4 = 0;
            nka nkaVar = nkaVarArr[0];
            int i5 = nkaVar.F;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                xia xiaVar = nkaVar.h;
                int childCount = xiaVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = xiaVar.getChildAt(i7);
                    int measuredHeight = nkaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) slaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (slaVar.getY() + slaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= slaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof vla) {
                            vla vlaVar = (vla) childAt;
                            linkImageView = vlaVar.c;
                            y57 messageObject = vlaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.e1() == y57Var.e1()) {
                                    vlaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        ff8 ff8Var = new ff8();
                                        ff8Var.b = iArr[i3];
                                        ff8Var.c = iArr[1];
                                        ff8Var.d = xiaVar;
                                        nka nkaVar2 = nkaVarArr[i3];
                                        ff8Var.m = nkaVar2.y;
                                        nkaVar2.h.getLocationInWindow(iArr);
                                        ff8Var.n = -iArr[1];
                                        ff8Var.a = linkImageView;
                                        ff8Var.o = true;
                                        ff8Var.h = linkImageView.z();
                                        ff8Var.e = ff8Var.a.p();
                                        ff8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        ff8Var.j = i10;
                                        ff8Var.q = slaVar.w1[i10].m;
                                        if (ljaVar != null && ljaVar.getVisibility() == 0) {
                                            ff8Var.j = gl.M(36.0f) + ff8Var.j;
                                        }
                                        if (PhotoViewer.P0(y57Var) && (pinnedHeader = xiaVar.getPinnedHeader()) != null) {
                                            int height = (ljaVar == null || ljaVar.getVisibility() != 0) ? 0 : ljaVar.getHeight() - gl.M(2.5f);
                                            boolean z3 = childAt instanceof mha;
                                            if (z3) {
                                                height += gl.M(8.0f);
                                            }
                                            int i11 = height - ff8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                xiaVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return ff8Var;
                                            }
                                            int height2 = ff8Var.c - xiaVar.getHeight();
                                            if (z3) {
                                                height2 -= gl.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                xiaVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return ff8Var;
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
                            if (childAt instanceof mha) {
                                mha mhaVar = (mha) childAt;
                                if (mhaVar.getMessage().e1() == y57Var.e1()) {
                                    de0 imageView = mhaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof ex2) {
                                    ex2 ex2Var = (ex2) childAt;
                                    y57 y57Var2 = (y57) ex2Var.getParentObject();
                                    if (y57Var2 != null && y57Var2.e1() == y57Var.e1()) {
                                        photoImage = ex2Var.getPhotoImage();
                                        ex2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof pha) && (message = (phaVar = (pha) childAt).getMessage()) != null && message.e1() == y57Var.e1()) {
                                    linkImageView = phaVar.getLinkImageView();
                                    phaVar.getLocationInWindow(iArr);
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
                if (nkaVarArr[i12].F != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = slaVar.K.L(i);
                if (L <= i8) {
                    nkaVarArr[i12].x.g1(L, i12);
                    hkaVar.H();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                nkaVarArr[i12].x.h1(L, i12, true);
                hkaVar.H();
                return null;
            }
        }
        return null;
    }
}

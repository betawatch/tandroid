// default package

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.PhotoViewer;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class wra extends kn8 {
    public final /* synthetic */ kua a;

    public wra(kua kuaVar) {
        this.a = kuaVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0116 A[SYNTHETIC] */
    @Override // kn8, qn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rn8 M(fc7 fc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        int i2;
        int i3;
        mqa mqaVar;
        fc7 message;
        ImageReceiver linkImageView;
        ImageReceiver photoImage;
        View pinnedHeader;
        kua kuaVar = this.a;
        ata ataVar = kuaVar.p1;
        esa esaVar = kuaVar.F0;
        gta[] gtaVarArr = kuaVar.V;
        if (fc7Var != null) {
            int i4 = 0;
            gta gtaVar = gtaVarArr[0];
            int i5 = gtaVar.y;
            if (i5 == 0 || i5 == 1 || i5 == 3 || i5 == 5) {
                tra traVar = gtaVar.h;
                int childCount = traVar.getChildCount();
                int i6 = -1;
                int i7 = 0;
                int i8 = -1;
                int i9 = -1;
                while (i7 < childCount) {
                    View childAt = traVar.getChildAt(i7);
                    int measuredHeight = gtaVarArr[i4].h.getMeasuredHeight();
                    View view = (View) kuaVar.getParent();
                    if (view != null) {
                        imageReceiver = null;
                        if (kuaVar.getY() + kuaVar.getMeasuredHeight() > view.getMeasuredHeight()) {
                            measuredHeight -= kuaVar.getBottom() - view.getMeasuredHeight();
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
                        if (childAt instanceof nua) {
                            nua nuaVar = (nua) childAt;
                            linkImageView = nuaVar.c;
                            fc7 messageObject = nuaVar.getMessageObject();
                            if (messageObject != null) {
                                i3 = i4;
                                if (messageObject.i1() == fc7Var.i1()) {
                                    nuaVar.getLocationInWindow(iArr);
                                    iArr[i3] = Math.round(linkImageView.L0) + iArr[i3];
                                    iArr[1] = Math.round(linkImageView.M0) + iArr[1];
                                    if (linkImageView != null) {
                                        rn8 rn8Var = new rn8();
                                        rn8Var.b = iArr[i3];
                                        rn8Var.c = iArr[1];
                                        rn8Var.d = traVar;
                                        gta gtaVar2 = gtaVarArr[i3];
                                        rn8Var.m = gtaVar2.w;
                                        gtaVar2.h.getLocationInWindow(iArr);
                                        rn8Var.n = -iArr[1];
                                        rn8Var.a = linkImageView;
                                        rn8Var.o = true;
                                        rn8Var.h = linkImageView.y();
                                        rn8Var.e = rn8Var.a.o();
                                        rn8Var.d.getLocationInWindow(iArr);
                                        int i10 = i3;
                                        rn8Var.j = i10;
                                        rn8Var.q = kuaVar.f1[i10].m;
                                        if (esaVar != null && esaVar.getVisibility() == 0) {
                                            rn8Var.j = bm.M(36.0f) + rn8Var.j;
                                        }
                                        if (PhotoViewer.Q0(fc7Var) && (pinnedHeader = traVar.getPinnedHeader()) != null) {
                                            int height = (esaVar == null || esaVar.getVisibility() != 0) ? 0 : esaVar.getHeight() - bm.M(2.5f);
                                            boolean z3 = childAt instanceof jqa;
                                            if (z3) {
                                                height += bm.M(8.0f);
                                            }
                                            int i11 = height - rn8Var.c;
                                            if (i11 > childAt.getHeight()) {
                                                traVar.scrollBy(0, -(pinnedHeader.getHeight() + i11));
                                                return rn8Var;
                                            }
                                            int height2 = rn8Var.c - traVar.getHeight();
                                            if (z3) {
                                                height2 -= bm.M(8.0f);
                                            }
                                            if (height2 >= 0) {
                                                traVar.scrollBy(0, childAt.getHeight() + height2);
                                            }
                                        }
                                        return rn8Var;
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
                            if (childAt instanceof jqa) {
                                jqa jqaVar = (jqa) childAt;
                                if (jqaVar.getMessage().i1() == fc7Var.i1()) {
                                    mf0 imageView = jqaVar.getImageView();
                                    photoImage = imageView.getImageReceiver();
                                    imageView.getLocationInWindow(iArr);
                                    linkImageView = photoImage;
                                }
                                linkImageView = imageReceiver;
                            } else {
                                if (childAt instanceof jz2) {
                                    jz2 jz2Var = (jz2) childAt;
                                    fc7 fc7Var2 = (fc7) jz2Var.getParentObject();
                                    if (fc7Var2 != null && fc7Var2.i1() == fc7Var.i1()) {
                                        photoImage = jz2Var.getPhotoImage();
                                        jz2Var.getLocationInWindow(iArr);
                                        linkImageView = photoImage;
                                    }
                                } else if ((childAt instanceof mqa) && (message = (mqaVar = (mqa) childAt).getMessage()) != null && message.i1() == fc7Var.i1()) {
                                    linkImageView = mqaVar.getLinkImageView();
                                    mqaVar.getLocationInWindow(iArr);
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
                if (gtaVarArr[i12].y != 0 || i8 < 0 || i9 < 0) {
                    return null;
                }
                int L = kuaVar.n.L(i);
                if (L <= i8) {
                    gtaVarArr[i12].s.g1(L, i12);
                    ataVar.J();
                    return null;
                }
                if (L < i9 || i9 < 0) {
                    return null;
                }
                gtaVarArr[i12].s.h1(L, i12, true);
                ataVar.J();
                return null;
            }
        }
        return null;
    }
}

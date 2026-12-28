// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class vq1 extends hl8 {
    public final /* synthetic */ yv1 a;

    public vq1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // hl8, nl8
    public final void L(int i, daf dafVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            yv1 yv1Var = this.a;
            if (i < yv1Var.rb.size()) {
                yv1Var.Kb((frb) yv1Var.rb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // hl8, nl8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ol8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        js1 js1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            yv1 yv1Var = this.a;
            if (i < yv1Var.rb.size() && (js1Var = yv1Var.b2) != null && js1Var.getListView() != null) {
                int childCount = yv1Var.b2.getListView().getChildCount();
                Object obj = yv1Var.rb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = yv1Var.b2.getListView().getChildAt(i2);
                    if (childAt instanceof qy2) {
                        qy2 qy2Var = (qy2) childAt;
                        if (qy2Var.getResult() == obj) {
                            imageReceiver = qy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                ol8 ol8Var = new ol8();
                                ol8Var.b = iArr[0];
                                ol8Var.c = iArr[1];
                                ol8Var.d = yv1Var.b2.getListView();
                                ol8Var.a = imageReceiver;
                                ol8Var.e = imageReceiver.o();
                                ol8Var.h = imageReceiver.y();
                                return ol8Var;
                            }
                        }
                    }
                    imageReceiver = null;
                    if (imageReceiver == null) {
                    }
                }
            }
        }
        return null;
    }
}

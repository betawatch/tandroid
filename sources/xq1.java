// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xq1 extends zm8 {
    public final /* synthetic */ yv1 a;

    public xq1(yv1 yv1Var) {
        this.a = yv1Var;
    }

    @Override // zm8, fn8
    public final void L(int i, ydf ydfVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            yv1 yv1Var = this.a;
            if (i < yv1Var.rb.size()) {
                yv1Var.Kb((ntb) yv1Var.rb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // zm8, fn8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final gn8 M(dc7 dc7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ls1 ls1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            yv1 yv1Var = this.a;
            if (i < yv1Var.rb.size() && (ls1Var = yv1Var.b2) != null && ls1Var.getListView() != null) {
                int childCount = yv1Var.b2.getListView().getChildCount();
                Object obj = yv1Var.rb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = yv1Var.b2.getListView().getChildAt(i2);
                    if (childAt instanceof sy2) {
                        sy2 sy2Var = (sy2) childAt;
                        if (sy2Var.getResult() == obj) {
                            imageReceiver = sy2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                gn8 gn8Var = new gn8();
                                gn8Var.b = iArr[0];
                                gn8Var.c = iArr[1];
                                gn8Var.d = yv1Var.b2.getListView();
                                gn8Var.a = imageReceiver;
                                gn8Var.e = imageReceiver.o();
                                gn8Var.h = imageReceiver.y();
                                return gn8Var;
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

// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y27 extends kf8 {
    public final /* synthetic */ b37 a;

    public y27(b37 b37Var) {
        this.a = b37Var;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            b37 b37Var = this.a;
            if (i < b37Var.U.size()) {
                b37Var.y.V((ghb) b37Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // kf8, qf8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            b37 b37Var = this.a;
            if (i < b37Var.U.size()) {
                int childCount = b37Var.getListView().getChildCount();
                Object obj = b37Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = b37Var.getListView().getChildAt(i2);
                    if (childAt instanceof ew2) {
                        ew2 ew2Var = (ew2) childAt;
                        if (ew2Var.getResult() == obj) {
                            imageReceiver = ew2Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                rf8 rf8Var = new rf8();
                                rf8Var.b = iArr[0];
                                rf8Var.c = iArr[1];
                                rf8Var.d = b37Var.getListView();
                                rf8Var.a = imageReceiver;
                                rf8Var.e = imageReceiver.o();
                                rf8Var.h = imageReceiver.y();
                                return rf8Var;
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

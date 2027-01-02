// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xp1 extends kf8 {
    public final /* synthetic */ ku1 a;

    public xp1(ku1 ku1Var) {
        this.a = ku1Var;
    }

    @Override // kf8, qf8
    public final void L(int i, bmf bmfVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            ku1 ku1Var = this.a;
            if (i < ku1Var.rb.size()) {
                ku1Var.Kb((ghb) ku1Var.rb.get(i), z, i2, 0L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0075 A[LOOP:0: B:10:0x0029->B:17:0x0075, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a A[SYNTHETIC] */
    @Override // kf8, qf8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final rf8 M(n57 n57Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        jr1 jr1Var;
        ImageReceiver imageReceiver;
        if (i >= 0) {
            ku1 ku1Var = this.a;
            if (i < ku1Var.rb.size() && (jr1Var = ku1Var.b2) != null && jr1Var.getListView() != null) {
                int childCount = ku1Var.b2.getListView().getChildCount();
                Object obj = ku1Var.rb.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = ku1Var.b2.getListView().getChildAt(i2);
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
                                rf8Var.d = ku1Var.b2.getListView();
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

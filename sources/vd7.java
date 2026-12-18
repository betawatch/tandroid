// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class vd7 extends js8 {
    public final /* synthetic */ zd7 a;

    public vd7(zd7 zd7Var) {
        this.a = zd7Var;
    }

    @Override // js8, ps8
    public final void L(int i, byc bycVar, boolean z, int i2, int i3, boolean z2) {
        if (i >= 0) {
            zd7 zd7Var = this.a;
            if (i < zd7Var.U.size()) {
                zd7Var.y.s((TLRPC.BotInlineResult) zd7Var.U.get(i), z, i2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0065 A[LOOP:0: B:6:0x001d->B:13:0x0065, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003c A[SYNTHETIC] */
    @Override // js8, ps8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final qs8 M(ug7 ug7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        ImageReceiver imageReceiver;
        if (i >= 0) {
            zd7 zd7Var = this.a;
            if (i < zd7Var.U.size()) {
                int childCount = zd7Var.getListView().getChildCount();
                Object obj = zd7Var.U.get(i);
                for (int i2 = 0; i2 < childCount; i2++) {
                    View childAt = zd7Var.getListView().getChildAt(i2);
                    if (childAt instanceof r03) {
                        r03 r03Var = (r03) childAt;
                        if (r03Var.getResult() == obj) {
                            imageReceiver = r03Var.getPhotoImage();
                            if (imageReceiver == null) {
                                int[] iArr = new int[2];
                                childAt.getLocationInWindow(iArr);
                                qs8 qs8Var = new qs8();
                                qs8Var.b = iArr[0];
                                qs8Var.c = iArr[1];
                                qs8Var.d = zd7Var.getListView();
                                qs8Var.a = imageReceiver;
                                qs8Var.e = imageReceiver.o();
                                qs8Var.h = imageReceiver.y();
                                return qs8Var;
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

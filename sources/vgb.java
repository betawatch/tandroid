// default package

import android.widget.LinearLayout;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vgb extends ss8 {
    public final /* synthetic */ vg0 a;
    public final /* synthetic */ LinearLayout b;
    public final /* synthetic */ long c;

    public vgb(vg0 vg0Var, LinearLayout linearLayout, long j) {
        this.a = vg0Var;
        this.b = linearLayout;
        this.c = j;
    }

    @Override // ss8, ys8
    public final boolean K() {
        return true;
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        vg0 vg0Var = this.a;
        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
        int[] iArr = new int[2];
        vg0Var.getLocationInWindow(iArr);
        zs8 zs8Var = new zs8();
        zs8Var.b = iArr[0];
        zs8Var.c = iArr[1];
        zs8Var.d = this.b;
        zs8Var.m = null;
        zs8Var.a = imageReceiver;
        if (z) {
            zs8Var.e = imageReceiver.o();
        }
        zs8Var.h = imageReceiver.y();
        zs8Var.f = this.c;
        zs8Var.j = 0;
        zs8Var.i = 0;
        return zs8Var;
    }
}

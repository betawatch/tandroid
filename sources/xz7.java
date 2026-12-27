// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xz7 extends ss8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ hh7 c;
    public final /* synthetic */ k08 d;

    public xz7(k08 k08Var, int i, hh7 hh7Var) {
        this.d = k08Var;
        this.b = i;
        this.c = hh7Var;
    }

    @Override // ss8, ys8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.u0(true, true);
        }
        this.a = null;
    }

    @Override // ss8, ys8
    public final zs8 M(hh7 hh7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (hh7Var != null) {
            k08 k08Var = this.d;
            g08[] g08VarArr = k08Var.b;
            int length = g08VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                f08 f08Var = g08VarArr[i2].h;
                if (f08Var != null && f08Var.K) {
                    for (int i3 = 0; i3 < f08Var.getChildCount(); i3++) {
                        View childAt = f08Var.getChildAt(i3);
                        if (childAt instanceof ph4) {
                            ph4 ph4Var = (ph4) childAt;
                            ArrayList<hh7> media = ph4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                hh7 hh7Var2 = media.get(i4);
                                if (hh7Var2.i1() == hh7Var.i1() && hh7.E0(hh7Var2.k) == hh7.E0(hh7Var.k)) {
                                    ArrayList arrayList = ph4Var.Q;
                                    vg0 vg0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (vg0) arrayList.get(i4);
                                    if (vg0Var != null && vg0Var.isAttachedToWindow() && vg0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        vg0Var.getLocationInWindow(iArr);
                                        zs8 zs8Var = new zs8();
                                        zs8Var.b = iArr[0];
                                        zs8Var.c = iArr[1];
                                        zs8Var.d = f08Var;
                                        f08Var.getLocationInWindow(iArr);
                                        zs8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = vg0Var.getImageReceiver();
                                        zs8Var.a = imageReceiver;
                                        zs8Var.e = imageReceiver.o();
                                        zs8Var.h = zs8Var.a.y();
                                        zs8Var.f = hh7.E0(hh7Var.k);
                                        zs8Var.j = k08Var.R0();
                                        this.a = zs8Var.a;
                                        return zs8Var;
                                    }
                                } else {
                                    i4++;
                                }
                            }
                        }
                    }
                }
                i2++;
            }
        }
        return null;
    }

    @Override // ss8, ys8
    public final void Y(qx1 qx1Var) {
        this.d.K1(qx1Var, this.b, this.c);
    }
}

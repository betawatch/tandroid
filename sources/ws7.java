// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class ws7 extends ol8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ xa7 c;
    public final /* synthetic */ jt7 d;

    public ws7(jt7 jt7Var, int i, xa7 xa7Var) {
        this.d = jt7Var;
        this.b = i;
        this.c = xa7Var;
    }

    @Override // ol8, ul8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        this.a = null;
    }

    @Override // ol8, ul8
    public final vl8 M(xa7 xa7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (xa7Var != null) {
            jt7 jt7Var = this.d;
            ft7[] ft7VarArr = jt7Var.b;
            int length = ft7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                et7 et7Var = ft7VarArr[i2].g;
                if (et7Var != null && et7Var.H) {
                    for (int i3 = 0; i3 < et7Var.getChildCount(); i3++) {
                        View childAt = et7Var.getChildAt(i3);
                        if (childAt instanceof cd4) {
                            cd4 cd4Var = (cd4) childAt;
                            ArrayList<xa7> media = cd4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                xa7 xa7Var2 = media.get(i4);
                                if (xa7Var2.f1() == xa7Var.f1() && xa7.B0(xa7Var2.k) == xa7.B0(xa7Var.k)) {
                                    ArrayList arrayList = cd4Var.M;
                                    mf0 mf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (mf0) arrayList.get(i4);
                                    if (mf0Var != null && mf0Var.isAttachedToWindow() && mf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        mf0Var.getLocationInWindow(iArr);
                                        vl8 vl8Var = new vl8();
                                        vl8Var.b = iArr[0];
                                        vl8Var.c = iArr[1];
                                        vl8Var.d = et7Var;
                                        et7Var.getLocationInWindow(iArr);
                                        vl8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                                        vl8Var.a = imageReceiver;
                                        vl8Var.e = imageReceiver.p();
                                        vl8Var.h = vl8Var.a.z();
                                        vl8Var.f = xa7.B0(xa7Var.k);
                                        vl8Var.j = jt7Var.N0();
                                        this.a = vl8Var.a;
                                        return vl8Var;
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

    @Override // ol8, ul8
    public final void Y(gw1 gw1Var) {
        this.d.F1(gw1Var, this.b, this.c);
    }
}

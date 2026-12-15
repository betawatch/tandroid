// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class zs7 extends rl8 {
    public ImageReceiver a;
    public final /* synthetic */ int b;
    public final /* synthetic */ ab7 c;
    public final /* synthetic */ mt7 d;

    public zs7(mt7 mt7Var, int i, ab7 ab7Var) {
        this.d = mt7Var;
        this.b = i;
        this.c = ab7Var;
    }

    @Override // rl8, xl8
    public final void C() {
        ImageReceiver imageReceiver = this.a;
        if (imageReceiver != null) {
            imageReceiver.v0(true, true);
        }
        this.a = null;
    }

    @Override // rl8, xl8
    public final yl8 M(ab7 ab7Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (ab7Var != null) {
            mt7 mt7Var = this.d;
            it7[] it7VarArr = mt7Var.b;
            int length = it7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                ht7 ht7Var = it7VarArr[i2].g;
                if (ht7Var != null && ht7Var.H) {
                    for (int i3 = 0; i3 < ht7Var.getChildCount(); i3++) {
                        View childAt = ht7Var.getChildAt(i3);
                        if (childAt instanceof ed4) {
                            ed4 ed4Var = (ed4) childAt;
                            ArrayList<ab7> media = ed4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                ab7 ab7Var2 = media.get(i4);
                                if (ab7Var2.f1() == ab7Var.f1() && ab7.B0(ab7Var2.k) == ab7.B0(ab7Var.k)) {
                                    ArrayList arrayList = ed4Var.M;
                                    mf0 mf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (mf0) arrayList.get(i4);
                                    if (mf0Var != null && mf0Var.isAttachedToWindow() && mf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        mf0Var.getLocationInWindow(iArr);
                                        yl8 yl8Var = new yl8();
                                        yl8Var.b = iArr[0];
                                        yl8Var.c = iArr[1];
                                        yl8Var.d = ht7Var;
                                        ht7Var.getLocationInWindow(iArr);
                                        yl8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = mf0Var.getImageReceiver();
                                        yl8Var.a = imageReceiver;
                                        yl8Var.e = imageReceiver.p();
                                        yl8Var.h = yl8Var.a.z();
                                        yl8Var.f = ab7.B0(ab7Var.k);
                                        yl8Var.j = mt7Var.N0();
                                        this.a = yl8Var.a;
                                        return yl8Var;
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

    @Override // rl8, xl8
    public final void Y(gw1 gw1Var) {
        this.d.F1(gw1Var, this.b, this.c);
    }
}

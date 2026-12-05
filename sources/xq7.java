// default package

import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class xq7 extends ij8 {
    public final /* synthetic */ int a;
    public final /* synthetic */ e97 b;
    public final /* synthetic */ lr7 c;

    public xq7(lr7 lr7Var, int i, e97 e97Var) {
        this.c = lr7Var;
        this.a = i;
        this.b = e97Var;
    }

    @Override // ij8, oj8
    public final pj8 M(e97 e97Var, TLRPC.FileLocation fileLocation, int i, boolean z, boolean z2) {
        if (e97Var != null) {
            lr7 lr7Var = this.c;
            hr7[] hr7VarArr = lr7Var.b;
            int length = hr7VarArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                gr7 gr7Var = hr7VarArr[i2].g;
                if (gr7Var != null && gr7Var.H) {
                    for (int i3 = 0; i3 < gr7Var.getChildCount(); i3++) {
                        View childAt = gr7Var.getChildAt(i3);
                        if (childAt instanceof ic4) {
                            ic4 ic4Var = (ic4) childAt;
                            ArrayList<e97> media = ic4Var.getMedia();
                            int i4 = 0;
                            while (i4 < media.size()) {
                                e97 e97Var2 = media.get(i4);
                                if (e97Var2.f1() == e97Var.f1() && e97.B0(e97Var2.k) == e97.B0(e97Var.k)) {
                                    ArrayList arrayList = ic4Var.M;
                                    bf0 bf0Var = (i4 < 0 || i4 >= arrayList.size()) ? null : (bf0) arrayList.get(i4);
                                    if (bf0Var != null && bf0Var.isAttachedToWindow() && bf0Var.getAlpha() > 0.0f) {
                                        int[] iArr = new int[2];
                                        bf0Var.getLocationInWindow(iArr);
                                        pj8 pj8Var = new pj8();
                                        pj8Var.b = iArr[0];
                                        pj8Var.c = iArr[1];
                                        pj8Var.d = gr7Var;
                                        gr7Var.getLocationInWindow(iArr);
                                        pj8Var.n = -iArr[1];
                                        ImageReceiver imageReceiver = bf0Var.getImageReceiver();
                                        pj8Var.a = imageReceiver;
                                        pj8Var.e = imageReceiver.p();
                                        pj8Var.h = pj8Var.a.z();
                                        pj8Var.f = e97.B0(e97Var.k);
                                        pj8Var.j = lr7Var.J0();
                                        return pj8Var;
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

    @Override // ij8, oj8
    public final void Y(bw1 bw1Var) {
        this.c.y1(bw1Var, this.a, this.b);
    }
}

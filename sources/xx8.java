// default package

import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class xx8 implements crf {
    public final /* synthetic */ ey8 a;

    public xx8(ey8 ey8Var) {
        this.a = ey8Var;
    }

    @Override // crf
    public final void a(int i) {
        ey8 ey8Var = this.a;
        int i2 = ey8Var.s1;
        boolean z = i >= i2;
        if (i != i2) {
            ey8Var.s1 = i;
        }
        pf7 pf7Var = ey8Var.W0;
        if (pf7Var != null) {
            dy8 dy8Var = ey8Var.H0;
            pf7Var.b(i - (dy8Var != null ? dy8Var.j() : 0), z);
        }
    }

    @Override // crf
    public final void b(float f, int i, int i2) {
        tq5 tq5Var;
        ey8 ey8Var = this.a;
        ey8Var.B(f, i);
        if (i2 == 0) {
            int k = ey8Var.H0.k(i);
            if (ey8Var.m1) {
                k--;
            }
            ey8Var.getCurrentItemView();
            int childCount = ey8Var.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = ey8Var.getChildAt(i3);
                if (childAt instanceof wf0) {
                    dy8 dy8Var = ey8Var.H0;
                    int k2 = dy8Var.k(dy8Var.d.indexOf(childAt));
                    if (ey8Var.m1) {
                        k2--;
                    }
                    ImageReceiver imageReceiver = ((wf0) childAt).getImageReceiver();
                    boolean z = imageReceiver.x0;
                    if (k2 >= 0 && k2 < ey8Var.a1.size()) {
                        if (k2 == k) {
                            if (!z) {
                                imageReceiver.x0 = true;
                                imageReceiver.u0(false);
                            }
                            tq5 tq5Var2 = (tq5) ey8Var.a1.get(k2);
                            if (tq5Var2 != null) {
                                le4 I = le4.I(ey8Var.P0);
                                TLRPC.TL_fileLocationToBeDeprecated tL_fileLocationToBeDeprecated = tq5Var2.f;
                                if (tL_fileLocationToBeDeprecated != null) {
                                    le4.N.b(new ly3(I, tL_fileLocationToBeDeprecated, (byte) 22));
                                }
                            }
                        } else if (z) {
                            tn l = imageReceiver.l();
                            if (l != null && (tq5Var = (tq5) ey8Var.a1.get(k2)) != null) {
                                l.y(tq5Var.j, false, true);
                            }
                            imageReceiver.x0 = false;
                            imageReceiver.v0();
                        }
                    }
                }
            }
        }
    }

    @Override // crf
    public final void c(int i) {
    }
}

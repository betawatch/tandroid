// default package

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zr0 extends ga9 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gs0 b;

    public /* synthetic */ zr0(gs0 gs0Var, byte b) {
        this.a = b;
        this.b = gs0Var;
    }

    @Override // ga9
    public final void d(Rect rect, View view, RecyclerView recyclerView, ua9 ua9Var) {
        byte b = this.a;
        gs0 gs0Var = this.b;
        switch (b) {
            case 0:
                if (!(view instanceof dma)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    dma dmaVar = (dma) view;
                    gs0Var.f.getClass();
                    int S = RecyclerView.S(dmaVar);
                    int i = gs0Var.h.J;
                    dmaVar.b0 = S < i;
                    int i2 = S % i;
                    dmaVar.W = i2 == 0;
                    dmaVar.a0 = i2 == i - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
            default:
                if (!(view instanceof dma)) {
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                } else {
                    dma dmaVar2 = (dma) view;
                    gs0Var.r.getClass();
                    int S2 = RecyclerView.S(dmaVar2);
                    int i3 = gs0Var.s.J;
                    dmaVar2.b0 = S2 < i3;
                    int i4 = S2 % i3;
                    dmaVar2.W = i4 == 0;
                    dmaVar2.a0 = i4 == i3 - 1;
                    rect.left = 0;
                    rect.top = 0;
                    rect.bottom = 0;
                    rect.right = 0;
                    break;
                }
        }
    }
}

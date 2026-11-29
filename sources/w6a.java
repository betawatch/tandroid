// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final class w6a extends FrameLayout implements hn7 {
    public final b39 a;
    public final /* synthetic */ y6a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6a(y6a y6aVar, Context context) {
        super(context);
        this.b = y6aVar;
        this.a = new b39((byte) 3);
    }

    @Override // gn7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // hn7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        y6a y6aVar = this.b;
        lfb lfbVar = y6aVar.r;
        if (y6aVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = lfbVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        y6aVar.setOffset(f);
        lfbVar.f0 = f;
        x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        afb afbVar = lfbVar.w;
        if (afbVar != null) {
            afbVar.invalidate();
        }
    }

    @Override // gn7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // gn7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // gn7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        y6a y6aVar = this.b;
        lfb lfbVar = y6aVar.r;
        if (y6aVar.y <= 0) {
            float f = lfbVar.f0;
            float f2 = y6aVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            y6aVar.setOffset(f2);
            lfbVar.f0 = f2;
            x88 currentPeerView = lfbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            afb afbVar = lfbVar.w;
            if (afbVar != null) {
                afbVar.invalidate();
            }
        }
    }

    @Override // gn7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class vba extends FrameLayout implements qq7 {
    public final k89 a;
    public final /* synthetic */ xba b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vba(xba xbaVar, Context context) {
        super(context);
        this.b = xbaVar;
        this.a = new k89((byte) 3);
    }

    @Override // pq7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // qq7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        xba xbaVar = this.b;
        ukb ukbVar = xbaVar.r;
        if (xbaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = ukbVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        xbaVar.setOffset(f);
        ukbVar.f0 = f;
        zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        jkb jkbVar = ukbVar.w;
        if (jkbVar != null) {
            jkbVar.invalidate();
        }
    }

    @Override // pq7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // pq7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // pq7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        xba xbaVar = this.b;
        ukb ukbVar = xbaVar.r;
        if (xbaVar.y <= 0) {
            float f = ukbVar.f0;
            float f2 = xbaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            xbaVar.setOffset(f2);
            ukbVar.f0 = f2;
            zd8 currentPeerView = ukbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            jkb jkbVar = ukbVar.w;
            if (jkbVar != null) {
                jkbVar.invalidate();
            }
        }
    }

    @Override // pq7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

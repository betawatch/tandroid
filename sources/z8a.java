// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final class z8a extends FrameLayout implements oo7 {
    public final c59 a;
    public final /* synthetic */ b9a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z8a(b9a b9aVar, Context context) {
        super(context);
        this.b = b9aVar;
        this.a = new c59((byte) 3);
    }

    @Override // no7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // oo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        b9a b9aVar = this.b;
        nhb nhbVar = b9aVar.r;
        if (b9aVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = nhbVar.f0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        b9aVar.setOffset(f);
        nhbVar.f0 = f;
        xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        chb chbVar = nhbVar.w;
        if (chbVar != null) {
            chbVar.invalidate();
        }
    }

    @Override // no7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // no7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // no7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        b9a b9aVar = this.b;
        nhb nhbVar = b9aVar.r;
        if (b9aVar.y <= 0) {
            float f = nhbVar.f0;
            float f2 = b9aVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            b9aVar.setOffset(f2);
            nhbVar.f0 = f2;
            xa8 currentPeerView = nhbVar.o0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            chb chbVar = nhbVar.w;
            if (chbVar != null) {
                chbVar.invalidate();
            }
        }
    }

    @Override // no7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

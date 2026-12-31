// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final class z7a extends FrameLayout implements wo7 {
    public final n59 a;
    public final /* synthetic */ b8a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z7a(b8a b8aVar, Context context) {
        super(context);
        this.b = b8aVar;
        this.a = new n59((byte) 3);
    }

    @Override // vo7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // wo7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        b8a b8aVar = this.b;
        efb efbVar = b8aVar.r;
        if (b8aVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = efbVar.i0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        b8aVar.setOffset(f);
        efbVar.i0 = f;
        xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        ueb uebVar = efbVar.w;
        if (uebVar != null) {
            uebVar.invalidate();
        }
    }

    @Override // vo7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // vo7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // vo7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        b8a b8aVar = this.b;
        efb efbVar = b8aVar.r;
        if (b8aVar.y <= 0) {
            float f = efbVar.i0;
            float f2 = b8aVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            b8aVar.setOffset(f2);
            efbVar.i0 = f2;
            xb8 currentPeerView = efbVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            ueb uebVar = efbVar.w;
            if (uebVar != null) {
                uebVar.invalidate();
            }
        }
    }

    @Override // vo7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

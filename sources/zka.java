// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final class zka extends FrameLayout implements vx7 {
    public final mg9 a;
    public final /* synthetic */ bla b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zka(bla blaVar, Context context) {
        super(context);
        this.b = blaVar;
        this.a = new mg9((byte) 3);
    }

    @Override // ux7
    public final void k(int i, View view) {
        this.a.b = 0;
    }

    @Override // vx7
    public final void l(View view, int i, int i2, int i3, int i4, int i5, int[] iArr) {
        bla blaVar = this.b;
        kub kubVar = blaVar.r;
        if (blaVar.y > 0 || i4 == 0 || i2 != 0) {
            return;
        }
        float f = kubVar.i0;
        float f2 = i4 + f;
        if (f2 <= f) {
            f = f2;
        }
        blaVar.setOffset(f);
        kubVar.i0 = f;
        xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
        if (currentPeerView != null) {
            currentPeerView.invalidate();
        }
        ztb ztbVar = kubVar.w;
        if (ztbVar != null) {
            ztbVar.invalidate();
        }
    }

    @Override // ux7
    public final boolean n(View view, View view2, int i, int i2) {
        return this.b.y <= 0 && i == 2;
    }

    @Override // ux7
    public final void q(View view, View view2, int i, int i2) {
        this.a.b = i;
    }

    @Override // ux7
    public final void r(View view, int i, int i2, int[] iArr, int i3) {
        bla blaVar = this.b;
        kub kubVar = blaVar.r;
        if (blaVar.y <= 0) {
            float f = kubVar.i0;
            float f2 = blaVar.c;
            if (f >= f2 || i2 <= 0) {
                return;
            }
            float f3 = f + i2;
            iArr[1] = i2;
            if (f3 <= f2) {
                f2 = f3;
            }
            blaVar.setOffset(f2);
            kubVar.i0 = f2;
            xl8 currentPeerView = kubVar.r0.getCurrentPeerView();
            if (currentPeerView != null) {
                currentPeerView.invalidate();
            }
            ztb ztbVar = kubVar.w;
            if (ztbVar != null) {
                ztbVar.invalidate();
            }
        }
    }

    @Override // ux7
    public final void m(View view, int i, int i2, int i3, int i4, int i5) {
    }
}

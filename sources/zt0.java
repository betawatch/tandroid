// default package

import android.content.Context;
import android.graphics.Canvas;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class zt0 extends pd2 {
    public final /* synthetic */ byte Ye;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zt0(Context context, int i, boolean z, d57 d57Var, ule uleVar) {
        super(context, i, z, d57Var, uleVar);
        this.Ye = (byte) 1;
    }

    @Override // pd2
    public final void A4() {
        switch (this.Ye) {
            case 3:
                break;
            default:
                super.A4();
                break;
        }
    }

    @Override // pd2
    public final boolean M2() {
        switch (this.Ye) {
            case 0:
                return false;
            default:
                return super.M2();
        }
    }

    @Override // pd2
    public final void O3(dc7 dc7Var, xb7 xb7Var, boolean z, boolean z2, boolean z3) {
        switch (this.Ye) {
            case 2:
                apa.y();
                try {
                    P3(dc7Var, xb7Var, z, z2, z3, false);
                    return;
                } finally {
                }
            case 3:
                apa.y();
                try {
                    P3(dc7Var, xb7Var, z, z2, z3, false);
                    return;
                } finally {
                }
            default:
                super.O3(dc7Var, xb7Var, z, z2, z3);
                return;
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        switch (this.Ye) {
            case 2:
                apa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                }
            case 3:
                apa.y();
                try {
                    super.draw(canvas);
                    return;
                } finally {
                }
            default:
                super.draw(canvas);
                return;
        }
    }

    @Override // pd2
    public final int getParentWidth() {
        int i;
        int M;
        switch (this.Ye) {
            case 2:
                if (getMeasuredWidth() != 0) {
                    i = getMeasuredWidth();
                    M = nm.M(24.0f);
                } else {
                    i = nm.q.x;
                    M = nm.M(24.0f);
                }
                return i - M;
            case 3:
                return nu8.E(128.0f, nm.q.x, 2);
            default:
                return super.getParentWidth();
        }
    }

    @Override // android.view.View
    public final boolean isPressed() {
        switch (this.Ye) {
            case 1:
            case 2:
            case 3:
                return false;
            default:
                return super.isPressed();
        }
    }

    @Override // pd2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        switch (this.Ye) {
            case 2:
                apa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            case 3:
                apa.y();
                try {
                    super.onLayout(z, i, i2, i3, i4);
                    return;
                } finally {
                }
            default:
                super.onLayout(z, i, i2, i3, i4);
                return;
        }
    }

    @Override // pd2, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.Ye) {
            case 2:
                apa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            case 3:
                apa.y();
                try {
                    super.onMeasure(i, i2);
                    return;
                } finally {
                }
            default:
                super.onMeasure(i, i2);
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ zt0(Context context, int i, byte b) {
        super(context, i);
        this.Ye = b;
    }

    private final void E4() {
    }
}

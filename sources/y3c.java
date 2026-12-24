// default package

import android.graphics.Canvas;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class y3c extends eg2 {
    @Override // eg2
    public final void L3(fi7 fi7Var, ai7 ai7Var, boolean z, boolean z2, boolean z3) {
        yxa.y();
        try {
            M3(fi7Var, ai7Var, z, z2, z3, false);
        } finally {
            yxa.x();
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        yxa.y();
        try {
            super.draw(canvas);
        } finally {
            yxa.x();
        }
    }

    @Override // eg2
    public final int getParentWidth() {
        return j19.E(128.0f, cn.q.x, 2);
    }

    @Override // android.view.View
    public final boolean isPressed() {
        return false;
    }

    @Override // eg2, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        yxa.y();
        try {
            super.onLayout(z, i, i2, i3, i4);
        } finally {
            yxa.x();
        }
    }

    @Override // eg2, android.view.View
    public final void onMeasure(int i, int i2) {
        yxa.y();
        try {
            super.onMeasure(i, i2);
        } finally {
            yxa.x();
        }
    }

    @Override // eg2
    public final void v4() {
    }
}

// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public abstract class vh0 extends FrameLayout implements c28 {
    public final ewb a;
    public final ye9 b;
    public final pa6 c;

    public vh0(Context context, ewb ewbVar) {
        super(context);
        this.a = ewbVar;
        ye9 ye9Var = new ye9(context, ewbVar);
        this.b = ye9Var;
        ye9Var.setNestedScrollingEnabled(true);
        ye9Var.setAdapter(a());
        pa6 pa6Var = new pa6(1, false);
        this.c = pa6Var;
        ye9Var.setLayoutManager(pa6Var);
        ye9Var.setClipToPadding(false);
        addView(ye9Var, b1f.c(-1.0f, -1));
    }

    public df9 a() {
        return new wy0(this, (byte) 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        Paint V0 = jwb.V0("paintDivider", this.a);
        if (V0 == null) {
            V0 = jwb.j0;
        }
        canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, V0);
    }

    @Override // c28
    public void setOffset(float f) {
        if (Math.abs(f / getMeasuredWidth()) == 1.0f) {
            ye9 ye9Var = this.b;
            if (ye9Var.L(0) == null || ye9Var.L(0).a.getTop() != ye9Var.getPaddingTop()) {
                ye9Var.z0(0);
            }
        }
    }

    public void setTopOffset(int i) {
        this.b.setPadding(0, i, 0, 0);
    }
}

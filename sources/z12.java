// default package

import android.content.Context;
import android.widget.TextView;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class z12 extends a22 {
    public byte b;
    public final /* synthetic */ j22 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z12(j22 j22Var, Context context) {
        super(context);
        this.c = j22Var;
        setWillNotDraw(false);
        setFocusable(true);
        ysb ysbVar = j22Var.a;
        k25 k25Var = new k25(context);
        k25Var.d = ysbVar;
        k25Var.R = true;
        k25Var.U = true;
        TextView textView = k25Var.a;
        textView.setTextSize(1, 11.0f);
        textView.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
        k25Var.b(false);
        k25Var.b.setLayoutParams(uxe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        k25Var.x = ctb.v0(ctb.Tl, ysbVar);
        k25Var.s = ctb.v0(ctb.Rl, ysbVar);
        k25Var.w = ctb.v0(ctb.Sl, ysbVar);
        k25Var.a();
        this.a = k25Var;
        addView(k25Var, uxe.c(-1.0f, -1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(int i, String str, j25 j25Var) {
        this.a.setText(str);
        this.a.setTabAnimation(j25Var);
        this.b = i;
    }

    public final void b(boolean z) {
        this.a.f(((long) this.b) == this.c.f2, z);
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        b(false);
    }
}

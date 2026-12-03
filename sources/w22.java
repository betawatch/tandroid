// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final class w22 extends View {
    public final int a;
    public final x73 b;
    public final y45 c;
    public final y45 d;
    public int e;
    public int f;

    public w22(Context context, int i, x73 x73Var) {
        super(context);
        this.c = new y45(2);
        this.d = new y45(2);
        this.e = -1;
        this.f = -1;
        this.b = x73Var;
        this.a = i;
    }

    private int getStatusBarInset() {
        WeakHashMap weakHashMap = knc.a;
        d9d a = dnc.a(this);
        return a != null ? pl.I0(a, false).b : pl.m;
    }

    public final void a() {
        int width = getWidth();
        int statusBarInset = getStatusBarInset();
        if (width == this.e && statusBarInset == this.f) {
            return;
        }
        this.e = width;
        this.f = statusBarInset;
        int M = pl.M(12.0f) + statusBarInset;
        y45 y45Var = this.c;
        y45Var.c(M, 0);
        y45Var.setBounds(0, 0, width, pl.M(52.0f) + statusBarInset);
        y45 y45Var2 = this.d;
        y45Var2.c(statusBarInset / 3, 0);
        y45Var2.setBounds(0, 0, width, statusBarInset);
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        a();
        int i = this.a;
        x73 x73Var = this.b;
        int p1 = wtb.p1(0.5f, wtb.v0(i, x73Var));
        y45 y45Var = this.c;
        y45Var.b(p1);
        y45Var.draw(canvas);
        int p12 = wtb.p1(0.95f, wtb.v0(i, x73Var));
        y45 y45Var2 = this.d;
        y45Var2.b(p12);
        y45Var2.draw(canvas);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a();
    }
}

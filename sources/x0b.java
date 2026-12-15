// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class x0b extends r55 implements qb4 {
    public static final /* synthetic */ int w = 0;
    public final rb4 f;
    public final ip9 h;
    public final q55[] n;
    public final ayb r;
    public int s;

    public x0b(Context context, ayb aybVar, ip9 ip9Var) {
        super(context);
        this.f = new rb4(0, this, f73.h, 1600L);
        this.h = ip9Var;
        this.r = aybVar;
        int i = eyb.Fl;
        int p1 = eyb.p1(0.09411765f, eyb.u0(i, aybVar));
        eyb.p1(0.1254902f, eyb.u0(i, aybVar));
        this.e.setColor(p1);
        this.n = new q55[]{q55.c(context, aybVar, p55.I, 2131749381), q55.c(context, aybVar, p55.x, 2131749398), q55.c(context, aybVar, p55.L, 2131749379)};
        int i2 = 0;
        while (true) {
            q55[] q55VarArr = this.n;
            if (i2 >= q55VarArr.length) {
                q55VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(q55VarArr[i2], j3f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            q55[] q55VarArr = this.n;
            q55VarArr[i2].f(false, true);
            q55VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float X1 = bm.X1(f / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f));
        float X12 = bm.X1((f + 1.0f) / 3.0f, bm.M(8.0f), getMeasuredWidth() - bm.M(8.0f));
        int measuredHeight = getMeasuredHeight() - bm.M(8.0f);
        Rect rect = this.c;
        rect.set((int) X1, bm.M(8.0f), (int) X12, measuredHeight);
        int M = bm.M(this.b * 7.0f);
        Rect rect2 = this.d;
        rect2.set(rect);
        int i = -M;
        rect2.inset(i, i);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b();
    }

    @Override // qb4
    public final void u(int i, float f, float f2, rb4 rb4Var) {
        b();
        invalidate();
    }

    @Override // qb4
    public final void E(float f, int i) {
    }
}

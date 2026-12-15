// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z0b extends t55 implements qb4 {
    public static final /* synthetic */ int w = 0;
    public final rb4 f;
    public final kp9 h;
    public final s55[] n;
    public final cyb r;
    public int s;

    public z0b(Context context, cyb cybVar, kp9 kp9Var) {
        super(context);
        this.f = new rb4(0, this, f73.h, 1600L);
        this.h = kp9Var;
        this.r = cybVar;
        int i = gyb.Fl;
        int p1 = gyb.p1(0.09411765f, gyb.u0(i, cybVar));
        gyb.p1(0.1254902f, gyb.u0(i, cybVar));
        this.e.setColor(p1);
        this.n = new s55[]{s55.c(context, cybVar, r55.I, 2131749381), s55.c(context, cybVar, r55.x, 2131749398), s55.c(context, cybVar, r55.L, 2131749379)};
        int i2 = 0;
        while (true) {
            s55[] s55VarArr = this.n;
            if (i2 >= s55VarArr.length) {
                s55VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(s55VarArr[i2], l3f.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 27));
                i2++;
            }
        }
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            s55[] s55VarArr = this.n;
            s55VarArr[i2].f(false, true);
            s55VarArr[i].f(true, true);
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

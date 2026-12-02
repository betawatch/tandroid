// default package

import android.content.Context;
import android.graphics.Rect;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class xwa extends f35 implements ta4 {
    public static final /* synthetic */ int w = 0;
    public final ua4 f;
    public final bn9 h;
    public final e35[] n;
    public final stb r;
    public int s;

    public xwa(Context context, stb stbVar, bn9 bn9Var) {
        super(context);
        this.f = new ua4(0, this, j63.h, 1600L);
        this.h = bn9Var;
        this.r = stbVar;
        int i = xtb.Nl;
        int p1 = xtb.p1(0.09411765f, xtb.v0(i, stbVar));
        xtb.p1(0.1254902f, xtb.v0(i, stbVar));
        this.e.setColor(p1);
        this.n = new e35[]{e35.c(context, stbVar, d35.I, 2131749406), e35.c(context, stbVar, d35.x, 2131749423), e35.c(context, stbVar, d35.L, 2131749404)};
        int i2 = 0;
        while (true) {
            e35[] e35VarArr = this.n;
            if (i2 >= e35VarArr.length) {
                e35VarArr[0].f(true, false);
                return;
            } else {
                this.a.addView(e35VarArr[i2], tye.l(1.0f, 0, -1));
                this.n[i2].setOnClickListener(new w0(this, i2, (byte) 26));
                i2++;
            }
        }
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        b();
        invalidate();
    }

    public final void a(int i) {
        int i2 = this.s;
        if (i2 != i) {
            e35[] e35VarArr = this.n;
            e35VarArr[i2].f(false, true);
            e35VarArr[i].f(true, true);
            this.s = i;
            this.f.a(i);
            this.h.a(Integer.valueOf(i));
        }
    }

    public final void b() {
        float f = this.f.f;
        float V1 = ol.V1(f / 3.0f, ol.M(8.0f), getMeasuredWidth() - ol.M(8.0f));
        float V12 = ol.V1((f + 1.0f) / 3.0f, ol.M(8.0f), getMeasuredWidth() - ol.M(8.0f));
        int measuredHeight = getMeasuredHeight() - ol.M(8.0f);
        Rect rect = this.c;
        rect.set((int) V1, ol.M(8.0f), (int) V12, measuredHeight);
        int M = ol.M(this.b * 7.0f);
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

    @Override // ta4
    public final void G(float f, int i) {
    }
}

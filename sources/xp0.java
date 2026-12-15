// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public abstract class xp0 extends View {
    public final yha a;
    public final yp0 b;
    public final m8c c;
    public int d;
    public float e;

    public xp0(int i, ayb aybVar, Context context) {
        super(context);
        yha yhaVar = new yha(aybVar);
        this.a = yhaVar;
        this.b = new yp0(context, i, aybVar, yhaVar);
        m8c m8cVar = new m8c(i, this, aybVar, yhaVar, true);
        this.c = m8cVar;
        m8cVar.f = new vub("", 14.0f, bm.o());
    }

    public final void a(float f, int i) {
        this.d = i;
        this.e = f;
    }

    public int getSideMenuWidth() {
        return 0;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int sideMenuWidth = getSideMenuWidth();
        int measuredWidth = getMeasuredWidth();
        yp0 yp0Var = this.b;
        int i = ((measuredWidth - yp0Var.i) + sideMenuWidth) / 2;
        int M = bm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        yp0Var.setBounds(i, M, yp0Var.i + i, yp0Var.j + M);
        yp0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(40.0f) + this.b.j, TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        yp0 yp0Var = this.b;
        vub vubVar = yp0Var.e;
        TLRPC.User X1 = mj7.s1(yp0Var.b).X1(Long.valueOf(j));
        vub vubVar2 = yp0Var.f;
        vubVar2.l(1);
        vubVar2.o(9999.0f);
        vubVar2.p(ii6.a0(null, null, 2131753057, tlc.r(X1)));
        float b = (vubVar2.b() / 2.0f) * 1.2f;
        vubVar2.l(4);
        float f = (int) (bm.q.x * 0.95f);
        vubVar2.o(Math.min(f, b));
        if (vubVar2.b.getLineCount() > 2) {
            vubVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, vubVar2.b()), vubVar.b()) + bm.M(32.0f), f);
        float h = vubVar2.h() + vubVar.h() + bm.M(17.0f) + 0.0f + bm.M(70.0f) + bm.M(14.0f) + bm.M(4.0f) + bm.M(2.0f) + bm.M(20.0f) + bm.M(5.0f);
        yp0Var.i = (int) min;
        yp0Var.j = (int) h;
    }
}

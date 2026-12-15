// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public abstract class xp0 extends View {
    public final aia a;
    public final yp0 b;
    public final o8c c;
    public int d;
    public float e;

    public xp0(int i, cyb cybVar, Context context) {
        super(context);
        aia aiaVar = new aia(cybVar);
        this.a = aiaVar;
        this.b = new yp0(context, i, cybVar, aiaVar);
        o8c o8cVar = new o8c(i, this, cybVar, aiaVar, true);
        this.c = o8cVar;
        o8cVar.f = new xub("", 14.0f, bm.o());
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
        xub xubVar = yp0Var.e;
        TLRPC.User X1 = oj7.s1(yp0Var.b).X1(Long.valueOf(j));
        xub xubVar2 = yp0Var.f;
        xubVar2.l(1);
        xubVar2.o(9999.0f);
        xubVar2.p(ki6.a0(null, null, 2131753057, wlc.r(X1)));
        float b = (xubVar2.b() / 2.0f) * 1.2f;
        xubVar2.l(4);
        float f = (int) (bm.q.x * 0.95f);
        xubVar2.o(Math.min(f, b));
        if (xubVar2.b.getLineCount() > 2) {
            xubVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, xubVar2.b()), xubVar.b()) + bm.M(32.0f), f);
        float h = xubVar2.h() + xubVar.h() + bm.M(17.0f) + 0.0f + bm.M(70.0f) + bm.M(14.0f) + bm.M(4.0f) + bm.M(2.0f) + bm.M(20.0f) + bm.M(5.0f);
        yp0Var.i = (int) min;
        yp0Var.j = (int) h;
    }
}

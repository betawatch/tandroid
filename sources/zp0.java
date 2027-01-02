// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public abstract class zp0 extends View {
    public final d8a a;
    public final aq0 b;
    public final f5f c;
    public int d;
    public float e;

    public zp0(int i, ave aveVar, Context context) {
        super(context);
        d8a d8aVar = new d8a(aveVar);
        this.a = d8aVar;
        this.b = new aq0(context, i, aveVar, d8aVar);
        f5f f5fVar = new f5f(i, this, aveVar, d8aVar, true);
        this.c = f5fVar;
        f5fVar.f = new tre("", 14.0f, pm.o());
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
        aq0 aq0Var = this.b;
        int i = ((measuredWidth - aq0Var.i) + sideMenuWidth) / 2;
        int M = pm.M(34.0f);
        float f = sideMenuWidth;
        this.a.c(getMeasuredWidth(), this.d, f / 2.0f, this.e);
        this.c.c(canvas, getWidth(), f, 0.0f, 1.0f, 1.0f, false);
        aq0Var.setBounds(i, M, aq0Var.i + i, aq0Var.j + M);
        aq0Var.draw(canvas);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(40.0f) + this.b.j, TLObject.FLAG_30));
    }

    public void setDialogId(long j) {
        aq0 aq0Var = this.b;
        tre treVar = aq0Var.e;
        w8d b2 = rd7.w1(aq0Var.b).b2(Long.valueOf(j));
        tre treVar2 = aq0Var.f;
        treVar2.l(1);
        treVar2.o(9999.0f);
        treVar2.p(md6.a0(null, null, 2131753025, hif.r(b2)));
        float b = (treVar2.b() / 2.0f) * 1.2f;
        treVar2.l(4);
        float f = (int) (pm.q.x * 0.95f);
        treVar2.o(Math.min(f, b));
        if (treVar2.b.getLineCount() > 2) {
            treVar2.o(Math.min(f, b * 1.2f));
        }
        float min = Math.min(Math.max(Math.max(0.0f, treVar2.b()), treVar.b()) + pm.M(32.0f), f);
        float h = treVar2.h() + treVar.h() + pm.M(17.0f) + 0.0f + pm.M(70.0f) + pm.M(14.0f) + pm.M(4.0f) + pm.M(2.0f) + pm.M(20.0f) + pm.M(5.0f);
        aq0Var.i = (int) min;
        aq0Var.j = (int) h;
    }
}

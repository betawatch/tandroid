// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class ycb extends FrameLayout {
    public final u9b a;
    public final xcb b;
    public final xcb c;
    public final xcb d;
    public boolean e;
    public final s63 f;
    public final RectF h;

    public ycb(Context context, bqd bqdVar, u9b u9bVar) {
        super(context);
        this.f = new s63((byte) 13);
        this.h = new RectF();
        this.a = u9bVar;
        xcb xcbVar = new xcb(context, bqdVar);
        this.b = xcbVar;
        xcb xcbVar2 = new xcb(context, bqdVar);
        this.c = xcbVar2;
        xcb xcbVar3 = new xcb(context, bqdVar);
        this.d = xcbVar3;
        addView(xcbVar, hyg.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(xcbVar2, hyg.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
        addView(xcbVar3, hyg.d(-2, -2.0f, 51, 12.66f, 5.33f, 12.66f, 5.33f));
    }

    public final void a(ocb ocbVar, float f, boolean z, ocb ocbVar2, float f2, boolean z2, ocb ocbVar3, float f3, boolean z3) {
        u9b u9bVar = this.a;
        xcb xcbVar = this.b;
        if (ocbVar != null) {
            if (z) {
                f = Math.max(0.5f, f);
            }
            xcbVar.setVisibility(0);
            xcbVar.f(ocbVar.a, ocbVar.b, u9bVar);
            xcbVar.setTranslationY(an.M(36.0f) * ((f - 0.5f) / 1.5f));
        } else {
            xcbVar.setVisibility(4);
        }
        xcb xcbVar2 = this.c;
        if (ocbVar2 != null) {
            float max = ((z2 ? Math.max(0.5f, f2) : f2) - 0.5f) / 1.5f;
            xcbVar2.setVisibility(0);
            xcbVar2.f(ocbVar2.a, ocbVar2.b, u9bVar);
            xcbVar2.setTranslationY(an.M(36.0f) * max);
            if (z2 && max <= 0.0f && !this.e) {
                this.e = true;
                ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                ofFloat.addUpdateListener(new hm(xcbVar2, (byte) 2));
                ofFloat.setDuration(180L);
                ofFloat.start();
            }
        } else {
            xcbVar2.setVisibility(4);
        }
        xcb xcbVar3 = this.d;
        if (ocbVar3 == null) {
            xcbVar3.setVisibility(4);
            return;
        }
        float f4 = f3;
        if (z3) {
            f4 = Math.max(0.5f, f4);
        }
        xcbVar3.setVisibility(0);
        xcbVar3.f(ocbVar3.a, ocbVar3.b, u9bVar);
        xcbVar3.setTranslationY(an.M(36.0f) * ((f4 - 0.5f) / 1.5f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), q28.d4, 31);
        super.dispatchDraw(canvas);
        canvas.save();
        float width = getWidth();
        float M = an.M(8.0f);
        RectF rectF = this.h;
        rectF.set(0.0f, 0.0f, width, M);
        s63 s63Var = this.f;
        s63Var.l(canvas, rectF, 1, 1.0f);
        rectF.set(0.0f, getHeight() - an.M(8.0f), getWidth(), getHeight());
        s63Var.l(canvas, rectF, 3, 1.0f);
        canvas.restore();
        canvas.restore();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(37.66f), TLObject.FLAG_30));
    }
}

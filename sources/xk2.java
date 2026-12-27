// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.ShapeDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class xk2 extends ip {
    public final /* synthetic */ byte s;
    public Object w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xk2(FrameLayout frameLayout, Context context, byte b) {
        super(context, false, false, false);
        this.s = b;
        this.w = frameLayout;
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.s) {
            case 4:
                int measuredWidth = (int) ((getMeasuredWidth() - getDrawable().c()) - an.M(20.0f));
                Drawable drawable = (Drawable) this.w;
                drawable.setBounds(measuredWidth, g09.E(17.0f, getMeasuredHeight(), 2), an.M(17.0f) + measuredWidth, (an.M(17.0f) + getMeasuredHeight()) / 2);
                drawable.draw(canvas);
                super.dispatchDraw(canvas);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    @Override // android.view.View
    public final void invalidate() {
        switch (this.s) {
            case 3:
                super.invalidate();
                qy8 qy8Var = (qy8) this.w;
                sy8 sy8Var = qy8Var.d;
                if (qy8Var == sy8Var.k1.getPinnedHeader()) {
                    sy8Var.k1.invalidate();
                    break;
                }
                break;
            default:
                super.invalidate();
                break;
        }
    }

    @Override // ip, android.view.View
    public final void onDraw(Canvas canvas) {
        int q1;
        switch (this.s) {
            case 0:
                super.onDraw(canvas);
                ((zk2) this.w).f();
                break;
            case 1:
                ShapeDrawable shapeDrawable = (ShapeDrawable) this.w;
                if (shapeDrawable != null && shapeDrawable.getPaint().getColor() != (q1 = fqd.q1(0.15f, fqd.v0(null, fqd.F6, false)))) {
                    shapeDrawable.getPaint().setColor(q1);
                }
                shapeDrawable.setBounds(0, 0, (int) (getDrawable().c() + getPaddingLeft() + getPaddingRight()), getMeasuredHeight());
                shapeDrawable.draw(canvas);
                super.onDraw(canvas);
                break;
            case 5:
                canvas.save();
                canvas.translate(an.M(15.0f), 0.0f);
                super.onDraw(canvas);
                canvas.translate(((getMeasuredWidth() - d()) / 2.0f) - an.M(30.0f), an.M(11.0f));
                ((nde) this.w).b.draw(canvas);
                canvas.restore();
                break;
            default:
                super.onDraw(canvas);
                break;
        }
    }

    @Override // ip, android.view.View
    public final void onMeasure(int i, int i2) {
        switch (this.s) {
            case 2:
                ml6 ml6Var = (ml6) this.w;
                TextView textView = ml6Var.f;
                TextView textView2 = ml6Var.d;
                int size = View.MeasureSpec.getSize(i);
                if (size <= 0) {
                    size = an.q.x - an.M(20.0f);
                }
                super.onMeasure(View.MeasureSpec.makeMeasureSpec((int) ((size - g09.e(textView2, textView2.getPaint())) - g09.e(textView, textView.getPaint())), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(24.0f), TLObject.FLAG_30));
                break;
            default:
                super.onMeasure(i, i2);
                break;
        }
    }

    @Override // android.view.View
    public final boolean post(Runnable runnable) {
        switch (this.s) {
            case 3:
                sy8 sy8Var = ((qy8) this.w).d;
                po poVar = sy8.K1;
                return sy8Var.b.post(runnable);
            default:
                return super.post(runnable);
        }
    }

    @Override // android.view.View
    public final boolean postDelayed(Runnable runnable, long j) {
        switch (this.s) {
            case 3:
                sy8 sy8Var = ((qy8) this.w).d;
                po poVar = sy8.K1;
                return sy8Var.b.postDelayed(runnable, j);
            default:
                return super.postDelayed(runnable, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xk2(Context context, boolean z, boolean z2, boolean z3) {
        super(context, z, z2, z3);
        this.s = (byte) 1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk2(nde ndeVar, Context context) {
        super(context, true, true, true);
        this.s = (byte) 5;
        this.w = ndeVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk2(ml6 ml6Var, Context context) {
        super(context, false, true, true);
        this.s = (byte) 2;
        this.w = ml6Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xk2(lhb lhbVar, Context context, Drawable drawable) {
        super(context, false, false, false);
        this.s = (byte) 4;
        this.w = drawable;
    }
}

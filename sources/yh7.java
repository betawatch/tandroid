// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yh7 extends FrameLayout implements w6c {
    public final z6c a;
    public final jp b;
    public final jp c;

    public yh7(Context context, z6c z6cVar) {
        super(context);
        this.a = z6cVar;
        jp jpVar = new jp(true, true, true);
        this.b = jpVar;
        k93 k93Var = k93.h;
        jpVar.n(0.3f, 430L, k93Var);
        jpVar.x(cn.o());
        jpVar.u(d7c.u0(d7c.u8, z6cVar));
        jpVar.w(cn.M(18.0f));
        jpVar.q(!uo6.a0);
        jpVar.setCallback(this);
        Point point = cn.q;
        jpVar.N = point.x;
        jp jpVar2 = new jp(true, true, true);
        this.c = jpVar2;
        jpVar2.n(0.3f, 430L, k93Var);
        jpVar2.u(d7c.u0(d7c.v8, z6cVar));
        jpVar2.w(cn.M(14.0f));
        jpVar2.q(!uo6.a0);
        jpVar2.setCallback(this);
        jpVar2.N = point.x;
    }

    public final void a(CharSequence charSequence, boolean z) {
        this.c.t(charSequence, z && !uo6.a0, true);
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.v8));
    }

    public final void b(CharSequence charSequence, boolean z) {
        this.b.t(charSequence, z && !uo6.a0, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int M = cn.M(29.0f);
        int M2 = cn.M(18.83f);
        jp jpVar = this.c;
        float Y1 = cn.Y1(jpVar.i(), M, M2);
        int paddingLeft = getPaddingLeft();
        int i = (int) Y1;
        int M3 = i - cn.M(32.0f);
        int measuredWidth = getMeasuredWidth() - getPaddingRight();
        int M4 = cn.M(32.0f) + i;
        jp jpVar2 = this.b;
        jpVar2.setBounds(paddingLeft, M3, measuredWidth, M4);
        jpVar2.draw(canvas);
        jpVar.setBounds(getPaddingLeft(), r0 - cn.M(32.0f), getMeasuredWidth() - getPaddingRight(), cn.M(32.0f) + r0);
        jpVar.draw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(56.0f), TLObject.FLAG_30));
        setPadding(cn.M(18.0f), 0, cn.M(18.0f), 0);
    }

    @Override // w6c
    public final void updateColors() {
        try {
            jp jpVar = this.b;
            z6c z6cVar = this.a;
            if (jpVar != null) {
                jpVar.u(d7c.u0(d7c.u8, z6cVar));
            }
            jp jpVar2 = this.c;
            if (jpVar2 != null) {
                jpVar2.u(d7c.u0(d7c.v8, z6cVar));
            }
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.b == drawable || this.c == drawable || super.verifyDrawable(drawable);
    }
}

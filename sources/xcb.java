// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xcb extends FrameLayout {
    public int a;
    public final RectF b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ fdb e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xcb(fdb fdbVar, Context context) {
        super(context);
        this.e = fdbVar;
        this.b = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int i;
        float f;
        fdb fdbVar = this.e;
        int M = bm.M(6.0f) + (fdbVar.U1 - fdbVar.r0);
        int M2 = (fdbVar.U1 - fdbVar.r0) - bm.M(13.0f);
        int i2 = bm.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        if (this.c) {
            int i5 = fdbVar.r0;
            int i6 = i2 << 1;
            if (i3 + i5 < i6) {
                i3 -= Math.min(i2, (i6 - i3) - i5);
                f = 1.0f - Math.min(1.0f, (r3 << 1) / bm.m);
            } else {
                f = 1.0f;
            }
            int i7 = fdbVar.r0;
            int i8 = i3 + i7;
            int i9 = bm.m;
            i = i8 < i9 ? Math.min(i9, (i9 - i3) - i7) : 0;
        } else {
            i = 0;
            f = 1.0f;
        }
        fdbVar.q0.setBounds(0, i3, getMeasuredWidth(), getMeasuredHeight());
        fdbVar.q0.draw(canvas);
        RectF rectF = this.b;
        if (f != 1.0f) {
            nwb.s0.setColor(nwb.w0(nwb.h5, fdbVar.H0));
            rectF.set(fdbVar.s0, fdbVar.r0 + i3, getMeasuredWidth() - fdbVar.s0, bm.M(24.0f) + fdbVar.r0 + i3);
            canvas.drawRoundRect(rectF, bm.M(12.0f) * f, bm.M(12.0f) * f, nwb.s0);
        }
        int M3 = bm.M(36.0f);
        rectF.set((getMeasuredWidth() - M3) / 2, i4, (getMeasuredWidth() + M3) / 2, bm.M(4.0f) + i4);
        nwb.s0.setColor(nwb.w0(nwb.xj, fdbVar.H0));
        nwb.s0.setAlpha((int) (Math.max(0.0f, Math.min(1.0f, (i4 - bm.m) / bm.M(16.0f))) * r1.getAlpha()));
        canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), nwb.s0);
        boolean z = i > bm.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = bm.B(nwb.w0(nwb.h5, fdbVar.H0)) > 0.721f;
            boolean z3 = bm.B(nwb.v(nwb.w0(nwb.s8, fdbVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            bm.q3(fdbVar.getWindow(), z2);
        }
        if (i > 0) {
            nwb.s0.setColor(nwb.w0(nwb.h5, fdbVar.H0));
            canvas.drawRect(fdbVar.s0, bm.m - i, getMeasuredWidth() - fdbVar.s0, bm.m, nwb.s0);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            fdb fdbVar = this.e;
            if (fdbVar.U1 != 0 && motionEvent.getY() < fdbVar.U1) {
                fdbVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5 = this.a;
        int i6 = i3 - i;
        fdb fdbVar = this.e;
        if (i5 != i6) {
            this.a = i6;
            bdb bdbVar = fdbVar.j1;
            if (bdbVar != null && fdbVar.M1 != null) {
                bdbVar.f();
            }
        }
        super.onLayout(z, i, i2, i3, i4);
        fdbVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int max;
        int i3;
        int i4;
        int size = View.MeasureSpec.getSize(i2);
        fdb fdbVar = this.e;
        ArrayList arrayList = fdbVar.N1;
        fdbVar.W1 = true;
        int i5 = fdbVar.s0;
        setPadding(i5, bm.m, i5, 0);
        fdbVar.W1 = false;
        if (fdbVar.F0()) {
            int measuredWidth = fdbVar.i1.getMeasuredWidth();
            if (measuredWidth == 0) {
                measuredWidth = bm.q.x;
            }
            fdbVar.j1.d = Math.max(1, measuredWidth / bm.M(bm.R1() ? 60.0f : 45.0f));
            int size2 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / fdbVar.j1.d;
            fdbVar.E1 = size2;
            fdbVar.F1 = size2;
        } else {
            fdbVar.j1.d = 5;
            fdbVar.E1 = (View.MeasureSpec.getSize(i) - bm.M(36.0f)) / fdbVar.j1.d;
            fdbVar.F1 = bm.M(82.0f);
        }
        float f = fdbVar.j1.d;
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) fdbVar.i1.getLayoutParams();
        if (arrayList != null) {
            i4 = (Math.max(3, (int) Math.ceil(arrayList.size() / f)) * fdbVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + fdbVar.r0 + bm.m;
        } else {
            if (fdbVar.M1 != null) {
                i3 = (fdbVar.j1.n * fdbVar.F1) + (fdbVar.M1.size() * bm.M(60.0f)) + bm.M(8.0f) + marginLayoutParams.bottomMargin + fdbVar.r0;
                max = bm.M(24.0f);
            } else {
                max = (Math.max(fdbVar.F0() ? 2 : 3, fdbVar.I1 != null ? (int) Math.ceil(r4.documents.size() / f) : 0) * fdbVar.F1) + bm.M(48.0f) + marginLayoutParams.bottomMargin + fdbVar.r0;
                i3 = bm.m;
            }
            i4 = i3 + max;
        }
        if (fdbVar.F0()) {
            i4 = (int) ((fdbVar.F1 * 0.15f) + i4);
        }
        float f2 = size / 5.0f;
        int i6 = ((double) i4) < ((double) f2) * 3.2d ? 0 : (int) (f2 * 2.0f);
        if (i6 != 0 && i4 < size) {
            i6 -= size - i4;
        }
        if (i6 == 0) {
            i6 = fdbVar.r0;
        }
        if (fdbVar.M1 != null) {
            i6 += bm.M(8.0f);
        }
        if (fdbVar.i1.getPaddingTop() != i6) {
            fdbVar.W1 = true;
            fdbVar.i1.setPadding(bm.M(10.0f), i6, bm.M(10.0f), bm.M(8.0f));
            fdbVar.A1.setPadding(0, i6, 0, 0);
            fdbVar.W1 = false;
        }
        this.c = i4 >= size;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(Math.min(i4, size), TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.e.W1) {
            return;
        }
        super.requestLayout();
    }
}

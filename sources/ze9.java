// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.Utilities;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ze9 extends FrameLayout {
    public final mm a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ ef9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze9(ef9 ef9Var, Context context) {
        super(context);
        this.e = ef9Var;
        this.a = new mm(250L, this, v43.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        jdc jdcVar;
        View[] viewArr;
        acc G;
        ef9 ef9Var = this.e;
        View[] viewPages = ef9Var.l1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                df9 df9Var = (df9) view;
                FrameLayout frameLayout = df9Var.e;
                odc odcVar = df9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(df9Var.getTranslationX() / df9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = odcVar.getChildCount();
                    jdcVar = odcVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = odcVar.getChildAt(i3);
                    odcVar.f3.getClass();
                    int G2 = fb9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < jdcVar.E.size() && (G = jdcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (df9Var.getVisibility() == 0) {
                    jo0 jo0Var = df9Var.h;
                    float f3 = -jo0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= odcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = odcVar.getChildAt(i4);
                        odcVar.f3.getClass();
                        if (jdcVar.G(fb9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    jo0Var.setTranslationY(Math.max(hl.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) hl.m) ? 1.0f : 0.0f);
        float f4 = hl.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (hl.m * e);
        this.b = max;
        RectF rectF = hl.P;
        rectF.set(ef9Var.u0, max, getWidth() - ef9Var.u0, hl.M(8.0f) + getHeight());
        float V1 = hl.V1(e, hl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, V1, V1, ef9Var.m1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, V1, V1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) hl.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = hl.B(xrb.v0(xrb.h5, ef9Var.J0)) > 0.721f;
            boolean z3 = hl.B(xrb.v(xrb.v0(xrb.s8, ef9Var.J0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            hl.o3(ef9Var.getWindow(), z2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || motionEvent.getY() >= this.b) {
            return super.dispatchTouchEvent(motionEvent);
        }
        this.e.dismiss();
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        return super.drawChild(canvas, view, j);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i2), TLObject.FLAG_30));
    }
}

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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class yh9 extends FrameLayout {
    public final um a;
    public float b;
    private final Path c;
    public Boolean d;
    public final /* synthetic */ di9 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yh9(di9 di9Var, Context context) {
        super(context);
        this.e = di9Var;
        this.a = new um(250L, this, j63.h);
        this.c = new Path();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        ahc ahcVar;
        View[] viewArr;
        rfc G;
        di9 di9Var = this.e;
        View[] viewPages = di9Var.h1.getViewPages();
        float f = 0.0f;
        this.b = 0.0f;
        int length = viewPages.length;
        int i = 0;
        while (i < length) {
            View view = viewPages[i];
            if (view == null) {
                viewArr = viewPages;
            } else {
                ci9 ci9Var = (ci9) view;
                FrameLayout frameLayout = ci9Var.e;
                fhc fhcVar = ci9Var.f;
                float i2 = Utilities.i(1.0f - Math.abs(ci9Var.getTranslationX() / ci9Var.getMeasuredWidth()), 1.0f, f);
                float f2 = this.b;
                float paddingTop = frameLayout.getPaddingTop();
                int i3 = 0;
                while (true) {
                    int childCount = fhcVar.getChildCount();
                    ahcVar = fhcVar.g3;
                    if (i3 >= childCount) {
                        break;
                    }
                    View childAt = fhcVar.getChildAt(i3);
                    fhcVar.f3.getClass();
                    int G2 = fe9.G(childAt);
                    View[] viewArr2 = viewPages;
                    if (G2 >= 0 && G2 < ahcVar.E.size() && (G = ahcVar.G(G2)) != null && G.a == 28) {
                        paddingTop = childAt.getY() + frameLayout.getPaddingTop();
                    }
                    i3++;
                    viewPages = viewArr2;
                }
                viewArr = viewPages;
                this.b = (paddingTop * i2) + f2;
                if (ci9Var.getVisibility() == 0) {
                    hp0 hp0Var = ci9Var.h;
                    float f3 = -hp0Var.getHeight();
                    int i4 = 0;
                    while (true) {
                        if (i4 >= fhcVar.getChildCount()) {
                            break;
                        }
                        View childAt2 = fhcVar.getChildAt(i4);
                        fhcVar.f3.getClass();
                        if (ahcVar.G(fe9.G(childAt2)).a == 28) {
                            f3 = childAt2.getY() + frameLayout.getPaddingTop();
                            break;
                        }
                        i4++;
                    }
                    hp0Var.setTranslationY(Math.max(pl.m, f3));
                }
            }
            i++;
            viewPages = viewArr;
            f = 0.0f;
        }
        float e = this.a.e(false, this.b <= ((float) pl.m) ? 1.0f : 0.0f);
        float f4 = pl.m;
        float f5 = f4 * e;
        float max = Math.max(f4, this.b) - (pl.m * e);
        this.b = max;
        RectF rectF = pl.P;
        rectF.set(di9Var.s0, max, getWidth() - di9Var.s0, pl.M(8.0f) + getHeight());
        float W1 = pl.W1(e, pl.M(14.0f), 0);
        canvas.drawRoundRect(rectF, W1, W1, di9Var.i1);
        canvas.save();
        this.c.rewind();
        this.c.addRoundRect(rectF, W1, W1, Path.Direction.CW);
        canvas.clipPath(this.c);
        super.dispatchDraw(canvas);
        canvas.restore();
        boolean z = f5 > ((float) pl.m) / 2.0f;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pl.B(lvb.v0(lvb.h5, di9Var.H0)) > 0.721f;
            boolean z3 = pl.B(lvb.v(lvb.v0(lvb.s8, di9Var.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pl.p3(di9Var.getWindow(), z2);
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

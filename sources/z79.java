// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class z79 extends FrameLayout {
    public final n79 a;
    public final n79 b;
    public final eg0 c;
    public ld8 d;
    public y79 e;
    public int f;

    public z79(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        n79 n79Var = new n79(activity);
        this.a = n79Var;
        n79 n79Var2 = new n79(activity);
        this.b = n79Var2;
        n79Var.f(R.raw.star_stroke, 37, 37, null);
        n79Var2.f(R.raw.star_fill, 37, 37, null);
        n79Var2.setAlpha(0.0f);
        addView(n79Var, sye.c(37.0f, 37));
        addView(n79Var2, sye.c(37.0f, 37));
        eg0 h0 = wtb.h0(ol.M(37.0f), 0, lo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        y79 y79Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            y79 y79Var2 = this.e;
            if (y79Var2 != null) {
                z79[] z79VarArr = (z79[]) ((gp0) ((h48) y79Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    z79 z79Var = z79VarArr[b];
                    n79 n79Var = z79Var.a;
                    n79 n79Var2 = z79Var.b;
                    n79Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    n79Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < z79VarArr.length; i++) {
                    z79 z79Var2 = z79VarArr[i];
                    n79 n79Var3 = z79Var2.a;
                    n79 n79Var4 = z79Var2.b;
                    n79Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    n79Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            y79 y79Var3 = this.e;
            if (y79Var3 != null) {
                z79[] z79VarArr2 = (z79[]) ((gp0) ((h48) y79Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    z79 z79Var3 = z79VarArr2[i2];
                    n79 n79Var5 = z79Var3.a;
                    n79 n79Var6 = z79Var3.b;
                    n79Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    n79Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ld8 ld8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                gp0 gp0Var = (gp0) ld8Var.b;
                Activity activity = (Activity) ld8Var.c;
                if (i5 >= 4) {
                    n79 n79Var7 = new n79(activity);
                    int M = ol.M(133.0f);
                    n79Var7.f(R.raw.rate, ds7.Q1, ds7.Q1, null);
                    int[] iArr2 = new int[2];
                    gp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    gp0Var.addView(n79Var7, sye.c(133.0f, ds7.Q1));
                    float f = M / 2.0f;
                    n79Var7.setTranslationX((width - i6) - f);
                    n79Var7.setTranslationY((height - i7) - f);
                    n79Var7.setOnAnimationEndListener(new x79(gp0Var, n79Var7, b));
                    n79Var7.d();
                }
                ypc ypcVar = (ypc) gp0Var.e;
                if (ypcVar != null) {
                    ypcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (y79Var = this.e) != null) {
            for (z79 z79Var4 : (z79[]) ((gp0) ((h48) y79Var).b).d) {
                n79 n79Var8 = z79Var4.a;
                n79 n79Var9 = z79Var4.b;
                n79Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                n79Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        eg0 eg0Var = this.c;
        if (eg0Var != null) {
            eg0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        eg0 eg0Var = this.c;
        if (eg0Var != null) {
            eg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        eg0 eg0Var = this.c;
        eg0Var.setBounds(0, 0, width, height);
        eg0Var.draw(canvas);
    }

    public void setAllStarsProvider(y79 y79Var) {
        this.e = y79Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}

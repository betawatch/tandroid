// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class xa9 extends FrameLayout {
    public final la9 a;
    public final la9 b;
    public final pg0 c;
    public gg8 d;
    public wa9 e;
    public int f;

    public xa9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        la9 la9Var = new la9(activity);
        this.a = la9Var;
        la9 la9Var2 = new la9(activity);
        this.b = la9Var2;
        la9Var.f(R.raw.star_stroke, 37, 37, null);
        la9Var2.f(R.raw.star_fill, 37, 37, null);
        la9Var2.setAlpha(0.0f);
        addView(la9Var, k1f.c(37.0f, 37));
        addView(la9Var2, k1f.c(37.0f, 37));
        pg0 h0 = nwb.h0(bm.M(37.0f), 0, vo2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        wa9 wa9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            wa9 wa9Var2 = this.e;
            if (wa9Var2 != null) {
                xa9[] xa9VarArr = (xa9[]) ((rp0) ((p68) wa9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    xa9 xa9Var = xa9VarArr[b];
                    la9 la9Var = xa9Var.a;
                    la9 la9Var2 = xa9Var.b;
                    la9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    la9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < xa9VarArr.length; i++) {
                    xa9 xa9Var2 = xa9VarArr[i];
                    la9 la9Var3 = xa9Var2.a;
                    la9 la9Var4 = xa9Var2.b;
                    la9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    la9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            wa9 wa9Var3 = this.e;
            if (wa9Var3 != null) {
                xa9[] xa9VarArr2 = (xa9[]) ((rp0) ((p68) wa9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    xa9 xa9Var3 = xa9VarArr2[i2];
                    la9 la9Var5 = xa9Var3.a;
                    la9 la9Var6 = xa9Var3.b;
                    la9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    la9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                gg8 gg8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                rp0 rp0Var = (rp0) gg8Var.b;
                Activity activity = (Activity) gg8Var.c;
                if (i5 >= 4) {
                    la9 la9Var7 = new la9(activity);
                    int M = bm.M(133.0f);
                    la9Var7.f(R.raw.rate, dv7.Q1, dv7.Q1, null);
                    int[] iArr2 = new int[2];
                    rp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    rp0Var.addView(la9Var7, k1f.c(133.0f, dv7.Q1));
                    float f = M / 2.0f;
                    la9Var7.setTranslationX((width - i6) - f);
                    la9Var7.setTranslationY((height - i7) - f);
                    la9Var7.setOnAnimationEndListener(new va9(rp0Var, la9Var7, b));
                    la9Var7.d();
                }
                osc oscVar = (osc) rp0Var.e;
                if (oscVar != null) {
                    oscVar.b.M = i5;
                }
            }
        } else if (action == 3 && (wa9Var = this.e) != null) {
            for (xa9 xa9Var4 : (xa9[]) ((rp0) ((p68) wa9Var).b).d) {
                la9 la9Var8 = xa9Var4.a;
                la9 la9Var9 = xa9Var4.b;
                la9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                la9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        pg0 pg0Var = this.c;
        if (pg0Var != null) {
            pg0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        pg0 pg0Var = this.c;
        pg0Var.setBounds(0, 0, width, height);
        pg0Var.draw(canvas);
    }

    public void setAllStarsProvider(wa9 wa9Var) {
        this.e = wa9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}

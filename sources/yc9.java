// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class yc9 extends FrameLayout {
    public final lc9 a;
    public final lc9 b;
    public final qw9 c;
    public ve8 d;
    public xc9 e;
    public int f;

    public yc9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        lc9 lc9Var = new lc9(activity);
        this.a = lc9Var;
        lc9 lc9Var2 = new lc9(activity);
        this.b = lc9Var2;
        lc9Var.f(R.raw.star_stroke, 37, 37, null);
        lc9Var2.f(R.raw.star_fill, 37, 37, null);
        lc9Var2.setAlpha(0.0f);
        addView(lc9Var, euh.c(37.0f, 37));
        addView(lc9Var2, euh.c(37.0f, 37));
        qw9 g0 = yle.g0(nm.M(37.0f), 0, so2.p(-1, 76));
        this.c = g0;
        g0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        xc9 xc9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            xc9 xc9Var2 = this.e;
            if (xc9Var2 != null) {
                yc9[] yc9VarArr = (yc9[]) ((fq0) ((o79) xc9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    yc9 yc9Var = yc9VarArr[b];
                    lc9 lc9Var = yc9Var.a;
                    lc9 lc9Var2 = yc9Var.b;
                    lc9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    lc9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < yc9VarArr.length; i++) {
                    yc9 yc9Var2 = yc9VarArr[i];
                    lc9 lc9Var3 = yc9Var2.a;
                    lc9 lc9Var4 = yc9Var2.b;
                    lc9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    lc9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            xc9 xc9Var3 = this.e;
            if (xc9Var3 != null) {
                yc9[] yc9VarArr2 = (yc9[]) ((fq0) ((o79) xc9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    yc9 yc9Var3 = yc9VarArr2[i2];
                    lc9 lc9Var5 = yc9Var3.a;
                    lc9 lc9Var6 = yc9Var3.b;
                    lc9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    lc9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ve8 ve8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                fq0 fq0Var = (fq0) ve8Var.b;
                Activity activity = (Activity) ve8Var.c;
                if (i5 >= 4) {
                    lc9 lc9Var7 = new lc9(activity);
                    int M = nm.M(133.0f);
                    lc9Var7.f(R.raw.rate, ex7.Q1, ex7.Q1, null);
                    int[] iArr2 = new int[2];
                    fq0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    fq0Var.addView(lc9Var7, euh.c(133.0f, ex7.Q1));
                    float f = M / 2.0f;
                    lc9Var7.setTranslationX((width - i6) - f);
                    lc9Var7.setTranslationY((height - i7) - f);
                    lc9Var7.setOnAnimationEndListener(new wc9(fq0Var, lc9Var7, b));
                    lc9Var7.d();
                }
                ukf ukfVar = (ukf) fq0Var.e;
                if (ukfVar != null) {
                    ukfVar.b.P = i5;
                }
            }
        } else if (action == 3 && (xc9Var = this.e) != null) {
            for (yc9 yc9Var4 : (yc9[]) ((fq0) ((o79) xc9Var).b).d) {
                lc9 lc9Var8 = yc9Var4.a;
                lc9 lc9Var9 = yc9Var4.b;
                lc9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                lc9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        qw9 qw9Var = this.c;
        if (qw9Var != null) {
            qw9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        qw9 qw9Var = this.c;
        if (qw9Var != null) {
            qw9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        qw9 qw9Var = this.c;
        qw9Var.setBounds(0, 0, width, height);
        qw9Var.draw(canvas);
    }

    public void setAllStarsProvider(xc9 xc9Var) {
        this.e = xc9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}

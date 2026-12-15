// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vb9 extends FrameLayout {
    public final jb9 a;
    public final jb9 b;
    public final zv9 c;
    public se8 d;
    public ub9 e;
    public int f;

    public vb9(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        jb9 jb9Var = new jb9(activity);
        this.a = jb9Var;
        jb9 jb9Var2 = new jb9(activity);
        this.b = jb9Var2;
        jb9Var.f(R.raw.star_stroke, 37, 37, null);
        jb9Var2.f(R.raw.star_fill, 37, 37, null);
        jb9Var2.setAlpha(0.0f);
        addView(jb9Var, l3f.c(37.0f, 37));
        addView(jb9Var2, l3f.c(37.0f, 37));
        zv9 f0 = gyb.f0(bm.M(37.0f), 0, hp2.o(-1, 76));
        this.c = f0;
        f0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        ub9 ub9Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            ub9 ub9Var2 = this.e;
            if (ub9Var2 != null) {
                vb9[] vb9VarArr = (vb9[]) ((sp0) ((a88) ub9Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    vb9 vb9Var = vb9VarArr[b];
                    jb9 jb9Var = vb9Var.a;
                    jb9 jb9Var2 = vb9Var.b;
                    jb9Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    jb9Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < vb9VarArr.length; i++) {
                    vb9 vb9Var2 = vb9VarArr[i];
                    jb9 jb9Var3 = vb9Var2.a;
                    jb9 jb9Var4 = vb9Var2.b;
                    jb9Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    jb9Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            ub9 ub9Var3 = this.e;
            if (ub9Var3 != null) {
                vb9[] vb9VarArr2 = (vb9[]) ((sp0) ((a88) ub9Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    vb9 vb9Var3 = vb9VarArr2[i2];
                    jb9 jb9Var5 = vb9Var3.a;
                    jb9 jb9Var6 = vb9Var3.b;
                    jb9Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    jb9Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                se8 se8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                sp0 sp0Var = (sp0) se8Var.b;
                Activity activity = (Activity) se8Var.c;
                if (i5 >= 4) {
                    jb9 jb9Var7 = new jb9(activity);
                    int M = bm.M(133.0f);
                    jb9Var7.f(R.raw.rate, uv7.Q1, uv7.Q1, null);
                    int[] iArr2 = new int[2];
                    sp0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    sp0Var.addView(jb9Var7, l3f.c(133.0f, uv7.Q1));
                    float f = M / 2.0f;
                    jb9Var7.setTranslationX((width - i6) - f);
                    jb9Var7.setTranslationY((height - i7) - f);
                    jb9Var7.setOnAnimationEndListener(new tb9(sp0Var, jb9Var7, b));
                    jb9Var7.d();
                }
                kuc kucVar = (kuc) sp0Var.e;
                if (kucVar != null) {
                    kucVar.b.M = i5;
                }
            }
        } else if (action == 3 && (ub9Var = this.e) != null) {
            for (vb9 vb9Var4 : (vb9[]) ((sp0) ((a88) ub9Var).b).d) {
                jb9 jb9Var8 = vb9Var4.a;
                jb9 jb9Var9 = vb9Var4.b;
                jb9Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                jb9Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        zv9 zv9Var = this.c;
        if (zv9Var != null) {
            zv9Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        zv9 zv9Var = this.c;
        if (zv9Var != null) {
            zv9Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        zv9 zv9Var = this.c;
        zv9Var.setBounds(0, 0, width, height);
        zv9Var.draw(canvas);
    }

    public void setAllStarsProvider(ub9 ub9Var) {
        this.e = ub9Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}

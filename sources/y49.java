// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class y49 extends FrameLayout {
    public final m49 a;
    public final m49 b;
    public final hf0 c;
    public ka8 d;
    public x49 e;
    public int f;

    public y49(Activity activity) {
        super(activity);
        this.f = 0;
        setWillNotDraw(false);
        m49 m49Var = new m49(activity);
        this.a = m49Var;
        m49 m49Var2 = new m49(activity);
        this.b = m49Var2;
        m49Var.f(R.raw.star_stroke, 37, 37, null);
        m49Var2.f(R.raw.star_fill, 37, 37, null);
        m49Var2.setAlpha(0.0f);
        addView(m49Var, que.c(37.0f, 37));
        addView(m49Var2, que.c(37.0f, 37));
        hf0 h0 = pqb.h0(gl.M(37.0f), 0, en2.o(-1, 76));
        this.c = h0;
        h0.setCallback(this);
        setClickable(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        x49 x49Var;
        int action = motionEvent.getAction();
        byte b = 0;
        if (action == 0) {
            x49 x49Var2 = this.e;
            if (x49Var2 != null) {
                y49[] y49VarArr = (y49[]) ((jo0) ((t08) x49Var2).b).d;
                while (true) {
                    if (b > this.f) {
                        break;
                    }
                    y49 y49Var = y49VarArr[b];
                    m49 m49Var = y49Var.a;
                    m49 m49Var2 = y49Var.b;
                    m49Var.animate().alpha(0.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    m49Var2.animate().alpha(1.0f).scaleX(0.8f).scaleY(0.8f).setDuration(250L).start();
                    b++;
                }
                for (int i = r7 + 1; i < y49VarArr.length; i++) {
                    y49 y49Var2 = y49VarArr[i];
                    m49 m49Var3 = y49Var2.a;
                    m49 m49Var4 = y49Var2.b;
                    m49Var3.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    m49Var4.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
        } else if (action == 1) {
            x49 x49Var3 = this.e;
            if (x49Var3 != null) {
                y49[] y49VarArr2 = (y49[]) ((jo0) ((t08) x49Var3).b).d;
                for (int i2 = 0; i2 <= this.f; i2++) {
                    y49 y49Var3 = y49VarArr2[i2];
                    m49 m49Var5 = y49Var3.a;
                    m49 m49Var6 = y49Var3.b;
                    m49Var5.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                    m49Var6.animate().scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                }
            }
            if (this.d != null) {
                int[] iArr = new int[2];
                getLocationOnScreen(iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                ka8 ka8Var = this.d;
                float width = (getWidth() / 2.0f) + i3;
                float height = (getHeight() / 2.0f) + i4;
                int i5 = this.f + 1;
                jo0 jo0Var = (jo0) ka8Var.b;
                Activity activity = (Activity) ka8Var.c;
                if (i5 >= 4) {
                    m49 m49Var7 = new m49(activity);
                    int M = gl.M(133.0f);
                    m49Var7.f(R.raw.rate, ep7.Q1, ep7.Q1, null);
                    int[] iArr2 = new int[2];
                    jo0Var.getLocationOnScreen(iArr2);
                    int i6 = iArr2[0];
                    int i7 = iArr2[1];
                    jo0Var.addView(m49Var7, que.c(133.0f, ep7.Q1));
                    float f = M / 2.0f;
                    m49Var7.setTranslationX((width - i6) - f);
                    m49Var7.setTranslationY((height - i7) - f);
                    m49Var7.setOnAnimationEndListener(new w49(jo0Var, m49Var7, b));
                    m49Var7.d();
                }
                omc omcVar = (omc) jo0Var.e;
                if (omcVar != null) {
                    omcVar.b.M = i5;
                }
            }
        } else if (action == 3 && (x49Var = this.e) != null) {
            for (y49 y49Var4 : (y49[]) ((jo0) ((t08) x49Var).b).d) {
                m49 m49Var8 = y49Var4.a;
                m49 m49Var9 = y49Var4.b;
                m49Var8.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
                m49Var9.animate().alpha(0.0f).scaleX(1.0f).scaleY(1.0f).setDuration(250L).start();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        hf0 hf0Var = this.c;
        if (hf0Var != null) {
            hf0Var.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int width = getWidth();
        int height = getHeight();
        hf0 hf0Var = this.c;
        hf0Var.setBounds(0, 0, width, height);
        hf0Var.draw(canvas);
    }

    public void setAllStarsProvider(x49 x49Var) {
        this.e = x49Var;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return this.c == drawable || super.verifyDrawable(drawable);
    }
}

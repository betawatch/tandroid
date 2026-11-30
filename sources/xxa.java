// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class xxa extends View implements hqb {
    public final fe0 a;
    public final vxa b;
    public final lm c;
    public boolean d;
    public wxa e;
    public boolean f;
    public boolean h;

    public xxa(Context context) {
        super(context);
        vxa vxaVar = new vxa();
        vxaVar.c = -16777216;
        vxaVar.d = -1;
        this.b = vxaVar;
        lm lmVar = new lm(new uxa(this, (byte) 0), 380L, t43.h);
        this.c = lmVar;
        fe0 fe0Var = new fe0(context);
        this.a = fe0Var;
        fe0Var.setCallback(this);
        this.d = false;
        lmVar.e(false, 0.0f);
        a();
    }

    public final void a() {
        boolean z = this.h && this.f;
        this.d = z;
        this.c.d(z);
        setEnabled(this.d);
        setClickable(this.d);
        invalidate();
    }

    public float getVisibilityFactor() {
        return this.c.c;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.a.getClass();
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.a.getClass();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float d = this.c.d(this.d);
        int D = km8.D(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - gl.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(D, measuredHeight);
        canvas.scale(d, d, 0.0f, gl.M(12.0f));
        int M = gl.M(24.0f);
        int M2 = gl.M(24.0f);
        fe0 fe0Var = this.a;
        fe0Var.setBounds(0, 0, M, M2);
        vxa vxaVar = this.b;
        int i = vxaVar.c;
        if (fe0Var.f != i) {
            fe0Var.f = i;
            if (fe0Var.c != null) {
                fe0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                fe0Var.invalidateSelf();
            }
        }
        int i2 = vxaVar.d;
        if (fe0Var.e != i2) {
            fe0Var.e = i2;
            Drawable drawable = fe0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                fe0Var.invalidateSelf();
            }
        }
        int i3 = vxaVar.c | (-16777216);
        if (fe0Var.h != i3) {
            fe0Var.h = i3;
            fe0Var.b.v(i3, false);
            fe0Var.invalidateSelf();
        }
        fe0Var.draw(canvas);
        canvas.restore();
    }

    public void set(TL_stars.Tl_starsRating tl_starsRating) {
        int b;
        this.f = tl_starsRating != null;
        a();
        if (tl_starsRating == null) {
            return;
        }
        int i = tl_starsRating.level;
        fe0 fe0Var = this.a;
        if (fe0Var.r != i || fe0Var.c == null || fe0Var.d == null) {
            fe0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            fe0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = bwe.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = fe0Var.a;
            if (fe0Var.n != b || fe0Var.c == null || fe0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(fe0.s[i2]).mutate();
                fe0Var.c = mutate;
                int i3 = fe0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(fe0.s[i2 + 1]).mutate();
                fe0Var.d = mutate2;
                mutate2.setColorFilter(fe0Var.f, mode);
                fe0Var.n = b;
                Drawable drawable = fe0Var.c;
                if (drawable != null) {
                    drawable.setBounds(fe0Var.getBounds());
                }
                Drawable drawable2 = fe0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(fe0Var.getBounds());
                }
            }
            fe0Var.invalidateSelf();
        }
        setContentDescription(sc6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(wxa wxaVar) {
        this.e = wxaVar;
    }

    public void setParentExpanded(float f) {
        vxa vxaVar = this.b;
        vxaVar.e = f;
        vxaVar.a(vxaVar.a);
        invalidate();
    }

    public void setResourcesProvider(kqb kqbVar) {
        this.b.b = kqbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // hqb
    public final void updateColors() {
        try {
            vxa vxaVar = this.b;
            vxaVar.a(vxaVar.a);
            invalidate();
        } catch (Exception e) {
            yc4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

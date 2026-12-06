// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y2b extends View implements kvb {
    public final if0 a;
    public final w2b b;
    public final zm c;
    public boolean d;
    public x2b e;
    public boolean f;
    public boolean h;

    public y2b(Context context) {
        super(context);
        w2b w2bVar = new w2b();
        w2bVar.c = -16777216;
        w2bVar.d = -1;
        this.b = w2bVar;
        zm zmVar = new zm(new v2b(this, (byte) 0), 380L, n63.h);
        this.c = zmVar;
        if0 if0Var = new if0(context);
        this.a = if0Var;
        if0Var.setCallback(this);
        this.d = false;
        zmVar.e(false, 0.0f);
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
        int E = er8.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - ul.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(d, d, 0.0f, ul.M(12.0f));
        int M = ul.M(24.0f);
        int M2 = ul.M(24.0f);
        if0 if0Var = this.a;
        if0Var.setBounds(0, 0, M, M2);
        w2b w2bVar = this.b;
        int i = w2bVar.c;
        if (if0Var.f != i) {
            if0Var.f = i;
            if (if0Var.c != null) {
                if0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                if0Var.invalidateSelf();
            }
        }
        int i2 = w2bVar.d;
        if (if0Var.e != i2) {
            if0Var.e = i2;
            Drawable drawable = if0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                if0Var.invalidateSelf();
            }
        }
        int i3 = w2bVar.c | (-16777216);
        if (if0Var.h != i3) {
            if0Var.h = i3;
            if0Var.b.v(i3, false);
            if0Var.invalidateSelf();
        }
        if0Var.draw(canvas);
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
        if0 if0Var = this.a;
        if (if0Var.r != i || if0Var.c == null || if0Var.d == null) {
            if0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            if0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = t1f.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = if0Var.a;
            if (if0Var.n != b || if0Var.c == null || if0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(if0.s[i2]).mutate();
                if0Var.c = mutate;
                int i3 = if0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(if0.s[i2 + 1]).mutate();
                if0Var.d = mutate2;
                mutate2.setColorFilter(if0Var.f, mode);
                if0Var.n = b;
                Drawable drawable = if0Var.c;
                if (drawable != null) {
                    drawable.setBounds(if0Var.getBounds());
                }
                Drawable drawable2 = if0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(if0Var.getBounds());
                }
            }
            if0Var.invalidateSelf();
        }
        setContentDescription(fg6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(x2b x2bVar) {
        this.e = x2bVar;
    }

    public void setParentExpanded(float f) {
        w2b w2bVar = this.b;
        w2bVar.e = f;
        w2bVar.a(w2bVar.a);
        invalidate();
    }

    public void setResourcesProvider(nvb nvbVar) {
        this.b.b = nvbVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // kvb
    public final void updateColors() {
        try {
            w2b w2bVar = this.b;
            w2bVar.a(w2bVar.a);
            invalidate();
        } catch (Exception e) {
            if4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}

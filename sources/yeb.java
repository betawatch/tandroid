// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class yeb extends View implements e8c {
    public final ah0 a;
    public final web b;
    public final io c;
    public boolean d;
    public xeb e;
    public boolean f;
    public boolean h;

    public yeb(Context context) {
        super(context);
        web webVar = new web();
        webVar.c = -16777216;
        webVar.d = -1;
        this.b = webVar;
        io ioVar = new io(new veb(this, (byte) 0), 380L, m93.h);
        this.c = ioVar;
        ah0 ah0Var = new ah0(context);
        this.a = ah0Var;
        ah0Var.setCallback(this);
        this.d = false;
        ioVar.f(false, 0.0f);
        a();
    }

    public final void a() {
        boolean z = this.h && this.f;
        this.d = z;
        this.c.e(z);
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
        float e = this.c.e(this.d);
        int E = j19.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - cn.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, cn.M(12.0f));
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        ah0 ah0Var = this.a;
        ah0Var.setBounds(0, 0, M, M2);
        web webVar = this.b;
        int i = webVar.c;
        if (ah0Var.f != i) {
            ah0Var.f = i;
            if (ah0Var.c != null) {
                ah0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                ah0Var.invalidateSelf();
            }
        }
        int i2 = webVar.d;
        if (ah0Var.e != i2) {
            ah0Var.e = i2;
            Drawable drawable = ah0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                ah0Var.invalidateSelf();
            }
        }
        int i3 = webVar.c | (-16777216);
        if (ah0Var.h != i3) {
            ah0Var.h = i3;
            ah0Var.b.v(i3, false);
            ah0Var.invalidateSelf();
        }
        ah0Var.draw(canvas);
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
        ah0 ah0Var = this.a;
        if (ah0Var.r != i || ah0Var.c == null || ah0Var.d == null) {
            ah0Var.b.t(i >= 0 ? Integer.toString(i) : "!", true, true);
            ah0Var.r = i;
            if (i < 0) {
                b = 18;
            } else {
                b = qhf.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
            }
            Context context = ah0Var.a;
            if (ah0Var.n != b || ah0Var.c == null || ah0Var.d == null) {
                int i2 = b << 1;
                Drawable mutate = context.getResources().getDrawable(ah0.s[i2]).mutate();
                ah0Var.c = mutate;
                int i3 = ah0Var.e;
                PorterDuff.Mode mode = PorterDuff.Mode.MULTIPLY;
                mutate.setColorFilter(i3, mode);
                Drawable mutate2 = context.getResources().getDrawable(ah0.s[i2 + 1]).mutate();
                ah0Var.d = mutate2;
                mutate2.setColorFilter(ah0Var.f, mode);
                ah0Var.n = b;
                Drawable drawable = ah0Var.c;
                if (drawable != null) {
                    drawable.setBounds(ah0Var.getBounds());
                }
                Drawable drawable2 = ah0Var.d;
                if (drawable2 != null) {
                    drawable2.setBounds(ah0Var.getBounds());
                }
            }
            ah0Var.invalidateSelf();
        }
        setContentDescription(xo6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(xeb xebVar) {
        this.e = xebVar;
    }

    public void setParentExpanded(float f) {
        web webVar = this.b;
        webVar.e = f;
        webVar.a(webVar.a);
        invalidate();
    }

    public void setResourcesProvider(h8c h8cVar) {
        this.b.b = h8cVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // e8c
    public final void updateColors() {
        try {
            web webVar = this.b;
            webVar.a(webVar.a);
            invalidate();
        } catch (Exception e) {
            tk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }
}

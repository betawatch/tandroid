// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.tl.TL_stars;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class zdb extends View implements w6c {
    public final ah0 a;
    public final xdb b;
    public final io c;
    public boolean d;
    public ydb e;
    public boolean f;
    public boolean h;

    public zdb(Context context) {
        super(context);
        xdb xdbVar = new xdb();
        xdbVar.c = -16777216;
        xdbVar.d = -1;
        this.b = xdbVar;
        io ioVar = new io(new wdb(this, (byte) 0), 380L, k93.h);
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
        int E = k09.E(24.0f, getMeasuredWidth(), 2);
        int measuredHeight = (getMeasuredHeight() - cn.M(24.0f)) / 2;
        canvas.save();
        canvas.translate(E, measuredHeight);
        canvas.scale(e, e, 0.0f, cn.M(12.0f));
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        ah0 ah0Var = this.a;
        ah0Var.setBounds(0, 0, M, M2);
        xdb xdbVar = this.b;
        int i = xdbVar.c;
        if (ah0Var.f != i) {
            ah0Var.f = i;
            if (ah0Var.c != null) {
                ah0Var.d.setColorFilter(i, PorterDuff.Mode.MULTIPLY);
                ah0Var.invalidateSelf();
            }
        }
        int i2 = xdbVar.d;
        if (ah0Var.e != i2) {
            ah0Var.e = i2;
            Drawable drawable = ah0Var.c;
            if (drawable != null) {
                drawable.setColorFilter(i2, PorterDuff.Mode.MULTIPLY);
                ah0Var.invalidateSelf();
            }
        }
        int i3 = xdbVar.c | (-16777216);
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
                b = igf.b(i <= 10 ? i - 1 : (i / 10) + 8, 0, 17);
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
        setContentDescription(uo6.M0(2131754792, null) + " " + tl_starsRating.level);
        invalidate();
    }

    public void setDelegate(ydb ydbVar) {
        this.e = ydbVar;
    }

    public void setParentExpanded(float f) {
        xdb xdbVar = this.b;
        xdbVar.e = f;
        xdbVar.a(xdbVar.a);
        invalidate();
    }

    public void setResourcesProvider(z6c z6cVar) {
        this.b.b = z6cVar;
    }

    public void setVisibility(boolean z) {
        this.h = z;
        a();
    }

    @Override // w6c
    public final void updateColors() {
        try {
            xdb xdbVar = this.b;
            xdbVar.a(xdbVar.a);
            invalidate();
        } catch (Exception e) {
            rk4.g(e, true);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.a;
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
    }
}

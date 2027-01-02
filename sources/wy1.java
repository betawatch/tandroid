// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class wy1 extends p39 {
    public final un H;
    public final ty1 I;
    public uy1 r;
    public vy1 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public wy1(Context context, int i) {
        super(context);
        this.H = new un(this, 0L, 320L, q33.h);
        this.I = new ty1(this, (byte) 0);
        this.w = i;
    }

    public uy1 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(uy1 uy1Var, boolean z) {
        vy1 vy1Var;
        int ordinal;
        vy1 vy1Var2;
        vy1 vy1Var3;
        if (z && uy1Var == this.r) {
            return;
        }
        uy1 uy1Var2 = this.r;
        this.r = uy1Var;
        ty1 ty1Var = this.I;
        if (z && uy1Var2 != null) {
            vy1[] values = vy1.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    vy1Var2 = null;
                    break;
                }
                vy1Var2 = values[i];
                if (vy1Var2.a == uy1Var2 && vy1Var2.b == uy1Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (vy1Var2 != null) {
                uy1 uy1Var3 = this.r;
                vy1[] values2 = vy1.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        vy1Var3 = null;
                        break;
                    }
                    vy1Var3 = values2[i2];
                    if (vy1Var3.a == uy1Var2 && vy1Var3.b == uy1Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (vy1Var3 != this.s) {
                    this.s = vy1Var3;
                    n39 n39Var = (n39) ty1Var.get(vy1Var3);
                    n39Var.stop();
                    if (vy1Var3 == vy1.e) {
                        n39Var.L(30);
                        n39Var.P(false, 0.0f);
                    } else if (vy1Var3 == vy1.d) {
                        n39Var.L(60);
                        n39Var.P(false, 0.5f);
                    } else {
                        n39Var.P(false, 0.0f);
                    }
                    n39Var.G(0);
                    n39Var.v0 = new ko1(this, (byte) 21);
                    setAnimation(n39Var);
                    pm.h3(new yw4(n39Var, (byte) 8));
                    ordinal = uy1Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(md6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(md6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        uy1 uy1Var4 = this.r;
        vy1[] values3 = vy1.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                vy1Var = null;
                break;
            }
            vy1Var = values3[i3];
            if (vy1Var.a == uy1Var4) {
                break;
            } else {
                i3++;
            }
        }
        n39 n39Var2 = (n39) ty1Var.get(vy1Var);
        n39Var2.stop();
        n39Var2.P(false, uy1Var != uy1.a ? 0.0f : 0.5f);
        setAnimation(n39Var2);
        ordinal = uy1Var.ordinal();
        if (ordinal != 0) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float e = this.H.e(this.x);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (e < 1.0f) {
            if (e > 0.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - e) * 255.0f), 31);
            } else {
                canvas2 = canvas;
                canvas2.save();
            }
            float A = vd4.A(1.0f, e, 0.6f, 0.4f);
            canvas2.scale(A, A, width, height);
            super.onDraw(canvas);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (e > 0.0f) {
            Drawable drawable = this.y;
            if (drawable == null) {
                drawable = getContext().getResources().getDrawable(R.drawable.msg_edit).mutate();
                this.y = drawable;
            }
            int intrinsicWidth = drawable.getIntrinsicWidth() / 2;
            int intrinsicHeight = this.y.getIntrinsicHeight() / 2;
            int i = (int) width;
            int i2 = (int) height;
            this.y.setBounds(i - intrinsicWidth, i2 - intrinsicHeight, i + intrinsicWidth, i2 + intrinsicHeight);
            this.y.setColorFilter(getColorFilter());
            this.y.setAlpha((int) (255.0f * e));
            canvas2.save();
            float f = (e * 0.6f) + 0.4f;
            canvas2.scale(f, f, width, height);
            this.y.draw(canvas2);
            canvas2.restore();
        }
    }

    public wy1(Context context) {
        this(context, 32);
    }
}

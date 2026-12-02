// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public class wz1 extends w69 {
    public final lm E;
    public final tz1 F;
    public uz1 r;
    public vz1 s;
    public final byte w;
    public boolean x;
    public Drawable y;

    /* JADX WARN: Multi-variable type inference failed */
    public wz1(Context context, int i) {
        super(context);
        this.E = new lm(this, 0L, 320L, q53.h);
        this.F = new tz1(this, (byte) 0);
        this.w = i;
    }

    public uz1 getCurrentState() {
        return this.r;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00c8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void j(uz1 uz1Var, boolean z) {
        vz1 vz1Var;
        int ordinal;
        vz1 vz1Var2;
        vz1 vz1Var3;
        if (z && uz1Var == this.r) {
            return;
        }
        uz1 uz1Var2 = this.r;
        this.r = uz1Var;
        tz1 tz1Var = this.F;
        if (z && uz1Var2 != null) {
            vz1[] values = vz1.values();
            int length = values.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    vz1Var2 = null;
                    break;
                }
                vz1Var2 = values[i];
                if (vz1Var2.a == uz1Var2 && vz1Var2.b == uz1Var) {
                    break;
                } else {
                    i++;
                }
            }
            if (vz1Var2 != null) {
                uz1 uz1Var3 = this.r;
                vz1[] values2 = vz1.values();
                int length2 = values2.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length2) {
                        vz1Var3 = null;
                        break;
                    }
                    vz1Var3 = values2[i2];
                    if (vz1Var3.a == uz1Var2 && vz1Var3.b == uz1Var3) {
                        break;
                    } else {
                        i2++;
                    }
                }
                if (vz1Var3 != this.s) {
                    this.s = vz1Var3;
                    t69 t69Var = (t69) tz1Var.get(vz1Var3);
                    t69Var.stop();
                    if (vz1Var3 == vz1.e) {
                        t69Var.K(30);
                        t69Var.O(false, 0.0f);
                    } else if (vz1Var3 == vz1.d) {
                        t69Var.K(60);
                        t69Var.O(false, 0.5f);
                    } else {
                        t69Var.O(false, 0.0f);
                    }
                    t69Var.F(0);
                    t69Var.u0 = new no1(this, (byte) 19);
                    setAnimation(t69Var);
                    gl.d3(new nl1(t69Var, (byte) 8));
                    ordinal = uz1Var.ordinal();
                    if (ordinal != 0) {
                        setContentDescription(ue6.M0(2131754729, null));
                        return;
                    } else {
                        if (ordinal != 1) {
                            return;
                        }
                        setContentDescription(ue6.M0(2131754731, null));
                        return;
                    }
                }
                return;
            }
        }
        uz1 uz1Var4 = this.r;
        vz1[] values3 = vz1.values();
        int length3 = values3.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length3) {
                vz1Var = null;
                break;
            }
            vz1Var = values3[i3];
            if (vz1Var.a == uz1Var4) {
                break;
            } else {
                i3++;
            }
        }
        t69 t69Var2 = (t69) tz1Var.get(vz1Var);
        t69Var2.stop();
        t69Var2.O(false, uz1Var != uz1.a ? 0.0f : 0.5f);
        setAnimation(t69Var2);
        ordinal = uz1Var.ordinal();
        if (ordinal != 0) {
        }
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        Canvas canvas2;
        float d = this.E.d(this.x);
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        if (d < 1.0f) {
            if (d > 0.0f) {
                canvas2 = canvas;
                canvas2.saveLayerAlpha(0.0f, 0.0f, getWidth(), getHeight(), (int) ((1.0f - d) * 255.0f), 31);
            } else {
                canvas2 = canvas;
                canvas2.save();
            }
            float A = nf4.A(1.0f, d, 0.6f, 0.4f);
            canvas2.scale(A, A, width, height);
            super.onDraw(canvas);
            canvas2.restore();
        } else {
            canvas2 = canvas;
        }
        if (d > 0.0f) {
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
            this.y.setAlpha((int) (255.0f * d));
            canvas2.save();
            float f = (d * 0.6f) + 0.4f;
            canvas2.scale(f, f, width, height);
            this.y.draw(canvas2);
            canvas2.restore();
        }
    }

    public wz1(Context context) {
        this(context, 32);
    }
}

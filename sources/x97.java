// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class x97 implements iwb {
    public final TextPaint a;
    public final TextPaint b;
    public final TextPaint c;
    public final Paint d;
    public final Paint e;
    public final /* synthetic */ o48 f;

    public x97(o48 o48Var) {
        this.f = o48Var;
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        TextPaint textPaint2 = new TextPaint();
        this.b = textPaint2;
        TextPaint textPaint3 = new TextPaint();
        this.c = textPaint3;
        new Paint(3);
        this.d = new Paint(3);
        Paint paint = new Paint(3);
        this.e = paint;
        textPaint.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
        textPaint2.setTextSize(bm.M(Math.max(16, bna.R0) - 2));
        textPaint3.setTextSize(bm.M(15.0f));
        textPaint3.setTypeface(bm.o());
        paint.setColor(352321536);
    }

    @Override // iwb
    public final boolean b() {
        return this.f.D0;
    }

    @Override // iwb
    public final void c(float f, float f2, int i, int i2) {
        nwb.q(f, f2, i, i2);
    }

    @Override // iwb
    public final ColorFilter d() {
        return nwb.v3;
    }

    @Override // iwb
    public final Paint e(String str) {
        str.getClass();
        switch (str) {
            case "paintChatActionText2":
                return this.b;
            case "paintChatBotButton":
                return this.c;
            case "paintChatActionBackgroundDarken":
                return this.e;
            case "paintChatActionBackgroundSelected":
                return this.d;
            case "paintChatActionText":
                return this.a;
            default:
                return nwb.U0(str);
        }
    }

    @Override // iwb
    public final boolean f() {
        return bna.C0;
    }

    @Override // iwb
    public final int g(int i) {
        return j(i);
    }

    @Override // iwb
    public final Drawable getDrawable(String str) {
        o48 o48Var = this.f;
        x97 x97Var = o48Var.F0;
        if (str.equals("drawableMsgIn")) {
            n97 n97Var = o48Var.G0;
            if (n97Var != null) {
                return n97Var;
            }
            n97 n97Var2 = new n97(0, false, false, x97Var);
            o48Var.G0 = n97Var2;
            return n97Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            n97 n97Var3 = o48Var.H0;
            if (n97Var3 != null) {
                return n97Var3;
            }
            n97 n97Var4 = new n97(0, false, true, x97Var);
            o48Var.H0 = n97Var4;
            return n97Var4;
        }
        if (str.equals("drawableMsgOut")) {
            n97 n97Var5 = o48Var.I0;
            if (n97Var5 != null) {
                return n97Var5;
            }
            n97 n97Var6 = new n97(0, true, false, x97Var);
            o48Var.I0 = n97Var6;
            return n97Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            n97 n97Var7 = o48Var.J0;
            if (n97Var7 != null) {
                return n97Var7;
            }
            n97 n97Var8 = new n97(0, true, true, x97Var);
            o48Var.J0 = n97Var8;
            return n97Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            n97 n97Var9 = o48Var.K0;
            if (n97Var9 == null) {
                n97Var9 = new n97(1, false, false, x97Var);
                o48Var.K0 = n97Var9;
            }
            n97Var9.invalidateSelf();
            return o48Var.K0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            n97 n97Var10 = o48Var.L0;
            if (n97Var10 != null) {
                return n97Var10;
            }
            n97 n97Var11 = new n97(1, false, true, x97Var);
            o48Var.L0 = n97Var11;
            return n97Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            n97 n97Var12 = o48Var.M0;
            if (n97Var12 != null) {
                return n97Var12;
            }
            n97 n97Var13 = new n97(1, true, false, x97Var);
            o48Var.M0 = n97Var13;
            return n97Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return nwb.Q0(str);
        }
        n97 n97Var14 = o48Var.N0;
        if (n97Var14 != null) {
            return n97Var14;
        }
        n97 n97Var15 = new n97(1, true, true, x97Var);
        o48Var.N0 = n97Var15;
        return n97Var15;
    }

    @Override // iwb
    public final boolean h() {
        return false;
    }

    @Override // iwb
    public final int j(int i) {
        return this.f.E0.get(i, nwb.x0(null, i, false));
    }

    @Override // iwb
    public final int l(int i) {
        return j(i);
    }

    @Override // iwb
    public final iwb i() {
        return this;
    }

    @Override // iwb
    public final void k(int i, int i2) {
    }
}

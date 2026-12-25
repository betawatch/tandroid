// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class yg7 implements z6c {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final mqa d = new mqa();
    public final /* synthetic */ pc8 e;

    public yg7(pc8 pc8Var) {
        this.e = pc8Var;
        for (int i : k09.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
        this.b.setTextSize(cn.M(Math.max(16, xwa.S0) - 2));
        this.c.setTextSize(cn.M(15.0f));
        this.c.setTypeface(cn.o());
    }

    @Override // z6c
    public final boolean a() {
        return this.e.G0;
    }

    @Override // z6c
    public final ColorFilter b() {
        return d7c.p3;
    }

    @Override // z6c
    public final Paint c(String str) {
        str.getClass();
        switch (str) {
            case "paintChatActionText2":
                return this.b;
            case "paintChatBotButton":
                return this.c;
            case "paintChatActionText":
                return this.a;
            default:
                return d7c.W0(str);
        }
    }

    @Override // z6c
    public final mqa d() {
        return this.d;
    }

    @Override // z6c
    public final boolean e() {
        return xwa.B0;
    }

    @Override // z6c
    public final int f(int i) {
        return h(i);
    }

    @Override // z6c
    public final boolean g() {
        return false;
    }

    @Override // z6c
    public final Drawable getDrawable(String str) {
        pc8 pc8Var = this.e;
        yg7 yg7Var = pc8Var.I0;
        if (str.equals("drawableMsgIn")) {
            qg7 qg7Var = pc8Var.J0;
            if (qg7Var != null) {
                return qg7Var;
            }
            qg7 qg7Var2 = new qg7(0, false, false, yg7Var);
            pc8Var.J0 = qg7Var2;
            return qg7Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            qg7 qg7Var3 = pc8Var.K0;
            if (qg7Var3 != null) {
                return qg7Var3;
            }
            qg7 qg7Var4 = new qg7(0, false, true, yg7Var);
            pc8Var.K0 = qg7Var4;
            return qg7Var4;
        }
        if (str.equals("drawableMsgOut")) {
            qg7 qg7Var5 = pc8Var.L0;
            if (qg7Var5 != null) {
                return qg7Var5;
            }
            qg7 qg7Var6 = new qg7(0, true, false, yg7Var);
            pc8Var.L0 = qg7Var6;
            return qg7Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            qg7 qg7Var7 = pc8Var.M0;
            if (qg7Var7 != null) {
                return qg7Var7;
            }
            qg7 qg7Var8 = new qg7(0, true, true, yg7Var);
            pc8Var.M0 = qg7Var8;
            return qg7Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            qg7 qg7Var9 = pc8Var.N0;
            if (qg7Var9 == null) {
                qg7Var9 = new qg7(1, false, false, yg7Var);
                pc8Var.N0 = qg7Var9;
            }
            qg7Var9.invalidateSelf();
            return pc8Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            qg7 qg7Var10 = pc8Var.O0;
            if (qg7Var10 != null) {
                return qg7Var10;
            }
            qg7 qg7Var11 = new qg7(1, false, true, yg7Var);
            pc8Var.O0 = qg7Var11;
            return qg7Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            qg7 qg7Var12 = pc8Var.P0;
            if (qg7Var12 != null) {
                return qg7Var12;
            }
            qg7 qg7Var13 = new qg7(1, true, false, yg7Var);
            pc8Var.P0 = qg7Var13;
            return qg7Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return d7c.R0(str);
        }
        qg7 qg7Var14 = pc8Var.Q0;
        if (qg7Var14 != null) {
            return qg7Var14;
        }
        qg7 qg7Var15 = new qg7(1, true, true, yg7Var);
        pc8Var.Q0 = qg7Var15;
        return qg7Var15;
    }

    @Override // z6c
    public final int h(int i) {
        return this.e.H0.get(i, d7c.v0(null, i, false));
    }

    @Override // z6c
    public final int j(int i) {
        return h(i);
    }

    @Override // z6c
    public final void i(int i, int i2) {
    }
}

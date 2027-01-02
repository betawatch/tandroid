// default package

import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class x47 implements ave {
    public final TextPaint a = new TextPaint();
    public final TextPaint b = new TextPaint();
    public final TextPaint c = new TextPaint();
    public final b8a d = new b8a();
    public final /* synthetic */ j08 e;

    public x47(j08 j08Var) {
        this.e = j08Var;
        for (int i : qm8.G(3)) {
            this.d.i(i).c.a(-16777216);
        }
        this.a.setTextSize(pm.M(Math.max(16, yda.S0) - 2));
        this.b.setTextSize(pm.M(Math.max(16, yda.S0) - 2));
        this.c.setTextSize(pm.M(15.0f));
        this.c.setTypeface(pm.o());
    }

    @Override // ave
    public final boolean a() {
        return this.e.G0;
    }

    @Override // ave
    public final ColorFilter b() {
        return eve.p3;
    }

    @Override // ave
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
                return eve.W0(str);
        }
    }

    @Override // ave
    public final b8a d() {
        return this.d;
    }

    @Override // ave
    public final boolean e() {
        return yda.B0;
    }

    @Override // ave
    public final int f(int i) {
        return h(i);
    }

    @Override // ave
    public final boolean g() {
        return false;
    }

    @Override // ave
    public final Drawable getDrawable(String str) {
        j08 j08Var = this.e;
        x47 x47Var = j08Var.I0;
        if (str.equals("drawableMsgIn")) {
            q47 q47Var = j08Var.J0;
            if (q47Var != null) {
                return q47Var;
            }
            q47 q47Var2 = new q47(0, false, false, x47Var);
            j08Var.J0 = q47Var2;
            return q47Var2;
        }
        if (str.equals("drawableMsgInSelected")) {
            q47 q47Var3 = j08Var.K0;
            if (q47Var3 != null) {
                return q47Var3;
            }
            q47 q47Var4 = new q47(0, false, true, x47Var);
            j08Var.K0 = q47Var4;
            return q47Var4;
        }
        if (str.equals("drawableMsgOut")) {
            q47 q47Var5 = j08Var.L0;
            if (q47Var5 != null) {
                return q47Var5;
            }
            q47 q47Var6 = new q47(0, true, false, x47Var);
            j08Var.L0 = q47Var6;
            return q47Var6;
        }
        if (str.equals("drawableMsgOutSelected")) {
            q47 q47Var7 = j08Var.M0;
            if (q47Var7 != null) {
                return q47Var7;
            }
            q47 q47Var8 = new q47(0, true, true, x47Var);
            j08Var.M0 = q47Var8;
            return q47Var8;
        }
        if (str.equals("drawableMsgInMedia")) {
            q47 q47Var9 = j08Var.N0;
            if (q47Var9 == null) {
                q47Var9 = new q47(1, false, false, x47Var);
                j08Var.N0 = q47Var9;
            }
            q47Var9.invalidateSelf();
            return j08Var.N0;
        }
        if (str.equals("drawableMsgInMediaSelected")) {
            q47 q47Var10 = j08Var.O0;
            if (q47Var10 != null) {
                return q47Var10;
            }
            q47 q47Var11 = new q47(1, false, true, x47Var);
            j08Var.O0 = q47Var11;
            return q47Var11;
        }
        if (str.equals("drawableMsgOutMedia")) {
            q47 q47Var12 = j08Var.P0;
            if (q47Var12 != null) {
                return q47Var12;
            }
            q47 q47Var13 = new q47(1, true, false, x47Var);
            j08Var.P0 = q47Var13;
            return q47Var13;
        }
        if (!str.equals("drawableMsgOutMediaSelected")) {
            return eve.R0(str);
        }
        q47 q47Var14 = j08Var.Q0;
        if (q47Var14 != null) {
            return q47Var14;
        }
        q47 q47Var15 = new q47(1, true, true, x47Var);
        j08Var.Q0 = q47Var15;
        return q47Var15;
    }

    @Override // ave
    public final int h(int i) {
        return this.e.H0.get(i, eve.v0(null, i, false));
    }

    @Override // ave
    public final int j(int i) {
        return h(i);
    }

    @Override // ave
    public final void i(int i, int i2) {
    }
}

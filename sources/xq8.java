// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xq8 {
    public byte a;
    public final u51 b;
    public final un e;
    public Drawable i;
    public Drawable j;
    public n39 k;
    public tre l;
    public ec6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ ar8 y;
    public final RectF c = new RectF();
    public final RectF d = new RectF();
    public final RectF f = new RectF();
    public final RectF g = new RectF();
    public final Rect h = new Rect();
    public float m = 1.0f;
    public boolean n = false;
    public boolean o = false;
    public boolean p = false;
    public final float q = 1.0f;
    public short v = 0;

    public xq8(ar8 ar8Var, yq8 yq8Var) {
        this.y = ar8Var;
        this.b = new u51(ar8Var);
        this.e = new un(ar8Var, 0L, 250L, q33.f);
        d(0, yq8Var.b, yq8Var.c);
        c(md6.M0(yq8Var.a, null));
    }

    public final void a() {
        float f = this.e.f(false, 1.0f);
        if (f == 1.0f) {
            this.n = false;
            if (this.o) {
                this.p = true;
                return;
            }
            return;
        }
        RectF rectF = this.g;
        float f2 = rectF.left;
        RectF rectF2 = this.f;
        float V1 = pm.V1(f2, rectF2.left, f);
        RectF rectF3 = this.d;
        rectF3.left = V1;
        rectF3.right = pm.V1(rectF.right, rectF2.right, f);
    }

    public final float b() {
        boolean z = this.o;
        un unVar = this.e;
        if (z) {
            return 1.0f - unVar.f(false, 1.0f);
        }
        if (this.n) {
            return unVar.f(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        tre treVar = new tre(str, 11.0f, pm.o());
        treVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        treVar.a();
        this.l = treVar;
    }

    public final void d(int i, int i2, int i3) {
        ar8 ar8Var = this.y;
        if (i != 0) {
            n39 n39Var = new n39(i, pm.M(56.0f), pm.M(56.0f), false, null);
            n39Var.N(ar8Var);
            n39Var.start();
            this.k = n39Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? ar8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? ar8Var.getResources().getDrawable(i3).mutate() : null;
        n39 n39Var2 = this.k;
        Rect rect = this.h;
        if (n39Var2 != null) {
            n39Var2.setBounds(rect);
        }
        Drawable drawable = this.i;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.j;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    public xq8(ar8 ar8Var) {
        this.y = ar8Var;
        this.b = new u51(ar8Var);
        this.e = new un(ar8Var, 0L, 250L, q33.f);
    }
}

// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class y49 {
    public byte a;
    public final o71 b;
    public final go e;
    public Drawable i;
    public Drawable j;
    public qi9 k;
    public vmd l;
    public un6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ b59 y;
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

    public y49(b59 b59Var, z49 z49Var) {
        this.y = b59Var;
        this.b = new o71(b59Var);
        this.e = new go(b59Var, 0L, 250L, c93.f);
        d(0, z49Var.b, z49Var.c);
        c(oo6.M0(z49Var.a, null));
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
        float V1 = an.V1(f2, rectF2.left, f);
        RectF rectF3 = this.d;
        rectF3.left = V1;
        rectF3.right = an.V1(rectF.right, rectF2.right, f);
    }

    public final float b() {
        boolean z = this.o;
        go goVar = this.e;
        if (z) {
            return 1.0f - goVar.f(false, 1.0f);
        }
        if (this.n) {
            return goVar.f(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        vmd vmdVar = new vmd(str, 11.0f, an.o());
        vmdVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        vmdVar.a();
        this.l = vmdVar;
    }

    public final void d(int i, int i2, int i3) {
        b59 b59Var = this.y;
        if (i != 0) {
            qi9 qi9Var = new qi9(i, an.M(56.0f), an.M(56.0f), false, null);
            qi9Var.N(b59Var);
            qi9Var.start();
            this.k = qi9Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? b59Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? b59Var.getResources().getDrawable(i3).mutate() : null;
        qi9 qi9Var2 = this.k;
        Rect rect = this.h;
        if (qi9Var2 != null) {
            qi9Var2.setBounds(rect);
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

    public y49(b59 b59Var) {
        this.y = b59Var;
        this.b = new o71(b59Var);
        this.e = new go(b59Var, 0L, 250L, c93.f);
    }
}

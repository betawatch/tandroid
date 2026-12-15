// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.Layout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class vx8 {
    public byte a;
    public final e61 b;
    public final gn e;
    public Drawable i;
    public Drawable j;
    public gb9 k;
    public xub l;
    public qh6 r;
    public boolean s;
    public boolean t;
    public int u;
    public long w;
    public short x;
    public final /* synthetic */ yx8 y;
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

    public vx8(yx8 yx8Var, wx8 wx8Var) {
        this.y = yx8Var;
        this.b = new e61(yx8Var);
        this.e = new gn(yx8Var, 0L, 250L, f73.f);
        d(0, wx8Var.b, wx8Var.c);
        c(ki6.M0(wx8Var.a, null));
    }

    public final void a() {
        float e = this.e.e(false, 1.0f);
        if (e == 1.0f) {
            this.n = false;
            if (this.o) {
                this.p = true;
                return;
            }
            return;
        }
        RectF rectF = this.g;
        float f = rectF.left;
        RectF rectF2 = this.f;
        float U1 = bm.U1(f, rectF2.left, e);
        RectF rectF3 = this.d;
        rectF3.left = U1;
        rectF3.right = bm.U1(rectF.right, rectF2.right, e);
    }

    public final float b() {
        boolean z = this.o;
        gn gnVar = this.e;
        if (z) {
            return 1.0f - gnVar.e(false, 1.0f);
        }
        if (this.n) {
            return gnVar.e(false, 1.0f);
        }
        return 1.0f;
    }

    public final void c(String str) {
        xub xubVar = new xub(str, 11.0f, bm.o());
        xubVar.l(3);
        Layout.Alignment alignment = Layout.Alignment.ALIGN_CENTER;
        xubVar.a();
        this.l = xubVar;
    }

    public final void d(int i, int i2, int i3) {
        yx8 yx8Var = this.y;
        if (i != 0) {
            gb9 gb9Var = new gb9(i, bm.M(56.0f), bm.M(56.0f), false, null);
            gb9Var.N(yx8Var);
            gb9Var.start();
            this.k = gb9Var;
        } else {
            this.k = null;
        }
        this.i = i2 != 0 ? yx8Var.getResources().getDrawable(i2).mutate() : null;
        this.j = i3 != 0 ? yx8Var.getResources().getDrawable(i3).mutate() : null;
        gb9 gb9Var2 = this.k;
        Rect rect = this.h;
        if (gb9Var2 != null) {
            gb9Var2.setBounds(rect);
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

    public vx8(yx8 yx8Var) {
        this.y = yx8Var;
        this.b = new e61(yx8Var);
        this.e = new gn(yx8Var, 0L, 250L, f73.f);
    }
}

// default package

import android.graphics.Canvas;
import android.graphics.Rect;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.view.View;
import java.util.ArrayList;
import java.util.Stack;
import java.util.concurrent.atomic.AtomicReference;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class yw implements pwb, ep7, usb {
    public SpannableStringBuilder E;
    public int F = -1;
    public int G = -1;
    public int H = -1;
    public xm I;
    public ArrayList J;
    public Stack K;
    public AtomicReference L;
    public View M;
    public final gp5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public vc6 e;
    public vc6 f;
    public vc6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public yw(gp5 gp5Var) {
        this.a = gp5Var;
    }

    @Override // pwb
    public final Layout a() {
        return this.d;
    }

    @Override // usb
    public final int b() {
        return 0;
    }

    @Override // pwb
    public final Rect c() {
        return null;
    }

    @Override // usb
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        gp5 gp5Var = this.a;
        float f = 0.0f;
        if (gp5Var.F.isEmpty()) {
            this.h = null;
        } else {
            lx lxVar = (lx) gp5Var.F.get(gp5Var.H);
            if (lxVar.c != this.n || ((obj = lxVar.b) != (richText = this.r) && (!(obj instanceof String) || richText != null))) {
                this.h = null;
            } else if (-1 != lxVar.a) {
                vc6 vc6Var = new vc6(true);
                this.h = vc6Var;
                vc6Var.n = false;
                vc6Var.d(this.d, lxVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = lxVar.a;
                staticLayout.getSelectionPath(i, gp5Var.G.length() + i, this.h);
                this.h.n = true;
            }
        }
        vc6 vc6Var2 = this.h;
        if (vc6Var2 != null) {
            canvas.drawPath(vc6Var2, o.A1);
        }
        vc6 vc6Var3 = this.e;
        if (vc6Var3 != null) {
            canvas.drawPath(vc6Var3, o.z1);
        }
        vc6 vc6Var4 = this.f;
        if (vc6Var4 != null) {
            canvas.drawPath(vc6Var4, o.B1);
        }
        if (gp5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (gp5Var.d == this && gp5Var.b == null && gp5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-bm.M(2.0f)) + f, 0.0f, f + width + bm.M(2.0f), this.d.getHeight(), o.y1);
        }
        ArrayList arrayList = this.J;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d.draw(canvas);
        } else {
            cza.g(view, false, this.d.getPaint().getColor(), 0, this.L, 0, this.d, this.J, canvas, false);
        }
        this.c = false;
    }

    @Override // ep7
    public final boolean e() {
        return false;
    }

    @Override // ep7
    public final View f() {
        View view = this.M;
        return view != null ? view : this.b;
    }

    @Override // ep7
    public final String g() {
        return null;
    }

    @Override // pwb
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // pwb
    public final int getRow() {
        return this.x;
    }

    @Override // pwb
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // pwb
    public final int getX() {
        return this.s;
    }

    @Override // pwb
    public final int getY() {
        return this.w;
    }

    @Override // usb
    public final void h(View view) {
        if (view == null) {
            view = this.M;
        }
        bn.release(view, this.I);
        this.M = null;
    }

    @Override // usb
    public final void i(int i) {
        this.x = i;
    }

    @Override // usb
    public final void j(int i) {
        this.w = i;
    }

    @Override // usb
    public final void k(View view) {
        this.M = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.I = bn.update(0, view, false, this.I, staticLayout);
        }
    }

    @Override // usb
    public final void l(int i) {
        this.s = i;
    }

    public final int m() {
        int i = this.F;
        if (i != -1) {
            return i;
        }
        this.F = this.d.getWidth();
        int i2 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.F;
            if (i2 >= lineCount) {
                return i3;
            }
            this.F = Math.min(i3, (int) this.d.getLineLeft(i2));
            i2++;
        }
    }

    public final int n() {
        int i = this.G;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        this.G = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.G;
            if (i2 >= lineCount) {
                return i3;
            }
            this.G = Math.max(i3, (int) this.d.getLineRight(i2));
            i2++;
        }
    }

    public final int o() {
        int i = this.H;
        if (i != -1) {
            return i;
        }
        this.H = 0;
        if (this.d.getLineCount() > 0) {
            this.H = Math.max(this.H, (int) this.d.getLineRight(r1.getLineCount() - 1));
        }
        return this.H;
    }
}

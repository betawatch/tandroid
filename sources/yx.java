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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class yx implements rod, vv7, ykd {
    public SpannableStringBuilder H;
    public int I = -1;
    public int J = -1;
    public int K = -1;
    public wn L;
    public ArrayList M;
    public Stack N;
    public AtomicReference O;
    public View P;
    public final xu5 a;
    public View b;
    public boolean c;
    public StaticLayout d;
    public dj6 e;
    public dj6 f;
    public dj6 h;
    public TL_iv.PageBlock n;
    public TL_iv.RichText r;
    public int s;
    public int w;
    public int x;
    public CharSequence y;

    public yx(xu5 xu5Var) {
        this.a = xu5Var;
    }

    @Override // rod
    public final Layout a() {
        return this.d;
    }

    @Override // ykd
    public final int b() {
        return 0;
    }

    @Override // rod
    public final Rect c() {
        return null;
    }

    @Override // ykd
    public final void d(Canvas canvas, View view) {
        float width;
        Object obj;
        TL_iv.RichText richText;
        this.c = true;
        this.b = view;
        xu5 xu5Var = this.a;
        float f = 0.0f;
        if (xu5Var.I.isEmpty()) {
            this.h = null;
        } else {
            my myVar = (my) xu5Var.I.get(xu5Var.K);
            if (myVar.c != this.n || ((obj = myVar.b) != (richText = this.r) && (!(obj instanceof String) || richText != null))) {
                this.h = null;
            } else if (-1 != myVar.a) {
                dj6 dj6Var = new dj6(true);
                this.h = dj6Var;
                dj6Var.n = false;
                dj6Var.d(this.d, myVar.a, 0.0f);
                this.h.o = 0;
                StaticLayout staticLayout = this.d;
                int i = myVar.a;
                staticLayout.getSelectionPath(i, xu5Var.J.length() + i, this.h);
                this.h.n = true;
            }
        }
        dj6 dj6Var2 = this.h;
        if (dj6Var2 != null) {
            canvas.drawPath(dj6Var2, o.D1);
        }
        dj6 dj6Var3 = this.e;
        if (dj6Var3 != null) {
            canvas.drawPath(dj6Var3, o.C1);
        }
        dj6 dj6Var4 = this.f;
        if (dj6Var4 != null) {
            canvas.drawPath(dj6Var4, o.E1);
        }
        if (xu5Var.c.h(canvas, this)) {
            view.invalidate();
        }
        if (xu5Var.d == this && xu5Var.b == null && xu5Var.h) {
            int lineCount = this.d.getLineCount();
            StaticLayout staticLayout2 = this.d;
            if (lineCount == 1) {
                width = staticLayout2.getLineWidth(0);
                f = this.d.getLineLeft(0);
            } else {
                width = staticLayout2.getWidth();
            }
            canvas.drawRect((-an.M(2.0f)) + f, 0.0f, f + width + an.M(2.0f), this.d.getHeight(), o.B1);
        }
        ArrayList arrayList = this.M;
        if (arrayList == null || arrayList.isEmpty()) {
            this.d.draw(canvas);
        } else {
            s7b.g(view, false, this.d.getPaint().getColor(), 0, this.O, 0, this.d, this.M, canvas, false);
        }
        this.c = false;
    }

    @Override // vv7
    public final boolean e() {
        return false;
    }

    @Override // vv7
    public final View f() {
        View view = this.P;
        return view != null ? view : this.b;
    }

    @Override // vv7
    public final String g() {
        return null;
    }

    @Override // rod
    public final CharSequence getPrefix() {
        return this.y;
    }

    @Override // rod
    public final int getRow() {
        return this.x;
    }

    @Override // rod
    public final CharSequence getText() {
        return this.d.getText();
    }

    @Override // rod
    public final int getX() {
        return this.s;
    }

    @Override // rod
    public final int getY() {
        return this.w;
    }

    @Override // ykd
    public final void h(View view) {
        if (view == null) {
            view = this.P;
        }
        ao.release(view, this.L);
        this.P = null;
    }

    @Override // ykd
    public final void i(int i) {
        this.x = i;
    }

    @Override // ykd
    public final void j(int i) {
        this.w = i;
    }

    @Override // ykd
    public final void k(View view) {
        this.P = view;
        StaticLayout staticLayout = this.d;
        if (staticLayout != null) {
            this.L = ao.update(0, view, false, this.L, staticLayout);
        }
    }

    @Override // ykd
    public final void l(int i) {
        this.s = i;
    }

    public final int m() {
        int i = this.I;
        if (i != -1) {
            return i;
        }
        this.I = this.d.getWidth();
        int i2 = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.I;
            if (i2 >= lineCount) {
                return i3;
            }
            this.I = Math.min(i3, (int) this.d.getLineLeft(i2));
            i2++;
        }
    }

    public final int n() {
        int i = this.J;
        if (i != -1) {
            return i;
        }
        int i2 = 0;
        this.J = 0;
        while (true) {
            int lineCount = this.d.getLineCount();
            int i3 = this.J;
            if (i2 >= lineCount) {
                return i3;
            }
            this.J = Math.max(i3, (int) this.d.getLineRight(i2));
            i2++;
        }
    }

    public final int o() {
        int i = this.K;
        if (i != -1) {
            return i;
        }
        this.K = 0;
        if (this.d.getLineCount() > 0) {
            this.K = Math.max(this.K, (int) this.d.getLineRight(r1.getLineCount() - 1));
        }
        return this.K;
    }
}

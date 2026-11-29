// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class wy0 extends p84 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ yy0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wy0(yy0 yy0Var, yy0 yy0Var2) {
        super(yy0Var2);
        this.q = yy0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // p84
    public final int g(float f, float f2) {
        vy0 c;
        yy0 yy0Var = this.q;
        if (!yy0Var.b) {
            return -1;
        }
        ArrayList<xy0> tabs = yy0Var.getTabs();
        if (tabs.isEmpty() || (c = yy0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        yy0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // p84
    public final void h(ArrayList arrayList) {
        yy0 yy0Var = this.q;
        if (yy0Var.b) {
            ArrayList<xy0> tabs = yy0Var.getTabs();
            if (tabs.isEmpty() || yy0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // p84
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            yy0 yy0Var = this.q;
            ArrayList<xy0> tabs = yy0Var.getTabs();
            if (!tabs.isEmpty()) {
                xy0 xy0Var = tabs.get(0);
                if (i == 1) {
                    yy0Var.b();
                    return true;
                }
                if (i == 2) {
                    yy0Var.g(xy0Var, new bn0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // p84
    public final void l(int i, v4 v4Var) {
        yy0 yy0Var = this.q;
        ArrayList<xy0> tabs = yy0Var.getTabs();
        xy0 xy0Var = tabs.isEmpty() ? null : tabs.get(0);
        vy0 c = xy0Var == null ? null : yy0Var.c(xy0Var);
        v4Var.i("android.widget.Button");
        v4Var.b(s4.e);
        Rect rect = this.p;
        if (c == null) {
            rect.set(0, 0, 1, 1);
            v4Var.h(rect);
            v4Var.j("");
            v4Var.p(false);
            return;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        yy0Var.d(rectF, c2);
        String b = xy0Var.b() != null ? xy0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? nd6.M0(2131747512, null) : b10.k(new StringBuilder(nd6.M0(2131747512, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? nd6.M0(2131751974, null) : b10.k(new StringBuilder(nd6.M0(2131751974, null)), ", ", b));
        }
    }
}

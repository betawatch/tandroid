// default package

import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class xx0 extends x74 {
    public final RectF o;
    public final Rect p;
    public final /* synthetic */ zx0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xx0(zx0 zx0Var, zx0 zx0Var2) {
        super(zx0Var2);
        this.q = zx0Var;
        this.o = new RectF();
        this.p = new Rect();
    }

    @Override // x74
    public final int g(float f, float f2) {
        wx0 c;
        zx0 zx0Var = this.q;
        if (!zx0Var.b) {
            return -1;
        }
        ArrayList<yx0> tabs = zx0Var.getTabs();
        if (tabs.isEmpty() || (c = zx0Var.c(tabs.get(0))) == null) {
            return -1;
        }
        float c2 = c.c();
        RectF rectF = this.o;
        zx0Var.d(rectF, c2);
        Rect bounds = c.l.getBounds();
        if (bounds.isEmpty() || !bounds.contains((int) (f - rectF.left), (int) (f2 - rectF.centerY()))) {
            return rectF.contains(f, f2) ? 1 : -1;
        }
        return 2;
    }

    @Override // x74
    public final void h(ArrayList arrayList) {
        zx0 zx0Var = this.q;
        if (zx0Var.b) {
            ArrayList<yx0> tabs = zx0Var.getTabs();
            if (tabs.isEmpty() || zx0Var.c(tabs.get(0)) == null) {
                return;
            }
            arrayList.add(1);
            arrayList.add(2);
        }
    }

    @Override // x74
    public final boolean k(int i, int i2) {
        if (i2 == 16) {
            zx0 zx0Var = this.q;
            ArrayList<yx0> tabs = zx0Var.getTabs();
            if (!tabs.isEmpty()) {
                yx0 yx0Var = tabs.get(0);
                if (i == 1) {
                    zx0Var.b();
                    return true;
                }
                if (i == 2) {
                    zx0Var.g(yx0Var, new bm0((byte) 2));
                    return true;
                }
            }
        }
        return false;
    }

    @Override // x74
    public final void l(int i, v4 v4Var) {
        zx0 zx0Var = this.q;
        ArrayList<yx0> tabs = zx0Var.getTabs();
        yx0 yx0Var = tabs.isEmpty() ? null : tabs.get(0);
        wx0 c = yx0Var == null ? null : zx0Var.c(yx0Var);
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
        zx0Var.d(rectF, c2);
        String b = yx0Var.b() != null ? yx0Var.b() : "";
        if (i != 2) {
            rect.set((int) rectF.left, (int) rectF.top, (int) rectF.right, (int) rectF.bottom);
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? xd6.M0(2131747536, null) : b00.k(new StringBuilder(xd6.M0(2131747536, null)), ", ", b));
        } else {
            Rect bounds = c.l.getBounds();
            rect.set((int) (rectF.left + bounds.left), (int) (rectF.centerY() + bounds.top), (int) (rectF.left + bounds.right), (int) (rectF.centerY() + bounds.bottom));
            v4Var.h(rect);
            v4Var.j(TextUtils.isEmpty(b) ? xd6.M0(2131751998, null) : b00.k(new StringBuilder(xd6.M0(2131751998, null)), ", ", b));
        }
    }
}

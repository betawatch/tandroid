// default package

import android.graphics.Canvas;
import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import org.telegram.messenger.Utilities;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class v89 extends View {
    public static final String[] s = {"🎉", "🎆", "🎈"};
    public final ProfileActivity a;
    public s89 b;
    public s89 c;
    public final PointF d;
    public boolean e;
    public boolean f;
    public float h;
    public long n;
    public boolean r;

    public v89(ProfileActivity profileActivity, s89 s89Var) {
        super(profileActivity.getParentActivity());
        this.d = new PointF();
        this.h = 1.0f;
        this.r = false;
        this.a = profileActivity;
        this.b = s89Var;
    }

    public final boolean a() {
        s89 s89Var = this.b;
        if (!s89Var.b || this.h < 1.0f) {
            return false;
        }
        if (s89Var.c.x() != null) {
            this.b.c.x().J(0, false, false);
            this.b.c.x().D(true);
        }
        this.r = true;
        this.h = 0.0f;
        invalidate();
        return true;
    }

    public final void b(s89 s89Var) {
        if (this.b == s89Var || s89Var == null) {
            return;
        }
        ArrayList arrayList = s89Var.e;
        if (this.r) {
            this.c = s89Var;
            return;
        }
        if (this.f) {
            for (int i = 0; i < this.b.e.size(); i++) {
                ((u89) this.b.e.get(i)).o0(null);
            }
            this.f = false;
        }
        s89 s89Var2 = this.b;
        ArrayList arrayList2 = s89Var2.j;
        arrayList2.remove(this);
        if (arrayList2.isEmpty() && s89Var2.i) {
            s89Var2.b(true);
            s89Var2.i = false;
        }
        this.b = s89Var;
        if (this.f) {
            return;
        }
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((u89) arrayList.get(i2)).o0(this);
        }
        this.f = true;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b.j.add(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.f) {
            for (int i = 0; i < this.b.e.size(); i++) {
                ((u89) this.b.e.get(i)).o0(null);
            }
            this.f = false;
        }
        s89 s89Var = this.b;
        ArrayList arrayList = s89Var.j;
        arrayList.remove(this);
        if (arrayList.isEmpty() && s89Var.i) {
            s89Var.b(true);
            s89Var.i = false;
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.b.b) {
            byte b = 1;
            if (!this.f) {
                for (int i = 0; i < this.b.e.size(); i++) {
                    ((u89) this.b.e.get(i)).o0(this);
                }
                this.f = true;
                if (!this.e) {
                    this.e = true;
                    post(new e89(this, b));
                }
            }
            if (this.r) {
                long currentTimeMillis = System.currentTimeMillis();
                this.h = Utilities.i(this.h + (Utilities.k(currentTimeMillis - this.n, 20L, 0L) / 4200.0f), 1.0f, 0.0f);
                this.n = currentTimeMillis;
                ProfileActivity profileActivity = this.a;
                d69 d69Var = profileActivity.a;
                int i2 = profileActivity.Y2;
                PointF pointF = this.d;
                float f = 2.0f;
                if (i2 >= 0) {
                    int i3 = 0;
                    while (true) {
                        if (i3 >= d69Var.getChildCount()) {
                            break;
                        }
                        View childAt = d69Var.getChildAt(i3);
                        if (i2 == RecyclerView.U(childAt) && (childAt instanceof ind)) {
                            y7b y7bVar = ((ind) childAt).a;
                            pointF.set(y7bVar.getX() + childAt.getX() + d69Var.getX() + an.M(12.0f), (y7bVar.getMeasuredHeight() / 2.0f) + y7bVar.getY() + childAt.getY() + d69Var.getY());
                            break;
                        }
                        i3++;
                    }
                }
                float f2 = s24.f();
                this.b.c.h0((getWidth() - an.M(f2)) / 2.0f, Math.max(0.0f, pointF.y - (an.M(f2) * 0.5f)), an.M(f2), an.M(f2));
                canvas.save();
                canvas.scale(-1.0f, 1.0f, getWidth() / 2.0f, 0.0f);
                this.b.c.g(canvas);
                this.b.c.setAlpha(1.0f - ((this.h - 0.9f) / 0.1f));
                canvas.restore();
                int M = an.M(110.0f);
                int size = this.b.d.size() - 1;
                while (size >= 0) {
                    u89 u89Var = (u89) this.b.d.get(size);
                    float f3 = size;
                    float s2 = an.s(this.h, f3, this.b.d.size(), 1.8f);
                    float f4 = M;
                    float f5 = 0.88f * f4;
                    byte b2 = b;
                    float c = w50.c(f5, this.b.d.size() - 1, getWidth(), f);
                    float f6 = pointF.x;
                    float f7 = f;
                    float f8 = pointF.y;
                    float f9 = ((c - f6) * s2) + (f5 * f3) + f6;
                    float pow = f8 - ((f8 + f4) * ((float) Math.pow(this.h, 2.0d)));
                    float interpolation = c93.h.getInterpolation(Utilities.i(s2 / 0.4f, 1.0f, 0.0f));
                    float f10 = (f4 / f7) * interpolation;
                    float f11 = f4 * interpolation;
                    u89Var.h0(f9 - f10, pow - f10, f11, f11);
                    u89Var.g(canvas);
                    size--;
                    b = b2;
                    f = f7;
                }
                if (this.h < 1.0f) {
                    invalidate();
                    return;
                }
                this.r = false;
                b(this.c);
                this.c = null;
            }
        }
    }
}

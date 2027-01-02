// default package

import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.view.View;
import j$.util.Objects;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class x49 {
    public final ImageReceiver a;
    public en b;
    public a69 e;
    public View f;
    public boolean g;
    public boolean i;
    public int j;
    public PorterDuffColorFilter k;
    public final Rect c = new Rect();
    public final int d = yhf.w0;
    public float h = 1.0f;

    public x49(View view) {
        this.f = view;
        ImageReceiver imageReceiver = new ImageReceiver(view);
        this.a = imageReceiver;
        imageReceiver.C1 = true;
    }

    public final void a(Canvas canvas) {
        en enVar = this.b;
        Rect rect = this.c;
        if (enVar != null) {
            vm vmVar = enVar.k;
            if (vmVar != null) {
                vmVar.o0((int) (rect.width() * 0.1f));
            }
            this.b.setColorFilter(this.k);
            this.b.setBounds(rect);
            this.b.setAlpha((int) (this.h * 255.0f));
            this.b.draw(canvas);
            return;
        }
        float f = rect.left;
        float f2 = rect.top;
        float width = rect.width();
        float height = rect.height();
        ImageReceiver imageReceiver = this.a;
        imageReceiver.g0(f, f2, width, height);
        imageReceiver.setAlpha(this.h);
        imageReceiver.g(canvas);
    }

    public final void b(boolean z) {
        this.g = z;
        ImageReceiver imageReceiver = this.a;
        if (z) {
            imageReceiver.H();
            en enVar = this.b;
            if (enVar != null) {
                enVar.b(this.f);
                return;
            }
            return;
        }
        imageReceiver.J();
        en enVar2 = this.b;
        if (enVar2 != null) {
            enVar2.o(this.f);
        }
    }

    public final void c(Rect rect) {
        this.c.set(rect);
    }

    public final void d(int i) {
        if (this.j != i) {
            this.j = i;
            this.k = new PorterDuffColorFilter(this.j, PorterDuff.Mode.SRC_ATOP);
            View view = this.f;
            if (view != null) {
                view.invalidate();
            }
        }
    }

    public final void e(a69 a69Var) {
        if (Objects.equals(this.e, a69Var)) {
            return;
        }
        ImageReceiver imageReceiver = this.a;
        imageReceiver.f();
        en enVar = this.b;
        if (enVar != null) {
            enVar.o(this.f);
            this.b = null;
        }
        this.e = a69Var;
        boolean z = this.i;
        String str = z ? "60_60_firstframe" : "60_60";
        if (a69Var.f != null) {
            tfb tfbVar = (tfb) ut6.e0(this.d).r.get(a69Var.f);
            if (tfbVar != null) {
                imageReceiver.X(vo5.b(tfbVar.select_animation), str, null, null, iuh.e(tfbVar.select_animation, eve.g6, 0.2f, null), 0L, "tgs", a69Var, 0);
                return;
            }
            return;
        }
        en enVar2 = new en(z ? 13 : 1, yhf.w0, a69Var.g);
        this.b = enVar2;
        if (this.g) {
            enVar2.b(this.f);
        }
        en enVar3 = this.b;
        this.j = -16777216;
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_ATOP);
        this.k = porterDuffColorFilter;
        enVar3.setColorFilter(porterDuffColorFilter);
    }
}

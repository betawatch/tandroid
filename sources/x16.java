// default package

import android.graphics.Rect;
import android.view.View;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public class x16 {
    public final View a;
    public View b;
    public final fkc c;
    public boolean d;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Rect h = new Rect();
    public final ql1 i;
    public final m85 j;
    public int k;
    public int l;

    public x16(View view, boolean z, fkc fkcVar) {
        ql1 ql1Var = new ql1(this, (byte) 6);
        this.i = ql1Var;
        m85 m85Var = new m85(this, (byte) 1);
        this.j = m85Var;
        this.a = view;
        this.c = fkcVar;
        this.b = view;
        if (view.isAttachedToWindow()) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(m85Var);
            view.addOnLayoutChangeListener(ql1Var);
        }
        view.addOnAttachStateChangeListener(new w16(this, z, view));
    }

    public final void a() {
        if (this.e) {
            if (this.l < pl.M(20.0f) + pl.n) {
                return;
            } else {
                this.e = false;
            }
        }
        fkc fkcVar = this.c;
        if (fkcVar != null) {
            fkcVar.a(Integer.valueOf(this.l));
        }
    }

    public void b(boolean z) {
        this.d = z;
        d();
    }

    public final boolean c() {
        return this.l > pl.M(20.0f) + pl.n || this.e;
    }

    public final void d() {
        int height;
        if (this.d) {
            return;
        }
        boolean z = this.f;
        View view = this.a;
        if (z) {
            View view2 = this.b;
            if (view2 != null) {
                view = view2;
            }
            WeakHashMap weakHashMap = zoc.a;
            tad a = soc.a(view);
            height = a != null ? a.a.f(8).d : 0;
            this.l = height;
        } else {
            Rect rect = this.h;
            view.getWindowVisibleDisplayFrame(rect);
            View view3 = this.b;
            if (view3 != null) {
                view = view3;
            }
            height = view.getHeight() - rect.bottom;
            this.l = height;
        }
        if (this.g) {
            height = Math.max(0, height - pl.n);
            this.l = height;
        }
        boolean z2 = this.k != height;
        this.k = height;
        if (z2) {
            a();
        }
    }
}

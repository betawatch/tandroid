// default package

import android.app.Activity;
import android.graphics.Matrix;
import android.view.View;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class ydb extends ro8 {
    public final /* synthetic */ jeb D0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ydb(jeb jebVar, Activity activity, tl0 tl0Var, n00 n00Var) {
        super(activity, tl0Var, n00Var);
        this.D0 = jebVar;
    }

    @Override // ro8
    public final void a() {
        rab rabVar = this.d;
        if (rabVar != null && !rabVar.u) {
            if (this.n != null) {
                Matrix matrix = rabVar.n0;
                Matrix matrix2 = this.a0;
                matrix2.set(matrix);
                float width = 1.0f / getWidth();
                int i = this.d.k0;
                if (i < 0) {
                    i = this.f;
                }
                float f = width * i;
                float height = 1.0f / getHeight();
                int i2 = this.d.l0;
                if (i2 < 0) {
                    i2 = this.h;
                }
                matrix2.preScale(f, height * i2);
                matrix2.postScale(getWidth() / this.d.i0, getHeight() / this.d.j0);
                Matrix matrix3 = this.k0;
                matrix3.reset();
                this.j0.invert(matrix3);
                this.n.setTransform(matrix2);
                this.n.invalidate();
            }
            invalidate();
        }
        this.D0.h();
    }

    @Override // ro8
    public final void h() {
        ndb ndbVar;
        jeb jebVar = this.D0;
        rab rabVar = jebVar.L1;
        if (rabVar == null || !rabVar.u || !rabVar.K || (ndbVar = jebVar.w1) == null || ndbVar.B0 == null) {
            return;
        }
        for (int i = 0; i < jebVar.w1.B0.getChildCount(); i++) {
            View childAt = jebVar.w1.B0.getChildAt(i);
            if (childAt instanceof i57) {
                ((i57) childAt).s();
            }
        }
    }
}

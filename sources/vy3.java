// default package

import android.content.Context;
import android.text.TextUtils;
import java.util.ArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vy3 extends wy3 implements zu7 {
    public final cv b;
    public final ty3 c;
    public final fz3 d;
    public final uy3 e;
    public final sy3 f;
    public final ArrayList h;
    public final ArrayList n;
    public final /* synthetic */ mz3 r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vy3(mz3 mz3Var, Context context) {
        super(context);
        this.r = mz3Var;
        this.f = new sy3();
        this.h = new ArrayList();
        this.n = new ArrayList();
        cv cvVar = new cv((byte) 15, context, (Object) this);
        this.b = cvVar;
        ty3 ty3Var = new ty3(this);
        this.c = ty3Var;
        cvVar.setAdapter(ty3Var);
        uy3 uy3Var = new uy3(this);
        this.e = uy3Var;
        cvVar.setLayoutManager(uy3Var);
        byte b = 3;
        cvVar.i(new js(this, b));
        cvVar.setClipToPadding(true);
        cvVar.setVerticalScrollBarEnabled(false);
        byte b2 = 22;
        u uVar = new u(this, b2);
        cvVar.setOnTouchListener(new h8(this, uVar, b));
        cvVar.setOnItemClickListener(uVar);
        cvVar.setOnScrollListener(new qq2(this, (byte) 7));
        addView(cvVar, k1f.d(-1, -1.0f, dv7.D1, 0.0f, 58.0f, 0.0f, 40.0f));
        int i = mz3.y1;
        fz3 fz3Var = new fz3(context, mz3Var.H0);
        this.d = fz3Var;
        fz3Var.x = new ka2(this, b2);
        fz3Var.a(2, false);
        addView(fz3Var, k1f.e(-1, -2, 48));
    }

    @Override // wy3
    public final void a(int i) {
        ty3 ty3Var = this.c;
        ty3Var.H(false);
        if (this.n.isEmpty() && TextUtils.isEmpty(this.r.h1)) {
            ty3Var.F();
        }
        ty3Var.G(null);
    }

    @Override // wy3
    public final float b() {
        int i = 0;
        while (true) {
            cv cvVar = this.b;
            if (i >= cvVar.getChildCount()) {
                return 0.0f;
            }
            Object tag = cvVar.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return Math.max(0, r2.getBottom());
            }
            i++;
        }
    }

    @Override // wy3
    public final void c() {
        this.d.setTranslationY(bm.M(10.0f) + Math.max(0.0f, b()));
    }

    @Override // zu7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        if (i == dv7.Z0) {
            this.c.H(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = mz3.y1;
        dv7.f(this.r.a).b(this, dv7.Z0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        int i = mz3.y1;
        dv7.f(this.r.a).n(this, dv7.Z0);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = mz3.y1;
        int i4 = this.r.s0;
        setPadding(i4, 0, i4, bm.n);
        super.onMeasure(i, i2);
    }
}

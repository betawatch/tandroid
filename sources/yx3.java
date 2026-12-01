// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class yx3 extends tx3 {
    public final nx3 b;
    public final xx3 c;
    public final s85 d;
    public final vx3 e;
    public final cy3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ jy3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx3(jy3 jy3Var, Context context) {
        super(context);
        this.s = jy3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        nx3 nx3Var = new nx3(context);
        this.b = nx3Var;
        xx3 xx3Var = new xx3(this);
        this.c = xx3Var;
        nx3Var.setAdapter(xx3Var);
        s85 s85Var = new s85(this.h);
        this.d = s85Var;
        nx3Var.setLayoutManager(s85Var);
        nx3Var.setClipToPadding(true);
        nx3Var.setVerticalScrollBarEnabled(false);
        s85Var.O = new nr1(this, (byte) 4);
        byte b = 23;
        nx3Var.setOnItemClickListener(new u(this, b));
        nx3Var.setOnScrollListener(new tp2(this, (byte) 8));
        fd3 fd3Var = new fd3();
        fd3Var.c = (short) 220;
        fd3Var.e = (short) 220;
        fd3Var.f = (short) 160;
        fd3Var.g = (short) 160;
        fd3Var.i = q53.g;
        nx3Var.setItemAnimator(fd3Var);
        addView(nx3Var, uxe.c(-1.0f, -1));
        int i = jy3.y1;
        cy3 cy3Var = new cy3(context, jy3Var.H0);
        this.f = cy3Var;
        cy3Var.x = new o92(this, b);
        addView(cy3Var, uxe.e(-1, -2, 48));
        vx3 vx3Var = new vx3(this, context, jy3Var.H0);
        this.e = vx3Var;
        addView(vx3Var, uxe.c(36.0f, -1));
    }

    @Override // tx3
    public final void a(int i) {
        this.a = i;
        this.b.g3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        xx3 xx3Var = this.c;
        if (!z) {
            xx3Var.D(null);
        }
        jy3 jy3Var = this.s;
        int i2 = jy3Var.i1;
        cy3 cy3Var = this.f;
        if (i2 >= 0) {
            cy3Var.s = true;
            cy3Var.e.setText("");
            cy3Var.s = false;
            by3 by3Var = cy3Var.h;
            if (by3Var != null) {
                by3Var.N1(jy3Var.i1);
                cy3Var.h.L1();
                if (cy3Var.h.getSelectedCategory() != null) {
                    xx3Var.I = cy3Var.h.getSelectedCategory().a;
                    px3 px3Var = xx3Var.N;
                    gl.r(px3Var);
                    gl.d3(px3Var);
                }
            }
        } else if (TextUtils.isEmpty(jy3Var.h1)) {
            cy3Var.b();
        } else {
            cy3Var.e.setText(jy3Var.h1);
            by3 by3Var2 = cy3Var.h;
            if (by3Var2 != null) {
                by3Var2.O1(null);
                cy3Var.h.M1();
            }
            gl.r(xx3Var.N);
            gl.d3(xx3Var.N);
        }
        cy3Var.a(i, jy3Var.p1);
        ov6.d0(jy3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // tx3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            nx3 nx3Var = this.b;
            if (i >= nx3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = nx3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return m00.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // tx3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(gl.M(16.0f) + max);
        this.f.setTranslationY(gl.M(52.0f) + max);
        nx3 nx3Var = this.b;
        float height = nx3Var.getHeight() - nx3Var.getPaddingBottom();
        nx3Var.h3 = max + nx3Var.getPaddingTop();
        nx3Var.i3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = jy3.y1;
        jy3 jy3Var = this.s;
        int i4 = jy3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(gl.M(16.0f));
        this.f.setTranslationY(gl.M(52.0f));
        this.b.setPadding(gl.M(5.0f), gl.M(102.0f), gl.M(5.0f), gl.M(jy3Var.o1 ? 0.0f : 40.0f) + gl.n);
        super.onMeasure(i, i2);
    }
}

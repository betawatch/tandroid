// default package

import android.content.Context;
import android.text.TextUtils;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class xy3 extends sy3 {
    public final ny3 b;
    public final wy3 c;
    public final ba5 d;
    public final uy3 e;
    public final bz3 f;
    public byte h;
    public float n;
    public boolean r;
    public final /* synthetic */ iz3 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy3(iz3 iz3Var, Context context) {
        super(context);
        this.s = iz3Var;
        this.h = (byte) 8;
        this.n = -1.0f;
        this.r = false;
        ny3 ny3Var = new ny3(context);
        this.b = ny3Var;
        wy3 wy3Var = new wy3(this);
        this.c = wy3Var;
        ny3Var.setAdapter(wy3Var);
        ba5 ba5Var = new ba5(this.h);
        this.d = ba5Var;
        ny3Var.setLayoutManager(ba5Var);
        ny3Var.setClipToPadding(true);
        ny3Var.setVerticalScrollBarEnabled(false);
        ba5Var.O = new gs1(this, (byte) 4);
        byte b = 23;
        ny3Var.setOnItemClickListener(new u(this, b));
        ny3Var.setOnScrollListener(new lq2(this, (byte) 8));
        ee3 ee3Var = new ee3();
        ee3Var.c = (short) 220;
        ee3Var.e = (short) 220;
        ee3Var.f = (short) 160;
        ee3Var.g = (short) 160;
        ee3Var.i = n63.g;
        ny3Var.setItemAnimator(ee3Var);
        addView(ny3Var, n0f.c(-1.0f, -1));
        int i = iz3.y1;
        bz3 bz3Var = new bz3(context, iz3Var.H0);
        this.f = bz3Var;
        bz3Var.x = new ga2(this, b);
        addView(bz3Var, n0f.e(-1, -2, 48));
        uy3 uy3Var = new uy3(this, context, iz3Var.H0);
        this.e = uy3Var;
        addView(uy3Var, n0f.c(36.0f, -1));
    }

    @Override // sy3
    public final void a(int i) {
        this.a = i;
        this.b.h3 = i == 0;
        byte b = i == 0 ? (byte) 8 : (byte) 5;
        this.h = b;
        this.d.x1(b);
        boolean z = this.r;
        wy3 wy3Var = this.c;
        if (!z) {
            wy3Var.D(null);
        }
        iz3 iz3Var = this.s;
        int i2 = iz3Var.i1;
        bz3 bz3Var = this.f;
        if (i2 >= 0) {
            bz3Var.s = true;
            bz3Var.e.setText("");
            bz3Var.s = false;
            az3 az3Var = bz3Var.h;
            if (az3Var != null) {
                az3Var.O1(iz3Var.i1);
                bz3Var.h.M1();
                if (bz3Var.h.getSelectedCategory() != null) {
                    wy3Var.I = bz3Var.h.getSelectedCategory().a;
                    dy3 dy3Var = wy3Var.N;
                    ul.r(dy3Var);
                    ul.e3(dy3Var);
                }
            }
        } else if (TextUtils.isEmpty(iz3Var.h1)) {
            bz3Var.b();
        } else {
            bz3Var.e.setText(iz3Var.h1);
            az3 az3Var2 = bz3Var.h;
            if (az3Var2 != null) {
                az3Var2.P1(null);
                bz3Var.h.N1();
            }
            ul.r(wy3Var.N);
            ul.e3(wy3Var.N);
        }
        bz3Var.a(i, iz3Var.p1);
        yw6.d0(iz3Var.a).D(i == 0 ? 5 : 0);
    }

    @Override // sy3
    public final float b() {
        float f = this.n;
        if (f >= 0.0f) {
            return f;
        }
        int i = 0;
        while (true) {
            ny3 ny3Var = this.b;
            if (i >= ny3Var.getChildCount()) {
                return 0.0f;
            }
            Object tag = ny3Var.getChildAt(i).getTag();
            if ((tag instanceof Integer) && ((Integer) tag).intValue() == 34) {
                return f10.d(102.0f, r3.getBottom(), 0);
            }
            i++;
        }
    }

    @Override // sy3
    public final void c() {
        float max = Math.max(0.0f, b());
        this.e.setTranslationY(ul.M(16.0f) + max);
        this.f.setTranslationY(ul.M(52.0f) + max);
        ny3 ny3Var = this.b;
        float height = ny3Var.getHeight() - ny3Var.getPaddingBottom();
        ny3Var.i3 = max + ny3Var.getPaddingTop();
        ny3Var.j3 = height;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3 = iz3.y1;
        iz3 iz3Var = this.s;
        int i4 = iz3Var.s0;
        setPadding(i4, 0, i4, 0);
        this.e.setTranslationY(ul.M(16.0f));
        this.f.setTranslationY(ul.M(52.0f));
        this.b.setPadding(ul.M(5.0f), ul.M(102.0f), ul.M(5.0f), ul.M(iz3Var.o1 ? 0.0f : 40.0f) + ul.n);
        super.onMeasure(i, i2);
    }
}

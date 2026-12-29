// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout {
    public final int a;
    public final ule b;
    public final w0 c;
    public final FrameLayout d;
    public int e;
    public boolean f;
    public int h;
    public final sn n;
    public int r;
    public final sn s;
    public q w;

    public z0(int i, int i2, ule uleVar, Context context, boolean z) {
        super(context);
        this.r = -1;
        this.a = i;
        this.b = uleVar;
        w0 w0Var = new w0(this, context, uleVar);
        this.c = w0Var;
        w0Var.setOrientation(i2);
        i63 i63Var = i63.h;
        this.n = new sn(w0Var, 0L, 320L, i63Var);
        this.s = new sn(w0Var, 0L, 320L, i63Var);
        if (!z) {
            this.d = null;
            addView(w0Var, euh.e(-1, -1, ex7.D1));
            return;
        }
        if (i2 == 0) {
            HorizontalScrollView horizontalScrollView = new HorizontalScrollView(context);
            this.d = horizontalScrollView;
            horizontalScrollView.setFillViewport(true);
        } else {
            ScrollView scrollView = new ScrollView(context);
            this.d = scrollView;
            scrollView.setFillViewport(true);
        }
        this.d.addView(w0Var);
        addView(this.d, euh.e(-1, -1, ex7.D1));
    }

    public final void a(int i, String str, ubf ubfVar) {
        w0 w0Var = this.c;
        int childCount = w0Var.getChildCount();
        y0 y0Var = new y0(this.a, this.b, getContext());
        y0Var.c = this.e;
        y0Var.updateColors();
        y0Var.f = false;
        y0Var.h.setImageResource(i);
        y0Var.n.setText(str);
        y0Var.setOnClickListener(new v0(ubfVar, childCount, (byte) 0));
        w0Var.addView(y0Var, euh.p(w0Var.getOrientation() == 0 ? 0 : -1, w0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, ex7.D1));
    }

    public final void b(srb srbVar, ubf ubfVar) {
        y0 y0Var = new y0(this.a, this.b, getContext());
        y0Var.e = srbVar;
        y0Var.c = this.e;
        y0Var.updateColors();
        TextView textView = y0Var.n;
        cg0 cg0Var = y0Var.h;
        if (srbVar == null) {
            y0Var.d = false;
            y0Var.updateColors();
            String M0 = fj6.M0(2131754972, null);
            y0Var.f = false;
            cg0Var.setImageResource(R.drawable.tone_create);
            textView.setText(M0);
        } else if (srbVar instanceof t0) {
            y0Var.d = false;
            y0Var.updateColors();
            String M02 = fj6.M0(2131754970, null);
            y0Var.f = false;
            cg0Var.setImageResource(R.drawable.iv_prompt);
            textView.setText(M02);
        } else {
            y0Var.a(null, srbVar.title, Long.valueOf(srbVar.emoji_id));
        }
        y0Var.setOnClickListener(new s(ubfVar, srbVar, (byte) 2));
        y0Var.setOnLongClickListener(new u0(this, y0Var, r2));
        w0 w0Var = this.c;
        w0Var.addView(y0Var, euh.p(w0Var.getOrientation() == 0 ? 0 : -1, w0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, ex7.D1));
    }

    public final void c(int i, boolean z) {
        int i2 = this.h;
        if (i2 == i) {
            return;
        }
        this.h = i;
        sn snVar = this.n;
        sn snVar2 = this.s;
        if (i >= 0) {
            if (i2 < 0 && snVar2.c < 0.01f) {
                snVar.f(true, i);
            }
            this.r = i;
        }
        if (!z) {
            int i3 = this.h;
            if (i3 < 0) {
                i3 = this.r;
            }
            snVar.f(true, i3);
            snVar2.f(true, this.h >= 0 ? 1.0f : 0.0f);
        }
        w0 w0Var = this.c;
        if (i >= 0 && i < w0Var.getChildCount()) {
            View childAt = w0Var.getChildAt(i);
            if (childAt instanceof y0) {
                cg0 cg0Var = ((y0) childAt).h;
                if (cg0Var.getAnimatedEmojiDrawable() != null) {
                    tm tmVar = cg0Var.getAnimatedEmojiDrawable().k;
                    if (tmVar != null) {
                        tmVar.u0(false);
                    }
                } else {
                    cg0Var.getImageReceiver().u0(false);
                }
            }
        }
        w0Var.invalidate();
    }

    public final void d(srb srbVar, boolean z) {
        srb srbVar2;
        int i = 0;
        while (true) {
            w0 w0Var = this.c;
            if (i >= w0Var.getChildCount()) {
                return;
            }
            View childAt = w0Var.getChildAt(i);
            if ((childAt instanceof y0) && (srbVar2 = ((y0) childAt).e) != null && srbVar2 == srbVar) {
                c(i, z);
                return;
            }
            i++;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.f) {
            Paint V0 = yle.V0(this.b);
            if (V0 == null) {
                V0 = yle.h0;
            }
            canvas.drawRect(nm.M(10.0f), getHeight() - 1, getWidth() - nm.M(10.0f), getHeight(), V0);
        }
    }

    public int getSelectedTab() {
        return this.h;
    }

    public srb getSelectedTone() {
        int i = this.h;
        if (i < 0) {
            return null;
        }
        w0 w0Var = this.c;
        if (i >= w0Var.getChildCount()) {
            return null;
        }
        View childAt = w0Var.getChildAt(this.h);
        if (childAt instanceof y0) {
            return ((y0) childAt).e;
        }
        return null;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setDivider(boolean z) {
        this.f = z;
    }

    @Override // android.view.View
    public final void setPadding(int i, int i2, int i3, int i4) {
        this.c.setPadding(i, i2, i3, i4);
    }

    public void setRoundRadius(int i) {
        this.e = i;
    }
}

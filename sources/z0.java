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
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class z0 extends FrameLayout {
    public final int a;
    public final z6c b;
    public final w0 c;
    public final FrameLayout d;
    public int e;
    public boolean f;
    public int h;
    public final io n;
    public int r;
    public final io s;
    public q w;

    public z0(int i, int i2, z6c z6cVar, Context context, boolean z) {
        super(context);
        this.r = -1;
        this.a = i;
        this.b = z6cVar;
        w0 w0Var = new w0(this, context, z6cVar);
        this.c = w0Var;
        w0Var.setOrientation(i2);
        k93 k93Var = k93.h;
        this.n = new io(w0Var, 0L, 320L, k93Var);
        this.s = new io(w0Var, 0L, 320L, k93Var);
        if (!z) {
            this.d = null;
            addView(w0Var, eff.e(-1, -1, v28.D1));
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
        addView(this.d, eff.e(-1, -1, v28.D1));
    }

    public final void a(int i, String str, cxc cxcVar) {
        w0 w0Var = this.c;
        int childCount = w0Var.getChildCount();
        y0 y0Var = new y0(this.a, this.b, getContext());
        y0Var.c = this.e;
        y0Var.updateColors();
        y0Var.f = false;
        y0Var.h.setImageResource(i);
        y0Var.n.setText(str);
        y0Var.setOnClickListener(new v0(cxcVar, childCount, (byte) 0));
        w0Var.addView(y0Var, eff.p(w0Var.getOrientation() == 0 ? 0 : -1, w0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, v28.D1));
    }

    public final void b(TL_aicompose.AiComposeTone aiComposeTone, cxc cxcVar) {
        y0 y0Var = new y0(this.a, this.b, getContext());
        y0Var.e = aiComposeTone;
        y0Var.c = this.e;
        y0Var.updateColors();
        TextView textView = y0Var.n;
        yg0 yg0Var = y0Var.h;
        if (aiComposeTone == null) {
            y0Var.d = false;
            y0Var.updateColors();
            String M0 = uo6.M0(2131754972, null);
            y0Var.f = false;
            yg0Var.setImageResource(R.drawable.tone_create);
            textView.setText(M0);
        } else if (aiComposeTone instanceof t0) {
            y0Var.d = false;
            y0Var.updateColors();
            String M02 = uo6.M0(2131754970, null);
            y0Var.f = false;
            yg0Var.setImageResource(R.drawable.iv_prompt);
            textView.setText(M02);
        } else {
            y0Var.a(null, aiComposeTone.title, Long.valueOf(aiComposeTone.emoji_id));
        }
        y0Var.setOnClickListener(new s(cxcVar, aiComposeTone, (byte) 2));
        y0Var.setOnLongClickListener(new u0(this, y0Var, r2));
        w0 w0Var = this.c;
        w0Var.addView(y0Var, eff.p(w0Var.getOrientation() == 0 ? 0 : -1, w0Var.getOrientation() != 1 ? (byte) -1 : (byte) 0, 1.0f, v28.D1));
    }

    public final void c(int i, boolean z) {
        int i2 = this.h;
        if (i2 == i) {
            return;
        }
        this.h = i;
        io ioVar = this.n;
        io ioVar2 = this.s;
        if (i >= 0) {
            if (i2 < 0 && ioVar2.c < 0.01f) {
                ioVar.f(true, i);
            }
            this.r = i;
        }
        if (!z) {
            int i3 = this.h;
            if (i3 < 0) {
                i3 = this.r;
            }
            ioVar.f(true, i3);
            ioVar2.f(true, this.h >= 0 ? 1.0f : 0.0f);
        }
        w0 w0Var = this.c;
        if (i >= 0 && i < w0Var.getChildCount()) {
            View childAt = w0Var.getChildAt(i);
            if (childAt instanceof y0) {
                yg0 yg0Var = ((y0) childAt).h;
                if (yg0Var.getAnimatedEmojiDrawable() != null) {
                    in inVar = yg0Var.getAnimatedEmojiDrawable().k;
                    if (inVar != null) {
                        inVar.v0(false);
                    }
                } else {
                    yg0Var.getImageReceiver().v0(false);
                }
            }
        }
        w0Var.invalidate();
    }

    public final void d(TL_aicompose.AiComposeTone aiComposeTone, boolean z) {
        TL_aicompose.AiComposeTone aiComposeTone2;
        int i = 0;
        while (true) {
            w0 w0Var = this.c;
            if (i >= w0Var.getChildCount()) {
                return;
            }
            View childAt = w0Var.getChildAt(i);
            if ((childAt instanceof y0) && (aiComposeTone2 = ((y0) childAt).e) != null && aiComposeTone2 == aiComposeTone) {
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
            Paint V0 = d7c.V0(this.b);
            if (V0 == null) {
                V0 = d7c.h0;
            }
            canvas.drawRect(cn.M(10.0f), getHeight() - 1, getWidth() - cn.M(10.0f), getHeight(), V0);
        }
    }

    public int getSelectedTab() {
        return this.h;
    }

    public TL_aicompose.AiComposeTone getSelectedTone() {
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

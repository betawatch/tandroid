// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vt0 extends LinearLayout {
    public final /* synthetic */ byte a = 3;
    public final Object b;
    public final View c;
    public final Object d;
    public final Object e;

    public vt0(int i, bqd bqdVar, Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.setClipChildren(false);
        frameLayout.setClipToPadding(false);
        dhb dhbVar = new dhb(context, 70, 0);
        frameLayout.addView(dhbVar, hyg.c(-1.0f, -1));
        j25 j25Var = new j25(context, 1, 2);
        this.c = j25Var;
        z15 z15Var = j25Var.b;
        z15Var.z = fqd.Ok;
        z15Var.A = fqd.Pk;
        z15Var.b();
        j25Var.setStarParticlesView(dhbVar);
        frameLayout.addView(j25Var, hyg.d(q28.z2, 170.0f, 17, 0.0f, 32.0f, 0.0f, 24.0f));
        j25Var.setPaused(false);
        lhb lhbVar = new lhb(i, bqdVar, context);
        this.d = lhbVar;
        y4h.a(lhbVar);
        lhbVar.setOnClickListener(new nsa(this, (byte) 14));
        frameLayout.addView(lhbVar, hyg.d(-2, -2.0f, 53, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, hyg.c(150.0f, -1));
        TextView textView = new TextView(context);
        this.b = textView;
        rw2.t(textView, 1, 20.0f);
        int i2 = fqd.d5;
        hrd.X(textView, i2, bqdVar);
        textView.setGravity(17);
        addView(textView, hyg.t(-2, -2, 1, 0, 2, 0, 0));
        TextView textView2 = new TextView(context);
        this.e = textView2;
        textView2.setTextSize(1, 14.0f);
        hrd.X(textView2, i2, bqdVar);
        textView2.setGravity(17);
        addView(textView2, hyg.t(-2, -2, 1, 0, 9, 0, 18));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        switch (this.a) {
            case 2:
                go goVar = (go) this.e;
                super.dispatchDraw(canvas);
                Paint paint = (Paint) this.d;
                paint.setColor(fqd.u0(fqd.U6, (bqd) this.b));
                pn9 pn9Var = (pn9) this.c;
                if (pn9Var != null) {
                    paint.setAlpha((int) (goVar.f(false, pn9Var.canScrollVertically(1) ? 1.0f : 0.0f) * 255.0f));
                } else {
                    paint.setAlpha((int) (goVar.f(false, 1.0f) * 255.0f));
                }
                canvas.drawRect(0.0f, 0.0f, getWidth(), an.i1(), paint);
                break;
            default:
                super.dispatchDraw(canvas);
                break;
        }
    }

    public vt0(Context context) {
        super(context);
        setOrientation(1);
        FrameLayout frameLayout = new FrameLayout(context);
        this.d = frameLayout;
        addView(frameLayout, hyg.r(-1, -2, 1));
        frameLayout.setClipChildren(false);
        setClipChildren(false);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 22.0f);
        textView.setTypeface(an.o());
        textView.setGravity(1);
        addView(textView, hyg.q(-2, -2, 0.0f, 1, 16, 20, 16, 0));
        nj6 nj6Var = new nj6(context, null);
        this.c = nj6Var;
        nj6Var.setTextSize(1, 14.0f);
        nj6Var.setLineSpacing(an.M(2.0f), 1.0f);
        nj6Var.setGravity(1);
        addView(nj6Var, hyg.q(-1, -2, 0.0f, 1, 24, 7, 24, 0));
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.e = frameLayout2;
        addView(frameLayout2, hyg.r(-1, -2, 1));
        frameLayout2.setClipChildren(false);
    }

    public vt0(Context context, bqd bqdVar) {
        super(context);
        setPadding(an.M(24.0f), an.M(21.0f), an.M(24.0f), an.M(21.0f));
        setOrientation(1);
        TextView textView = new TextView(context);
        this.b = textView;
        int i = fqd.s6;
        hrd.X(textView, i, bqdVar);
        textView.setTextSize(1, 14.0f);
        textView.setGravity(17);
        textView.setTextAlignment(4);
        addView(textView, hyg.k(0.0f, 0.0f, 0.0f, 19.0f, -1, -2));
        xb xbVar = new xb(context, true, bqdVar, (byte) 2);
        this.c = xbVar;
        xbVar.setMinWidth(an.M(200.0f));
        xbVar.i(oo6.M0(2131746281, null), false, true);
        addView(xbVar, hyg.r(-2, 44, 17));
        w8 w8Var = new w8(context, bqdVar);
        this.d = w8Var;
        hrd.X(w8Var, i, bqdVar);
        w8Var.setText(oo6.M0(2131746267, null));
        w8Var.setTextSize(1, 14.0f);
        w8Var.setTextAlignment(4);
        w8Var.setGravity(17);
        w8Var.setTypeface(an.o());
        addView(w8Var, hyg.t(q28.u2, -2, 17, 0, 17, 0, 12));
        y71 y71Var = new y71(bqdVar, context, false);
        this.e = y71Var;
        y71Var.setMinWidth(an.M(200.0f));
        addView(y71Var, hyg.r(-2, 44, 17));
    }

    public vt0(Context context, bqd bqdVar, pn9 pn9Var) {
        super(context);
        this.d = new Paint(1);
        this.e = new go(this);
        this.b = bqdVar;
        this.c = pn9Var;
    }
}

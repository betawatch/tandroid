// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class z6g extends FrameLayout {
    public static final /* synthetic */ int f = 0;
    public final ave a;
    public final wb9 b;
    public final RectF c;
    public final RectF d;
    private final Path e;

    public z6g(Context context, ave aveVar) {
        super(context);
        wb9 wb9Var = new wb9(this);
        this.b = wb9Var;
        this.c = new RectF();
        this.d = new RectF();
        this.e = new Path();
        setWillNotDraw(false);
        this.a = aveVar;
        int u0 = eve.u0(eve.Rl, aveVar);
        wb9Var.B = u0;
        wb9Var.A = u0;
        wb9Var.z = u0;
        wb9Var.x = eve.q1(0.1f, u0);
        wb9Var.j = false;
        wb9Var.i = false;
        wb9Var.k();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth();
        float height = getHeight();
        RectF rectF = this.c;
        rectF.set(0.0f, 0.0f, width, height);
        wb9 wb9Var = this.b;
        float[] fArr = wb9Var.e;
        float M = pm.M(10.0f);
        fArr[7] = M;
        fArr[6] = M;
        fArr[1] = M;
        fArr[0] = M;
        float[] fArr2 = wb9Var.e;
        float M2 = pm.M(10.0f);
        fArr2[5] = M2;
        fArr2[4] = M2;
        fArr2[3] = M2;
        fArr2[2] = M2;
        this.e.rewind();
        this.e.addRoundRect(rectF, fArr2, Path.Direction.CW);
        canvas.save();
        canvas.clipPath(this.e);
        this.b.e(canvas, rectF, 1.0f, false, false);
        float M3 = pm.M(3.0f);
        float height2 = getHeight();
        RectF rectF2 = this.d;
        rectF2.set(0.0f, 0.0f, M3, height2);
        wb9Var.f(canvas, rectF2, 1.0f);
        canvas.restore();
    }

    public void setWebPage(xcd xcdVar) {
        removeAllViews();
        boolean z = xcdVar.photo != null;
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        String str = xcdVar.site_name;
        ave aveVar = this.a;
        if (str != null) {
            TextView textView = new TextView(getContext());
            textView.setTypeface(pm.o());
            textView.setText(xcdVar.site_name);
            textView.setTextSize(1, 14.0f);
            fwe.X(textView, eve.Rl, aveVar);
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (xcdVar.title != null) {
            TextView textView2 = new TextView(getContext());
            textView2.setTypeface(pm.o());
            textView2.setText(xcdVar.title);
            textView2.setTextSize(1, 14.0f);
            fwe.X(textView2, eve.d5, aveVar);
            textView2.setSingleLine(true);
            textView2.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView2, f2i.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2));
        }
        if (xcdVar.description != null) {
            TextView textView3 = new TextView(getContext());
            textView3.setText(xcdVar.description);
            textView3.setTextSize(1, 13.0f);
            fwe.X(textView3, eve.d5, aveVar);
            textView3.setMaxLines(4);
            textView3.setEllipsize(TextUtils.TruncateAt.END);
            linearLayout.addView(textView3, f2i.o(-1, -2));
        }
        addView(linearLayout, f2i.d(-1, -2.0f, 51, 0.0f, 0.0f, z ? 56.0f : 0.0f, 0.0f));
        if (z) {
            vf0 vf0Var = new vf0(getContext());
            vf0Var.setRoundRadius(pm.M(6.0f));
            int M = pm.M(6.0f);
            int i = eve.d5;
            ShapeDrawable Z = eve.Z(M, eve.q1(0.08f, eve.u0(i, aveVar)));
            bwe K = fwe.K(0.08f, i);
            vf0Var.setBackground(Z);
            fwe.j(vf0Var, Z, K, null, aveVar);
            addView(vf0Var, f2i.d(48, 48.0f, 53, 0.0f, 5.0f, 0.0f, 1.0f));
            qnc y = sc4.y(xcdVar.photo.sizes, 40, false, null, false);
            vf0Var.i(1, 0L, vo5.f(sc4.y(xcdVar.photo.sizes, pm.M(36.0f), false, y, true), xcdVar.photo), vo5.f(y, xcdVar.photo), xcdVar, "48_48", "48_48_b", null);
        }
        setPadding(pm.M(10.0f), pm.M(2.0f), pm.M(7.0f), pm.M(6.0f));
    }
}

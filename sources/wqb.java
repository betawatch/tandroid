// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class wqb extends FrameLayout implements ypd {
    public final Paint a;
    public final Paint b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final ta3 f;

    public wqb(Context context, ta3 ta3Var) {
        super(context);
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        this.f = ta3Var;
        paint.setColor(fqd.u0(fqd.k7, ta3Var));
        paint2.setColor(-1);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.c = textView;
        rw2.q(14.0f, 1, 2131744118, textView, null);
        textView.setTextColor(-1);
        addView(textView, hyg.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 8.0f);
        textView2.setTextColor(fqd.q1(0.5f, -1));
        textView2.setVisibility(8);
        textView2.setTranslationY(an.M(9.0f));
        addView(textView2, hyg.d(-2, -2.0f, 19, 44.0f, 0.0f, 0.0f, 0.0f));
        TextView textView3 = new TextView(context);
        this.e = textView3;
        textView3.setPadding(an.M(13.0f), 0, an.M(13.0f), 0);
        int M = an.M(16.0f);
        textView3.setBackground(fqd.h0(M, M, M, M, 536870911, 956301311, 956301311));
        textView3.setTypeface(an.o());
        jl4.u(14.0f, 2131743392, 1, textView3, null);
        textView3.setTextColor(-1);
        textView3.setGravity(17);
        addView(textView3, hyg.d(-2, 32.0f, 21, 0.0f, 0.0f, 12.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float M = an.M(23.0f);
        float height = getHeight() / 2.0f;
        canvas.drawCircle(M, height, an.M(10.0f), this.a);
        RectF rectF = an.P;
        rectF.set(M - an.M(1.0f), height - an.O(4.6f), an.M(1.0f) + M, an.O(1.6f) + height);
        float M2 = an.M(3.0f);
        float M3 = an.M(3.0f);
        Paint paint = this.b;
        canvas.drawRoundRect(rectF, M2, M3, paint);
        rectF.set(M - an.M(1.0f), an.O(2.6f) + height, M + an.M(1.0f), an.O(4.6f) + height);
        canvas.drawRoundRect(rectF, an.M(3.0f), an.M(3.0f), paint);
    }

    public void set(TLRPC.TL_error tL_error) {
        TextView textView = this.c;
        TextView textView2 = this.d;
        if (tL_error == null || TextUtils.isEmpty(tL_error.text)) {
            textView.setTranslationY(0.0f);
            textView2.setVisibility(8);
        } else {
            textView.setTranslationY(-an.O(5.33f));
            textView2.setText(tL_error.text);
            textView2.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.e.setOnClickListener(onClickListener);
    }

    @Override // ypd
    public final void updateColors() {
        try {
            this.a.setColor(fqd.u0(fqd.k7, this.f));
            invalidate();
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

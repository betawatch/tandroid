// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class vve extends FrameLayout implements ypd {
    public final bqd a;
    public final w0 b;
    public final TextView[] c;
    public int d;
    public boolean e;
    public final go f;
    public final Paint h;

    public vve(Context context, CharSequence[] charSequenceArr, sse sseVar, bqd bqdVar) {
        super(context);
        this.d = 0;
        this.e = false;
        this.h = new Paint(1);
        this.a = bqdVar;
        w0 w0Var = new w0(this, context, bqdVar);
        this.b = w0Var;
        this.f = new go(new uve(this, (byte) 0), 420L, c93.h);
        w0Var.setOrientation(0);
        w0Var.setPadding(an.M(3.0f), an.M(3.0f), an.M(3.0f), an.M(3.0f));
        this.c = new TextView[charSequenceArr.length];
        int i = 0;
        while (i < charSequenceArr.length) {
            TextView textView = new TextView(context);
            textView.setPadding(an.M(12.0f), an.M(6.0f), an.M(12.0f), an.M(6.0f));
            textView.setTypeface(an.o());
            textView.setTextSize(1, 14.0f);
            textView.setText(charSequenceArr[i]);
            textView.setOnClickListener(new vf((Object) this, (Object) sseVar, i, (byte) 21));
            y4h.a(textView);
            this.b.addView(textView, hyg.q(-2, -2, 0.0f, 19, i == 0 ? 0 : 3, 0, 0, 0));
            this.c[i] = textView;
            i++;
        }
        addView(this.b, hyg.e(-2, -2, 17));
        updateColors();
    }

    public final void a() {
        int i = 0;
        float f = this.f.f(false, this.d);
        while (true) {
            TextView[] textViewArr = this.c;
            if (i >= textViewArr.length) {
                this.b.invalidate();
                return;
            }
            float l = Utilities.l(1.0f - Math.abs(f - i));
            TextView textView = textViewArr[i];
            int i2 = fqd.t6;
            bqd bqdVar = this.a;
            textView.setTextColor(fr2.f(l, fqd.u0(i2, bqdVar), fqd.u0(fqd.xi, bqdVar)));
            i++;
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(fqd.t6));
        hashSet.add(Integer.valueOf(fqd.xi));
        hashSet.add(Integer.valueOf(fqd.X5));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w0 w0Var;
        if (this.e && view == (w0Var = this.b)) {
            float O = an.O(1.67f);
            float O2 = an.O(0.67f);
            Paint paint = this.h;
            paint.setShadowLayer(O, 0.0f, O2, 520093696);
            paint.setColor(fqd.u0(fqd.X5, this.a));
            RectF rectF = an.P;
            rectF.set(w0Var.getX(), w0Var.getY(), w0Var.getX() + w0Var.getWidth(), w0Var.getY() + w0Var.getHeight());
            canvas.drawRoundRect(rectF, an.M(18.0f), an.M(18.0f), paint);
        }
        return super.drawChild(canvas, view, j);
    }

    public void setSelected(int i) {
        if (this.d == i) {
            return;
        }
        this.d = i;
        a();
    }

    @Override // ypd
    public final void updateColors() {
        a();
        this.b.setBackground(this.e ? null : fqd.Z(an.M(18.0f), fqd.u0(fqd.X5, this.a)));
    }
}

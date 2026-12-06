// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class z9a extends FrameLayout implements kvb {
    public int a;
    public final nvb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final je0 f;
    public final Paint h;

    public z9a(Context context, nvb nvbVar) {
        super(context);
        this.h = new Paint(1);
        this.b = nvbVar;
        TextView textView = new TextView(context);
        this.d = textView;
        er8.v(textView, 1, 20.0f);
        textView.setGravity(fg6.a0 ? 5 : 3);
        int i = svb.j5;
        qwb.X(textView, i, nvbVar);
        boolean z = fg6.a0;
        addView(textView, n0f.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        je0 je0Var = new je0(false);
        this.f = je0Var;
        imageView.setImageDrawable(je0Var);
        int w0 = svb.w0(i, nvbVar);
        this.a = w0;
        je0Var.a(w0);
        je0Var.b(svb.w0(i, nvbVar));
        je0Var.k = 220.0f;
        addView(imageView, n0f.d(24, 24.0f, (fg6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new gu8(this, (byte) 22));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int w0 = svb.w0(svb.d7, this.b);
        Paint paint = this.h;
        paint.setColor(w0);
        canvas.drawRect(0.0f, getHeight() - ul.g1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return ul.M(56.0f);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getHeaderHeight(), TLObject.FLAG_30));
    }

    public void setBackImage(int i) {
        this.c.setImageResource(i);
    }

    public void setCloseImageVisible(boolean z) {
        this.c.setVisibility(z ? 0 : 8);
        boolean z2 = fg6.a0;
        this.d.setLayoutParams(n0f.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // kvb
    public final void updateColors() {
        je0 je0Var = this.f;
        if (je0Var != null) {
            try {
                int w0 = svb.w0(svb.j5, this.b);
                if (w0 != this.a) {
                    this.a = w0;
                    je0Var.a(w0);
                    je0Var.b(w0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                if4.g(e, true);
            }
        }
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }
}

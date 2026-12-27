// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public class x09 extends FrameLayout {
    public final j4b a;
    public final TextView b;
    public final ImageView c;
    public final ImageView d;
    public boolean e;
    public s19 f;
    public nn h;
    public Drawable n;

    public x09(Context context, bqd bqdVar) {
        super(context);
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        setClipChildren(false);
        linearLayout.setClipChildren(false);
        j4b j4bVar = new j4b(context);
        this.a = j4bVar;
        j4bVar.setTypeface(an.o());
        j4bVar.setTextSize(15);
        hrd.W(j4bVar, fqd.A6, bqdVar);
        linearLayout.addView(j4bVar, hyg.o(-1, -2));
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 14.0f);
        hrd.X(textView, fqd.s6, bqdVar);
        textView.setLineSpacing(an.M(2.0f), 1.0f);
        linearLayout.addView(textView, hyg.q(-1, -2, 0.0f, 0, 0, 1, 0, 0));
        addView(linearLayout, hyg.d(-1, -2.0f, 0, 62.0f, 8.0f, 48.0f, 9.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        ImageView.ScaleType scaleType = ImageView.ScaleType.CENTER_INSIDE;
        imageView.setScaleType(scaleType);
        addView(imageView, hyg.d(28, 28.0f, 0, 18.0f, 12.0f, 0.0f, 0.0f));
        ImageView imageView2 = new ImageView(context);
        this.d = imageView2;
        imageView2.setScaleType(scaleType);
        imageView2.setImageResource(R.drawable.msg_arrowright);
        hrd.s(imageView2, fqd.G6, bqdVar, PorterDuff.Mode.SRC_ATOP);
        addView(imageView2, hyg.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
    }

    public final void a(s19 s19Var, boolean z) {
        boolean p = aee.h(aee.w0).p();
        ImageView imageView = this.d;
        if (p && s19Var.a == 12 && s19Var.b == R.drawable.filled_premium_status2) {
            imageView.setVisibility(8);
            if (this.h == null) {
                this.h = new nn(an.M(24.0f), 13, this, false);
                if (isAttachedToWindow()) {
                    this.h.a();
                }
            }
            Long i = nee.i(aee.h(aee.w0).f());
            b(i == null ? 0L : i.longValue(), false);
        } else {
            imageView.setVisibility(0);
            nn nnVar = this.h;
            if (nnVar != null) {
                nnVar.b();
                this.h = null;
            }
        }
        this.f = s19Var;
        this.a.l(s19Var.c, false);
        this.b.setText(s19Var.d);
        this.c.setImageResource(s19Var.b);
        this.e = z;
    }

    public final void b(long j, boolean z) {
        if (this.h == null) {
            this.h = new nn(an.M(24.0f), 13, this, false);
            if (isAttachedToWindow()) {
                this.h.a();
            }
        }
        if (j != 0) {
            this.h.j(j, z);
            return;
        }
        if (this.n == null) {
            Drawable mutate = getContext().getResources().getDrawable(R.drawable.msg_premium_prolfilestar).mutate();
            this.n = mutate;
            hrd.x(this, mutate, fqd.p6, null, PorterDuff.Mode.SRC_IN);
        }
        this.h.g(this.n, z);
    }

    public final void c() {
        this.h.setBounds((getWidth() - this.h.s) - an.M(21.0f), (getHeight() - this.h.s) / 2, getWidth() - an.M(21.0f), (getHeight() + this.h.s) / 2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.h != null) {
            c();
            this.h.k(Integer.valueOf(fqd.v0(null, fqd.p6, false)));
            this.h.draw(canvas);
        }
        if (this.e) {
            canvas.drawRect(an.M(62.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight(), fqd.h0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        nn nnVar = this.h;
        if (nnVar != null) {
            nnVar.a();
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        nn nnVar = this.h;
        if (nnVar != null) {
            nnVar.b();
        }
        super.onDetachedFromWindow();
    }
}

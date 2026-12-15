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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public class xba extends FrameLayout implements zxb {
    public int a;
    public final cyb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final pe0 f;
    public final Paint h;

    public xba(Context context, cyb cybVar) {
        super(context);
        this.h = new Paint(1);
        this.b = cybVar;
        TextView textView = new TextView(context);
        this.d = textView;
        ft8.w(textView, 1, 20.0f);
        textView.setGravity(ki6.a0 ? 5 : 3);
        int i = gyb.d5;
        izb.X(textView, i, cybVar);
        boolean z = ki6.a0;
        addView(textView, l3f.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        pe0 pe0Var = new pe0(false);
        this.f = pe0Var;
        imageView.setImageDrawable(pe0Var);
        int u0 = gyb.u0(i, cybVar);
        this.a = u0;
        pe0Var.a(u0);
        pe0Var.b(gyb.u0(i, cybVar));
        pe0Var.k = 220.0f;
        addView(imageView, l3f.d(24, 24.0f, (ki6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new su8(this, (byte) 25));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = gyb.u0(gyb.X6, this.b);
        Paint paint = this.h;
        paint.setColor(u0);
        canvas.drawRect(0.0f, getHeight() - bm.h1(), getWidth(), getHeight(), paint);
    }

    public int getHeaderHeight() {
        return bm.M(56.0f);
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
        boolean z2 = ki6.a0;
        this.d.setLayoutParams(l3f.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // zxb
    public final void updateColors() {
        pe0 pe0Var = this.f;
        if (pe0Var != null) {
            try {
                int u0 = gyb.u0(gyb.d5, this.b);
                if (u0 != this.a) {
                    this.a = u0;
                    pe0Var.a(u0);
                    pe0Var.b(u0);
                    ImageView imageView = this.c;
                    if (imageView != null) {
                        imageView.invalidate();
                    }
                }
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

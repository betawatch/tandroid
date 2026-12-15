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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public class vba extends FrameLayout implements xxb {
    public int a;
    public final ayb b;
    public final ImageView c;
    public final TextView d;
    public Runnable e;
    public final pe0 f;
    public final Paint h;

    public vba(Context context, ayb aybVar) {
        super(context);
        this.h = new Paint(1);
        this.b = aybVar;
        TextView textView = new TextView(context);
        this.d = textView;
        dt8.w(textView, 1, 20.0f);
        textView.setGravity(ii6.a0 ? 5 : 3);
        int i = eyb.d5;
        gzb.X(textView, i, aybVar);
        boolean z = ii6.a0;
        addView(textView, j3f.d(-1, -2.0f, 23, z ? 16.0f : 53.0f, 0.0f, z ? 53.0f : 16.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        pe0 pe0Var = new pe0(false);
        this.f = pe0Var;
        imageView.setImageDrawable(pe0Var);
        int u0 = eyb.u0(i, aybVar);
        this.a = u0;
        pe0Var.a(u0);
        pe0Var.b(eyb.u0(i, aybVar));
        pe0Var.k = 220.0f;
        addView(imageView, j3f.d(24, 24.0f, (ii6.a0 ? 5 : 3) | 16, 16.0f, 0.0f, 16.0f, 0.0f));
        imageView.setOnClickListener(new qu8(this, (byte) 25));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        int u0 = eyb.u0(eyb.X6, this.b);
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
        boolean z2 = ii6.a0;
        this.d.setLayoutParams(j3f.d(-1, -2.0f, 23, (z2 || !z) ? 22.0f : 53.0f, 0.0f, (z2 && z) ? 53.0f : 22.0f, 0.0f));
    }

    public void setOnCloseClickListener(Runnable runnable) {
        this.e = runnable;
    }

    public void setText(CharSequence charSequence) {
        this.d.setText(charSequence);
    }

    @Override // xxb
    public final void updateColors() {
        pe0 pe0Var = this.f;
        if (pe0Var != null) {
            try {
                int u0 = eyb.u0(eyb.d5, this.b);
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

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

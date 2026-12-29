// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class y8b extends FrameLayout {
    public final ule a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final vo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final sn r;

    public y8b(Context context, ule uleVar) {
        super(context);
        this.r = new sn(this, 0L, 500L, i63.h);
        this.a = uleVar;
        Drawable e = h50.e(context, R.drawable.star_small_outline);
        this.b = e;
        ane.x(this, e, yle.b5, uleVar, PorterDuff.Mode.SRC_IN);
        this.c = h50.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        nu8.w(textView, 1, 15.0f);
        ane.X(textView, yle.A6, uleVar);
        addView(textView, euh.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        vo voVar = new vo(context, false, false, false);
        this.e = voVar;
        voVar.setTextSize(nm.M(15.0f));
        ane.U(voVar, yle.t6, uleVar);
        voVar.setGravity(fj6.a0 ? 3 : 5);
        addView(voVar, euh.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float f = this.r.f(false, this.n);
        float f2 = fj6.a0 ? -1.0f : 1.0f;
        float M = nm.M(24.0f);
        float M2 = nm.M(24.0f);
        float M3 = nm.M(2.5f);
        float width = fj6.a0 ? (getWidth() - nm.M(19.0f)) - M : nm.M(19.0f);
        int ceil = (int) Math.ceil(f);
        while (true) {
            ceil--;
            if (ceil < 0) {
                break;
            }
            float i = Utilities.i(f - ceil, 1.0f, 0.0f);
            float f3 = (((ceil - 1) - (1.0f - i)) * M3 * f2) + width;
            float measuredHeight = (getMeasuredHeight() - M2) / 2.0f;
            int i2 = (int) f3;
            int i3 = (int) measuredHeight;
            int i4 = (int) (f3 + M);
            int i5 = (int) (measuredHeight + M2);
            Drawable drawable = this.b;
            drawable.setBounds(i2, i3, i4, i5);
            int i6 = (int) (i * 255.0f);
            drawable.setAlpha(i6);
            drawable.draw(canvas);
            Drawable drawable2 = this.c;
            drawable2.setBounds(i2, i3, i4, i5);
            drawable2.setAlpha(i6);
            drawable2.draw(canvas);
        }
        if (this.h) {
            ule uleVar = this.a;
            Paint c = uleVar != null ? uleVar.c("paintDivider") : null;
            if (c == null) {
                c = yle.h0;
            }
            canvas.drawRect(fj6.a0 ? 0.0f : nm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (fj6.a0 ? nm.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), TLObject.FLAG_30));
    }
}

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

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z8b extends FrameLayout {
    public final cyb a;
    public final Drawable b;
    public final Drawable c;
    public final TextView d;
    public final jo e;
    public SpannableString f;
    public boolean h;
    public int n;
    public final gn r;

    public z8b(Context context, cyb cybVar) {
        super(context);
        this.r = new gn(this, 0L, 500L, f73.h);
        this.a = cybVar;
        Drawable e = o40.e(context, R.drawable.star_small_outline);
        this.b = e;
        izb.x(this, e, gyb.b5, cybVar, PorterDuff.Mode.SRC_IN);
        this.c = o40.e(context, R.drawable.star_small_inner);
        setWillNotDraw(false);
        TextView textView = new TextView(context);
        this.d = textView;
        ft8.w(textView, 1, 15.0f);
        izb.X(textView, gyb.A6, cybVar);
        addView(textView, l3f.i(-2.0f, -2.0f, 8388627, 48.0f, 0.0f, 0.0f, 0.0f));
        jo joVar = new jo(context, false, false, false);
        this.e = joVar;
        joVar.setTextSize(bm.M(15.0f));
        izb.U(joVar, gyb.t6, cybVar);
        joVar.setGravity(ki6.a0 ? 3 : 5);
        addView(joVar, l3f.i(-2.0f, 21.0f, 8388629, 0.0f, 0.0f, 19.0f, 0.0f));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float e = this.r.e(false, this.n);
        float f = ki6.a0 ? -1.0f : 1.0f;
        float M = bm.M(24.0f);
        float M2 = bm.M(24.0f);
        float M3 = bm.M(2.5f);
        float width = ki6.a0 ? (getWidth() - bm.M(19.0f)) - M : bm.M(19.0f);
        int ceil = (int) Math.ceil(e);
        while (true) {
            ceil--;
            if (ceil < 0) {
                break;
            }
            float i = Utilities.i(e - ceil, 1.0f, 0.0f);
            float f2 = (((ceil - 1) - (1.0f - i)) * M3 * f) + width;
            float measuredHeight = (getMeasuredHeight() - M2) / 2.0f;
            int i2 = (int) f2;
            int i3 = (int) measuredHeight;
            int i4 = (int) (f2 + M);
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
            cyb cybVar = this.a;
            Paint c = cybVar != null ? cybVar.c("paintDivider") : null;
            if (c == null) {
                c = gyb.h0;
            }
            canvas.drawRect(ki6.a0 ? 0.0f : bm.M(22.0f), getMeasuredHeight() - 1, getMeasuredWidth() - (ki6.a0 ? bm.M(22.0f) : 0), getMeasuredHeight(), c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), TLObject.FLAG_30));
    }
}

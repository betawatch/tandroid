// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class z38 extends TextView {
    public boolean a;
    public Drawable b;

    public z38(Context context) {
        super(context);
        setTextColor(-1);
        setTextSize(1, 14.0f);
        setCurrent(false);
        setEllipsize(TextUtils.TruncateAt.END);
        setSingleLine();
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        canvas.save();
        canvas.translate(0.0f, bm.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = dt8.E(16.0f, getHeight(), 2);
            boolean z = ii6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(bm.M(7.0f), E, bm.M(23.0f), bm.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - bm.M(23.0f), E, getWidth() - bm.M(7.0f), bm.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(bm.M(ii6.a0 ? 27.0f : 12.0f), bm.M(6.0f), bm.M(ii6.a0 ? 12.0f : 27.0f), bm.M(6.0f));
            setBackground(wxb.d(0, wxb.b(1090519039), bm.M(32.0f)));
        } else {
            setPadding(bm.M(24.0f), bm.M(14.0f), bm.M(24.0f), bm.M(14.0f));
            setBackground(wxb.d(0, wxb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

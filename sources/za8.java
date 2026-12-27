// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class za8 extends TextView {
    public boolean a;
    public Drawable b;

    public za8(Context context) {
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
        canvas.translate(0.0f, an.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = g09.E(16.0f, getHeight(), 2);
            boolean z = oo6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(an.M(7.0f), E, an.M(23.0f), an.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - an.M(23.0f), E, getWidth() - an.M(7.0f), an.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(an.M(oo6.a0 ? 27.0f : 12.0f), an.M(6.0f), an.M(oo6.a0 ? 12.0f : 27.0f), an.M(6.0f));
            setBackground(xpd.d(0, xpd.b(1090519039), an.M(32.0f)));
        } else {
            setPadding(an.M(24.0f), an.M(14.0f), an.M(24.0f), an.M(14.0f));
            setBackground(xpd.d(0, xpd.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

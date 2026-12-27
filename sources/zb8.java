// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class zb8 extends TextView {
    public boolean a;
    public Drawable b;

    public zb8(Context context) {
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
            int E = g19.E(16.0f, getHeight(), 2);
            boolean z = qo6.a0;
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
            setPadding(an.M(qo6.a0 ? 27.0f : 12.0f), an.M(6.0f), an.M(qo6.a0 ? 12.0f : 27.0f), an.M(6.0f));
            setBackground(grd.d(0, grd.b(1090519039), an.M(32.0f)));
        } else {
            setPadding(an.M(24.0f), an.M(14.0f), an.M(24.0f), an.M(14.0f));
            setBackground(grd.d(0, grd.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

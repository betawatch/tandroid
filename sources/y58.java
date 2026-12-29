// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y58 extends TextView {
    public boolean a;
    public Drawable b;

    public y58(Context context) {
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
        canvas.translate(0.0f, nm.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = nu8.E(16.0f, getHeight(), 2);
            boolean z = fj6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(nm.M(7.0f), E, nm.M(23.0f), nm.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - nm.M(23.0f), E, getWidth() - nm.M(7.0f), nm.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(nm.M(fj6.a0 ? 27.0f : 12.0f), nm.M(6.0f), nm.M(fj6.a0 ? 12.0f : 27.0f), nm.M(6.0f));
            setBackground(qle.d(0, qle.b(1090519039), nm.M(32.0f)));
        } else {
            setPadding(nm.M(24.0f), nm.M(14.0f), nm.M(24.0f), nm.M(14.0f));
            setBackground(qle.d(0, qle.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

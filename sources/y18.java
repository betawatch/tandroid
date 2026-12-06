// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.TextView;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class y18 extends TextView {
    public boolean a;
    public Drawable b;

    public y18(Context context) {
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
        canvas.translate(0.0f, ul.M(-1.0f));
        super.onDraw(canvas);
        canvas.restore();
        if (this.a) {
            int E = er8.E(16.0f, getHeight(), 2);
            boolean z = fg6.a0;
            Drawable drawable = this.b;
            if (z) {
                drawable.setBounds(ul.M(7.0f), E, ul.M(23.0f), ul.M(16.0f) + E);
            } else {
                drawable.setBounds(getWidth() - ul.M(23.0f), E, getWidth() - ul.M(7.0f), ul.M(16.0f) + E);
            }
            this.b.draw(canvas);
        }
    }

    public void setCurrent(boolean z) {
        this.a = z;
        if (z) {
            setPadding(ul.M(fg6.a0 ? 27.0f : 12.0f), ul.M(6.0f), ul.M(fg6.a0 ? 12.0f : 27.0f), ul.M(6.0f));
            setBackground(jvb.d(0, jvb.b(1090519039), ul.M(32.0f)));
        } else {
            setPadding(ul.M(24.0f), ul.M(14.0f), ul.M(24.0f), ul.M(14.0f));
            setBackground(jvb.d(0, jvb.b(-14145495), 0.0f));
        }
        if (this.a && this.b == null) {
            Drawable drawable = getContext().getDrawable(R.drawable.photo_expand);
            this.b = drawable;
            drawable.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
        }
        invalidate();
    }
}

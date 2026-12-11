// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class v68 extends FrameLayout implements bwb {
    public boolean a;
    public int b;
    public final int c;
    public final ewb d;
    public final FrameLayout e;
    public final lf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public v68(int i, ewb ewbVar, Context context) {
        super(context);
        this.c = i;
        this.d = ewbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, b1f.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        lf0 lf0Var = new lf0(context);
        this.f = lf0Var;
        lf0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(lf0Var, b1f.e(36, 36, 17));
        TextView b = e9f.b(context, 15.0f, jwb.G6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, b1f.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = jwb.y6;
        TextView b2 = e9f.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, b1f.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        hxb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = jwb.i6;
        pg0 f0 = jwb.f0(jwb.w0(i3, ewbVar), 1, -1);
        dxb M = hxb.M(i3);
        imageView.setBackground(f0);
        hxb.j(imageView, f0, null, M, ewbVar);
        addView(imageView, b1f.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = jwb.r1(0.3f, jwb.w0(jwb.G6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = jwb.V0("paintDivider", this.d);
            if (V0 == null) {
                V0 = jwb.j0;
            }
            canvas.drawRect(am.M(jh6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - am.M(jh6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(56.0f), TLObject.FLAG_30));
    }

    @Override // bwb
    public final void updateColors() {
        lf0 lf0Var;
        int r1;
        try {
            if (!this.a || (lf0Var = this.f) == null || (r1 = jwb.r1(0.3f, jwb.w0(jwb.G6, this.d))) == this.b) {
                return;
            }
            this.b = r1;
            lf0Var.setColorFilter(new PorterDuffColorFilter(r1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}

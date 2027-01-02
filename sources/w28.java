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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class w28 extends FrameLayout implements xue {
    public boolean a;
    public int b;
    public final int c;
    public final ave d;
    public final FrameLayout e;
    public final vf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public w28(int i, ave aveVar, Context context) {
        super(context);
        this.c = i;
        this.d = aveVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, f2i.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        vf0 vf0Var = new vf0(context);
        this.f = vf0Var;
        vf0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(vf0Var, f2i.e(36, 36, 17));
        TextView b = wdi.b(context, 15.0f, eve.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, f2i.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = eve.s6;
        TextView b2 = wdi.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, f2i.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        fwe.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = eve.c6;
        km9 d0 = eve.d0(eve.u0(i3, aveVar), 1, -1);
        bwe M = fwe.M(i3);
        imageView.setBackground(d0);
        fwe.j(imageView, d0, null, M, aveVar);
        addView(imageView, f2i.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = eve.q1(0.3f, eve.u0(eve.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint V0 = eve.V0(this.d);
            if (V0 == null) {
                V0 = eve.h0;
            }
            canvas.drawRect(pm.M(md6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - pm.M(md6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        vf0 vf0Var;
        int q1;
        try {
            if (!this.a || (vf0Var = this.f) == null || (q1 = eve.q1(0.3f, eve.u0(eve.A6, this.d))) == this.b) {
                return;
            }
            this.b = q1;
            vf0Var.setColorFilter(new PorterDuffColorFilter(q1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

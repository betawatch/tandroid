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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class w78 extends FrameLayout implements oxb {
    public boolean a;
    public int b;
    public final int c;
    public final rxb d;
    public final FrameLayout e;
    public final mf0 f;
    public final TextView h;
    public final TextView n;
    public final ImageView r;
    public boolean s;
    public String w;

    public w78(int i, rxb rxbVar, Context context) {
        super(context);
        this.c = i;
        this.d = rxbVar;
        FrameLayout frameLayout = new FrameLayout(context);
        this.e = frameLayout;
        addView(frameLayout, x2f.d(36, 36.0f, 19, 18.5f, 0.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(context);
        this.f = mf0Var;
        mf0Var.setImageResource(R.drawable.msg2_permissions);
        a();
        frameLayout.addView(mf0Var, x2f.e(36, 36, 17));
        TextView b = abf.b(context, 15.0f, vxb.A6, true, null);
        this.h = b;
        b.setSingleLine();
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        b.setEllipsize(truncateAt);
        addView(b, x2f.d(-1, -2.0f, 55, 72.0f, 8.0f, 46.0f, 0.0f));
        int i2 = vxb.s6;
        TextView b2 = abf.b(context, 13.0f, i2, false, null);
        this.n = b2;
        b2.setSingleLine();
        b2.setEllipsize(truncateAt);
        addView(b2, x2f.d(-1, -2.0f, 55, 72.0f, 31.0f, 46.0f, 0.0f));
        ImageView imageView = new ImageView(context);
        this.r = imageView;
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        imageView.setImageResource(R.drawable.ic_ab_other);
        xyb.s(imageView, i2, null, PorterDuff.Mode.SRC_IN);
        int i3 = vxb.c6;
        tv9 c0 = vxb.c0(vxb.u0(i3, rxbVar), 1, -1);
        tyb M = xyb.M(i3);
        imageView.setBackground(c0);
        xyb.j(imageView, c0, null, M, rxbVar);
        addView(imageView, x2f.d(32, 32.0f, 21, 0.0f, 0.0f, 13.0f, 0.0f));
    }

    public final void a() {
        this.b = vxb.p1(0.3f, vxb.u0(vxb.A6, this.d));
        this.a = true;
        this.f.setColorFilter(new PorterDuffColorFilter(this.b, PorterDuff.Mode.SRC_IN));
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.s) {
            Paint T0 = vxb.T0(this.d);
            if (T0 == null) {
                T0 = vxb.h0;
            }
            canvas.drawRect(bm.M(fi6.a0 ? 0.0f : 72.0f), getMeasuredHeight() - 1, getWidth() - bm.M(fi6.a0 ? 72.0f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(56.0f), TLObject.FLAG_30));
    }

    @Override // oxb
    public final void updateColors() {
        mf0 mf0Var;
        int p1;
        try {
            if (!this.a || (mf0Var = this.f) == null || (p1 = vxb.p1(0.3f, vxb.u0(vxb.A6, this.d))) == this.b) {
                return;
            }
            this.b = p1;
            mf0Var.setColorFilter(new PorterDuffColorFilter(p1, PorterDuff.Mode.SRC_IN));
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

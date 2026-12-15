// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class y39 extends LinearLayout implements zxb {
    public final n09 a;
    public final qh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public y39(Context context, n09 n09Var) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = n09Var;
        setOrientation(1);
        qh6 qh6Var = new qh6();
        this.b = qh6Var;
        int i = gyb.A6;
        int u0 = gyb.u0(i, n09Var);
        qh6Var.h(gyb.p1(0.05f, u0), gyb.p1(0.15f, u0), gyb.p1(0.1f, u0), gyb.p1(0.3f, u0));
        qh6Var.k(4.0f);
        qh6Var.x.setStrokeWidth(bm.M(1.0f));
        imageReceiver.q0(bm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(ki6.a0 ? 5 : 3);
        izb.X(textView, i, n09Var);
        textView.setTextSize(1, 16.0f);
        boolean z = ki6.a0;
        addView(textView, l3f.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ki6.a0 ? 5 : 3);
        izb.X(textView2, gyb.t6, n09Var);
        textView2.setText(ki6.M0(2131752664, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ki6.a0;
        addView(textView2, l3f.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(vt5.p(p8d.b(tL_businessLocation.geo_point, bm.M(44.0f), bm.M(44.0f), 15, Math.min(2, (int) Math.ceil(bm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.g0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float M = ki6.a0 ? bm.M(16.0f) : getWidth() - bm.M(60.0f);
        float M2 = bm.M(8.0f);
        float M3 = bm.M(44.0f);
        float M4 = bm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = gyb.T0(this.a);
            if (T0 == null) {
                T0 = gyb.h0;
            }
            canvas.drawRect(bm.M(ki6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - bm.M(ki6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // zxb
    public final void updateColors() {
        qh6 qh6Var = this.b;
        if (qh6Var != null) {
            try {
                int u0 = gyb.u0(gyb.A6, this.a);
                qh6Var.h(gyb.p1(0.05f, u0), gyb.p1(0.15f, u0), gyb.p1(0.1f, u0), gyb.p1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                cg4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // zxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

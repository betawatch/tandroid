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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class w39 extends LinearLayout implements xxb {
    public final l09 a;
    public final oh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public w39(Context context, l09 l09Var) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = l09Var;
        setOrientation(1);
        oh6 oh6Var = new oh6();
        this.b = oh6Var;
        int i = eyb.A6;
        int u0 = eyb.u0(i, l09Var);
        oh6Var.h(eyb.p1(0.05f, u0), eyb.p1(0.15f, u0), eyb.p1(0.1f, u0), eyb.p1(0.3f, u0));
        oh6Var.k(4.0f);
        oh6Var.x.setStrokeWidth(bm.M(1.0f));
        imageReceiver.q0(bm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(ii6.a0 ? 5 : 3);
        gzb.X(textView, i, l09Var);
        textView.setTextSize(1, 16.0f);
        boolean z = ii6.a0;
        addView(textView, j3f.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(ii6.a0 ? 5 : 3);
        gzb.X(textView2, eyb.t6, l09Var);
        textView2.setText(ii6.M0(2131752664, null));
        textView2.setTextSize(1, 13.0f);
        boolean z2 = ii6.a0;
        addView(textView2, j3f.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(tt5.p(n8d.b(tL_businessLocation.geo_point, bm.M(44.0f), bm.M(44.0f), 15, Math.min(2, (int) Math.ceil(bm.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = ii6.a0 ? bm.M(16.0f) : getWidth() - bm.M(60.0f);
        float M2 = bm.M(8.0f);
        float M3 = bm.M(44.0f);
        float M4 = bm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint T0 = eyb.T0(this.a);
            if (T0 == null) {
                T0 = eyb.h0;
            }
            canvas.drawRect(bm.M(ii6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - bm.M(ii6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), T0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // xxb
    public final void updateColors() {
        oh6 oh6Var = this.b;
        if (oh6Var != null) {
            try {
                int u0 = eyb.u0(eyb.A6, this.a);
                oh6Var.h(eyb.p1(0.05f, u0), eyb.p1(0.15f, u0), eyb.p1(0.1f, u0), eyb.p1(0.3f, u0));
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

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }
}

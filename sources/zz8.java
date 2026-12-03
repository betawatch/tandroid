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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class zz8 extends LinearLayout implements otb {
    public final rtb a;
    public final ue6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public zz8(Context context, rtb rtbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = rtbVar;
        setOrientation(1);
        ue6 ue6Var = new ue6();
        this.b = ue6Var;
        int i = wtb.G6;
        int v0 = wtb.v0(i, rtbVar);
        ue6Var.g(wtb.p1(0.05f, v0), wtb.p1(0.15f, v0), wtb.p1(0.1f, v0), wtb.p1(0.3f, v0));
        ue6Var.j(4.0f);
        ue6Var.x.setStrokeWidth(ol.M(1.0f));
        imageReceiver.q0(ol.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(of6.a0 ? 5 : 3);
        uub.X(textView, i, rtbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = of6.a0;
        addView(textView, sye.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(of6.a0 ? 5 : 3);
        np8.x(textView2, wtb.z6, rtbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = of6.a0;
        addView(textView2, sye.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(cr5.p(a4d.b(tL_businessLocation.geo_point, ol.M(44.0f), ol.M(44.0f), 15, Math.min(2, (int) Math.ceil(ol.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = of6.a0 ? ol.M(16.0f) : getWidth() - ol.M(60.0f);
        float M2 = ol.M(8.0f);
        float M3 = ol.M(44.0f);
        float M4 = ol.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = wtb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = wtb.j0;
            }
            canvas.drawRect(ol.M(of6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - ol.M(of6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // otb
    public final void updateColors() {
        ue6 ue6Var = this.b;
        if (ue6Var != null) {
            try {
                int v0 = wtb.v0(wtb.G6, this.a);
                ue6Var.g(wtb.p1(0.05f, v0), wtb.p1(0.15f, v0), wtb.p1(0.1f, v0), wtb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                ue4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}

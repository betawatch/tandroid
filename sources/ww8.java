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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ww8 extends LinearLayout implements hqb {
    public final kqb a;
    public final zb6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public ww8(Context context, kqb kqbVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = kqbVar;
        setOrientation(1);
        zb6 zb6Var = new zb6();
        this.b = zb6Var;
        int i = pqb.G6;
        int v0 = pqb.v0(i, kqbVar);
        zb6Var.g(pqb.p1(0.05f, v0), pqb.p1(0.15f, v0), pqb.p1(0.1f, v0), pqb.p1(0.3f, v0));
        zb6Var.j(4.0f);
        zb6Var.x.setStrokeWidth(gl.M(1.0f));
        imageReceiver.q0(gl.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(sc6.a0 ? 5 : 3);
        nrb.X(textView, i, kqbVar);
        textView.setTextSize(1, 16.0f);
        boolean z = sc6.a0;
        addView(textView, que.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(sc6.a0 ? 5 : 3);
        km8.x(textView2, pqb.z6, kqbVar, null, 2131752662);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = sc6.a0;
        addView(textView2, que.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(TLRPC.TL_businessLocation tL_businessLocation, boolean z) {
        if (tL_businessLocation != null) {
            this.d.setText(tL_businessLocation.address);
            TLRPC.GeoPoint geoPoint = tL_businessLocation.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (geoPoint != null) {
                imageReceiver.c0(io5.p(g0d.b(tL_businessLocation.geo_point, gl.M(44.0f), gl.M(44.0f), 15, Math.min(2, (int) Math.ceil(gl.p)))), "44_44", this.b, 0L, null, null, 0);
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
        float M = sc6.a0 ? gl.M(16.0f) : getWidth() - gl.M(60.0f);
        float M2 = gl.M(8.0f);
        float M3 = gl.M(44.0f);
        float M4 = gl.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.i0(M, M2, M3, M4);
        imageReceiver.h(canvas, null);
        super.onDraw(canvas);
        if (this.e) {
            Paint U0 = pqb.U0("paintDivider", this.a);
            if (U0 == null) {
                U0 = pqb.j0;
            }
            canvas.drawRect(gl.M(sc6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - gl.M(sc6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), U0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // hqb
    public final void updateColors() {
        zb6 zb6Var = this.b;
        if (zb6Var != null) {
            try {
                int v0 = pqb.v0(pqb.G6, this.a);
                zb6Var.g(pqb.p1(0.05f, v0), pqb.p1(0.15f, v0), pqb.p1(0.1f, v0), pqb.p1(0.3f, v0));
                invalidate();
            } catch (Exception e) {
                yc4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // hqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

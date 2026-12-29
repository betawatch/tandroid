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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class y49 extends LinearLayout implements rle {
    public final ule a;
    public final uh6 b;
    public final ImageReceiver c;
    public final TextView d;
    public boolean e;

    public y49(Context context, ule uleVar) {
        super(context);
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.c = imageReceiver;
        this.a = uleVar;
        setOrientation(1);
        uh6 uh6Var = new uh6();
        this.b = uh6Var;
        int i = yle.A6;
        int u0 = yle.u0(i, uleVar);
        uh6Var.g(yle.q1(0.05f, u0), yle.q1(0.15f, u0), yle.q1(0.1f, u0), yle.q1(0.3f, u0));
        uh6Var.j(4.0f);
        uh6Var.x.setStrokeWidth(nm.M(1.0f));
        imageReceiver.o0(nm.M(4.0f));
        TextView textView = new TextView(context);
        this.d = textView;
        textView.setGravity(fj6.a0 ? 5 : 3);
        ane.X(textView, i, uleVar);
        textView.setTextSize(1, 16.0f);
        boolean z = fj6.a0;
        addView(textView, euh.t(-1, -2, 55, z ? 70 : 18, 10, z ? 18 : 70, 4));
        TextView textView2 = new TextView(context);
        textView2.setGravity(fj6.a0 ? 5 : 3);
        nu8.y(textView2, yle.t6, uleVar, null, 2131752632);
        textView2.setTextSize(1, 13.0f);
        boolean z2 = fj6.a0;
        addView(textView2, euh.t(-1, -2, 55, z2 ? 70 : 18, 0, z2 ? 18 : 70, 8));
        setWillNotDraw(false);
    }

    public final void a(hub hubVar, boolean z) {
        if (hubVar != null) {
            this.d.setText(hubVar.address);
            k3c k3cVar = hubVar.geo_point;
            ImageReceiver imageReceiver = this.c;
            if (k3cVar != null) {
                imageReceiver.a0(au5.p(wyf.b(hubVar.geo_point, nm.M(44.0f), nm.M(44.0f), 15, Math.min(2, (int) Math.ceil(nm.p)))), "44_44", this.b, 0L, null, null, 0);
            } else {
                imageReceiver.e0(null);
            }
        }
        this.e = z;
        setPadding(0, 0, 0, z ? 1 : 0);
        invalidate();
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onDraw(Canvas canvas) {
        float M = fj6.a0 ? nm.M(16.0f) : getWidth() - nm.M(60.0f);
        float M2 = nm.M(8.0f);
        float M3 = nm.M(44.0f);
        float M4 = nm.M(44.0f);
        ImageReceiver imageReceiver = this.c;
        imageReceiver.g0(M, M2, M3, M4);
        imageReceiver.g(canvas);
        super.onDraw(canvas);
        if (this.e) {
            Paint V0 = yle.V0(this.a);
            if (V0 == null) {
                V0 = yle.h0;
            }
            canvas.drawRect(nm.M(fj6.a0 ? 0.0f : 21.33f), getMeasuredHeight() - 1, getWidth() - nm.M(fj6.a0 ? 21.33f : 0.0f), getMeasuredHeight(), V0);
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    @Override // rle
    public final void updateColors() {
        uh6 uh6Var = this.b;
        if (uh6Var != null) {
            try {
                int u0 = yle.u0(yle.A6, this.a);
                uh6Var.g(yle.q1(0.05f, u0), yle.q1(0.15f, u0), yle.q1(0.1f, u0), yle.q1(0.3f, u0));
                invalidate();
            } catch (Exception e) {
                ug4.g(e, true);
            }
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.b || super.verifyDrawable(drawable);
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}

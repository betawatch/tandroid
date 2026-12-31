// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class v81 extends FrameLayout {
    public final xg2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ r81 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v81(r81 r81Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = r81Var;
        xg2 xg2Var = new xg2(21, null, context);
        this.a = xg2Var;
        xg2Var.setDrawBackgroundAsArc(14);
        xg2Var.b(ave.c7, ave.a7, ave.e7);
        View view = new View(getContext());
        view.setOnClickListener(new d81(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        bwe.X(textView, ave.h6, null);
        if (rf6.a0) {
            addView(xg2Var, g2i.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, g2i.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, g2i.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, g2i.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(xg2Var, g2i.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, g2i.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, g2i.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, g2i.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (rf6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - pm.M(48.0f), getMeasuredHeight() - 1, ave.h0);
            } else {
                canvas.drawLine(getMeasuredWidth() - pm.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, ave.h0);
            }
        }
    }
}

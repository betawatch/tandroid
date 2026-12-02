// default package

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class z71 extends FrameLayout {
    public final qh2 a;
    public final FrameLayout b;
    public final TextView c;
    public boolean d;
    public byte e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ v71 h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z71(v71 v71Var, Context context, byte b) {
        super(context);
        this.f = b;
        this.h = v71Var;
        qh2 qh2Var = new qh2(21, null, context);
        this.a = qh2Var;
        qh2Var.setDrawBackgroundAsArc(14);
        qh2Var.b(etb.i7, etb.g7, etb.k7);
        View view = new View(getContext());
        view.setOnClickListener(new w2d(this, (byte) 1));
        FrameLayout frameLayout = new FrameLayout(context);
        this.b = frameLayout;
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        textView.setGravity(5);
        cub.X(textView, etb.n6, null);
        if (ue6.a0) {
            addView(qh2Var, vxe.d(24, 24.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
            addView(view, vxe.d(40, 40.0f, 21, 0.0f, 0.0f, 0.0f, 0.0f));
            addView(frameLayout, vxe.d(-1, -2.0f, 0, 90.0f, 0.0f, 40.0f, 0.0f));
            addView(textView, vxe.d(69, -2.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
            return;
        }
        addView(qh2Var, vxe.d(24, 24.0f, 19, 18.0f, 0.0f, 0.0f, 0.0f));
        addView(view, vxe.d(40, 40.0f, 19, 0.0f, 0.0f, 0.0f, 0.0f));
        addView(frameLayout, vxe.d(-1, -2.0f, 0, 48.0f, 0.0f, 90.0f, 0.0f));
        addView(textView, vxe.d(69, -2.0f, 21, 0.0f, 0.0f, 21.0f, 0.0f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (this.d) {
            if (ue6.a0) {
                canvas.drawLine(0.0f, getMeasuredHeight() - 1, getMeasuredWidth() - gl.M(48.0f), getMeasuredHeight() - 1, etb.j0);
            } else {
                canvas.drawLine(getMeasuredWidth() - gl.M(90.0f), getMeasuredHeight() - 1, getMeasuredWidth(), getMeasuredHeight() - 1, etb.j0);
            }
        }
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class z05 extends FrameLayout {
    public final t05 a;
    public final v05 b;
    public final /* synthetic */ b15 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z05(b15 b15Var, Context context) {
        super(context);
        int i = b15Var.y1;
        this.c = b15Var;
        Object obj = b15.N1;
        t05 t05Var = new t05(context, b15Var.H0);
        this.a = t05Var;
        addView(t05Var, l3f.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(b15Var.x1);
        textView.setText(ki6.M0(2131745304, null));
        addView(textView, l3f.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (b15Var.n1 != Integer.MAX_VALUE) {
            t05Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(14.0f), 0);
        textView2.setText(ki6.M0(2131745777, null));
        textView2.setOnClickListener(new vh3(this, (byte) 25));
        addView(textView2, l3f.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(b15Var.B0() ? 0 : 8);
        v05 v05Var = this.b;
        if (v05Var != null) {
            v05Var.b(b15Var.w1, false);
            return;
        }
        v05 v05Var2 = new v05(i);
        this.b = v05Var2;
        v05Var2.b(b15Var.w1, false);
        this.b.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
        textView2.setCompoundDrawables(null, null, this.b, null);
        textView2.setCompoundDrawablePadding(bm.M(2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}

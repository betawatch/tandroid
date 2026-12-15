// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class w05 extends FrameLayout {
    public final q05 a;
    public final s05 b;
    public final /* synthetic */ y05 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w05(y05 y05Var, Context context) {
        super(context);
        int i = y05Var.y1;
        this.c = y05Var;
        Object obj = y05.N1;
        q05 q05Var = new q05(context, y05Var.H0);
        this.a = q05Var;
        addView(q05Var, h3f.d(18, 18.0f, 19, 20.0f, 0.0f, 0.0f, 0.0f));
        TextView textView = new TextView(context);
        textView.setTextSize(1, 16.0f);
        textView.setTextColor(y05Var.x1);
        textView.setText(hi6.M0(2131745304, null));
        addView(textView, h3f.d(-2, -2.0f, 19, 54.0f, 0.0f, 0.0f, 0.0f));
        if (y05Var.n1 != Integer.MAX_VALUE) {
            q05Var.setVisibility(8);
            textView.setVisibility(8);
        }
        TextView textView2 = new TextView(context);
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(i);
        textView2.setGravity(16);
        textView2.setPadding(bm.M(8.0f), 0, bm.M(14.0f), 0);
        textView2.setText(hi6.M0(2131745777, null));
        textView2.setOnClickListener(new vh3(this, (byte) 25));
        addView(textView2, h3f.d(-2, -1.0f, 5, 0.0f, 0.0f, 6.0f, 0.0f));
        textView2.setVisibility(y05Var.B0() ? 0 : 8);
        s05 s05Var = this.b;
        if (s05Var != null) {
            s05Var.b(y05Var.w1, false);
            return;
        }
        s05 s05Var2 = new s05(i);
        this.b = s05Var2;
        s05Var2.b(y05Var.w1, false);
        this.b.setBounds(0, 0, bm.M(18.0f), bm.M(18.0f));
        textView2.setCompoundDrawables(null, null, this.b, null);
        textView2.setCompoundDrawablePadding(bm.M(2.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }
}

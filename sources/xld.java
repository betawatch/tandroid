// default package

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class xld extends FrameLayout {
    public final TableRow H;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final vg0 f;
    public final vg0 h;
    public final krd n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public xld(Context context, krd krdVar) {
        super(context);
        float f;
        int i;
        float f2;
        int i2;
        boolean z;
        Paint paint = new Paint();
        this.r = paint;
        this.s = new Path();
        this.w = new RectF();
        paint.setStyle(Paint.Style.STROKE);
        this.n = krdVar;
        TextView b = b(qo6.M0(2131753478, null), false);
        TextView b2 = b(qo6.M0(2131753134, null), false);
        TextView b3 = b(qo6.M0(2131753456, null), false);
        TextView b4 = b(qo6.M0(2131753277, null), false);
        TextView b5 = b(qo6.M0(2131753495, null), false);
        TextView b6 = b(null, true);
        this.a = b6;
        TextView b7 = b(null, true);
        this.b = b7;
        TextView b8 = b(null, false);
        this.c = b8;
        TextView b9 = b(null, true);
        this.d = b9;
        TextView b10 = b(null, false);
        this.e = b10;
        vg0 vg0Var = new vg0(context);
        this.f = vg0Var;
        vg0Var.setRoundRadius(an.M(12.0f));
        vg0 vg0Var2 = new vg0(context);
        this.h = vg0Var2;
        vg0Var2.setRoundRadius(an.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = qo6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        frameLayout.addView(vg0Var, tzg.d(24, 24.0f, i, f, 0.0f, z2 ? 12.0f : 0.0f, 0.0f));
        boolean z3 = qo6.a0;
        frameLayout.addView(b6, tzg.d(-2, -2.0f, (z3 ? 5 : 3) | 16, z3 ? 0.0f : 29.0f, 0.0f, z3 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, qo6.a0 ? 1.0f : 0.0f);
        layoutParams.gravity = 16;
        if (qo6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = qo6.a0;
        if (z4) {
            i2 = 5;
            f2 = 0.0f;
        } else {
            f2 = 12.0f;
            i2 = 3;
        }
        frameLayout2.addView(vg0Var2, tzg.d(24, 24.0f, i2, f2, 0.0f, z4 ? 12.0f : 0.0f, 0.0f));
        boolean z5 = qo6.a0;
        frameLayout2.addView(b7, tzg.d(-2, -2.0f, (z5 ? 5 : 3) | 16, z5 ? 0.0f : 29.0f, 0.0f, z5 ? 29.0f : 0.0f, 0.0f));
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, qo6.a0 ? 1.0f : 0.0f);
        layoutParams2.gravity = 16;
        if (qo6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, an.M(6.0f), 0, an.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (qo6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.H = tableRow4;
        if (qo6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (qo6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        vld vldVar = new vld(this, context, krdVar);
        vldVar.addView(tableRow);
        vldVar.addView(tableRow2);
        vldVar.addView(tableRow3);
        vldVar.addView(tableRow4);
        vldVar.addView(tableRow5);
        if (qo6.a0) {
            z = true;
            vldVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            vldVar.setColumnShrinkable(1, true);
        }
        addView(vldVar, tzg.c(-2.0f, -1));
        vldVar.setOutlineProvider(new sk((byte) 16));
        vldVar.setClipToOutline(z);
        setPaddingRelative(an.M(14.0f), an.M(18.0f), an.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        krd krdVar = this.n;
        if (z) {
            textView = new pj6(getContext(), krdVar);
            qsd.G(textView, ord.D6, krdVar);
            i = ord.g5;
        } else {
            textView = new TextView(getContext());
            i = ord.d5;
        }
        qsd.X(textView, i, krdVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            textView.setGravity(qo6.a0 ? 5 : 3);
        }
        if (str == null) {
            textView.setSingleLine(true);
            textView.setEllipsize(TextUtils.TruncateAt.END);
            textView.setPadding(an.M(14.0f), 0, an.M(14.0f), 0);
            return textView;
        }
        textView.setTypeface(an.o());
        textView.setText(str);
        qsd.h(ord.Y6, krdVar, textView);
        textView.setPadding(an.M(qo6.a0 ? 32.0f : 12.0f), an.M(11.0f), an.M(qo6.a0 ? 12.0f : 32.0f), an.M(11.0f));
        return textView;
    }
}

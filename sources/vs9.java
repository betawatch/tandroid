// default package

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class vs9 extends ViewGroup {
    public final int a;
    public final /* synthetic */ ws9 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vs9(ws9 ws9Var, Context context) {
        super(context);
        this.b = ws9Var;
        this.a = ul.M(16.0f);
        setClipChildren(false);
        setClipToPadding(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ys9 ys9Var = this.b.w;
        int measuredWidth = ys9Var.getMeasuredWidth();
        int measuredHeight = ys9Var.getMeasuredHeight();
        int i5 = this.a;
        ys9Var.layout(-i5, 0, measuredWidth - i5, measuredHeight);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = this.a;
        int max = Math.max(0, size + i3);
        ys9 ys9Var = this.b.w;
        ys9Var.measure(View.MeasureSpec.makeMeasureSpec(max, TLObject.FLAG_31), i2);
        int measuredWidth = ys9Var.getMeasuredWidth();
        setMeasuredDimension(Math.max(0, measuredWidth - i3), ys9Var.getMeasuredHeight());
    }
}

// default package

import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wl extends FrameLayout {
    public boolean a;
    public int b;
    public ao c;
    public ao d;

    public ao getSubtitleTextView() {
        return this.d;
    }

    public ao getTitle() {
        return this.c;
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        ao aoVar = this.d;
        ao aoVar2 = this.c;
        int E = er8.E(42.0f, a.getCurrentActionBarHeight(), 2) + (this.a ? ul.m : 0);
        int i5 = this.b;
        if (aoVar.getVisibility() != 8) {
            aoVar2.layout(i5, (ul.M(1.0f) + E) - aoVar2.getPaddingTop(), aoVar2.getMeasuredWidth() + i5, aoVar2.getPaddingBottom() + ((ul.M(1.3f) + (aoVar2.getTextHeight() + E)) - aoVar2.getPaddingTop()));
        } else {
            aoVar2.layout(i5, (ul.M(11.0f) + E) - aoVar2.getPaddingTop(), aoVar2.getMeasuredWidth() + i5, aoVar2.getPaddingBottom() + ((ul.M(11.0f) + (aoVar2.getTextHeight() + E)) - aoVar2.getPaddingTop()));
        }
        aoVar.layout(i5, ul.M(20.0f) + E, aoVar.getMeasuredWidth() + i5, ul.M(24.0f) + aoVar.getTextHeight() + E);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        ao aoVar = this.c;
        int paddingRight = aoVar.getPaddingRight() + size;
        int M = paddingRight - ul.M(16.0f);
        aoVar.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(aoVar.getPaddingRight() + ul.M(32.0f), TLObject.FLAG_31));
        this.d.measure(View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(ul.M(20.0f), TLObject.FLAG_31));
        setMeasuredDimension(paddingRight, View.MeasureSpec.getSize(i2));
    }
}

// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wba extends FrameLayout {
    public final ayb a;
    public final TextView b;

    public wba(Context context, ayb aybVar) {
        super(context);
        this.a = aybVar;
        gzb.h(eyb.Y6, aybVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zu2.r(textView, 1, 14.0f);
        gzb.X(textView, eyb.Z6, aybVar);
        textView.setGravity((ii6.a0 ? 5 : 3) | 16);
        addView(textView, j3f.d(-1, -1.0f, (ii6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        gzb.X(this.b, i, this.a);
    }
}

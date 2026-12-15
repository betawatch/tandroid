// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class yba extends FrameLayout {
    public final cyb a;
    public final TextView b;

    public yba(Context context, cyb cybVar) {
        super(context);
        this.a = cybVar;
        izb.h(gyb.Y6, cybVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        zu2.r(textView, 1, 14.0f);
        izb.X(textView, gyb.Z6, cybVar);
        textView.setGravity((ki6.a0 ? 5 : 3) | 16);
        addView(textView, l3f.d(-1, -1.0f, (ki6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        izb.X(this.b, i, this.a);
    }
}

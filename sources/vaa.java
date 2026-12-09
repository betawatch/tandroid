// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class vaa extends FrameLayout {
    public final iwb a;
    public final TextView b;

    public vaa(Context context, iwb iwbVar) {
        super(context);
        this.a = iwbVar;
        lxb.h(nwb.e7, iwbVar, this);
        TextView textView = new TextView(getContext());
        this.b = textView;
        lu2.s(textView, 1, 14.0f);
        lxb.X(textView, nwb.f7, iwbVar);
        textView.setGravity((kh6.a0 ? 5 : 3) | 16);
        addView(textView, k1f.d(-1, -1.0f, (kh6.a0 ? 5 : 3) | 48, 16.0f, 0.0f, 16.0f, 0.0f));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(32.0f), TLObject.FLAG_30));
    }

    public void setLetter(CharSequence charSequence) {
        this.b.setText(charSequence);
    }

    public void setTextColor(int i) {
        lxb.X(this.b, i, this.a);
    }
}

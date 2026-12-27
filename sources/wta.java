// default package

import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public abstract class wta extends LinearLayout {
    public TextView a;
    public nj6 b;
    public TextView c;
    public TextView d;
    public int e;
    public int f;

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), i2);
    }

    public void setType(int i) {
        int i2 = this.f;
        TextView textView = this.c;
        nj6 nj6Var = this.b;
        TextView textView2 = this.a;
        TextView textView3 = this.d;
        this.e = i;
        if (i != 0) {
            if (i == 1) {
                textView2.setText(oo6.M0(2131742149, null));
                nj6Var.setText(oo6.M0(2131742148, null));
                textView.setText(oo6.M0(2131742146, null));
                textView3.setVisibility(0);
                textView3.setText(oo6.M0(2131742147, null));
                return;
            }
            if (i == 2) {
                textView2.setText(oo6.M0(2131749185, null));
                nj6Var.setText(oo6.M0(2131749186, null));
                textView.setText(oo6.M0(2131749187, null));
                textView3.setVisibility(8);
                return;
            }
            return;
        }
        textView2.setText(oo6.a0(null, null, 2131752079, uwb.k(new StringBuilder("+"), wp7.w1(i2).b2(Long.valueOf(aee.h(i2).n)).phone, wm8.g())));
        String M0 = oo6.M0(2131752078, null);
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(M0);
        int indexOf = M0.indexOf("**");
        int lastIndexOf = M0.lastIndexOf("**");
        if (indexOf >= 0 && lastIndexOf >= 0 && indexOf != lastIndexOf) {
            spannableStringBuilder.replace(lastIndexOf, lastIndexOf + 2, (CharSequence) "");
            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) "");
            try {
                spannableStringBuilder.setSpan(new dbe(oo6.M0(2131752077, null), (xod) null), indexOf, lastIndexOf - 2, 33);
            } catch (Exception e) {
                lk4.g(e, true);
            }
        }
        nj6Var.setText(spannableStringBuilder);
        textView.setText(oo6.M0(2131752075, null));
        textView3.setVisibility(0);
        textView3.setText(oo6.M0(2131752076, null));
    }
}

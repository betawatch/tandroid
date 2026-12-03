// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class wec extends FrameLayout implements otb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final vec d;
    public final vec e;
    public int f;
    public int h;

    public wec(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(ol.o());
        textView.setText(of6.M0(2131743532, null));
        linearLayout.addView(textView, sye.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(ol.O(2.0f), 1.0f);
        linearLayout.addView(textView2, sye.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), sye.p(-2, 1, 17.0f, 1));
        vec vecVar = new vec(activity);
        this.d = vecVar;
        vecVar.setPadding(ol.M(10.0f), ol.M(5.0f), ol.M(10.0f), ol.M(7.0f));
        vecVar.setTypeface(ol.o());
        vecVar.setTextSize(1, 14.22f);
        vecVar.setText(of6.M0(2131743551, null));
        linearLayout2.addView(vecVar, sye.o(-2, 30));
        linearLayout2.addView(new Space(activity), sye.p(-2, 1, 17.0f, 1));
        vec vecVar2 = new vec(activity);
        this.e = vecVar2;
        vecVar2.setPadding(ol.M(10.0f), ol.M(5.0f), ol.M(10.0f), ol.M(7.0f));
        vecVar2.setTypeface(ol.o());
        vecVar2.setTextSize(1, 14.22f);
        vecVar2.setText(of6.M0(2131743541, null));
        linearLayout2.addView(vecVar2, sye.o(-2, 30));
        linearLayout2.addView(new Space(activity), sye.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, sye.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, sye.e(-1, -1, ds7.D1));
        updateColors();
    }

    public static String a(tec tecVar) {
        if (tecVar == null) {
            return "";
        }
        String str = tecVar.f;
        String valueOf = String.valueOf(tecVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return z00.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = ol.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(ol.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // otb
    public final void updateColors() {
        TextView textView;
        vec vecVar;
        vec vecVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (vecVar = this.d) == null || (vecVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(wtb.w0(null, wtb.G6, false));
        textView.setTextColor(wtb.w0(null, wtb.y6, false));
        int i = wtb.I6;
        vecVar.setTextColor(wtb.w0(null, i, false));
        int p1 = wtb.p1(wtb.I.o() ? 0.3f : 0.15f, wtb.w0(null, i, false));
        if (vecVar.getBackground() == null) {
            vecVar.setBackground(wtb.f0(p1, 7, ol.M(8.0f)));
        } else if (p1 != this.f) {
            wtb.F1(vecVar.getBackground(), p1, true);
        }
        int i2 = wtb.q7;
        vecVar2.setTextColor(wtb.w0(null, i2, false));
        int p12 = wtb.p1(wtb.I.o() ? 0.3f : 0.15f, wtb.w0(null, i2, false));
        if (vecVar2.getBackground() == null) {
            vecVar2.setBackground(wtb.f0(p12, 7, ol.M(8.0f)));
        } else if (p12 != this.h) {
            wtb.F1(vecVar2.getBackground(), p12, true);
        }
        this.f = p1;
        this.h = p12;
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
    }
}

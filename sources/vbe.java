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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class vbe extends FrameLayout implements ypd {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final ube d;
    public final ube e;
    public int f;
    public int h;

    public vbe(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        textView.setText(oo6.M0(2131743340, null));
        linearLayout.addView(textView, hyg.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(an.O(2.0f), 1.0f);
        linearLayout.addView(textView2, hyg.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), hyg.p(-2, 1, 17.0f, 1));
        ube ubeVar = new ube(activity);
        this.d = ubeVar;
        ubeVar.setPadding(an.M(10.0f), an.M(5.0f), an.M(10.0f), an.M(7.0f));
        ubeVar.setTypeface(an.o());
        ubeVar.setTextSize(1, 14.22f);
        ubeVar.setText(oo6.M0(2131743359, null));
        linearLayout2.addView(ubeVar, hyg.o(-2, 30));
        linearLayout2.addView(new Space(activity), hyg.p(-2, 1, 17.0f, 1));
        ube ubeVar2 = new ube(activity);
        this.e = ubeVar2;
        ubeVar2.setPadding(an.M(10.0f), an.M(5.0f), an.M(10.0f), an.M(7.0f));
        ubeVar2.setTypeface(an.o());
        ubeVar2.setTextSize(1, 14.22f);
        ubeVar2.setText(oo6.M0(2131743349, null));
        linearLayout2.addView(ubeVar2, hyg.o(-2, 30));
        linearLayout2.addView(new Space(activity), hyg.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, hyg.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, hyg.e(-1, -1, q28.D1));
        updateColors();
    }

    public static String a(rbe rbeVar) {
        if (rbeVar == null) {
            return "";
        }
        String str = rbeVar.f;
        String valueOf = String.valueOf(rbeVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return w50.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = an.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(an.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // ypd
    public final void updateColors() {
        TextView textView;
        ube ubeVar;
        ube ubeVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (ubeVar = this.d) == null || (ubeVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(fqd.v0(null, fqd.A6, false));
        textView.setTextColor(fqd.v0(null, fqd.s6, false));
        int i = fqd.C6;
        ubeVar.setTextColor(fqd.v0(null, i, false));
        int q1 = fqd.q1(fqd.I.o() ? 0.3f : 0.15f, fqd.v0(null, i, false));
        if (ubeVar.getBackground() == null) {
            ubeVar.setBackground(fqd.d0(q1, 7, an.M(8.0f)));
        } else if (q1 != this.f) {
            fqd.G1(ubeVar.getBackground(), q1, true);
        }
        int i2 = fqd.k7;
        ubeVar2.setTextColor(fqd.v0(null, i2, false));
        int q12 = fqd.q1(fqd.I.o() ? 0.3f : 0.15f, fqd.v0(null, i2, false));
        if (ubeVar2.getBackground() == null) {
            ubeVar2.setBackground(fqd.d0(q12, 7, an.M(8.0f)));
        } else if (q12 != this.h) {
            fqd.G1(ubeVar2.getBackground(), q12, true);
        }
        this.f = q1;
        this.h = q12;
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}

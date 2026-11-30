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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vcc extends FrameLayout implements qrb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final ucc d;
    public final ucc e;
    public int f;
    public int h;

    public vcc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hl.o());
        textView.setText(xd6.M0(2131743538, null));
        linearLayout.addView(textView, rwe.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(hl.O(2.0f), 1.0f);
        linearLayout.addView(textView2, rwe.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), rwe.p(-2, 1, 17.0f, 1));
        ucc uccVar = new ucc(activity);
        this.d = uccVar;
        uccVar.setPadding(hl.M(10.0f), hl.M(5.0f), hl.M(10.0f), hl.M(7.0f));
        uccVar.setTypeface(hl.o());
        uccVar.setTextSize(1, 14.22f);
        uccVar.setText(xd6.M0(2131743557, null));
        linearLayout2.addView(uccVar, rwe.o(-2, 30));
        linearLayout2.addView(new Space(activity), rwe.p(-2, 1, 17.0f, 1));
        ucc uccVar2 = new ucc(activity);
        this.e = uccVar2;
        uccVar2.setPadding(hl.M(10.0f), hl.M(5.0f), hl.M(10.0f), hl.M(7.0f));
        uccVar2.setTypeface(hl.o());
        uccVar2.setTextSize(1, 14.22f);
        uccVar2.setText(xd6.M0(2131743547, null));
        linearLayout2.addView(uccVar2, rwe.o(-2, 30));
        linearLayout2.addView(new Space(activity), rwe.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, rwe.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, rwe.e(-1, -1, lq7.D1));
        updateColors();
    }

    public static String a(scc sccVar) {
        if (sccVar == null) {
            return "";
        }
        String str = sccVar.f;
        String valueOf = String.valueOf(sccVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return b00.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = hl.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hl.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // qrb
    public final void updateColors() {
        TextView textView;
        ucc uccVar;
        ucc uccVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (uccVar = this.d) == null || (uccVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(xrb.w0(null, xrb.G6, false));
        textView.setTextColor(xrb.w0(null, xrb.y6, false));
        int i = xrb.I6;
        uccVar.setTextColor(xrb.w0(null, i, false));
        int p1 = xrb.p1(xrb.I.o() ? 0.3f : 0.15f, xrb.w0(null, i, false));
        if (uccVar.getBackground() == null) {
            uccVar.setBackground(xrb.f0(p1, 7, hl.M(8.0f)));
        } else if (p1 != this.f) {
            xrb.F1(uccVar.getBackground(), p1, true);
        }
        int i2 = xrb.q7;
        uccVar2.setTextColor(xrb.w0(null, i2, false));
        int p12 = xrb.p1(xrb.I.o() ? 0.3f : 0.15f, xrb.w0(null, i2, false));
        if (uccVar2.getBackground() == null) {
            uccVar2.setBackground(xrb.f0(p12, 7, hl.M(8.0f)));
        } else if (p12 != this.h) {
            xrb.F1(uccVar2.getBackground(), p12, true);
        }
        this.f = p1;
        this.h = p12;
    }

    @Override // qrb
    public final void addColorKeys(HashSet hashSet) {
    }
}

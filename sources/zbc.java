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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class zbc extends FrameLayout implements tqb {
    public final LinearLayout a;
    public final TextView b;
    public final TextView c;
    public final ybc d;
    public final ybc e;
    public int f;
    public int h;

    public zbc(Activity activity) {
        super(activity);
        setClickable(true);
        LinearLayout linearLayout = new LinearLayout(activity);
        this.a = linearLayout;
        linearLayout.setOrientation(1);
        TextView textView = new TextView(activity);
        this.b = textView;
        textView.setGravity(17);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(hm.o());
        textView.setText(nd6.M0(2131743514, null));
        linearLayout.addView(textView, dve.q(-1, -2, 0.0f, 55, 28, 8, 28, 0));
        TextView textView2 = new TextView(activity);
        this.c = textView2;
        textView2.setGravity(17);
        textView2.setTextSize(1, 13.0f);
        textView2.setLineSpacing(hm.N(2.0f), 1.0f);
        linearLayout.addView(textView2, dve.q(-1, -2, 0.0f, 55, 28, 2, 28, 0));
        LinearLayout linearLayout2 = new LinearLayout(activity);
        linearLayout2.setOrientation(0);
        linearLayout2.setGravity(17);
        linearLayout2.addView(new Space(activity), dve.p(-2, 1, 17.0f, 1));
        ybc ybcVar = new ybc(activity);
        this.d = ybcVar;
        ybcVar.setPadding(hm.L(10.0f), hm.L(5.0f), hm.L(10.0f), hm.L(7.0f));
        ybcVar.setTypeface(hm.o());
        ybcVar.setTextSize(1, 14.22f);
        ybcVar.setText(nd6.M0(2131743533, null));
        linearLayout2.addView(ybcVar, dve.o(-2, 30));
        linearLayout2.addView(new Space(activity), dve.p(-2, 1, 17.0f, 1));
        ybc ybcVar2 = new ybc(activity);
        this.e = ybcVar2;
        ybcVar2.setPadding(hm.L(10.0f), hm.L(5.0f), hm.L(10.0f), hm.L(7.0f));
        ybcVar2.setTypeface(hm.o());
        ybcVar2.setTextSize(1, 14.22f);
        ybcVar2.setText(nd6.M0(2131743523, null));
        linearLayout2.addView(ybcVar2, dve.o(-2, 30));
        linearLayout2.addView(new Space(activity), dve.p(-2, 1, 17.0f, 1));
        linearLayout.addView(linearLayout2, dve.k(28.0f, 4.0f, 28.0f, 8.0f, -1, -2));
        addView(linearLayout, dve.e(-1, -1, op7.D1));
        updateColors();
    }

    public static String a(wbc wbcVar) {
        if (wbcVar == null) {
            return "";
        }
        String str = wbcVar.f;
        String valueOf = String.valueOf(wbcVar.e);
        if (!TextUtils.isEmpty(str) && !valueOf.isEmpty()) {
            valueOf = valueOf.concat(", ");
        }
        return b10.i(valueOf, str);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        if (size <= 0) {
            size = hm.q.x;
        }
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec((size - getPaddingLeft()) - getPaddingRight(), TLObject.FLAG_30);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(hm.q.y, TLObject.FLAG_31);
        LinearLayout linearLayout = this.a;
        linearLayout.measure(makeMeasureSpec, makeMeasureSpec2);
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + linearLayout.getMeasuredHeight() + 1, TLObject.FLAG_30));
    }

    @Override // tqb
    public final void updateColors() {
        TextView textView;
        ybc ybcVar;
        ybc ybcVar2;
        TextView textView2 = this.b;
        if (textView2 == null || (textView = this.c) == null || (ybcVar = this.d) == null || (ybcVar2 = this.e) == null) {
            return;
        }
        textView2.setTextColor(brb.w0(null, brb.G6, false));
        textView.setTextColor(brb.w0(null, brb.y6, false));
        int i = brb.I6;
        ybcVar.setTextColor(brb.w0(null, i, false));
        int p1 = brb.p1(brb.I.o() ? 0.3f : 0.15f, brb.w0(null, i, false));
        if (ybcVar.getBackground() == null) {
            ybcVar.setBackground(brb.f0(p1, 7, hm.L(8.0f)));
        } else if (p1 != this.f) {
            brb.F1(ybcVar.getBackground(), p1, true);
        }
        int i2 = brb.q7;
        ybcVar2.setTextColor(brb.w0(null, i2, false));
        int p12 = brb.p1(brb.I.o() ? 0.3f : 0.15f, brb.w0(null, i2, false));
        if (ybcVar2.getBackground() == null) {
            ybcVar2.setBackground(brb.f0(p12, 7, hm.L(8.0f)));
        } else if (p12 != this.h) {
            brb.F1(ybcVar2.getBackground(), p12, true);
        }
        this.f = p1;
        this.h = p12;
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
    }
}

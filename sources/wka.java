// default package

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class wka extends LinearLayout implements vxb {
    public final yxb a;
    public final xb7 b;
    public final FrameLayout c;
    public final ImageView d;
    public final TextView e;
    public final TextView f;
    public final TextView h;
    public boolean n;
    public boolean r;

    public wka(Context context, yxb yxbVar) {
        super(context);
        this.n = true;
        this.a = yxbVar;
        setOrientation(0);
        FrameLayout frameLayout = new FrameLayout(context);
        this.c = frameLayout;
        xb7 xb7Var = new xb7((byte) 1);
        this.b = xb7Var;
        frameLayout.setBackground(xb7Var);
        ImageView imageView = new ImageView(context);
        this.d = imageView;
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        frameLayout.addView(imageView, h3f.e(24, 24, 17));
        LinearLayout i = ps9.i(context, 1);
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 16.0f);
        TextView m = ct8.m(i, textView, h3f.k(0.0f, 0.0f, 0.0f, 0.0f, -1, -2), context);
        this.f = m;
        m.setTextSize(1, 13.0f);
        TextView m2 = ct8.m(i, m, h3f.k(0.0f, 4.0f, 0.0f, 0.0f, -1, -2), context);
        this.h = m2;
        m2.setTextSize(1, 16.0f);
        if (hi6.a0) {
            addView(m2, h3f.t(-2, -2, 16, 20, 0, 0, 0));
            addView(i, h3f.q(0, -2, 1.0f, 23, 20, 0, 18, 0));
            addView(frameLayout, h3f.t(28, 28, 21, 0, 0, 18, 0));
        } else {
            addView(frameLayout, h3f.t(28, 28, 19, 18, 0, 0, 0));
            addView(i, h3f.q(0, -2, 1.0f, 23, 18, 0, 20, 0));
            addView(m2, h3f.t(-2, -2, 16, 0, 0, 20, 0));
        }
        updateColors();
    }

    @Override // vxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(cyb.A6));
        hashSet.add(Integer.valueOf(cyb.s6));
        hashSet.add(Integer.valueOf(cyb.h6));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.r ? 60.0f : 50.0f), TLObject.FLAG_30));
    }

    public void setValue(CharSequence charSequence) {
        int i = !TextUtils.isEmpty(charSequence) ? 0 : 8;
        TextView textView = this.h;
        textView.setVisibility(i);
        textView.setText(charSequence);
    }

    @Override // vxb
    public final void updateColors() {
        int i = cyb.A6;
        yxb yxbVar = this.a;
        this.e.setTextColor(cyb.u0(i, yxbVar));
        this.f.setTextColor(cyb.u0(cyb.s6, yxbVar));
        this.h.setTextColor(cyb.u0(cyb.h6, yxbVar));
        this.b.b = this.n && (yxbVar == null ? cyb.I.o() : yxbVar.a());
    }
}

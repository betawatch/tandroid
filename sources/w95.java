// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class w95 extends FrameLayout implements kvb {
    public static final /* synthetic */ int h = 0;
    public final tm a;
    public final gj b;
    public final FrameLayout.LayoutParams c;
    public final nvb d;
    public int e;
    public boolean f;

    public w95(int i, nvb nvbVar, Context context) {
        super(context);
        this.e = 32;
        this.d = nvbVar;
        qwb.h(svb.e7, nvbVar, this);
        tm tmVar = new tm(getContext());
        this.a = tmVar;
        boolean z = true;
        tmVar.setTextSize(1, 14.0f);
        tmVar.setTypeface(ul.o());
        int i2 = svb.f7;
        qwb.X(tmVar, i2, nvbVar);
        tmVar.setGravity((fg6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(tmVar, n0f.d(-1, -1.0f, (fg6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        gj gjVar = new gj(getContext(), z, z, z, (byte) 2);
        this.b = gjVar;
        gjVar.setPadding(ul.M(2.0f), 0, ul.M(2.0f), 0);
        gjVar.b(0.9f, 420L, n63.h);
        gjVar.setTextSize(ul.M(14.0f));
        qwb.U(gjVar, i2, nvbVar);
        gjVar.setGravity(fg6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = n0f.d(-2, -1.0f, (fg6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(gjVar, d);
        WeakHashMap weakHashMap = gpc.a;
        new uoc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        gj gjVar = this.b;
        gjVar.c(charSequence, true, true);
        gjVar.setOnClickListener(onClickListener);
        gjVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        gj gjVar = this.b;
        gjVar.c(charSequence2, false, true);
        gjVar.setOnClickListener(onClickListener);
        gjVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ul.M(this.e), TLObject.FLAG_30));
    }

    public void setLayerHeight(int i) {
        this.e = i;
        requestLayout();
    }

    public void setNoBackground(boolean z) {
        this.f = z;
        updateColors();
    }

    public void setRightText(CharSequence charSequence) {
        gj gjVar = this.b;
        gjVar.c(charSequence, true, true);
        gjVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = ul.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = ul.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        gj gjVar = this.b;
        gjVar.setVisibility(8);
        gjVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        tm tmVar = this.a;
        nvb nvbVar = this.d;
        qwb.X(tmVar, i, nvbVar);
        qwb.U(this.b, i, nvbVar);
    }

    @Override // kvb
    public final void updateColors() {
        boolean z = this.f;
        nvb nvbVar = this.d;
        setBackgroundColor(z ? 0 : svb.w0(svb.e7, nvbVar));
        int i = svb.f7;
        this.a.setTextColor(svb.w0(i, nvbVar));
        this.b.setTextColor(svb.w0(i, nvbVar));
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
    }

    public w95(Context context, nvb nvbVar) {
        this(16, nvbVar, context);
    }
}

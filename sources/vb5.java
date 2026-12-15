// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class vb5 extends FrameLayout implements xxb {
    public static final /* synthetic */ int h = 0;
    public final an a;
    public final mj b;
    public final FrameLayout.LayoutParams c;
    public final ayb d;
    public int e;
    public boolean f;

    public vb5(int i, ayb aybVar, Context context) {
        super(context);
        this.e = 32;
        this.d = aybVar;
        gzb.h(eyb.Y6, aybVar, this);
        an anVar = new an(getContext());
        this.a = anVar;
        boolean z = true;
        anVar.setTextSize(1, 14.0f);
        anVar.setTypeface(bm.o());
        int i2 = eyb.Z6;
        gzb.X(anVar, i2, aybVar);
        anVar.setGravity((ii6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(anVar, j3f.d(-1, -1.0f, (ii6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        mj mjVar = new mj(getContext(), z, z, z, (byte) 2);
        this.b = mjVar;
        mjVar.setPadding(bm.M(2.0f), 0, bm.M(2.0f), 0);
        mjVar.b(0.9f, 420L, f73.h);
        mjVar.setTextSize(bm.M(14.0f));
        gzb.U(mjVar, i2, aybVar);
        mjVar.setGravity(ii6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = j3f.d(-2, -1.0f, (ii6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(mjVar, d);
        WeakHashMap weakHashMap = trc.a;
        new hrc(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        mj mjVar = this.b;
        mjVar.c(charSequence, true, true);
        mjVar.setOnClickListener(onClickListener);
        mjVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        mj mjVar = this.b;
        mjVar.c(charSequence2, false, true);
        mjVar.setOnClickListener(onClickListener);
        mjVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(this.e), TLObject.FLAG_30));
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
        mj mjVar = this.b;
        mjVar.c(charSequence, true, true);
        mjVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = bm.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = bm.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        mj mjVar = this.b;
        mjVar.setVisibility(8);
        mjVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        an anVar = this.a;
        ayb aybVar = this.d;
        gzb.X(anVar, i, aybVar);
        gzb.U(this.b, i, aybVar);
    }

    @Override // xxb
    public final void updateColors() {
        boolean z = this.f;
        ayb aybVar = this.d;
        setBackgroundColor(z ? 0 : eyb.u0(eyb.Y6, aybVar));
        int i = eyb.Z6;
        this.a.setTextColor(eyb.u0(i, aybVar));
        this.b.setTextColor(eyb.u0(i, aybVar));
    }

    @Override // xxb
    public final void addColorKeys(HashSet hashSet) {
    }

    public vb5(Context context, ayb aybVar) {
        this(16, aybVar, context);
    }
}

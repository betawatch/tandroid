// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import java.util.WeakHashMap;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class vh5 extends FrameLayout implements e8c {
    public static final /* synthetic */ int h = 0;
    public final bo a;
    public final nk b;
    public final FrameLayout.LayoutParams c;
    public final h8c d;
    public int e;
    public boolean f;

    public vh5(int i, h8c h8cVar, Context context) {
        super(context);
        this.e = 32;
        this.d = h8cVar;
        n9c.h(l8c.Y6, h8cVar, this);
        bo boVar = new bo(getContext());
        this.a = boVar;
        boolean z = true;
        boVar.setTextSize(1, 14.0f);
        boVar.setTypeface(cn.o());
        int i2 = l8c.Z6;
        n9c.X(boVar, i2, h8cVar);
        boVar.setGravity((xo6.a0 ? 5 : 3) | 16);
        float f = i;
        addView(boVar, mgf.d(-1, -1.0f, (xo6.a0 ? 5 : 3) | 48, f, 0.0f, f, 0.0f));
        nk nkVar = new nk(getContext(), z, z, z, (byte) 2);
        this.b = nkVar;
        nkVar.setPadding(cn.M(2.0f), 0, cn.M(2.0f), 0);
        nkVar.b(0.9f, 420L, m93.h);
        nkVar.setTextSize(cn.M(14.0f));
        n9c.U(nkVar, i2, h8cVar);
        nkVar.setGravity(xo6.a0 ? 3 : 5);
        FrameLayout.LayoutParams d = mgf.d(-2, -1.0f, (xo6.a0 ? 3 : 5) | 48, f, 0.0f, f, 0.0f);
        this.c = d;
        addView(nkVar, d);
        WeakHashMap weakHashMap = m4d.a;
        new a4d(R.id.tag_accessibility_heading, Boolean.class, 0, 28, (byte) 2).a(this, Boolean.TRUE);
    }

    public final void a(CharSequence charSequence, View.OnClickListener onClickListener) {
        nk nkVar = this.b;
        nkVar.c(charSequence, true, true);
        nkVar.setOnClickListener(onClickListener);
        nkVar.setVisibility(0);
    }

    public final void b(CharSequence charSequence, CharSequence charSequence2, View.OnClickListener onClickListener) {
        this.a.setText(charSequence);
        nk nkVar = this.b;
        nkVar.c(charSequence2, false, true);
        nkVar.setOnClickListener(onClickListener);
        nkVar.setVisibility(0);
    }

    public CharSequence getText() {
        return this.a.getText();
    }

    public TextView getTextView() {
        return this.a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cn.M(this.e), TLObject.FLAG_30));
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
        nk nkVar = this.b;
        nkVar.c(charSequence, true, true);
        nkVar.setVisibility(0);
    }

    public void setRightTextMargin(int i) {
        float f = i;
        int M = cn.M(f);
        FrameLayout.LayoutParams layoutParams = this.c;
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = cn.M(f);
        this.b.setLayoutParams(layoutParams);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
        nk nkVar = this.b;
        nkVar.setVisibility(8);
        nkVar.setOnClickListener(null);
    }

    public void setTextColor(int i) {
        bo boVar = this.a;
        h8c h8cVar = this.d;
        n9c.X(boVar, i, h8cVar);
        n9c.U(this.b, i, h8cVar);
    }

    @Override // e8c
    public final void updateColors() {
        boolean z = this.f;
        h8c h8cVar = this.d;
        setBackgroundColor(z ? 0 : l8c.u0(l8c.Y6, h8cVar));
        int i = l8c.Z6;
        this.a.setTextColor(l8c.u0(i, h8cVar));
        this.b.setTextColor(l8c.u0(i, h8cVar));
    }

    @Override // e8c
    public final void addColorKeys(HashSet hashSet) {
    }

    public vh5(Context context, h8c h8cVar) {
        this(16, h8cVar, context);
    }
}

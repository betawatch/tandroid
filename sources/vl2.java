// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class vl2 extends FrameLayout {
    public final in a;
    public final View b;
    public final trb c;

    public vl2(Context context, trb trbVar) {
        super(context);
        this.c = trbVar;
        in inVar = new in(context, false, false, false);
        this.a = inVar;
        int i = xrb.G6;
        vsb.U(inVar, i, trbVar);
        inVar.setTextSize(hl.M(14.0f));
        inVar.setGravity(xd6.a0 ? 5 : 3);
        inVar.setImportantForAccessibility(2);
        inVar.setOnWidthUpdatedListener(new fe2(this, (byte) 7));
        addView(inVar, rwe.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        vsb.x(this, mutate, i, trbVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, rwe.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + hl.M(1.0f);
        boolean z = xd6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(hl.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        trb trbVar = this.c;
        int v0 = xrb.v0(i, trbVar);
        vsb.U(this.a, i, trbVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.MULTIPLY));
    }
}

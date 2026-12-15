// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class xn2 extends FrameLayout {
    public final jo a;
    public final View b;
    public final cyb c;

    public xn2(Context context, cyb cybVar) {
        super(context);
        this.c = cybVar;
        jo joVar = new jo(context, false, false, false);
        this.a = joVar;
        int i = gyb.A6;
        izb.U(joVar, i, cybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(ki6.a0 ? 5 : 3);
        joVar.setImportantForAccessibility(2);
        joVar.setOnWidthUpdatedListener(new pe2(this, (byte) 9));
        addView(joVar, l3f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        izb.x(this, mutate, i, cybVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, l3f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + bm.M(1.0f);
        boolean z = ki6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        cyb cybVar = this.c;
        int u0 = gyb.u0(i, cybVar);
        izb.U(this.a, i, cybVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}

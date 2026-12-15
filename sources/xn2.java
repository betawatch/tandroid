// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xn2 extends FrameLayout {
    public final jo a;
    public final View b;
    public final ayb c;

    public xn2(Context context, ayb aybVar) {
        super(context);
        this.c = aybVar;
        jo joVar = new jo(context, false, false, false);
        this.a = joVar;
        int i = eyb.A6;
        gzb.U(joVar, i, aybVar);
        joVar.setTextSize(bm.M(14.0f));
        joVar.setGravity(ii6.a0 ? 5 : 3);
        joVar.setImportantForAccessibility(2);
        joVar.setOnWidthUpdatedListener(new pe2(this, (byte) 9));
        addView(joVar, j3f.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        gzb.x(this, mutate, i, aybVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, j3f.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + bm.M(1.0f);
        boolean z = ii6.a0;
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
        ayb aybVar = this.c;
        int u0 = eyb.u0(i, aybVar);
        gzb.U(this.a, i, aybVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}

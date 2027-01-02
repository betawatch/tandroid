// default package

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class wk2 extends FrameLayout {
    public final xo a;
    public final View b;
    public final ave c;

    public wk2(Context context, ave aveVar) {
        super(context);
        this.c = aveVar;
        xo xoVar = new xo(context, false, false, false);
        this.a = xoVar;
        int i = eve.A6;
        fwe.U(xoVar, i, aveVar);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setGravity(md6.a0 ? 5 : 3);
        xoVar.setImportantForAccessibility(2);
        xoVar.setOnWidthUpdatedListener(new w82(this, (byte) 11));
        addView(xoVar, f2i.i(-2.0f, -2.0f, 8388627, 21.0f, 0.0f, 38.0f, 3.0f));
        View view = new View(context);
        this.b = view;
        Drawable mutate = getContext().getResources().getDrawable(R.drawable.arrow_more).mutate();
        fwe.x(this, mutate, i, aveVar, PorterDuff.Mode.MULTIPLY);
        view.setBackground(mutate);
        addView(view, f2i.i(14.0f, 14.0f, 8388627, 21.0f, 1.0f, 0.0f, 3.0f));
    }

    public final void a() {
        float c = this.a.getDrawable().c() + pm.M(1.0f);
        boolean z = md6.a0;
        View view = this.b;
        if (z) {
            view.setTranslationX(-c);
        } else {
            view.setTranslationX(c);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(46.0f), TLObject.FLAG_30));
        a();
    }

    public void setColor(int i) {
        ave aveVar = this.c;
        int u0 = eve.u0(i, aveVar);
        fwe.U(this.a, i, aveVar);
        this.b.getBackground().setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.MULTIPLY));
    }
}

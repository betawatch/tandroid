// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class y04 extends FrameLayout implements xue {
    public int a;
    public boolean b;
    public final FrameLayout c;
    public final /* synthetic */ d24 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y04(d24 d24Var, Context context) {
        super(context);
        this.d = d24Var;
        ewe eweVar = fwe.a;
        xo xoVar = new xo(getContext(), false, false, false);
        xoVar.b(0.3f, 250L, q33.h);
        xoVar.setTextSize(pm.M(14.0f));
        xoVar.setTypeface(pm.o());
        int i = eve.Bi;
        ave aveVar = d24Var.d2;
        fwe.U(xoVar, i, aveVar);
        xoVar.setGravity(17);
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.c = frameLayout;
        frameLayout.setBackground(wue.e(d24Var.x(eve.xi), 8.0f));
        frameLayout.addView(xoVar, f2i.e(-1, -2, 17));
        addView(frameLayout, f2i.c(-1.0f, -1));
        xm8 xm8Var = new xm8(aveVar, getContext(), false);
        xm8Var.setIcon(R.raw.unlock_icon);
        addView(xm8Var, f2i.c(-1.0f, -1));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        setPadding(pm.M(6.0f), pm.M(11.0f), pm.M(6.0f), pm.M(11.0f));
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(getPaddingBottom() + getPaddingTop() + pm.M(44.0f), TLObject.FLAG_30));
    }

    @Override // xue
    public final void updateColors() {
        try {
            int x = this.d.x(eve.xi);
            FrameLayout frameLayout = this.c;
            if (frameLayout != null && (x != this.a || this.b != eve.I.o())) {
                this.b = eve.I.o();
                this.a = x;
                eve.G1(frameLayout.getBackground(), x, false);
                eve.G1(frameLayout.getBackground(), wue.b(x), true);
                frameLayout.invalidate();
            }
            invalidate();
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

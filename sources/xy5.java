// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xy5 extends FrameLayout implements xue {
    public final nka a;
    public final ce0 b;
    public boolean c;
    public int d;
    public final /* synthetic */ yy5 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xy5(yy5 yy5Var, Context context) {
        super(context);
        this.e = yy5Var;
        int i = eve.c6;
        this.d = eve.v0(null, i, false);
        nka nkaVar = new nka(context);
        this.a = nkaVar;
        nkaVar.setTextSize(16);
        nkaVar.setEllipsizeByGradient(true);
        nkaVar.setRightPadding(pm.M(68.0f));
        fwe.W(nkaVar, eve.d5, null);
        addView(nkaVar, f2i.d(0, -2.0f, 19, 19.0f, 0.0f, 19.0f, 0.0f));
        ce0 ce0Var = new ce0(context, false);
        this.b = ce0Var;
        ce0Var.a.a = true;
        ce0Var.setStyle(11);
        ce0Var.setAvatarsTextSize(pm.M(22.0f));
        addView(ce0Var, f2i.d(56, -1.0f, 21, 0.0f, 0.0f, 4.0f, 0.0f));
        setBackground(eve.W(eve.v0(null, i, false), 0, 4));
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        View view = (View) getParent();
        if (view != null && view.getWidth() > 0) {
            i = View.MeasureSpec.makeMeasureSpec(view.getWidth(), TLObject.FLAG_30);
        }
        this.c = true;
        nka nkaVar = this.a;
        nkaVar.setVisibility(8);
        super.onMeasure(i, i2);
        nkaVar.setVisibility(0);
        nkaVar.getLayoutParams().width = getMeasuredWidth();
        this.c = false;
        this.e.g();
        super.onMeasure(i, i2);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // xue
    public final void updateColors() {
        try {
            int v0 = eve.v0(null, eve.c6, false);
            if (v0 != this.d) {
                this.d = v0;
                eve.G1(getBackground(), v0, true);
                invalidate();
            }
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

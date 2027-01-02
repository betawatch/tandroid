// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class zl7 extends ny0 {
    public final lr1 k1;
    public final ArrayList l1;
    public boolean m1;
    public FrameLayout n1;
    public Integer o1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zl7(Context context, ave aveVar, View... viewArr) {
        super(1, aveVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.l1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        xl7 xl7Var = new xl7(this, context);
        this.b = xl7Var;
        lr1 lr1Var = new lr1((byte) 4, context, this);
        this.k1 = lr1Var;
        int i = this.v0;
        lr1Var.setPadding(i, 0, i, pm.n);
        xl7Var.addView(lr1Var, f2i.e(-1, -1, jq7.D1));
    }

    public final void A0(int i) {
        this.o1 = Integer.valueOf(i);
        p0(i);
        E(i);
        ((xl7) this.b).invalidate();
    }

    @Override // ny0
    public final boolean B(MotionEvent motionEvent) {
        return this.k1.getCurrentPosition() == 0;
    }

    public final void B0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.n1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.n1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.n1.setClipToPadding(false);
            this.b.addView(this.n1, f2i.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.n1.addView(linearLayout, f2i.e(-1, -2, 80));
        lr1 lr1Var = this.k1;
        int i = this.v0;
        lr1Var.setPadding(i, 0, i, 0);
        ((xl7) this.b).requestLayout();
    }

    @Override // ny0, android.app.Dialog
    public final void onBackPressed() {
        lr1 lr1Var = this.k1;
        if (lr1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : lr1Var.getViewPages()) {
            if (view != null) {
                pm.x1(view);
            }
        }
        lr1Var.E(lr1Var.getCurrentPosition() - 1);
    }

    @Override // ny0, android.app.Dialog
    public final void show() {
        if (!this.m1) {
            this.m1 = true;
            this.k1.setAdapter(new zl2(this, (byte) 3));
        }
        super.show();
        Integer num = this.o1;
        if (num != null) {
            u0(num.intValue());
        }
    }

    @Override // ny0
    public final boolean z() {
        return this.k1.getCurrentPosition() == 0;
    }

    public final void z0(yl7 yl7Var) {
        this.l1.add(yl7Var);
        if (this.m1) {
            lr1 lr1Var = this.k1;
            lr1Var.D(false);
            lr1Var.n(false);
        }
    }
}

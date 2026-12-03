// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes3.dex */
public final class vo7 extends ly0 {
    public final js1 h1;
    public final ArrayList i1;
    public boolean j1;
    public FrameLayout k1;
    public Integer l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vo7(Context context, stb stbVar, View... viewArr) {
        super(1, stbVar, context, true);
        List asList = Arrays.asList(viewArr);
        ArrayList arrayList = new ArrayList();
        this.i1 = arrayList;
        if (asList != null) {
            arrayList.addAll(asList);
        }
        to7 to7Var = new to7(this, context);
        this.b = to7Var;
        js1 js1Var = new js1((byte) 3, context, this);
        this.h1 = js1Var;
        int i = this.s0;
        js1Var.setPadding(i, 0, i, pl.n);
        to7Var.addView(js1Var, sye.e(-1, -1, es7.D1));
    }

    public final void A0(LinearLayout linearLayout) {
        FrameLayout frameLayout = this.k1;
        if (frameLayout == null) {
            FrameLayout frameLayout2 = new FrameLayout(getContext());
            this.k1 = frameLayout2;
            frameLayout2.setClipChildren(false);
            this.k1.setClipToPadding(false);
            this.b.addView(this.k1, sye.e(-1, -2, 80));
        } else {
            frameLayout.removeAllViews();
        }
        this.k1.addView(linearLayout, sye.e(-1, -2, 80));
        js1 js1Var = this.h1;
        int i = this.s0;
        js1Var.setPadding(i, 0, i, 0);
        ((to7) this.b).requestLayout();
    }

    @Override // ly0
    public final boolean C(MotionEvent motionEvent) {
        return this.h1.getCurrentPosition() == 0;
    }

    @Override // ly0, android.app.Dialog
    public final void onBackPressed() {
        js1 js1Var = this.h1;
        if (js1Var.getCurrentPosition() <= 0) {
            super.onBackPressed();
            return;
        }
        for (View view : js1Var.getViewPages()) {
            if (view != null) {
                pl.v1(view);
            }
        }
        js1Var.D(js1Var.getCurrentPosition() - 1);
    }

    @Override // ly0, android.app.Dialog
    public final void show() {
        if (!this.j1) {
            this.j1 = true;
            this.h1.setAdapter(new eo2(this, (byte) 3));
        }
        super.show();
        Integer num = this.l1;
        if (num != null) {
            t0(num.intValue());
        }
    }

    public final void y0(uo7 uo7Var) {
        this.i1.add(uo7Var);
        if (this.j1) {
            js1 js1Var = this.h1;
            js1Var.C(false);
            js1Var.l(false);
        }
    }

    @Override // ly0
    public final boolean z() {
        return this.h1.getCurrentPosition() == 0;
    }

    public final void z0(int i) {
        this.l1 = Integer.valueOf(i);
        o0(i);
        H(i);
        ((to7) this.b).invalidate();
    }
}

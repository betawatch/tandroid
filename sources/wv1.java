// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class wv1 extends View {
    public final ArrayList a;
    public final ArrayList b;
    public final /* synthetic */ kw1 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wv1(kw1 kw1Var, Context context) {
        super(context);
        this.c = kw1Var;
        this.a = new ArrayList();
        this.b = new ArrayList();
    }

    public final void a() {
        ArrayList arrayList = this.a;
        arrayList.clear();
        kw1 kw1Var = this.c;
        arrayList.add(kw1Var.Z1);
        arrayList.add(kw1Var.A0);
        arrayList.add(kw1Var.Z);
        arrayList.add(kw1Var.Z3);
        arrayList.add(kw1Var.X1);
        arrayList.add(kw1Var.m3);
        arrayList.add(kw1Var.a0);
        arrayList.add(kw1Var.y1);
        arrayList.add(kw1Var.U);
        arrayList.add(kw1Var.g2);
        arrayList.removeAll(Collections.singleton(null));
    }

    @Override // android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kw1 kw1Var = this.c;
        kw1Var.wd = true;
        ArrayList arrayList = this.b;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((View) obj).setVisibility(0);
        }
        arrayList.clear();
        kw1Var.wd = false;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        a();
        kw1 kw1Var = this.c;
        kw1Var.wd = true;
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view.getVisibility() == 0) {
                view.setVisibility(8);
                this.b.add(view);
            }
        }
        kw1Var.wd = false;
    }

    @Override // android.view.View
    public void setTranslationX(float f) {
        super.setTranslationX(f);
        a();
        ArrayList arrayList = this.a;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view != null) {
                view.setTranslationX(f);
            }
        }
    }
}

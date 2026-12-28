// default package

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public class wf9 extends ViewGroup.MarginLayoutParams {
    public kg9 a;
    public final Rect b;
    public boolean c;
    public boolean d;

    public wf9(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public final int a() {
        kg9 kg9Var = this.a;
        if (kg9Var == null) {
            return -1;
        }
        return kg9Var.c();
    }

    public wf9(int i, int i2) {
        super(i, i2);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public wf9(ViewGroup.MarginLayoutParams marginLayoutParams) {
        super(marginLayoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public wf9(ViewGroup.LayoutParams layoutParams) {
        super(layoutParams);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }

    public wf9(wf9 wf9Var) {
        super((ViewGroup.LayoutParams) wf9Var);
        this.b = new Rect();
        this.c = true;
        this.d = false;
    }
}

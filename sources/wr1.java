// default package

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wr1 implements View.OnTouchListener {
    public View a;
    public o8 b;
    public final Rect c = new Rect();
    public boolean d;
    public boolean e;
    public final py4 f;
    public final int[] h;
    public View n;
    public float r;
    public float s;
    public final /* synthetic */ ImageView w;
    public final /* synthetic */ gw1 x;

    public wr1(gw1 gw1Var, ImageView imageView) {
        this.x = gw1Var;
        this.w = imageView;
        py4 py4Var = new py4((Context) null, new kt4((Object) this, (byte) 11));
        this.f = py4Var;
        this.h = new int[2];
        py4Var.v = true;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        View view2;
        this.a = view;
        if (motionEvent.getAction() == 0) {
            this.r = motionEvent.getX();
            this.s = motionEvent.getY();
            this.e = false;
        }
        this.f.a(motionEvent);
        if (this.b != null && !this.d && motionEvent.getAction() == 2) {
            View view3 = this.a;
            int[] iArr = this.h;
            view3.getLocationOnScreen(iArr);
            float x = motionEvent.getX() + iArr[0];
            float y = motionEvent.getY() + iArr[1];
            this.b.getContentView().getLocationOnScreen(iArr);
            float f = x - iArr[0];
            float f2 = y - iArr[1];
            this.n = null;
            ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout = (ActionBarPopupWindow$ActionBarPopupWindowLayout) this.b.getContentView();
            for (int i = 0; i < actionBarPopupWindow$ActionBarPopupWindowLayout.getItemsCount(); i++) {
                View childAt = actionBarPopupWindow$ActionBarPopupWindowLayout.M.getChildAt(i);
                Rect rect = this.c;
                childAt.getHitRect(rect);
                childAt.getTag();
                if (childAt.getVisibility() == 0 && childAt.isClickable()) {
                    if (rect.contains((int) f, (int) f2)) {
                        childAt.setPressed(true);
                        childAt.setSelected(true);
                        childAt.drawableHotspotChanged(f, f2 - childAt.getTop());
                        this.n = childAt;
                    } else {
                        childAt.setPressed(false);
                        childAt.setSelected(false);
                    }
                }
            }
        }
        if ((motionEvent.getAction() == 2 && Math.abs(motionEvent.getX() - this.r) > ul.e * 2.0f) || Math.abs(motionEvent.getY() - this.s) > ul.e * 2.0f) {
            this.e = true;
            this.a.setPressed(false);
            this.a.setSelected(false);
        }
        if (motionEvent.getAction() == 1 && !this.d && !this.e) {
            View view4 = this.n;
            if (view4 != null) {
                view4.callOnClick();
                this.d = true;
                return true;
            }
            if (this.b == null && (view2 = this.a) != null) {
                view2.callOnClick();
            }
        }
        return true;
    }
}

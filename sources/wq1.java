// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class wq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public wq1(td5 td5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = td5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        wc5 wc5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        gw1Var.M5(true);
                        break;
                    }
                } else {
                    o8 o8Var = gw1Var.i9;
                    if (o8Var != null && o8Var.isShowing()) {
                        View contentView = gw1Var.i9.getContentView();
                        contentView.getLocationInWindow(iArr);
                        int i = iArr[0];
                        rect.set(i, iArr[1], contentView.getMeasuredWidth() + i, contentView.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            gw1Var.M5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                td5 td5Var = (td5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (wc5Var = td5Var.Q4) != null && wc5Var.isShowing()) {
                        td5Var.Q4.dismiss();
                        break;
                    }
                } else {
                    wc5 wc5Var2 = td5Var.Q4;
                    if (wc5Var2 != null && wc5Var2.isShowing()) {
                        View contentView2 = td5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            td5Var.Q4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public wq1(gw1 gw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = gw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}

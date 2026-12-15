// default package

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class xq1 implements View.OnTouchListener {
    public final /* synthetic */ byte a;
    public final int[] b;
    public final /* synthetic */ Rect c;
    public final /* synthetic */ Object d;

    public xq1(vf5 vf5Var, Rect rect) {
        this.a = (byte) 1;
        this.d = vf5Var;
        this.c = rect;
        this.b = new int[2];
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ze5 ze5Var;
        byte b = this.a;
        Object obj = this.d;
        int[] iArr = this.b;
        Rect rect = this.c;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4) {
                        gw1Var.L5(true);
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
                            gw1Var.L5(true);
                            break;
                        }
                    }
                }
                break;
            default:
                vf5 vf5Var = (vf5) obj;
                if (motionEvent.getActionMasked() != 0) {
                    if (motionEvent.getActionMasked() == 4 && (ze5Var = vf5Var.Q4) != null && ze5Var.isShowing()) {
                        vf5Var.Q4.dismiss();
                        break;
                    }
                } else {
                    ze5 ze5Var2 = vf5Var.Q4;
                    if (ze5Var2 != null && ze5Var2.isShowing()) {
                        View contentView2 = vf5Var.Q4.getContentView();
                        contentView2.getLocationInWindow(iArr);
                        int i2 = iArr[0];
                        rect.set(i2, iArr[1], contentView2.getMeasuredWidth() + i2, contentView2.getMeasuredHeight() + iArr[1]);
                        if (!rect.contains((int) motionEvent.getX(), (int) motionEvent.getY())) {
                            vf5Var.Q4.dismiss();
                            break;
                        }
                    }
                }
                break;
        }
        return false;
    }

    public xq1(gw1 gw1Var, Rect rect) {
        this.a = (byte) 0;
        this.d = gw1Var;
        this.c = rect;
        this.b = new int[2];
    }
}

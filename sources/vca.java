// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class vca extends FrameLayout {
    public final /* synthetic */ yca a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vca(yca ycaVar, Context context) {
        super(context);
        this.a = ycaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        yca ycaVar = this.a;
        View contentView = ycaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + ycaVar.E;
        iArr[1] = iArr[1] + ycaVar.F;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (gl.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!ycaVar.A && !ycaVar.D) {
            ycaVar.D = true;
            ycaVar.l(new uua[0]);
        }
        return true;
    }
}

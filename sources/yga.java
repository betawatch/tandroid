// default package

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class yga extends FrameLayout {
    public final /* synthetic */ bha a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yga(bha bhaVar, Context context) {
        super(context);
        this.a = bhaVar;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        bha bhaVar = this.a;
        View contentView = bhaVar.getContentView();
        int[] iArr = new int[2];
        contentView.getLocationInWindow(iArr);
        iArr[0] = iArr[0] + bhaVar.F;
        iArr[1] = iArr[1] + bhaVar.G;
        getLocationInWindow(new int[2]);
        if (motionEvent.getAction() != 0 || motionEvent.getX() > iArr[0]) {
            if (motionEvent.getX() < contentView.getWidth() + iArr[0] && motionEvent.getY() > iArr[1]) {
                if (motionEvent.getY() < contentView.getHeight() + iArr[1]) {
                    motionEvent.offsetLocation(r2[0] - iArr[0], (bm.m + r2[1]) - iArr[1]);
                    return contentView.dispatchTouchEvent(motionEvent);
                }
            }
        }
        if (!bhaVar.B && !bhaVar.E) {
            bhaVar.E = true;
            bhaVar.l(new nza[0]);
        }
        return true;
    }
}

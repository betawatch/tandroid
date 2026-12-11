// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class y58 extends bva {
    public final /* synthetic */ FrameLayout T;
    public final /* synthetic */ PasscodeActivity U;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y58(PasscodeActivity passcodeActivity, Context context, FrameLayout frameLayout) {
        super(context, null);
        this.U = passcodeActivity;
        this.T = frameLayout;
    }

    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        qta qtaVar;
        PasscodeActivity passcodeActivity = this.U;
        int visibility = passcodeActivity.w.getVisibility();
        FrameLayout frameLayout = this.T;
        if (visibility == 8 || J() < am.M(20.0f)) {
            if (passcodeActivity.w.getVisibility() != 8) {
                int measuredWidth = getMeasuredWidth();
                measuredHeight = getMeasuredHeight() - am.M(230.0f);
                frameLayout.layout(0, 0, measuredWidth, measuredHeight);
            } else {
                int measuredWidth2 = getMeasuredWidth();
                measuredHeight = getMeasuredHeight();
                frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
            }
        } else if (passcodeActivity.p0()) {
            int measuredWidth3 = getMeasuredWidth();
            measuredHeight = J() + (getMeasuredHeight() - am.M(230.0f));
            frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
        } else {
            int measuredWidth4 = getMeasuredWidth();
            measuredHeight = getMeasuredHeight();
            frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
        }
        qtaVar = ((e) passcodeActivity).simpleActionBar;
        View view = qtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view != null && view.getParent() == this) {
            view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
        }
        passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), am.M(230.0f) + measuredHeight);
        K();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        qta qtaVar;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        setMeasuredDimension(size, size2);
        PasscodeActivity passcodeActivity = this.U;
        this.T.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || J() >= am.M(20.0f)) ? size2 : size2 - am.M(230.0f), TLObject.FLAG_30));
        passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(230.0f), TLObject.FLAG_30));
        qtaVar = ((e) passcodeActivity).simpleActionBar;
        View view = qtaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
        if (view == null || view.getParent() != this) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
    }
}

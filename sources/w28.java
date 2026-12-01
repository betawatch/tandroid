// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PasscodeActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class w28 extends vra {
    public final /* synthetic */ byte m0;
    public final /* synthetic */ FrameLayout n0;
    public final /* synthetic */ e o0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w28(e eVar, Context context, FrameLayout frameLayout, byte b) {
        super(context, null);
        this.m0 = b;
        this.o0 = eVar;
        this.n0 = frameLayout;
    }

    @Override // vra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredHeight;
        kqa kqaVar;
        int measuredHeight2;
        byte b = this.m0;
        e eVar = this.o0;
        FrameLayout frameLayout = this.n0;
        switch (b) {
            case 0:
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                if (passcodeActivity.w.getVisibility() == 8 || Q() < gl.M(20.0f)) {
                    if (passcodeActivity.w.getVisibility() != 8) {
                        int measuredWidth = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight() - gl.M(230.0f);
                        frameLayout.layout(0, 0, measuredWidth, measuredHeight);
                    } else {
                        int measuredWidth2 = getMeasuredWidth();
                        measuredHeight = getMeasuredHeight();
                        frameLayout.layout(0, 0, measuredWidth2, measuredHeight);
                    }
                } else if (passcodeActivity.n0()) {
                    int measuredWidth3 = getMeasuredWidth();
                    measuredHeight = Q() + (getMeasuredHeight() - gl.M(230.0f));
                    frameLayout.layout(0, 0, measuredWidth3, measuredHeight);
                } else {
                    int measuredWidth4 = getMeasuredWidth();
                    measuredHeight = getMeasuredHeight();
                    frameLayout.layout(0, 0, measuredWidth4, measuredHeight);
                }
                kqaVar = ((e) passcodeActivity).simpleActionBar;
                View view = kqaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
                }
                passcodeActivity.w.layout(0, measuredHeight, getMeasuredWidth(), gl.M(230.0f) + measuredHeight);
                R();
                break;
            default:
                hdb hdbVar = (hdb) frameLayout;
                scc sccVar = (scc) eVar;
                if (sccVar.f0.getVisibility() == 8 || Q() < gl.M(20.0f)) {
                    if (sccVar.f0.getVisibility() != 8) {
                        int measuredWidth5 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight() - gl.M(230.0f);
                        hdbVar.layout(0, 0, measuredWidth5, measuredHeight2);
                    } else {
                        int measuredWidth6 = getMeasuredWidth();
                        measuredHeight2 = getMeasuredHeight();
                        hdbVar.layout(0, 0, measuredWidth6, measuredHeight2);
                    }
                } else if (sccVar.l0()) {
                    int measuredWidth7 = getMeasuredWidth();
                    measuredHeight2 = Q() + (getMeasuredHeight() - gl.M(230.0f));
                    hdbVar.layout(0, 0, measuredWidth7, measuredHeight2);
                } else {
                    int measuredWidth8 = getMeasuredWidth();
                    measuredHeight2 = getMeasuredHeight();
                    hdbVar.layout(0, 0, measuredWidth8, measuredHeight2);
                }
                sccVar.f0.layout(0, measuredHeight2, getMeasuredWidth(), gl.M(230.0f) + measuredHeight2);
                break;
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        kqa kqaVar;
        byte b = this.m0;
        FrameLayout frameLayout = this.n0;
        e eVar = this.o0;
        switch (b) {
            case 0:
                int size = View.MeasureSpec.getSize(i);
                int size2 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size, size2);
                PasscodeActivity passcodeActivity = (PasscodeActivity) eVar;
                frameLayout.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec((passcodeActivity.w.getVisibility() == 8 || Q() >= gl.M(20.0f)) ? size2 : size2 - gl.M(230.0f), TLObject.FLAG_30));
                passcodeActivity.w.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(230.0f), TLObject.FLAG_30));
                kqaVar = ((e) passcodeActivity).simpleActionBar;
                View view = kqaVar != null ? ((e) passcodeActivity).simpleActionBar : ((e) passcodeActivity).actionBar;
                if (view != null && view.getParent() == this) {
                    view.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
                    break;
                }
                break;
            default:
                int size3 = View.MeasureSpec.getSize(i);
                int size4 = View.MeasureSpec.getSize(i2);
                setMeasuredDimension(size3, size4);
                scc sccVar = (scc) eVar;
                if (sccVar.f0.getVisibility() != 8 && Q() < gl.M(20.0f)) {
                    size4 -= gl.M(230.0f);
                }
                ((hdb) frameLayout).measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size4, TLObject.FLAG_30));
                sccVar.f0.measure(View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(230.0f), TLObject.FLAG_30));
                break;
        }
    }
}

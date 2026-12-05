// default package

import android.view.View;
import android.widget.LinearLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class vf implements View.OnClickListener {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ int[] b;
    public final /* synthetic */ LinearLayout c;

    public /* synthetic */ vf(LinearLayout linearLayout, int[] iArr) {
        this.c = linearLayout;
        this.b = iArr;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        byte b = this.a;
        LinearLayout linearLayout = this.c;
        int[] iArr = this.b;
        switch (b) {
            case 0:
                int childCount = linearLayout.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    c99 c99Var = (c99) linearLayout.getChildAt(i);
                    c99Var.c.a(c99Var == view, true);
                }
                iArr[0] = jsb.f[((Integer) view.getTag()).intValue()];
                break;
            default:
                iArr[0] = ((Integer) view.getTag()).intValue();
                int childCount2 = linearLayout.getChildCount();
                for (int i2 = 0; i2 < childCount2; i2++) {
                    View childAt = linearLayout.getChildAt(i2);
                    if (childAt instanceof c99) {
                        ((c99) childAt).c.a(childAt == view, true);
                    }
                }
                break;
        }
    }

    public /* synthetic */ vf(int[] iArr, LinearLayout linearLayout) {
        this.b = iArr;
        this.c = linearLayout;
    }
}

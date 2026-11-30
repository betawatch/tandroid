// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class zu4 extends View {
    public int a;
    public final /* synthetic */ cv4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu4(cv4 cv4Var, Context context) {
        super(context);
        this.b = cv4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        cv4 cv4Var = this.b;
        ar0 ar0Var = cv4Var.e;
        ArrayList arrayList = cv4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (cv4Var.f0 == cv4.m0) {
            i3 = arrayList.size();
        } else {
            List list = cv4Var.g0;
            if (list != null) {
                i3 = (cv4Var.e0 ? arrayList.size() : 0) + list.size() + (cv4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (hl.q.y - hl.M(62.0f)) - (((int) (((int) (size / ar0Var.J)) * cv4Var.P)) * ((int) Math.ceil(i3 / ar0Var.J)))));
    }
}

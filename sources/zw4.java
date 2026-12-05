// default package

import android.content.Context;
import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final class zw4 extends View {
    public int a;
    public final /* synthetic */ cx4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw4(cx4 cx4Var, Context context) {
        super(context);
        this.b = cx4Var;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        cx4 cx4Var = this.b;
        yr0 yr0Var = cx4Var.e;
        ArrayList arrayList = cx4Var.c0;
        int size = View.MeasureSpec.getSize(i);
        int i4 = this.a;
        if (i4 != -1) {
            setMeasuredDimension(size, i4);
            return;
        }
        if (cx4Var.f0 == cx4.m0) {
            i3 = arrayList.size();
        } else {
            List list = cx4Var.g0;
            if (list != null) {
                i3 = (cx4Var.e0 ? arrayList.size() : 0) + list.size() + (cx4Var.d0 ? 1 : 0);
            } else {
                i3 = 0;
            }
        }
        setMeasuredDimension(size, Math.max(0, (pl.q.y - pl.M(62.0f)) - (((int) (((int) (size / yr0Var.J)) * cx4Var.P)) * ((int) Math.ceil(i3 / yr0Var.J)))));
    }
}

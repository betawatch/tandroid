// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class wk3 extends ChatActivityEnterView {
    public final /* synthetic */ om3 V7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk3(om3 om3Var, Activity activity, hm3 hm3Var) {
        super(activity, hm3Var, null, false, null);
        this.V7 = om3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            om3 om3Var = this.V7;
            Activity parentActivity = om3Var.getParentActivity();
            i = ((e) om3Var).classGuid;
            bm.Y2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        om3 om3Var = this.V7;
        om3Var.A1.setInputBubbleHeight(f);
        om3Var.O2();
        om3Var.P2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        om3 om3Var = this.V7;
        int i = om3Var.U0;
        wk3 wk3Var = om3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(wk3Var == null ? "" : wk3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        om3 om3Var = this.V7;
        ArrayList arrayList = om3Var.K2;
        if (arrayList == null) {
            return 0L;
        }
        int size = arrayList.size();
        int i = 0;
        long j = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            long M1 = om3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = si3.j(om3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}

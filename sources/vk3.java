// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class vk3 extends ChatActivityEnterView {
    public final /* synthetic */ om3 W7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk3(om3 om3Var, Activity activity, hm3 hm3Var) {
        super(activity, hm3Var, null, false, null);
        this.W7 = om3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            om3 om3Var = this.W7;
            Activity parentActivity = om3Var.getParentActivity();
            i = ((e) om3Var).classGuid;
            bm.Z2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        om3 om3Var = this.W7;
        om3Var.A1.setInputBubbleHeight(f);
        om3Var.O2();
        om3Var.P2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        om3 om3Var = this.W7;
        int i = om3Var.U0;
        vk3 vk3Var = om3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(vk3Var == null ? "" : vk3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        om3 om3Var = this.W7;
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
            long O1 = om3Var.getMessagesController().O1(longValue);
            if (O1 <= 0 && longValue > 0) {
                O1 = qi3.j(om3Var.getMessagesController().Q2(longValue));
            }
            j += O1;
        }
        return j;
    }
}

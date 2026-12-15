// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class vk3 extends ChatActivityEnterView {
    public final /* synthetic */ nm3 V7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vk3(nm3 nm3Var, Activity activity, gm3 gm3Var) {
        super(activity, gm3Var, null, false, null);
        this.V7 = nm3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            nm3 nm3Var = this.V7;
            Activity parentActivity = nm3Var.getParentActivity();
            i = ((e) nm3Var).classGuid;
            bm.Y2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void e1(float f) {
        nm3 nm3Var = this.V7;
        nm3Var.A1.setInputBubbleHeight(f);
        nm3Var.O2();
        nm3Var.P2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        nm3 nm3Var = this.V7;
        int i = nm3Var.U0;
        vk3 vk3Var = nm3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(vk3Var == null ? "" : vk3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        nm3 nm3Var = this.V7;
        ArrayList arrayList = nm3Var.K2;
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
            long M1 = nm3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = ri3.j(nm3Var.getMessagesController().P2(longValue));
            }
            j += M1;
        }
        return j;
    }
}

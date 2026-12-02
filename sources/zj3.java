// default package

import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class zj3 extends ChatActivityEnterView {
    public final /* synthetic */ rl3 Z7;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zj3(rl3 rl3Var, Activity activity, kl3 kl3Var) {
        super(activity, kl3Var, null, false, null);
        this.Z7 = rl3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i;
        if (motionEvent.getAction() == 0) {
            rl3 rl3Var = this.Z7;
            Activity parentActivity = rl3Var.getParentActivity();
            i = ((e) rl3Var).classGuid;
            ol.W2(parentActivity, i);
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final void f1(float f) {
        rl3 rl3Var = this.Z7;
        rl3Var.A1.setInputBubbleHeight(f);
        rl3Var.O2();
        rl3Var.P2();
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final int getMessagesCount() {
        rl3 rl3Var = this.Z7;
        int i = rl3Var.U0;
        zj3 zj3Var = rl3Var.D1;
        return Math.max(1, i + (!TextUtils.isEmpty(zj3Var == null ? "" : zj3Var.getFieldText()) ? 1 : 0));
    }

    @Override // org.telegram.ui.Components.ChatActivityEnterView
    public final long getStarsPrice() {
        rl3 rl3Var = this.Z7;
        ArrayList arrayList = rl3Var.K2;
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
            long M1 = rl3Var.getMessagesController().M1(longValue);
            if (M1 <= 0 && longValue > 0) {
                M1 = uh3.j(rl3Var.getMessagesController().O2(longValue));
            }
            j += M1;
        }
        return j;
    }
}

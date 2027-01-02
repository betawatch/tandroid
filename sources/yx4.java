// default package

import android.content.Context;
import android.view.MotionEvent;
import android.widget.LinearLayout;
import java.util.HashSet;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class yx4 extends LinearLayout implements xue {
    public final /* synthetic */ int a;
    public final /* synthetic */ cy4 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yx4(cy4 cy4Var, Context context, int i) {
        super(context);
        this.b = cy4Var;
        this.a = i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0 || lyh.a(this, motionEvent, this.a)) {
            return super.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    @Override // xue
    public final void updateColors() {
        this.b.a();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}

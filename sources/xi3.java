// default package

import android.content.Context;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class xi3 extends gh3 {
    public final /* synthetic */ dk3 S0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xi3(dk3 dk3Var, Context context, dk3 dk3Var2, int i, int i2) {
        super(context, dk3Var2, i, i2);
        this.S0 = dk3Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        a aVar;
        aVar = ((e) this.S0).actionBar;
        return !aVar.D() && super.dispatchTouchEvent(motionEvent);
    }
}

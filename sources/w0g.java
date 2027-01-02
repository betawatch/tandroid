// default package

import android.content.Context;
import android.view.MotionEvent;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class w0g extends gm3 {
    public final /* synthetic */ x0g P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0g(x0g x0gVar, Context context) {
        super(context);
        this.P = x0gVar;
    }

    @Override // gm3, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.P.y && super.onTouchEvent(motionEvent);
    }
}

// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class vz1 extends h22 {
    public final Rect J;
    public final /* synthetic */ ChatActivityEnterView K;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vz1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity, 24);
        this.K = chatActivityEnterView;
        this.J = new Rect();
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.K;
        if (chatActivityEnterView.m0()) {
            if (chatActivityEnterView.s1 == null) {
                Drawable mutate = getResources().getDrawable(R.drawable.input_dictation).mutate();
                chatActivityEnterView.s1 = mutate;
                mutate.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.SRC_IN));
            }
            int measuredWidth = getMeasuredWidth() / 2;
            int measuredHeight = getMeasuredHeight() / 2;
            int M = an.M(12.0f);
            chatActivityEnterView.s1.setBounds(measuredWidth - M, measuredHeight - M, measuredWidth + M, measuredHeight + M);
            chatActivityEnterView.s1.draw(canvas);
            return;
        }
        if (!chatActivityEnterView.e1) {
            super.draw(canvas);
            return;
        }
        int measuredWidth2 = getMeasuredWidth();
        int measuredHeight2 = getMeasuredHeight();
        Rect rect = this.J;
        rect.set(0, 0, measuredWidth2, measuredHeight2);
        rect.inset(an.M(7.5f), an.M(7.5f));
        Drawable drawable = getCurrentState() == f22.b ? chatActivityEnterView.F4 : chatActivityEnterView.E4;
        drawable.setBounds(rect);
        drawable.draw(canvas);
    }
}

// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class ww1 extends lz1 {
    public final /* synthetic */ ChatActivityEnterView G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ww1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override // lz1, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.f7;
        float[] fArr2 = chatActivityEnterView.e7;
        int i = ChatActivityEnterView.X7;
        if (!chatActivityEnterView.r0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.e2 == null || chatActivityEnterView.X0 || this.x || qu6.d0(chatActivityEnterView.R).v0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(hl.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - hl.M(8.0f), hl.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.d7 == null) {
            p59 p59Var = new p59(R.raw.chat_audio_record_delete_outline, hl.M(28.0f), hl.M(28.0f), false, null);
            chatActivityEnterView.d7 = p59Var;
            p59Var.E(true);
            chatActivityEnterView.d7.p0 = false;
            int J0 = chatActivityEnterView.J0(xrb.Vf);
            p59 p59Var2 = chatActivityEnterView.d7;
            p59Var2.a0 = true;
            p59Var2.L(J0, "Cup Grey");
            chatActivityEnterView.d7.L(J0, "Box_Grey 2");
            chatActivityEnterView.d7.L(J0, "Box Grey");
            chatActivityEnterView.d7.j();
            chatActivityEnterView.d7.M(this);
            chatActivityEnterView.d7.O(true, 0.0f);
        }
        p59 p59Var3 = chatActivityEnterView.d7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
            width = dp1.z(fArr2[0], fArr[0], scaleX, width);
        }
        float M = hl.M(14.0f) / scaleX;
        float M2 = hl.M(14.0f) / scaleY;
        p59Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        p59Var3.draw(canvas);
    }
}

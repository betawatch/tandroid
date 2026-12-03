// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Paint;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class vx1 extends j02 {
    public final /* synthetic */ ChatActivityEnterView G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vx1(ChatActivityEnterView chatActivityEnterView, Activity activity) {
        super(activity);
        this.G = chatActivityEnterView;
    }

    @Override // j02, android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        ChatActivityEnterView chatActivityEnterView = this.G;
        Paint paint = chatActivityEnterView.F2;
        float[] fArr = chatActivityEnterView.g7;
        float[] fArr2 = chatActivityEnterView.f7;
        int i = ChatActivityEnterView.Y7;
        if (!chatActivityEnterView.r0()) {
            super.onDraw(canvas);
            if (getTag() == null || chatActivityEnterView.e2 == null || chatActivityEnterView.X0 || this.x || gw6.d0(chatActivityEnterView.R).v0[0].isEmpty() || paint == null) {
                return;
            }
            canvas.drawCircle(ol.M(9.0f) + (getWidth() / 2), (getHeight() / 2) - ol.M(8.0f), ol.M(5.0f), paint);
            return;
        }
        if (chatActivityEnterView.e7 == null) {
            k79 k79Var = new k79(R.raw.chat_audio_record_delete_outline, ol.M(28.0f), ol.M(28.0f), false, null);
            chatActivityEnterView.e7 = k79Var;
            k79Var.F(true);
            chatActivityEnterView.e7.p0 = false;
            int J0 = chatActivityEnterView.J0(wtb.Vf);
            k79 k79Var2 = chatActivityEnterView.e7;
            k79Var2.a0 = true;
            k79Var2.M(J0, "Cup Grey");
            chatActivityEnterView.e7.M(J0, "Box_Grey 2");
            chatActivityEnterView.e7.M(J0, "Box Grey");
            chatActivityEnterView.e7.j();
            chatActivityEnterView.e7.N(this);
            chatActivityEnterView.e7.P(true, 0.0f);
        }
        k79 k79Var3 = chatActivityEnterView.e7;
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float scaleX = getScaleX() != 0.0f ? getScaleX() : 1.0f;
        float scaleY = getScaleY() != 0.0f ? getScaleY() : 1.0f;
        if (chatActivityEnterView.l0(chatActivityEnterView.a2, fArr2) && chatActivityEnterView.l0(this, fArr)) {
            width = cq1.z(fArr2[0], fArr[0], scaleX, width);
        }
        float M = ol.M(14.0f) / scaleX;
        float M2 = ol.M(14.0f) / scaleY;
        k79Var3.setBounds(Math.round(width - M), Math.round(height - M2), Math.round(width + M), Math.round(height + M2));
        k79Var3.draw(canvas);
    }
}

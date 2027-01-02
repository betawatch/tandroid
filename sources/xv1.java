// default package

import android.graphics.Canvas;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class xv1 implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ChatActivityEnterView b;

    public /* synthetic */ xv1(ChatActivityEnterView chatActivityEnterView, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        ChatActivityEnterView chatActivityEnterView = this.b;
        switch (b) {
            case 0:
                float f = ChatActivityEnterView.s9;
                chatActivityEnterView.y0((Canvas) obj, false);
                break;
            case 1:
                chatActivityEnterView.J1((prc) obj);
                break;
            default:
                CharSequence charSequence = (CharSequence) obj;
                float f2 = ChatActivityEnterView.s9;
                chatActivityEnterView.I0.setText(charSequence);
                chatActivityEnterView.I0.setSelection(charSequence.length(), charSequence.length());
                break;
        }
    }
}

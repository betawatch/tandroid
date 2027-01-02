// default package

import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ww1 implements q79 {
    public final /* synthetic */ ChatActivityEnterView a;

    public /* synthetic */ ww1(ChatActivityEnterView chatActivityEnterView) {
        this.a = chatActivityEnterView;
    }

    @Override // q79
    public final boolean f(int i, View view) {
        if (!(view instanceof nq0)) {
            return false;
        }
        String str = ((nq0) view).getCommand() + " ";
        ChatActivityEnterView chatActivityEnterView = this.a;
        chatActivityEnterView.setFieldText(str);
        chatActivityEnterView.q0.c();
        return true;
    }
}

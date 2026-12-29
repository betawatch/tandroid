// default package

import android.view.KeyEvent;
import android.widget.TextView;
import androidx.appcompat.widget.SearchView;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class xy1 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ xy1(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                ChatActivityEnterView chatActivityEnterView = (ChatActivityEnterView) obj;
                if (i == 4) {
                    chatActivityEnterView.K1();
                } else if (keyEvent != null && i == 0 && !keyEvent.isShiftPressed()) {
                    if (chatActivityEnterView.t3) {
                        if (keyEvent.isCtrlPressed()) {
                        }
                    } else if (!keyEvent.isCtrlPressed()) {
                    }
                    if (keyEvent.getAction() == 0 && chatActivityEnterView.R2 == null) {
                        chatActivityEnterView.K1();
                    }
                }
                break;
            case 1:
                if (i == 6) {
                    ((fd3) obj).run();
                    break;
                }
                break;
            case 2:
                if (i == 6) {
                    ((Runnable) obj).run();
                    break;
                }
                break;
            default:
                ((SearchView) obj).p();
                break;
        }
        return true;
    }
}

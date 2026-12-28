// default package

import android.view.KeyEvent;
import android.widget.TextView;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xi implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;

    public /* synthetic */ xi(byte b) {
        this.a = b;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        switch (this.a) {
            case 0:
                nm.x1(textView);
                break;
            case 1:
                if (i != 6) {
                    break;
                } else {
                    nm.x1(textView);
                    break;
                }
            case 2:
                if (i == 6) {
                    textView.clearFocus();
                    nm.x1(textView);
                    break;
                }
                break;
            case 3:
                if (i == 6) {
                    textView.clearFocus();
                    nm.x1(textView);
                    break;
                }
                break;
            case 4:
                if (i != 6) {
                    break;
                } else {
                    nm.x1(textView);
                    break;
                }
            default:
                if (i != 6) {
                    break;
                } else {
                    nm.x1(textView);
                    break;
                }
        }
        return false;
    }
}

// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf b;

    public /* synthetic */ wu9(bf bfVar, byte b) {
        this.a = b;
        this.b = bfVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        bf bfVar = this.b;
        switch (b) {
            case 0:
                pm.x1(textView);
                View d = bfVar.d(-1);
                if (d != null) {
                    d.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                bfVar.d(-1).callOnClick();
                return true;
        }
    }
}

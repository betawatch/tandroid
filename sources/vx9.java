// default package

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final /* synthetic */ class vx9 implements TextView.OnEditorActionListener {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wd b;

    public /* synthetic */ vx9(wd wdVar, byte b) {
        this.a = b;
        this.b = wdVar;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
        byte b = this.a;
        wd wdVar = this.b;
        switch (b) {
            case 0:
                ul.v1(textView);
                View f = wdVar.f(-1);
                if (f != null) {
                    f.callOnClick();
                }
                return false;
            default:
                if (i != 6) {
                    return false;
                }
                wdVar.f(-1).callOnClick();
                return true;
        }
    }
}

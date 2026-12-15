// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class wwa extends FrameLayout {
    public final swa a;
    public final View b;

    public wwa(Context context, cyb cybVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, l3f.o(-1, -1));
        izb.h(gyb.b5, cybVar, view);
        swa swaVar = new swa(context, cybVar);
        this.a = swaVar;
        addView(swaVar, l3f.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        izb.Z(this, getContext(), R.drawable.greydivider_top, gyb.V6);
    }

    public void setCallBack(rwa rwaVar) {
        this.a.setCallback(rwaVar);
    }
}

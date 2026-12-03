// default package

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class wsa extends FrameLayout {
    public final ssa a;
    public final View b;

    public wsa(Context context, stb stbVar) {
        super(context);
        View view = new View(context);
        this.b = view;
        addView(view, sye.o(-1, -1));
        uub.h(wtb.h5, stbVar, view);
        ssa ssaVar = new ssa(context, stbVar);
        this.a = ssaVar;
        addView(ssaVar, sye.d(-1, -1.0f, 48, 0.0f, 0.0f, 0.0f, 0.0f));
        uub.Z(this, getContext(), R.drawable.greydivider_top, wtb.b7);
    }

    public void setCallBack(rsa rsaVar) {
        this.a.setCallback(rsaVar);
    }
}
